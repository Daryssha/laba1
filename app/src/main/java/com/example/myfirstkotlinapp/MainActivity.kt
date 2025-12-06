package com.example.myfirstkotlinapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Инициализация отдельного класс для логики
    private val listProcessor = ListProcessor()

    // Объявляем переменные для элементов
    private lateinit var inputTextView: TextView
    private lateinit var resultTextView: TextView
    private lateinit var processButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Привязка элементов к переменным по их id
        inputTextView = findViewById(R.id.inputTextView)
        resultTextView = findViewById(R.id.resultTextView)
        processButton = findViewById(R.id.processButton)

        // Считаватель нажатия кнопки
        processButton.setOnClickListener {
            processList()
        }

        // Генерируем исходные данные при запуске и отображаем их на экране.
        val initialList = listProcessor.generateRandomList()
        // Сохраняем сгенерированный список для дальнейшей обработки
        processButton.tag = initialList
        inputTextView.text = "Исходные данные: $initialList"
    }

    /*
       Основной метод, вызываемый по нажатию кнопки.
     */
    private fun processList() {
        // Получаем список из tag кнопки, который мы сохранили в onCreate
        @Suppress("UNCHECKED_CAST")
        val dataList = processButton.tag as? List<Int> ?: return

        // 1. Находим индекс первого отрицательного
        val firstNegativeIndex = listProcessor.findFirstNegativeIndex(dataList)

        // 2. Находим индекс последнего положительного
        val lastPositiveIndex = listProcessor.findLastPositiveIndex(dataList)

        // 3. Формируем сообщение о результате
        val resultMessage = formatResult(firstNegativeIndex, lastPositiveIndex)

        // 4. Вывод результат
        resultTextView.text = "Результат:\n$resultMessage"
    }


    private fun formatResult(negIndex: Int, posIndex: Int): String {

        val negResult = if (negIndex != -1) {
            "Индекс первого отрицательного: $negIndex"
        } else {
            "Отрицательные элементы не найдены."
        }

        val posResult = if (posIndex != -1) {
            "Индекс последнего положительного: $posIndex"
        } else {
            "Положительные элементы не найдены."
        }

        return "$negResult\n$posResult"
    }
}