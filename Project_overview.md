# Hrisya's Quiz - Project Overview

##  About the Project

**Hrisya's Quiz** is a simple, kid-friendly quiz application built using **Python** and **Flask**. It provides an interactive learning experience for students to test their knowledge across multiple subject categories.

### Student Experience

Students will:
- Log in using their name  
- Choose from multiple subject categories  
- Answer 10 multiple-choice questions per category  
- Receive a score and feedback  
- Try additional categories

> **Note:** All quiz data will be stored **in memory** (inside Python code) for this version.

---

##  Requirements

### 1. Login Page

The application should start with a **name-based login**:

- A single input field for the student's name  
- A "Start Quiz" button  
- Upon submission:
  - Store the name in the session
  - Redirect the student to the subject selection page
  - Display a personalized greeting (e.g., "Welcome, Hrisya!")

> **Note:** No passwords or authentication system required.

### 2. Category Selection Page

After login, display:

- A welcome message: "Hi <name>, choose a subject to start your quiz."
- **Five subject categories:**
  - Mathematics
  - Science
  - Geography
  - History
  - Religion

Each category should be shown as a button or clickable card with a simple, kid-friendly design.

### 3. Quiz Pages (Per Category)

Each category must include:

- **10 multiple-choice questions**
- Each question should have:
  - Question text  
  - 34 answer options  
  - Exactly one correct answer

**Behavior:**
- When a category is selected, display all 10 questions  
- Use **radio buttons** for answer selection
- Add a **"Submit Quiz"** button at the bottom  
- Evaluate answers and compute the score upon submission

### 4. Results Page

The results page should display:

- The student's **name**  
- The **subject category**  
- The final **score** (e.g., "You scored 8 out of 10 in Science!")
- A short motivational message  
- Navigation buttons:
  - Try another category  
  - Return to the category selection page  

### 5. Data Storage (In Memory)

Store quiz data using Python data structures (lists, dictionaries, etc.).

**Example structure:**

```python
QUIZ_DATA = {
    "mathematics": [
        {
            "question": "What is 5 + 3?",
            "options": ["6", "7", "8", "9"],
            "answer": "8"
        },
        # ...9 more questions
    ],
    "science": [
        # 10 questions
    ],
    # ...and so on
}
```

---

##  Technology Stack

- **Backend:** Python, Flask
- **Frontend:** HTML, CSS
- **Optional:** Bootstrap for quick styling (if learned in school)
- **Deployment:** Local development

---

##  Software Development Principles to Follow

This project teaches real-world software development practices. Follow these principles during development:

### 1. Requirement Gathering
- Understand the client's needs
- Clarify requirements before coding
- Ask questions when something is unclear

### 2. Design & Planning
Before writing code:
- Think about page flow
- Plan how quiz data will be structured
- Design templates and routes
- Break the work into smaller tasks

### 3. Collaboration & Communication
- Communicate progress regularly
- Treat this like a real clientdeveloper project
- Ask for help early when needed

### 4. Incremental Development
Build gradually in this order:
1. Basic Flask setup
2. Login page
3. Categories page
4. One quiz category
5. Remaining categories
6. Results page
7. Interface styling

> **Important:** Do not attempt to build everything at once.

### 5. Testing
Test your application by:
- Checking each route
- Ensuring questions load correctly
- Verifying score calculations
- Testing navigation flow
- Trying multiple categories

### 6. Hosting (Local)
- Run the app locally
- Test using `http://127.0.0.1:5000/`
- Ensure all features work before demoing

### 7. Final Presentation
At the end of the project, present:
- A live walkthrough of the application

---

##  Final Notes

This application can be hosted live on cloud platforms or web hosting services once development is complete.
