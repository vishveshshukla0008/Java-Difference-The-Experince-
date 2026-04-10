public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}

/*
 * WHY USE A CLASS TO WRAP THE MAIN FUNCTION?
 * -----------------------------------------
 * Java is a strictly Object-Oriented Programming (OOP) language. 
 * In Java, code cannot exist "outside" of a class. Wrapping the code in a class 
 * ensures that every piece of logic follows the structure of an object-oriented 
 * system, which helps with organization, security, and reusability.
 *
 * WHY THE MAIN FUNCTION EXISTS?
 * ----------------------------
 * The main() function is the "Entry Point" of any Java application. 
 * When you run a Java program, the Java Virtual Machine (JVM) looks for 
 * this exact signature to know where to start executing the code.
 *
 * HOW THIS WORKS?
 * ---------------
 * 1. public: Makes the method accessible from outside the class (so the JVM can find it).
 * 2. static: Allows the JVM to call the method without creating an instance/object of the class.
 * 3. void: Indicates that the method does not return any value after execution.
 * 4. main: The name of the method that the JVM is hard-coded to search for.
 * 5. String[] args: A parameter that allows the program to accept inputs from the command line.
 */

/*
 * UNDERSTANDING JVM, JRE, AND JDK
 * -------------------------------
 * 1. JVM (Java Virtual Machine):
 *    - The "Engine" that actually runs the code.
 *    - It converts the compiled Java bytecode into machine-readable code for your specific OS.
 *
 * 2. JRE (Java Runtime Environment):
 *    - JVM + Libraries.
 *    - This is what you need on a computer to RUN Java applications. It doesn't contain development tools like a compiler.
 *
 * 3. JDK (Java Development Kit):
 *    - JRE + Development Tools (like 'javac', the compiler).
 *    - This is what YOU use as a developer to write, compile, and debug Java code.
 *
 * SUMMARY: You write code in the JDK, which compiles it for the JRE, which runs it inside the JVM.
 */
