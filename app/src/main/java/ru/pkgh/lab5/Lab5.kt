package ru.pkgh.lab5

// === ЗАДАНИЕ 1. Библиотека функций (Оценки и успеваемость) ===

// 1. Проверка корректности балла (Boolean, функция-выражение)
fun isValidScore(score: Double): Boolean = score in 0.0..100.0

// 2. Процент выполнения (функция-выражение)
fun calculatePercentage(score: Double, maxScore: Double = 100.0): Double = (score / maxScore) * 100.0

// 3. Расчёт среднего балла (функция-выражение)
fun calculateAverage(scores: List<Double>): Double = if (scores.isEmpty()) 0.0 else scores.average()

// 4. Перевод 100-балльной шкалы в 5-балльную
fun convertToFivePoint(score: Double): Int = when {
    score >= 85.0 -> 5
    score >= 70.0 -> 4
    score >= 50.0 -> 3
    else -> 2
}

// 5. Словесная оценка (String)
fun describeGrade(score: Double): String = when {
    score >= 85.0 -> "отлично"
    score >= 70.0 -> "хорошо"
    score >= 50.0 -> "удовлетворительно"
    else -> "неудовлетворительно"
}

// === ЗАДАНИЕ 2. Форматирование с параметрами по умолчанию ===

fun formatScore(
    score: Double,
    useFivePoint: Boolean = false,     // Параметр 1: шкала
    showPercent: Boolean = false,      // Параметр 2: процент
    showDescription: Boolean = false   // Параметр 3: словесная оценка
): String {
    val mainPart = if (useFivePoint) {
        "${convertToFivePoint(score)} (по 5-балльной)"
    } else {
        "${"%.1f".format(score)} баллов"
    }
    val percentPart = if (showPercent) " [${"%.0f".format(calculatePercentage(score))}%]" else ""
    val descPart = if (showDescription) " — ${describeGrade(score)}" else ""

    return "$mainPart$percentPart$descPart"
}

// === ЗАДАНИЕ 3. Функция с vararg и возвратом Triple ===

fun analyzeGrades(vararg grades: Double): Triple<Double, Double, Int> {
    if (grades.isEmpty()) {
        return Triple(0.0, 0.0, 0)
    }
    val avg = grades.average()
    val best = grades.max()
    val positiveCount = grades.count { it >= 50.0 }
    return Triple(avg, best, positiveCount)
}

// Вспомогательная функция ввода с валидацией (как в методичке)
fun readScore(prompt: String): Double {
    while (true) {
        print(prompt)
        val value = readlnOrNull()?.trim()?.toDoubleOrNull()
        if (value == null || !isValidScore(value)) {
            println("Ошибка: введите число от 0 до 100!")
            continue
        }
        return value
    }
}

// === СБОРКА ПРОГРАММЫ В MAIN ===

fun main() {
    println("=== Анализ успеваемости студента ===")
    val s1 = readScore("Введите оценку 1 (0–100): ")
    val s2 = readScore("Введите оценку 2 (0–100): ")
    val s3 = readScore("Введите оценку 3 (0–100): ")

    println("\n--- Демонстрация форматирования (Задание 2) ---")
    // 4 разных вызова, включая именованные аргументы с пропуском параметров
    println("1. По умолчанию:          " + formatScore(s1))
    println("2. В 5-балльной шкале:    " + formatScore(s1, useFivePoint = true))
    println("3. С процентом (пропуск): " + formatScore(s2, showPercent = true))
    println("4. Со словесной оценкой:  " + formatScore(s3, showDescription = true))
    println("5. Полный формат:         " + formatScore(s1, useFivePoint = true, showPercent = true, showDescription = true))

    println("\n--- Статистика через vararg (Задание 3) ---")
    val (avg, best, positiveCount) = analyzeGrades(s1, s2, s3)
    println("Средний балл: ${"%.2f".format(avg)} (${describeGrade(avg)})")
    println("Лучшая оценка: $best")
    println("Количество положительных (>= 50): $positiveCount из 3")

    // Проверка пустого вызова vararg
    val (emptyAvg, emptyBest, emptyPos) = analyzeGrades()
    println("\nПроверка пустого вызова vararg -> Средний: $emptyAvg, Лучшая: $emptyBest, Положительных: $emptyPos")
}
