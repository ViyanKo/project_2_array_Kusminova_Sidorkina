import kotlin.system.exitProcess

fun main() {
    while (true) {
        println("Для выхода из программы нажмите 0. ")
        print("Введите номер задачи (1, 2, 3, 4, 5): ")

        var task = readln().toInt()
        println()
        when (task)
        {
            1 -> {
                println("Программа создает двумерный массив и посчитывает сколько в нем различных цифр.")
                println("Элементы двумерного массива вводятся вручную. Элементами являются трехзначные числа.")
                print("Введите кол-во строк: ")
                var rows = readln().toInt()
                print("Введите кол-во столбцов: ")
                var cols = readln().toInt()

                val matrix = Array(rows) { Array(cols) { 0 } }

                for (i in 0 until rows) {
                    for (j in 0 until cols) {
                        print("a[${i + 1}][${j + 1}]=")
                        matrix[i][j] = readln().toInt()
                    }
                }
                println()
                println()
                for (i in 0 until rows) {
                    for (j in 0 until cols) {
                        print(matrix[i][j].toString() + "\t")
                    }
                    println()
                }

                val uniqueDigits = mutableSetOf<Char>()
                var digit: Char
                for (i in 0 until rows) {
                    for (j in 0 until cols) {
                        val number = matrix[i][j].toString()
                        for (digit in number) {
                            uniqueDigits.add(digit)
                        }
                    }
                }
                println()
                println("В массиве использовано ${uniqueDigits.size} различных цифр.")
            }


            2 -> {
                println("Программа имеет массив целых чисел 5х5 и выясняет, симметричен ли он относительно главной диагонали.")
                println("То есть - элемент 1,2 равен элементу 2,1. Элемент 1,3 равен элементу 3,1 и т.д.")
                var rowsAndCols = 5

                /*val matrix = arrayOf(
                    arrayOf(5, 9, 6, 7, 2),
                    arrayOf(9, 8, 4, 5, 3),
                    arrayOf(6, 4, 3, 8, 7),
                    arrayOf(7, 5, 8, 4, 8),
                    arrayOf(2, 3, 7, 8, 1)
                )*/

                var matrix = Array(rowsAndCols) { Array(rowsAndCols) {0} }

                println()
                println("Заполните массив 5х5:")
                for(i in 0 until rowsAndCols)
                {
                    for(j in 0 until rowsAndCols)
                    {
                        print("a[${i + 1}][${j + 1}]=")
                        matrix[i][j] = readln().toInt()
                    }
                    println()
                }



                for(i in 0 until rowsAndCols)
                {
                    for(j in 0 until rowsAndCols)
                    {
                        print(matrix[i][j].toString() + "\t")
                    }
                    println()
                }

                var flag = true

                for(i in 0 until rowsAndCols)
                {
                    for(j in 0 until rowsAndCols)
                    {
                        if (i!=j)
                        {
                            if((matrix[i][j]!=matrix[j][i]))
                            {
                                flag = false
                                continue
                            }
                        }
                    }
                }
                if (flag == true)
                {
                    println("Массив ЯВЛЯЕТСЯ симметричным относительно главной диагонали.")
                }
                else
                {
                    println("Массив НЕ ЯВЛЯЕТСЯ симметричным относительно главной диагонали.")
                }
                println()
                println()
            }

            3 -> {
                println("Программа имеет массив из символов русского алфавита (все 33 символа, могут быть не по порядку). Символы алфавита нумеруются от 1 до 33.")
                println("Сообщение шифруется с помощью ключевого слова, задаваемого вами. Номер символа ключевого слова показывает, на сколько нужно сдвинуться по массиву из символов русского алфавита.")
                println("Программа шифрует и дешифрует строковое выражение.")

                val alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"
                val numbersAl = intArrayOf(
                    21, 13, 4, 20, 22, 1, 25, 12, 24, 14,
                    2, 28, 9, 23, 3, 29, 6, 16, 15, 11,
                    26, 5, 30, 27, 8, 18, 10, 33, 31, 32,
                    19, 7, 17
                )

                val charToNumber = mutableMapOf<Char, Int>()
                val numberToChar = mutableMapOf<Int, Char>()


                for (i in alphabet.indices) {
                    val char = alphabet[i]
                    val number = numbersAl[i]
                    charToNumber[char] = number
                    numberToChar[number] = char
                }


                println()
                while (true)
                {
                    var result = ""
                    print("Введите 1, если хотите зашифровать текст. Введите 2, если хотите расшифровать текст. 0 для выхода из приложения: ")
                    val chose = readln()
                    when(chose)
                    {
                        "1" -> {
                            println()
                            print("Введите ключевое слово: ")
                            val keyWord = readln().uppercase()
                            print("Введите текст для шифрования: ")
                            val inputText = readln().uppercase()

                            for (i in inputText.indices) {
                                val currentChar = inputText[i]
                                val keyChar = keyWord[i % keyWord.length]

                                if (charToNumber.containsKey(currentChar)) {
                                    val charNumber = charToNumber[currentChar]!!
                                    val keyNumber = charToNumber[keyChar]!!

                                    var newNumber = (charNumber + keyNumber - 1) % 33 + 1
                                    if (newNumber <= 0) newNumber += 33

                                    result += numberToChar[newNumber]
                                } else {
                                    result += currentChar
                                }
                            }
                            println("Зашифрованный текст: $result")
                            println()
                        }
                        "2" -> {
                            print("Введите ключевое слово: ")
                            val keyWord = readln().uppercase()
                            print("Введите текст для дешифрования: ")
                            val inputText = readln().uppercase()

                            for (i in inputText.indices) {
                                val currentChar = inputText[i]
                                val keyChar = keyWord[i % keyWord.length]

                                if (charToNumber.containsKey(currentChar)) {
                                    val charNumber = charToNumber[currentChar]!!
                                    val keyNumber = charToNumber[keyChar]!!

                                    var newNumber = (charNumber - keyNumber + 1) % 33 - 1
                                    if (newNumber <= 0) newNumber += 33

                                    result += numberToChar[newNumber]
                                } else {
                                    result += currentChar
                                }
                            }
                            println("Зашифрованный текст: $result")
                            println()
                        }
                        "0" -> {break}
                    }
                }
                println()
                println()
                }

         4 -> {
             println("Приложение выдает пересечение двух масивов.")
             print("Введите размер первого массива: ")
             var size1 = readln().toInt()
             print("Введите размер второго массива: ")
             var size2 = readln().toInt()

             var array1 = Array(size1) { 0 }
             var array2 = Array(size2) { 0 }

             var result = ArrayList<String>()
             println()
             println("Заполните первый массив:")
             for (i in 0 until size1)
             {
                 print("a[${i + 1}]=")
                 array1[i] = readln().toInt()
                 }
             println()
             for (i in 0 until size1)
             {
                 print(array1[i].toString() + "\t")
                 }
             println()
             println()

             println("Заполните второй массив:")
             for (i in 0 until size2)
             {
                 print("b[${i + 1}]=")
                 array2[i] = readln().toInt()
                 }
             println()
             for (i in 0 until size2)
             {
                 print(array2[i].toString() + "\t")
             }
             println()
             println()
             if (size1 > size2)
             {
                 for (i in 0 until size1)
                 {
                     for (j in 0 until size2)
                     {
                         if (array1[i]==array2[j])
                         {
                             result.add(array1[i].toString())
                             for (k in i until size1-1)
                             {
                                 array1[k]==array1[k+1]
                             }
                             size1=size1-1
                             break
                         }
                     }
                 }
             }
             else
             {
                 for (i in 0 until size1)
                 {
                     for (j in 0 until size2)
                     {
                         if (array1[i]==array2[j])
                         {
                             result.add(array1[i].toString())
                             for (k in j until size2-1)
                             {
                                 array2[k]==array2[k+1]
                             }
                             size2=size2-1
                             break
                         }
                     }
                 }
             }

             print("Пересечение 2 массивов: ")
             println(result)
             println()
             println()
         }
            5-> {
                println("Приложение принимает массив из различных слов. На выходе показываются слова сгруппированные по признаку состоят из одинаковых букв.")
                    print("Введите список слов через пробел: ")
                println()

                    val input = readln().split(' ')
                    val groups = mutableMapOf<String, MutableList<String>>()
                    for (word in input) {
                        val key = word.toCharArray().sorted().joinToString("")
                        if (key !in groups) {
                            groups[key] = mutableListOf()
                        }
                        groups[key]?.add(word)
                    }
                println()
                    var count = 1
                    for (words in groups.values) {
                        println("$count группа: $words")
                        count++
                    }
                println()
            }
            0 -> {
                break
            }
            else ->
            {
                println("Ошибка ввода. Попробуйте еще раз!")
                println()
            }
        }
    }
    }