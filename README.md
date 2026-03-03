# Movie.java - Java OOP Activity

A simple Java application that demonstrates **Object-Oriented Programming (OOP)** concepts by storing and displaying movie information.

---

## 📁 File Structure

```
classes/
├── Movie.java        # Main Java source file
└── .gitignore        # Excludes compiled .class files
```

---

## 🧠 Code Explanation

### 1. Class Structure

The `Movie` class serves as a **blueprint** for creating movie objects. It contains:
- **Instance variables** (`movieName` and `rating`) — store the data
- **Constructors** — initialize new Movie objects
- **Getter/Setter methods** — provide controlled access to private data (encapsulation)
- **`displayMovieInfo()`** — outputs movie details to the console

---

### 2. Encapsulation (Data Hiding)

```java
private String movieName;
private String rating;
```

- The `private` keyword **hides** the data from direct outside access
- This protects the data from being modified incorrectly
- Access is only allowed through **getter** and **setter** methods

---

### 3. Two Types of Constructors

#### Default Constructor (No Parameters)
```java
public Movie() {
    this.movieName = "";
    this.rating = "";
}
```
- Creates a `Movie` object with empty/default values
- Used when you want to set values **later** using setter methods

#### Parameterized Constructor
```java
public Movie(String movieName, String rating) {
    this.movieName = movieName;
    this.rating = rating;
}
```
- Creates a `Movie` object with values **immediately** upon creation
- More convenient when you know the values upfront
- The `this` keyword distinguishes instance variables from the constructor parameters

---

### 4. Getter and Setter Methods

#### Getters (Read Data)
```java
public String getMovieName() { return movieName; }
public String getRating()    { return rating; }
```
- Allow **reading** the private data safely from outside the class

#### Setters (Modify Data)
```java
public void setMovieName(String movieName) { this.movieName = movieName; }
public void setRating(String rating)       { this.rating = rating; }
```
- Allow **modifying** the private data in a controlled way

---

### 5. How Objects Are Created in `main()`

#### Method 1: Default Constructor + Setters
```java
Movie firstMovie = new Movie();
firstMovie.setMovieName("The Great Adventure");
firstMovie.setRating("PG-13");
```
- Creates an empty movie object, then assigns values separately
- Useful when values are determined conditionally or later in the program

#### Method 2: Parameterized Constructor
```java
Movie secondMovie = new Movie("Mystery Night", "R");
Movie thirdMovie  = new Movie("Comedy Central", "PG");
```
- Creates a movie with values in **one step**
- More concise when values are already known

---

### 6. Displaying Movie Info

```java
public void displayMovieInfo() {
    System.out.println("Movie Name: " + movieName);
    System.out.println("Rating: " + rating);
    System.out.println("--------------------------");
}
```
- A method that belongs to each `Movie` object
- Prints the movie's name and rating to the console

---

## 🔑 Key OOP Concepts Demonstrated

| Concept | Description |
|---|---|
| **Encapsulation** | Private fields with public getters/setters |
| **Constructors** | Two overloaded constructors (default & parameterized) |
| **`this` keyword** | Distinguishes instance variables from method parameters |
| **Methods** | Behavior (actions) attached to objects |
| **Objects** | Three `Movie` instances created from the same class blueprint |

---

## ▶️ How to Run

```bash
# Compile
javac Movie.java

# Run
java Movie
```

### Expected Output
```
=================================
   Movies On Us - Movie List     
=================================

Movie 1:
Movie Name: The Great Adventure
Rating: PG-13
--------------------------
Movie 2:
Movie Name: Mystery Night
Rating: R
--------------------------
Movie 3:
Movie Name: Comedy Central
Rating: PG
--------------------------

=== Using Getter Methods ===
Movie 1 Name: The Great Adventure
Movie 1 Rating: PG-13
