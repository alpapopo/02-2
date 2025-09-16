fun main() {
    print("Введите строку: ")
    val s = readLine()!!

    val counts = mutableMapOf<Char, Int>()

    for (char in s) {
        counts[char] = counts.getOrDefault(char, 0) + 1
    }

    val sortedKeys = counts.keys.sorted()

    for (char in sortedKeys) {
        println("$char - ${counts[char]}")
    }
}