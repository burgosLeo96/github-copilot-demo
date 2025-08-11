// Create and switch to the database
use github_actions_demo;

// Create 'authors' collection with a sample document and indexes
db.createCollection("authors");

// Ensure unique email for authors
db.authors.createIndex({ email: 1 }, { unique: true });

// Create 'articles' collection with a sample document and indexes
db.createCollection("articles");

