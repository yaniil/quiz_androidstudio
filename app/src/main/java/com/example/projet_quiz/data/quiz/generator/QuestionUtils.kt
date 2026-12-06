package com.example.projet_quiz.data.quiz.generator

internal fun formatIntSpaces(value: Long): String =
    value.toString().reversed().chunked(3).joinToString(" ").reversed()
