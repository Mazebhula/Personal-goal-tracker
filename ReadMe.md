Personal Goal Tracker with Progress Visualization

Description: Create a web app where users can set, track, and visualize progress on personal 
goals (e.g., fitness, learning, savings). The app uses Java for the backend API, SQLite3 
to store goals and progress logs, and HTML/CSS for a dynamic front end with progress bars or charts.
Features:

User account creation with simple authentication.



Add/edit goals with a target value and deadline.



Log progress (e.g., hours studied, miles run) tied to a goal.



Display progress with CSS-styled progress bars or a simple chart (using pure CSS or a 
lightweight library like Chart.css).



Java API to manage goals and progress logs.

Why It’s Unique: Combines goal-setting with visual feedback, which is engaging and portfolio-friendly. 
The visualization aspect adds a creative touch without requiring complex libraries.

Tech Breakdown:

Java: Use Spring Boot to create RESTful endpoints for managing goals and progress.

SQLite3: Tables for users (id, username, password), goals (id, user_id, title, target, deadline), and progress_logs (id, goal_id, value, date).

HTML/CSS: Build a dashboard with goal cards and CSS progress bars (or Chart.css for simple charts).

Weekend Plan:
```
Day 1: Set up database schema, Java backend with endpoints for goals and progress, 
basic HTML/CSS for dashboard.
```


Day 2: Add authentication, implement progress logging, style progress visualizations, test functionality.

