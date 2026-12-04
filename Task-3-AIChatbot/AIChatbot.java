import javax.swing.*;
import java.awt.*;

public class AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;

    public AIChatbot() {
        setTitle("JavaBot - AI Chatbot");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setBackground(new Color(30, 30, 40));
        chatArea.setForeground(Color.WHITE);
        chatArea.setMargin(new Insets(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton sendButton = new JButton("Send");
        JButton clearButton = new JButton("Clear Chat");

        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.add(clearButton);

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        chatArea.append("JavaBot: Hello! Welcome to JavaBot. Ask me anything about programming, technology or careers!\n\n");

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e ->
            chatArea.setText("JavaBot: Chat cleared! What would you like to know?\n\n")
        );

        setVisible(true);
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    private String processMessage(String message) {

        String text = message.toLowerCase()
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        if (text.isEmpty()) {
            return "Please enter a question.";
        }

        if (text.matches(".*\\b(hi|hii|hiii|hello|hey|heyy)\\b.*")
                || text.contains("happy to see you")
                || text.contains("nice to see you")) {
            return "Hello! So nice to see you too! How can I help you today?";
        }

        if (containsAny(text, "good morning", "good afternoon", "good evening")) {
            return "Hello! Hope you are having a great day. What would you like to learn?";
        }

        if (containsAny(text, "how are you", "how r u")) {
            return "I'm doing great! Thanks for asking. How can I help you?";
        }

        if (containsAny(text, "who are you", "your name", "introduce yourself")) {
            return "I'm JavaBot, a Java-based rule-driven chatbot. I can answer frequently asked questions about programming, technology and careers.";
        }

        if (containsAny(text, "programming languages", "list of languages",
                "names of languages", "programming language names",
                "list programming languages", "programming language list",
                "names of programming languages")) {
            return "Here are some popular programming languages:\n\n"
                    + "1. Java\n2. Python\n3. C\n4. C++\n5. C#\n"
                    + "6. JavaScript\n7. TypeScript\n8. PHP\n9. Ruby\n"
                    + "10. Swift\n11. Kotlin\n12. Go\n13. Rust\n"
                    + "14. R\n15. Dart\n16. Scala\n17. Perl\n"
                    + "18. MATLAB\n19. Julia\n20. SQL\n\n"
                    + "There are many more programming languages!";
        }

        if (text.equals("ok") || text.equals("ok ok") || text.equals("okay")
                || text.equals("okay okay") || text.equals("alright")
                || text.equals("fine")) {
            return "Okay! What would you like to explore next?";
        }

        if (containsAny(text, "what can you do", "your capabilities", "help me")) {
            return "I can answer questions about:\n\n"
                    + "1. Java programming\n2. Python and C\n3. OOP concepts\n"
                    + "4. HTML, CSS and JavaScript\n5. DBMS and SQL\n"
                    + "6. Projects and programming\n7. Interviews and careers";
        }

        if (containsAny(text, "deeply", "in detail", "detailed explanation",
                "more information", "explain more", "elaborate")
                && containsAny(text, "java")) {
            return "Java is a high-level, class-based, object-oriented programming language.\n\n"
                    + "Important characteristics:\n"
                    + "1. Platform independence through bytecode and JVM\n"
                    + "2. Object-oriented programming\n"
                    + "3. Automatic memory management\n"
                    + "4. Exception handling\n"
                    + "5. Multithreading support\n"
                    + "6. Strong standard library\n\n"
                    + "Java is used in enterprise software, web applications and backend systems.";
        }

        if (containsAny(text, "what is java", "explain java", "java meaning")
                || text.equals("java")) {
            return "Java is a high-level, object-oriented programming language. It is widely used for desktop, web and enterprise applications. Java source code is compiled into bytecode, which runs on the Java Virtual Machine.";
        }

        if (containsAny(text, "advantages of java", "benefits of java")) {
            return "Advantages of Java:\n\n1. Platform independent\n2. Object-oriented\n3. Secure\n4. Robust\n5. Supports multithreading\n6. Automatic memory management\n7. Large collection of libraries";
        }

        if (containsAny(text, "features of java", "java features")) {
            return "Important Java features:\n\n1. Simple\n2. Object-oriented\n3. Platform independent\n4. Secure\n5. Robust\n6. Portable\n7. Multithreaded\n8. Architecture neutral";
        }

        if (containsAny(text, "learn java", "learning java", "java roadmap",
                "how to study java", "how can i learn java")) {
            return "Java Learning Roadmap:\n\n1. Variables and data types\n2. Operators\n3. Conditional statements\n4. Loops\n5. Arrays and Strings\n6. Methods\n7. Classes and Objects\n8. OOP concepts\n9. Exception handling\n10. Collections framework\n11. File handling\n12. JDBC and projects\n\nPractice coding problems after every topic!";
        }

        if (containsAny(text, "jvm", "java virtual machine")) {
            return "JVM stands for Java Virtual Machine. It executes Java bytecode and allows Java applications to run on different platforms.";
        }

        if (containsAny(text, "jdk", "java development kit")) {
            return "JDK stands for Java Development Kit. It contains the compiler, development tools and runtime components needed to develop Java applications.";
        }

        if (containsAny(text, "jre", "java runtime environment")) {
            return "JRE stands for Java Runtime Environment. It provides the libraries and runtime components required to execute Java applications.";
        }

        if (containsAny(text, "data types", "types of data")) {
            return "Java has two main categories of data types:\n\nPrimitive:\nbyte, short, int, long, float, double, char and boolean.\n\nNon-primitive:\nString, arrays, classes and interfaces.";
        }

        if (containsAny(text, "variables", "what is a variable")) {
            return "A variable is a named memory location used to store data. For example: int age = 20; Here, age is a variable storing the value 20.";
        }

        if (containsAny(text, "operators", "types of operators")) {
            return "Java operators include:\n\n1. Arithmetic operators\n2. Relational operators\n3. Logical operators\n4. Assignment operators\n5. Unary operators\n6. Bitwise operators\n7. Ternary operator";
        }

        if (containsAny(text, "conditional statements", "if else", "switch statement")) {
            return "Conditional statements control program execution based on conditions.\n\nJava supports:\n1. if\n2. if-else\n3. else-if ladder\n4. nested if\n5. switch";
        }

        if (containsAny(text, "loops", "types of loops", "loop in java")) {
            return "Java has three commonly used loops:\n\n1. for loop\n2. while loop\n3. do-while loop\n\nLoops execute a block of code repeatedly.";
        }

        if (containsAny(text, "array", "arrays in java")) {
            return "An array stores multiple values of the same data type in a single variable. Array indexes start from zero.\n\nExample: int[] marks = {80, 90, 75};";
        }

        if (containsAny(text, "string", "strings in java")) {
            return "String is a Java class used to represent text. Strings are immutable, which means their contents cannot be changed after creation.";
        }

        if (containsAny(text, "methods", "what is a method")) {
            return "A method is a block of code that performs a particular task. Methods improve code reusability and organization.";
        }

        if (containsAny(text, "class and object", "classes and objects")) {
            return "A class is a blueprint used to create objects. An object is an instance of a class. Objects have state and behaviour.";
        }

        if (containsAny(text, "oop", "object oriented programming")) {
            return "OOP stands for Object-Oriented Programming.\n\nIt organizes programs using classes and objects.\n\nFour main concepts:\n1. Encapsulation\n2. Inheritance\n3. Polymorphism\n4. Abstraction";
        }

        if (containsAny(text, "inheritance")) {
            return "Inheritance allows one class to acquire properties and methods from another class. It supports code reusability.";
        }

        if (containsAny(text, "encapsulation")) {
            return "Encapsulation combines data and methods into a single unit and controls access to data using access modifiers.";
        }

        if (containsAny(text, "polymorphism")) {
            return "Polymorphism means one name having many forms. Java supports it through method overloading and method overriding.";
        }

        if (containsAny(text, "abstraction")) {
            return "Abstraction hides implementation details and displays only essential features. Java supports abstraction through abstract classes and interfaces.";
        }

        if (containsAny(text, "constructor")) {
            return "A constructor initializes objects. It has the same name as its class and does not have a return type.";
        }

        if (containsAny(text, "interface")) {
            return "An interface in Java defines a contract that implementing classes agree to follow. It is commonly used to achieve abstraction.";
        }

        if (containsAny(text, "exception handling", "exceptions in java")) {
            return "Exception handling manages errors that occur during program execution. Java uses try, catch, finally, throw and throws.";
        }

        if (containsAny(text, "collections framework", "collections in java")) {
            return "The Java Collections Framework provides classes and interfaces to store and manage groups of objects.\n\nExamples include ArrayList, LinkedList, HashSet and HashMap.";
        }

        if (containsAny(text, "arraylist")) {
            return "ArrayList is a resizable array implementation in Java. It can grow or shrink dynamically and allows duplicate elements.";
        }

        if (containsAny(text, "hashmap")) {
            return "HashMap stores data in key-value pairs. Keys are unique, and each key maps to a value.";
        }

        if (containsAny(text, "multithreading", "threads in java")) {
            return "Multithreading allows multiple threads to execute within a program. It helps perform multiple tasks concurrently.";
        }

        if (containsAny(text, "what is python", "python language")) {
            return "Python is a high-level, interpreted programming language known for its readable syntax. It is used in automation, web development, data science and artificial intelligence.";
        }

        if (containsAny(text, "learn python", "python roadmap")) {
            return "Python Learning Roadmap:\n\n1. Syntax and variables\n2. Data types\n3. Operators\n4. Conditions\n5. Loops\n6. Functions\n7. Lists and dictionaries\n8. OOP\n9. File handling\n10. Projects";
        }

        if (containsAny(text, "what is c", "c language", "c programming")) {
            return "C is a general-purpose procedural programming language. It is widely used in system programming, embedded systems and operating systems.";
        }

        if (containsAny(text, "what is html", "html")) {
            return "HTML stands for HyperText Markup Language. It defines the structure and content of web pages using elements and tags.";
        }

        if (containsAny(text, "what is css", "css")) {
            return "CSS stands for Cascading Style Sheets. It controls the appearance, colours, fonts and layout of web pages.";
        }

        if (containsAny(text, "what is javascript", "javascript")) {
            return "JavaScript is a programming language used to make web pages interactive. It is also used for backend development.";
        }

        if (containsAny(text, "frontend", "front end")) {
            return "Frontend development focuses on the visible part of a website. HTML, CSS and JavaScript are commonly used technologies.";
        }

        if (containsAny(text, "backend", "back end")) {
            return "Backend development handles server-side operations, business logic and database communication. Java, Python, JavaScript and SQL are common technologies.";
        }

        if (containsAny(text, "full stack", "fullstack")) {
            return "Full-stack development involves both frontend and backend development. A full-stack developer works with user interfaces, server-side logic and databases.";
        }

        if (containsAny(text, "what is dbms", "dbms")) {
            return "DBMS stands for Database Management System. It is software used to store, organize, retrieve and manage data.";
        }

        if (containsAny(text, "what is sql", "sql")) {
            return "SQL stands for Structured Query Language. It is used to create, retrieve, update and delete data in relational databases.";
        }

        if (containsAny(text, "primary key")) {
            return "A primary key uniquely identifies each record in a database table. It cannot contain duplicate or NULL values.";
        }

        if (containsAny(text, "foreign key")) {
            return "A foreign key is a column or group of columns that refers to a key in another table. It helps establish relationships between tables.";
        }

        if (containsAny(text, "sql joins", "types of joins", "joins in sql")) {
            return "Common SQL JOIN types:\n\n1. INNER JOIN\n2. LEFT JOIN\n3. RIGHT JOIN\n4. FULL OUTER JOIN\n\nJOINs combine related records from multiple tables.";
        }

        if (containsAny(text, "crud")) {
            return "CRUD represents four basic database operations:\n\nC - Create\nR - Read\nU - Update\nD - Delete";
        }

        if (containsAny(text, "what is mysql", "mysql")) {
            return "MySQL is a relational database management system. It uses SQL to store, retrieve and manage structured data.";
        }

        if (containsAny(text, "what is cloud", "cloud computing")) {
            return "Cloud computing provides computing services such as storage, servers and databases over the internet instead of relying only on local computers.";
        }

        if (containsAny(text, "what is ai", "artificial intelligence")) {
            return "Artificial Intelligence is a field of computer science that focuses on creating systems capable of performing tasks that normally require human intelligence.";
        }

        if (containsAny(text, "what is nlp", "natural language processing", "nlp")) {
            return "NLP stands for Natural Language Processing. It helps computers process, analyze and understand human language.";
        }

        if (containsAny(text, "machine learning", "what is ml")) {
            return "Machine Learning is a branch of AI in which systems learn patterns from data and use them to make predictions or decisions.";
        }

        if (containsAny(text, "what is chatbot", "chatbot")) {
            return "A chatbot is a software application designed to communicate with users through text or voice. It can use predefined rules, machine learning or generative AI.";
        }

        if (containsAny(text, "how does this chatbot work", "how do you work")) {
            return "I use basic NLP text preprocessing and rule-based keyword matching. I compare your message with predefined conditions and return a matching response.";
        }

        if (containsAny(text, "what is programming", "programming meaning")) {
            return "Programming is the process of writing instructions that tell a computer how to perform tasks. Java, Python and C are examples of programming languages.";
        }

        if (containsAny(text, "what is compiler", "compiler")) {
            return "A compiler translates source code into another form, such as machine code or bytecode, so it can be executed by a computer or runtime.";
        }

        if (containsAny(text, "what is ide", "ide meaning")) {
            return "IDE stands for Integrated Development Environment. It provides tools for writing, running and debugging code. Examples include VS Code, IntelliJ IDEA and Eclipse.";
        }

        if (containsAny(text, "what is github", "github")) {
            return "GitHub is a platform for hosting and collaborating on code projects. It uses Git for version control and helps developers manage their repositories.";
        }

        if (containsAny(text, "what is api", "api meaning")) {
            return "API stands for Application Programming Interface. It allows different software applications to communicate with each other.";
        }

        if (containsAny(text, "what is spring boot", "spring boot")) {
            return "Spring Boot is a Java framework used to build standalone, production-ready applications and web services with less configuration.";
        }

        if (containsAny(text, "resume", "cv")) {
            return "A technical resume should include:\n\n1. Contact information\n2. Education\n3. Technical skills\n4. Projects\n5. Internship experience\n6. Certifications\n7. Achievements";
        }

        if (containsAny(text, "interview preparation", "prepare for interview",
                "technical interview")) {
            return "To prepare for technical interviews:\n\n1. Practise programming problems\n2. Learn Java fundamentals\n3. Understand OOP concepts\n4. Practise SQL queries\n5. Study data structures\n6. Understand your projects\n7. Practise explaining your solutions.";
        }

        if (containsAny(text, "internship")) {
            return "An internship gives students practical experience in a professional environment. It helps develop technical skills, teamwork and industry knowledge.";
        }

        if (containsAny(text, "how to get a job", "get a job", "career in software")) {
            return "To prepare for a software development career:\n\n1. Learn one programming language deeply\n2. Practise data structures and algorithms\n3. Learn DBMS and SQL\n4. Build practical projects\n5. Use Git and GitHub\n6. Prepare for technical interviews\n7. Improve communication skills.";
        }

        if (containsAny(text, "what is project", "importance of projects",
                "why projects")) {
            return "Projects help you apply programming concepts to real problems. They demonstrate practical skills, problem-solving ability and your understanding of technologies.";
        }

        if (containsAny(text, "thank you", "thanks", "thank u")) {
            return "You're welcome! I'm always ready to help. Keep learning!";
        }

        if (containsAny(text, "good night")) {
            return "Good night! Have a peaceful rest.";
        }

        if (text.equals("bye") || text.equals("goodbye")
                || text.equals("see you") || text.equals("see you later")) {
            return "Goodbye! Keep learning and have a wonderful day!";
        }

        return "Sorry, I couldn't find a suitable answer for that question.\n\n"
                + "Try asking about Java, OOP, Python, C, HTML, CSS, "
                + "JavaScript, DBMS, SQL, AI, projects or careers.";
    }

    private void sendMessage() {
        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = processMessage(message);

        chatArea.append("JavaBot: " + response + "\n\n");

        inputField.setText("");

        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AIChatbot());
    }
}
