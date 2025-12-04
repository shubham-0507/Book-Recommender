import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [books, setBooks] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [searchQuery, setSearchQuery] = useState(""); // State for the search box

  // Initial load: Get all books
  useEffect(() => {
    fetchBooks();
  }, []);

  const fetchBooks = () => {
    setLoading(true);
    fetch('http://localhost:8080/books')
      .then(response => {
        if (!response.ok) throw new Error('Network response was not ok');
        return response.json();
      })
      .then(data => {
        setBooks(data.content || []);
        setLoading(false);
      })
      .catch(handleError);
  };

  const handleSearch = (e) => {
    e.preventDefault(); // Prevent page reload
    if (!searchQuery.trim()) {
      fetchBooks(); // If empty, load all books
      return;
    }

    setLoading(true);
    // Call the new Search Endpoint
    fetch('http://localhost:8080/search', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ text: searchQuery }) // Send the text in the DTO format
    })
      .then(response => {
        if (!response.ok) throw new Error('Search failed');
        return response.json();
      })
      .then(data => {
        setBooks(data); // Update the grid with search results
        setLoading(false);
      })
      .catch(handleError);
  };

  const handleError = (err) => {
    console.error("Error:", err);
    setError("Something went wrong. Is the backend running?");
    setLoading(false);
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>📚 Book Compass</h1>
        <p>AI-Powered Book Recommendations</p>
        
        {/* Search Bar Section */}
        <form onSubmit={handleSearch} className="search-bar">
          <input 
            type="text" 
            placeholder="I want a book about..." 
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
          />
          <button type="submit">Ask AI</button>
        </form>
      </header>

      <main className="book-container">
        {loading && <p>Thinking...</p>}
        {error && <p className="error-message">{error}</p>}
        
        {!loading && !error && books.length === 0 && (
          <p>No books found.</p>
        )}

        <div className="book-grid">
          {books.map(book => (
            <div key={book.id} className="book-card">
              {book.img ? (
                <img src={book.img} alt={book.title} className="book-cover" />
              ) : (
                <div className="book-placeholder" />
              )}
              <h3>{book.title}</h3>
              <p className="author">by {book.authors}</p>
              <p className="rating">⭐ {book.ratingsCount || "N/A"}</p>
            </div>
          ))}
        </div>
      </main>
    </div>
  );
}

export default App;