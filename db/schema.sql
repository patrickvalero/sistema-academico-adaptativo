PRAGMA foreign_keys = ON;
CREATE TABLE IF NOT EXISTS students (
  code TEXT PRIMARY KEY,
  full_name TEXT NOT NULL
);
CREATE TABLE IF NOT EXISTS grades (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  student_code TEXT NOT NULL,
  subject TEXT NOT NULL,
  score REAL NOT NULL CHECK(score >= 0 AND score <= 20),
  FOREIGN KEY(student_code) REFERENCES students(code) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS processing_history (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  executed_at TEXT NOT NULL,
  strategy_id TEXT NOT NULL,
  student_count INTEGER NOT NULL,
  grade_count INTEGER NOT NULL,
  elapsed_millis INTEGER NOT NULL,
  selection_reason TEXT NOT NULL,
  overall_average REAL NOT NULL
);
