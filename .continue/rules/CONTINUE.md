# CONTINUE.md - 图书馆管理系统 (Library Management System)

## 1. Project Overview

### Purpose
This is a comprehensive Library Management System built as a demonstration of modern Java development practices. The project showcases Object-Oriented Programming (OOP) principles, Java 8+ features, and clean architecture patterns.

The system manages different types of publications (Books, Magazines, E-books) with support for:
- Publication catalog management
- Borrow and return operations
- Borrow record tracking
- Polymorphic display of different publication types

### Key Technologies
- **Backend**: Java 17 (LTS)
  - Maven build system
  - JUnit 5 for testing
  - Custom exceptions
  - Java Records (Java 17 feature)
  - Optional API
  - Lambda expressions
  - Stream API
  - LocalDate/Time API
- **Frontend**: HTML5, CSS3, JavaScript (vanilla)
- **Build Tool**: Maven 3.x
- **IDE**: IntelliJ IDEA (based on .idea directory)

### High-Level Architecture
```
┌─────────────────────────────────────────────────────────┐
│                      Frontend Layer                      │
│              (HTML/CSS/JS - Static Files)               │
└─────────────────────────────────────────────────────────┘
                           │
┌─────────────────────────────────────────────────────────┐
│                      Service Layer                       │
│     LibraryService (Interface) → Servicelmpl            │
│   - Business logic                                       │
│   - Transaction management (borrow/return)              │
│   - Exception handling                                   │
└─────────────────────────────────────────────────────────┘
                           │
┌─────────────────────────────────────────────────────────┐
│                     Repository Layer                     │
│        PublicationRepository (In-memory storage)         │
│   - Data access abstraction                              │
│   - CRUD operations                                      │
└─────────────────────────────────────────────────────────┘
                           │
┌─────────────────────────────────────────────────────────┐
│                      Entity Layer                        │
│   Publication (Abstract)                                 │
│   ├── Book                                               │
│   ├── Magine (Magazine)                                  │
│   └── Ebook                                              │
│   BorrowRecord (Java 17 Record)                          │
└─────────────────────────────────────────────────────────┘
                           │
┌─────────────────────────────────────────────────────────┐
│                     Utility Layer                        │
│        PublicationUtil (Static helper methods)           │
│   - Sorting, filtering, statistics                       │
└─────────────────────────────────────────────────────────┘
```

## 2. Getting Started

### Prerequisites
- **JDK 17** or higher (required for Records feature)
- **Maven 3.6+** (build tool)
- **IntelliJ IDEA** (recommended IDE)
- **Git** (version control)

### Installation Instructions

#### Clone the Repository
```bash
git clone <repository-url>
cd library-system
```

#### Build the Project
```bash
# Navigate to the Java backend
cd library-system

# Compile and package
mvn clean compile

# Run tests
mvn test

# Package as JAR
mvn package
```

#### Run the Application
```bash
# Execute the main program
mvn exec:java -Dexec.mainClass=\"Main\"
```

Or run directly:
```bash
java -cp target/classes Main
```

### Basic Usage Example

```java
// 1. Initialize the library service
Servicelmpl library = new Servicelmpl();

// 2. Add publications
library.addPublication(new Book(\"B001\", \"Java核心技术\", 
    LocalDate.of(2020, 1, 15), \"Cay Horstmann\", \"978-7-111-54735-9\"));

// 3. Borrow a book
library.borrowPublication(\"USER001\", \"B001\");

// 4. Return a book
library.returnPublication(\"B001\");
```

## 3. Project Structure

### Directory Layout
```
library-system/
├── pom.xml                          # Maven configuration
├── .gitignore                       # Git ignore rules
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Main.java            # Application entry point
│   │   │   └── com/library/
│   │   │       ├── entity/          # Domain models
│   │   │       │   ├── Publication.java      # Abstract base class
│   │   │       │   ├── Book.java             # Physical book
│   │   │       │   ├── Magine.java           # Magazine
│   │   │       │   ├── Ebook.java            # Electronic book
│   │   │       │   └── BorrowRecord.java     # Java 17 Record
│   │   │       ├── Service/         # Business logic
│   │   │       │   ├── LibraryService.java   # Interface
│   │   │       │   ├── Servicelmpl.java      # Implementation
│   │   │       │   └── LibraryException.java # Custom exception
│   │   │       ├── repository/      # Data access
│   │   │       │   └── PublicationRepository.java
│   │   │       └── util/            # Utilities
│   │   │           └── PublicationUtil.java
│   │   └── resources/               # Configuration files
│   └── test/
│       └── java/com/library/
│           └── Service/
│               └── ServiceTest.java # Unit tests
└── target/                          # Build output (generated)

frontend/                            # Static web frontend
├── index.html                       # Main page
├── style.css                        # Styles
└── script.js                        # Client-side logic
```

### Key Files and Their Roles

| File | Purpose |
|------|---------|
| `Main.java` | Application entry point with demo scenarios |
| `Publication.java` | Abstract base class defining common publication properties |
| `LibraryService.java` | Service interface defining business operations |
| `Servicelmpl.java` | Service implementation with transaction logic |
| `PublicationRepository.java` | In-memory data storage |
| `PublicationUtil.java` | Static utility methods for filtering/sorting |
| `BorrowRecord.java` | Immutable data class using Java 17 Record |
| `LibraryException.java` | Custom checked exception for domain errors |

### Important Configuration Files

#### pom.xml
- Java 17 source/target
- JUnit 5.10.0 for testing
- Aliyun Maven repository mirror (for faster downloads in China)

## 4. Development Workflow

### Coding Standards

#### Package Naming
- All lowercase: `com.library.entity`, `com.library.service`
- Service package uses uppercase 'S' (Service) - **Note**: This is inconsistent with Java conventions

#### Class Naming
- PascalCase for classes: `Publication`, `BorrowRecord`
- Abstract classes should be clearly marked (Publication is abstract)

#### Code Style
- Comments in Chinese (项目注释使用中文)
- Emoji usage in console output for better UX
- Comprehensive inline documentation explaining design decisions

#### Best Practices Demonstrated
- **Encapsulation**: Private fields with getters/setters
- **Immutability**: BorrowRecord as Java Record
- **Null Safety**: Use of Optional instead of null checks
- **Interface Segregation**: LibraryService interface with focused methods
- **Single Responsibility**: Each class has one clear purpose

### Testing Approach

#### Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ServiceTest
```

#### Test Coverage Areas
- Service layer business logic
- Exception handling scenarios
- Repository operations
- Edge cases (null inputs, duplicates)

### Build Process

```bash
# Clean previous builds
mvn clean

# Compile source code
mvn compile

# Run tests
mvn test

# Package into JAR
mvn package

# Install to local repository
mvn install
```

### Contribution Guidelines

1. **Branch Naming**: Use descriptive branch names
   - `feature/add-search-functionality`
   - `bugfix/fix-null-pointer-exception`

2. **Commit Messages**: 
   - 使用中文描述变更内容
   - Format: `[类型] 简短描述`
   - Example: `[功能] 添加按作者搜索功能`

3. **Code Review Checklist**:
   - [ ] 代码遵循现有代码风格
   - [ ] 添加必要的注释
   - [ ] 包含单元测试
   - [ ] 通过所有现有测试

## 5. Key Concepts

### Domain-Specific Terminology

| Term | Description |
|------|-------------|
| Publication | 出版物基类，所有类型资料的抽象 |
| Book | 实体书籍，具有ISBN和作者 |
| Magine | 杂志/期刊，具有期号和出版商 |
| Ebook | 电子书籍，具有URL和文件大小 |
| BorrowRecord | 借阅记录（Java 17 Record） |
| LibraryException | 图书馆业务异常 |

### Core Abstractions

#### Publication Hierarchy
```java
abstract class Publication
├── Book (ISBN, author)
├── Magine (issueNumber, publisher)
└── Ebook (url, fileSizeMB)
```

#### Service Interface Design
- **Command Methods**: `borrowPublication()`, `returnPublication()`, `addPublication()`
- **Query Methods**: `listAll()`, `findById()`, `getBorrowRecords()`
- **Exception Handling**: All commands throw `LibraryException`

### Design Patterns Used

1. **Repository Pattern**: `PublicationRepository` abstracts data access
2. **Service Layer Pattern**: `LibraryService` encapsulates business logic
3. **Template Method**: `displayInfo()` abstract method in Publication
4. **Factory Pattern**: Implicit in publication creation (constructors)
5. **Singleton Pattern**: Repository could be singleton (currently new instance per service)

## 6. Common Tasks

### Adding a New Publication Type

1. Create new class extending `Publication`:
```java
public class AudioBook extends Publication {
    private String narrator;
    private double durationHours;
    
    @Override
    public void displayInfo() {
        System.out.println(\"🎧 有声书: \" + getTitle());
    }
}
```

2. Add to repository via service:
```java
library.addPublication(new AudioBook(\"A001\", \"...\", ...));
```

### Implementing a New Search Feature

1. Add method to `LibraryService` interface:
```java
List<Publication> searchByTitle(String keyword);
```

2. Implement in `Servicelmpl`:
```java
@Override
public List<Publication> searchByTitle(String keyword) {
    return repository.findall().stream()
        .filter(p -> p.getTitle().contains(keyword))
        .collect(Collectors.toList());
}
```

### Adding Persistence

Current system uses in-memory storage. To add database:

1. Modify `PublicationRepository` to use JDBC or JPA
2. Update `pom.xml` with database dependencies
3. Add database configuration file

### Adding REST API

To expose services via HTTP:

1. Add Spring Boot dependency to `pom.xml`
2. Create REST controllers
3. Configure CORS for frontend integration

## 7. Troubleshooting

### Common Issues

| Issue | Solution |
|-------|----------|
| `ClassNotFoundException` | Ensure Maven dependencies are downloaded: `mvn clean install` |
| `NullPointerException` | Check Optional usage; ensure repository returns Optional |
| 测试失败 | Run `mvn test -X` for detailed output |
| 编译错误 (Java版本) | Verify `java -version` shows JDK 17+ |
| Maven下载缓慢 | 已配置阿里云镜像，如仍慢请检查网络 |

### Debugging Tips

1. **Enable Debug Logging**:
   Add to `Main.java`:
   ```java
   System.setProperty(\"java.util.logging.SimpleFormatter.format\", 
       \"%4$s: %5$s%n\");
   ```

2. **IDE Debug Configuration**:
   - Main class: `Main`
   - Working directory: `$MODULE_WORKING_DIR$`
   - Use classpath of module: `library-system`

3. **Common Breakpoints**:
   - `Servicelmpl.borrowPublication()` - Check borrow logic
   - `PublicationRepository.findbyid()` - Verify data retrieval
   - `Main.main()` - Step through demo scenarios

### Known Limitations

- **No Persistence**: Data lost on application restart
- **No Concurrency Control**: Not thread-safe for concurrent access
- **No Input Validation**: Minimal validation on user inputs
- **Chinese Comments**: May cause encoding issues in some IDEs

## 8. References

### Official Documentation
- [Java 17 Documentation](https://docs.oracle.com/en/java/javase/17/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

### Learning Resources
- **Java Records**: [JEP 395: Records](https://openjdk.org/jeps/395)
- **Optional API**: [Oracle Optional Tutorial](https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html)
- **Stream API**: [Java Stream API Guide](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)

### Project-Specific Resources
- Repository: `<git-repository-url>`
- Issue Tracker: `<issue-tracker-url>`
- Wiki: `<project-wiki-url>`

---

## Appendix: Quick Reference

### Maven Commands Cheat Sheet
```bash
mvn clean          # 清理构建目录
mvn compile        # 编译源代码
mvn test           # 运行测试
mvn package        # 打包JAR
mvn install        # 安装到本地仓库
mvn exec:java      # 运行主类
```

### Java 17 Features Used
- **Records**: `BorrowRecord`
- **Switch Expressions**: (Available for future use)
- **Text Blocks**: (Available for future use)
- **Pattern Matching**: (Available for future use)

---

*Last Updated: 2024*
*Maintained by: Development Team*
"