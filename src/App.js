import React, { useEffect, useState } from "react";
import "./App.css";

function App() {

  const [books, setBooks] = useState([]);
  const [borrows, setBorrows] = useState([]);
  const [selectedBook, setSelectedBook] = useState(null);

  useEffect(() => {

    fetch("http://localhost:8080/api/v1/books")
      .then(res => res.json())
      .then(data => setBooks(data));

    fetch("http://localhost:8080/api/v1/borrows")
      .then(res => res.json())
      .then(data => setBorrows(data));

  }, []);

  const getBorrow = (bookId) =>
    borrows.find(b => b.book?.id === bookId);

  return (
    <div className="app">

      {/* NAVBAR */}
      <div className="navbar">
        <h2>📚 Library Dashboard</h2>
      </div>

      {/* BOOK GRID */}
      {!selectedBook && (

        <div className="grid">

          {books.map(book => {

            const borrow = getBorrow(book.id);

            return (

              <div
                className="card"
                key={book.id}
                onClick={() => setSelectedBook(book)}
              >

                <h3>{book.bookName}</h3>

                <p>{book.bookAuthor}</p>

                <span className={
                  borrow ? "badge red" : "badge green"
                }>

                  {borrow ? "Borrowed" : "Available"}

                </span>

              </div>

            );

          })}

        </div>

      )}

      {/* MODAL */}
      {selectedBook && (() => {

        const borrow = getBorrow(selectedBook.id);

        return (

          <div className="modal-overlay">

            <div className="modal">

              <button
                className="close"
                onClick={() => setSelectedBook(null)}
              >
                ✖
              </button>

              <h2>{selectedBook.bookName}</h2>

              <p><b>Author:</b> {selectedBook.bookAuthor}</p>
              <p><b>Category:</b> {selectedBook.bookCategory}</p>
              <p><b>Status:</b> {borrow ? "Borrowed" : "Available"}</p>

              {borrow && (
                <div className="info-box">

                  <p><b>Borrow Date:</b> {borrow.borrowDate}</p>

                  <p>
                    <b>Return Date:</b>{" "}
                    {borrow.borrowReturnDate || "Not returned yet"}
                  </p>

                  <p><b>Borrow Status:</b> {borrow.borrowStatus}</p>

                </div>
              )}

            </div>

          </div>

        );

      })()}

    </div>
  );
}

export default App;