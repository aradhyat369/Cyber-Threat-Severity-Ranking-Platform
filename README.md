# 🛡️ Cyber Threat Severity Ranking Platform

## 📌 Overview

This project is a Java-based system that analyzes cyber threat descriptions and assigns a severity level using keyword-based detection. It then prioritizes threats using a manually implemented priority queue.

---

## 🚀 Features

* Keyword-based threat classification
* Severity Levels:

  * LOW
  * MEDIUM
  * HIGH
  * CRITICAL
* Manual Priority Queue (No built-in PQ used)
* Displays threats in priority order

---

## 🧠 How It Works

1. User enters threat descriptions
2. System analyzes keywords
3. Assigns severity level
4. Stores in priority queue
5. Outputs threats (highest severity first)

---

## 🏗️ Technologies Used

* Java
* Data Structures (Priority Queue - Array Based)
* OOP Concepts

---

## 📂 Project Structure

CyberThreatSeverityRankingPlatform.java

---

## ▶️ How to Run

### Step 1: Compile

```bash
javac CyberThreatSeverityRankingPlatform.java
```

### Step 2: Run

```bash
java CyberThreatSeverityRankingPlatform
```

---

## 📸 Sample Output

```
=== CYBER THREAT SEVERITY RANKING PLATFORM ===
How many threats do you want to enter? 3

Enter Threat 1: phishing attack
Enter Threat 2: ransomware breach
Enter Threat 3: network latency

--- Threat Processing Order (Highest Priority First) ---

Threat Detected: ransomware breach
Assigned Severity: CRITICAL
Priority Level: 4

Threat Detected: phishing attack
Assigned Severity: HIGH
Priority Level: 3

Threat Detected: network latency
Assigned Severity: MEDIUM
Priority Level: 2
```

---

## ⚠️ Limitations

* Uses simple keyword matching
* Not AI/ML based
* Limited dataset

---

## 🔮 Future Improvements

* Integrate Machine Learning model
* Add GUI (JavaFX / Swing)
* Connect with SIEM tools (Splunk)
* Real-time threat ingestion

---

## 👨‍💻 Author

Aradhya Tandon
