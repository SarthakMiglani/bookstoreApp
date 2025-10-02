package com.readymon.bookstore.data

import com.readymon.bookstore.model.Book

object DummyData {
    val books = listOf(
        Book(
            id = "1",
            title = "The Great Gatsby",
            author = "F. Scott Fitzgerald",
            description = "A classic American novel set in the Jazz Age, exploring themes of wealth, love, and the American Dream.",
            year = 1925,
            genre = "Fiction"
        ),
        Book(
            id = "2",
            title = "To Kill a Mockingbird",
            author = "Harper Lee",
            description = "A gripping tale of racial injustice and childhood innocence in the American South.",
            year = 1960,
            genre = "Fiction"
        ),
        Book(
            id = "3",
            title = "1984",
            author = "George Orwell",
            description = "A dystopian social science fiction novel about totalitarianism and surveillance.",
            year = 1949,
            genre = "Science Fiction"
        ),
        Book(
            id = "4",
            title = "Pride and Prejudice",
            author = "Jane Austen",
            description = "A romantic novel of manners that critiques the British landed gentry at the end of the 18th century.",
            year = 1813,
            genre = "Romance"
        ),
        Book(
            id = "5",
            title = "The Hobbit",
            author = "J.R.R. Tolkien",
            description = "A fantasy adventure following Bilbo Baggins on his quest to win a share of treasure guarded by a dragon.",
            year = 1937,
            genre = "Fantasy"
        ),
        Book(
            id = "6",
            title = "Harry Potter and the Sorcerer's Stone",
            author = "J.K. Rowling",
            description = "A young wizard discovers his magical heritage and begins his education at Hogwarts School of Witchcraft and Wizardry.",
            year = 1997,
            genre = "Fantasy"
        ),
        Book(
            id = "7",
            title = "The Catcher in the Rye",
            author = "J.D. Salinger",
            description = "A story about teenage rebellion and alienation narrated by the iconic Holden Caulfield.",
            year = 1951,
            genre = "Fiction"
        ),
        Book(
            id = "8",
            title = "Brave New World",
            author = "Aldous Huxley",
            description = "A dystopian novel exploring a futuristic society driven by technological advancement and social conditioning.",
            year = 1932,
            genre = "Science Fiction"
        )
    )
}