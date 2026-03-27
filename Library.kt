data class Book(
    val id: Int,
    val name: String,
    val author: String,
    val price: Double,
    var issueDate: String,
    var isIssued: Boolean = true
)

class Library {
    private val books = mutableListOf<Book>()

    fun addBook(book: Book) {
        books.add(book)
        println("Book added successfully!\n")
    }

    fun viewBooks() {
        println("\n========= Library Books ==========")
        books.forEach {
            println(
                "ID: ${it.id}, Name: ${it.name}, Author: ${it.author}, " +
                "Price: ₹${it.price}, Issued: ${it.isIssued}, " +
                "Issue Date: ${it.issueDate}"
            )
        }
    }
}

fun main() {
    val library = Library()

    println("Enter details for 3 books:\n")

    for (i in 1..3) {
        println("Enter details for Book $i")

        print("Enter Book ID: ")
        val id = readLine()?.toIntOrNull() ?: continue

        print("Enter Book Name: ")
        val name = readLine() ?: continue

        print("Enter Author Name: ")
        val author = readLine() ?: continue

        print("Enter Price: ")
        val price = readLine()?.toDoubleOrNull() ?: continue

        print("Enter Issue Date: ")
        val issueDate = readLine() ?: continue

        library.addBook(Book(id, name, author, price, issueDate))
    }

    
    library.viewBooks()
}