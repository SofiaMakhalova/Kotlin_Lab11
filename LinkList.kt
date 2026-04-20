import java.io.File

fun showMenu(){
    println("========== MENU ==========")
    println("1. Show all abiturients")
    println("2. Add abiturient")
    println("3. Delete abiturient by ID")
    println("4. Show abiturients with unsatisfactory grades")
    println("5. Show abiturients with score above specified")
    println("6. Show abiturients with highest score")
    println("7. Show abiturients by phone prefix")
    println("0. Exit")
    print("Your choice: ")
}

fun saveToFile(filename: String, a: List<Abiturient>) {
    val file = File(filename)
    file.printWriter().use { writer ->
        for (ab in a) {
            writer.println("${ab.id};${ab.fullname};${ab.email};${ab.telephone};${ab.marks[0]};${ab.marks[1]};${ab.marks[2]};${ab.marks[3]}")
        }
    }
}

fun addAbiturient(a: MutableList<Abiturient>, newAbiturient: Abiturient) {
    a.add(newAbiturient)
    println("Abiturient added successfully!\n")
}

fun deleteById(a: MutableList<Abiturient>, id: Int) {
    var index = -1
    for (i in a.indices) {
        if (a[i].id == id) {
            index = i
            break
        }
    }
    if (index == -1) {
        println("Abiturient with ID $id not found!")
        return
    }
    a.removeAt(index)
    println("Abiturient with ID $id deleted successfully!")
}

fun loadFromFile(filename: String, a: MutableList<Abiturient>) {
    val file = File(filename)
    if (!file.exists()) {
        println("File was not found. Create new file!")
        return
    }
    file.forEachLine { line ->
        val parts = line.split(";")
        if (parts.size >= 8) {
            val abiturient = Abiturient(
                id = parts[0].toIntOrNull() ?: 0,
                fullname = parts[1],
                email = parts[2],
                telephone = parts[3],
                marks = mutableListOf(
                    parts[4].toIntOrNull() ?: 0,
                    parts[5].toIntOrNull() ?: 0,
                    parts[6].toIntOrNull() ?: 0,
                    parts[7].toIntOrNull() ?: 0
                )
            )
            a.add(abiturient)
        }
    }
}

fun unsatisfactoryGrades(a: Abiturient): Boolean {
    for (j in 0..3) {
        if (a.marks[j] < 100)
            return true
    }
    return false
}

fun totalScore(a: Abiturient): Int {
    var sum = 0
    for (j in 0..3) {
        sum += a.marks[j]
    }
    return sum
}

fun highestScore(a: List<Abiturient>): Int {
    if (a.isEmpty()) return 0
    var maxSum = totalScore(a[0])
    for (i in 1 until a.size) {
        val sum = totalScore(a[i])
        if (sum > maxSum)
            maxSum = sum
    }
    return maxSum
}

fun printAbiturient(a: Abiturient) {
    println("${a.id} ${a.fullname} ${a.email} ${a.telephone}")
}

fun phoneStartsWith(phone: String, prefix: String): Boolean {
    if (prefix.length > phone.length) {
        return false
    }
    for (i in prefix.indices) {
        if (phone[i] != prefix[i]) {
            return false
        }
    }
    return true
}

fun inputAbiturient(): Abiturient {
    println("\nEnter abiturient data:")
    print("Id: ")
    val id = readln().toInt()
    print("Full name: ")
    val fullname = readLine() ?: ""
    print("Email: ")
    val email = readLine() ?: ""
    print("Telephone: ")
    val telephone = readLine() ?: ""
    println("Marks:")
    val input = readLine() ?: ""
    val marksInput = input.split(" ").mapNotNull { it.toIntOrNull() }.toMutableList()
    val marks = if (marksInput.size == 4) {
        marksInput
    } else {
        println("Error! Try again!")
        mutableListOf(0, 0, 0, 0)
    }
    return Abiturient(id, fullname, email, telephone, marks)
}