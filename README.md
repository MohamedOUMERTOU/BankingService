# Banking Service - Technical Test

## 📋 Description
Implementation of a core banking system with deposit, withdrawal, and transaction statement features.

## 🚀 Features
- ✅ Deposit money with date tracking
- ✅ Withdraw money with balance validation
- ✅ Print transaction statements in reverse chronological order
- ✅ Comprehensive exception handling
- ✅ Full test coverage

## 🛠️ Technical Stack
- Java 8+
- ArrayList for data storage
- LocalDate for date handling
- Clean code principles

## 📦 Project Structure
```
src/
├── Transaction.java       # Transaction data model
├── TransactionType.java   # Enum for transaction types
├── Account.java           # Main banking logic
└── AccountTest.java       # Test suite
```

## ▶️ How to Run
1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `AccountTest.main()`

## 🧪 Testing
All tests are included in `AccountTest` class:
- Acceptance test scenario
- Exception handling tests
- Edge cases coverage

## 💡 Design Decisions
- Used ArrayList as specified (in-memory storage)
- Immutable Transaction class for data integrity
- Defensive programming with input validation
- O(n log n) complexity for statement sorting

## 👤 Author
[Votre Nom]
```

## 3. **Autres façons de montrer votre compétence :**

### A. **Ajouter des commentaires Javadoc**
Le code que j'ai fourni inclut déjà des commentaires Javadoc professionnels (/** */)

### B. **Structurer le projet proprement**
```
BankingService/
├── src/
│   ├── main/
│   │   └── Account.java
│   └── test/
│       └── AccountTest.java
├── README.md
└── .gitignore
```

### C. **Ajouter un fichier .gitignore**
```
*.class
*.iml
.idea/
out/
target/