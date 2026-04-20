fun main() {
    val filename = "data.txt"
    val a = mutableListOf<Abiturient>()
    loadFromFile(filename, a)
    var choice: Int
    do {
        showMenu()
        choice = readln().toInt()
        when (choice) {
            1 -> {
                println("\nAll abiturients:")
                if (a.isEmpty()) {
                    println("No abiturients found!")
                } else {
                    for (i in 0 until a.size) {
                        printAbiturient(a[i])
                    }
                }
            }
            2 -> {
                val newAbiturient = inputAbiturient()
                addAbiturient(a, newAbiturient)
            }
            3 -> {
                print("\nEnter id: ")
                val id = readln().toInt()
                deleteById(a, id)
            }
            4 -> {
                println("\nAbiturients, who have unsatisfactory grades:")
                var found = false
                for (i in 0 until a.size) {
                    if (unsatisfactoryGrades(a[i])) {
                        printAbiturient(a[i])
                        found = true
                    }
                }
                if (!found) {
                    println("No abiturients with unsatisfactory grades!")
                }
                println()
            }
            5 -> {
                print("\nThe specified score: ")
                val specifiedScore = readln().toInt()
                println("\nAbiturients whose total score is above the specified score:")
                var found = false
                for (i in 0 until a.size) {
                    val sum = totalScore(a[i])
                    if (sum > specifiedScore) {
                        printAbiturient(a[i])
                        found = true
                    }
                }
                if (!found) {
                    println("No abiturients found!")
                }
            }
            6 -> {
                println("\nAbiturients with the highest total score:")
                if (a.isEmpty()) {
                    println("No abiturients found!")
                } else {
                    val maxScore = highestScore(a)
                    for (i in 0 until a.size) {
                        if (totalScore(a[i]) == maxScore) {
                            printAbiturient(a[i])
                        }
                    }
                }
            }
            7 -> {
                print("\nEnter phone prefix: ")
                val prefix = readln()
                println("\nAbiturients whose phone number starts with $prefix:")
                var found = false
                for (i in 0 until a.size) {
                    if (phoneStartsWith(a[i].telephone, prefix)) {
                        printAbiturient(a[i])
                        found = true
                    }
                }
                if (!found) {
                    println("No abiturients found with prefix $prefix!")
                }
            }
            0 -> println("Exiting...")
            else -> println("Invalid choice!")
        }
    } while (choice != 0)
    saveToFile(filename, a)
    println("Data saved to file. Goodbye!")
}