package com.cristian.matekidsapps.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

data class GameUiState(
    val firstNumber: Int = 0,
    val secondNumber: Int = 0,
    val operator: String = "+",
    val userAnswer: String = "",
    val correctAnswer: Int = 0,
    val message: String = "",
    val isAnswerCorrect: Boolean? = null,
    val score: Int = 0,
    val questionCount: Int = 1,
    val maxQuestions: Int = 5,
    val gameFinished: Boolean = false,
    val level: Int = 1,
    val exerciseTitle: String = "",
    val questionText: String = "",
    val passedLevel: Boolean = false,
    val isLastLevel: Boolean = false,
    val isMultipleChoice: Boolean = false,
    val options: List<Int> = emptyList()
)

class GameViewModel : ViewModel() {

    private val preguntasGeneradas = mutableSetOf<String>()

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        startLevel(1)
    }

    fun startLevel(level: Int) {
        preguntasGeneradas.clear()

        val safeLevel = level.coerceIn(1, 10)
        val questionsForLevel = getQuestionsForLevel(safeLevel)

        _uiState.value = GameUiState(
            level = safeLevel,
            questionCount = 1,
            maxQuestions = questionsForLevel,
            score = 0,
            gameFinished = false,
            passedLevel = false,
            isLastLevel = safeLevel == 10,
            isMultipleChoice = safeLevel >= 5
        )

        generateQuestion()
    }

    fun onAnswerChanged(answer: String) {
        if (answer.all { it.isDigit() }) {
            _uiState.value = _uiState.value.copy(
                userAnswer = answer,
                message = ""
            )
        }
    }

    fun onOptionSelected(option: Int) {
        _uiState.value = _uiState.value.copy(
            userAnswer = option.toString(),
            message = ""
        )
    }

    fun checkAnswer() {
        val state = _uiState.value

        if (state.userAnswer.isBlank()) {
            _uiState.value = state.copy(
                message = if (state.isMultipleChoice) {
                    "Elige una opción"
                } else {
                    "Escribe una respuesta"
                }
            )
            return
        }

        val userAnswerInt = state.userAnswer.toIntOrNull()

        if (userAnswerInt == null) {
            _uiState.value = state.copy(
                message = "Respuesta no válida"
            )
            return
        }

        val isCorrect = userAnswerInt == state.correctAnswer
        val newScore = if (isCorrect) state.score + 1 else state.score

        _uiState.value = state.copy(
            isAnswerCorrect = isCorrect,
            score = newScore,
            message = if (isCorrect) "¡Muy bien! 🎉" else "Ups 😅"
        )
    }

    fun nextQuestion() {
        val state = _uiState.value
        val nextQuestionNumber = state.questionCount + 1

        if (nextQuestionNumber > state.maxQuestions) {
            finishLevel()
        } else {
            generateQuestion(nextQuestionNumber)
        }
    }

    private fun finishLevel() {
        val state = _uiState.value
        val passed = state.score >= getRequiredScoreToPass(state.maxQuestions)

        _uiState.value = state.copy(
            gameFinished = true,
            passedLevel = passed,
            isLastLevel = state.level == 10
        )
    }

    private fun getQuestionsForLevel(level: Int): Int {
        return if (level <= 4) 5 else level + 1
    }

    private fun getRequiredScoreToPass(maxQuestions: Int): Int {
        return when {
            maxQuestions <= 5 -> 3
            maxQuestions <= 7 -> 4
            maxQuestions <= 9 -> 5
            else -> 6
        }
    }

    private fun generateQuestion(questionNumber: Int = _uiState.value.questionCount) {
        when (_uiState.value.level) {
            1 -> generateAdditionQuestion(questionNumber, 50, "🧠 Resuelve la suma", false)
            2 -> generateSubtractionQuestion(questionNumber, 50, "🧠 Resuelve la resta", false)
            3 -> generateMixedAdditionSubtractionQuestion(questionNumber, 100, false)
            4 -> generateMixedAdditionSubtractionQuestion(questionNumber, 500, false)
            5 -> generateMultiplicationQuestion(questionNumber, 1..3, true)
            6 -> generateMultiplicationQuestion(questionNumber, 4..6, true)
            7 -> generateMultiplicationQuestion(questionNumber, 7..9, true)
            8 -> generateMultiplicationQuestion(questionNumber, 10..12, true)
            9 -> generateDivisionQuestion(questionNumber, 1..6, true)
            10 -> generateDivisionQuestion(questionNumber, 1..12, true)
        }
    }

    private fun generateAdditionQuestion(
        questionNumber: Int,
        maxNumber: Int,
        title: String,
        multipleChoice: Boolean
    ) {
        while (true) {
            val first = Random.nextInt(1, maxNumber + 1)
            val second = Random.nextInt(1, maxNumber + 1)

            val menor = minOf(first, second)
            val mayor = maxOf(first, second)
            val clave = "SUMA:$menor+$mayor"

            if (!preguntasGeneradas.contains(clave)) {
                preguntasGeneradas.add(clave)

                val correctAnswer = first + second

                updateQuestion(
                    questionNumber = questionNumber,
                    firstNumber = first,
                    secondNumber = second,
                    operator = "+",
                    correctAnswer = correctAnswer,
                    exerciseTitle = title,
                    questionText = "$first + $second = ?",
                    isMultipleChoice = multipleChoice,
                    options = if (multipleChoice) generateOptions(correctAnswer) else emptyList()
                )
                return
            }
        }
    }

    private fun generateSubtractionQuestion(
        questionNumber: Int,
        maxNumber: Int,
        title: String,
        multipleChoice: Boolean
    ) {
        while (true) {
            val first = Random.nextInt(1, maxNumber + 1)
            val second = Random.nextInt(1, maxNumber + 1)

            val bigger = maxOf(first, second)
            val smaller = minOf(first, second)
            val clave = "RESTA:$bigger-$smaller"

            if (!preguntasGeneradas.contains(clave)) {
                preguntasGeneradas.add(clave)

                val correctAnswer = bigger - smaller

                updateQuestion(
                    questionNumber = questionNumber,
                    firstNumber = bigger,
                    secondNumber = smaller,
                    operator = "-",
                    correctAnswer = correctAnswer,
                    exerciseTitle = title,
                    questionText = "$bigger - $smaller = ?",
                    isMultipleChoice = multipleChoice,
                    options = if (multipleChoice) generateOptions(correctAnswer) else emptyList()
                )
                return
            }
        }
    }

    private fun generateMixedAdditionSubtractionQuestion(
        questionNumber: Int,
        maxNumber: Int,
        multipleChoice: Boolean
    ) {
        if (Random.nextBoolean()) {
            generateAdditionQuestion(
                questionNumber = questionNumber,
                maxNumber = maxNumber,
                title = "🧠 Resuelve la suma",
                multipleChoice = multipleChoice
            )
        } else {
            generateSubtractionQuestion(
                questionNumber = questionNumber,
                maxNumber = maxNumber,
                title = "🧠 Resuelve la resta",
                multipleChoice = multipleChoice
            )
        }
    }

    private fun generateMultiplicationQuestion(
        questionNumber: Int,
        tableRange: IntRange,
        multipleChoice: Boolean
    ) {
        while (true) {
            val first = tableRange.random()
            val second = (1..10).random()

            val menor = minOf(first, second)
            val mayor = maxOf(first, second)
            val clave = "MULT:$menor x $mayor"

            if (!preguntasGeneradas.contains(clave)) {
                preguntasGeneradas.add(clave)

                val correctAnswer = first * second

                updateQuestion(
                    questionNumber = questionNumber,
                    firstNumber = first,
                    secondNumber = second,
                    operator = "×",
                    correctAnswer = correctAnswer,
                    exerciseTitle = "🧠 Resuelve la multiplicación",
                    questionText = "$first × $second = ?",
                    isMultipleChoice = multipleChoice,
                    options = generateOptions(correctAnswer)
                )
                return
            }
        }
    }

    private fun generateDivisionQuestion(
        questionNumber: Int,
        tableRange: IntRange,
        multipleChoice: Boolean
    ) {
        while (true) {
            val divisor = tableRange.random()
            val result = tableRange.random()
            val dividend = divisor * result
            val clave = "DIV:$dividend÷$divisor"

            if (!preguntasGeneradas.contains(clave)) {
                preguntasGeneradas.add(clave)

                updateQuestion(
                    questionNumber = questionNumber,
                    firstNumber = dividend,
                    secondNumber = divisor,
                    operator = "÷",
                    correctAnswer = result,
                    exerciseTitle = "🧠 Resuelve la división",
                    questionText = "$dividend ÷ $divisor = ?",
                    isMultipleChoice = multipleChoice,
                    options = generateOptions(result)
                )
                return
            }
        }
    }

    private fun generateOptions(correctAnswer: Int): List<Int> {
        val options = mutableSetOf(correctAnswer)

        while (options.size < 4) {
            val variation = Random.nextInt(1, 10)
            val candidate = if (Random.nextBoolean()) {
                correctAnswer + variation
            } else {
                (correctAnswer - variation).coerceAtLeast(0)
            }

            options.add(candidate)
        }

        return options.shuffled()
    }

    private fun updateQuestion(
        questionNumber: Int,
        firstNumber: Int,
        secondNumber: Int,
        operator: String,
        correctAnswer: Int,
        exerciseTitle: String,
        questionText: String,
        isMultipleChoice: Boolean,
        options: List<Int>
    ) {
        _uiState.value = _uiState.value.copy(
            firstNumber = firstNumber,
            secondNumber = secondNumber,
            operator = operator,
            correctAnswer = correctAnswer,
            userAnswer = "",
            message = "",
            isAnswerCorrect = null,
            questionCount = questionNumber,
            gameFinished = false,
            exerciseTitle = exerciseTitle,
            questionText = questionText,
            isLastLevel = _uiState.value.level == 10,
            isMultipleChoice = isMultipleChoice,
            options = options
        )
    }
}


