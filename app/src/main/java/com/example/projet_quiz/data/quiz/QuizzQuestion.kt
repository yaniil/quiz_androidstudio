
package com.example.projet_quiz.data.quiz



sealed class QuizQuestion {
    data class Precision(val data: PrecisionQuestion) : QuizQuestion()
    data class Qcm(val data: QcmQuestion) : QuizQuestion()
    data class Insertion(val data: InsertionQuestion) : QuizQuestion()
    data class Sort(val data: SortQuestion) : QuizQuestion()

    data class DynamicSort(val data: SortQuestion) : QuizQuestion()
}