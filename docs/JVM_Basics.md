# JVM_basics

## What is JVM?
- JVM Stands for Java Virtual Machine.
- It executes Java bytecode and makes the Java  platform independent.
- It executes the Java code by converting the bytecode into Machine code.
- It Handles the class loading, memory management, garbage collection and other tasks required for the execution of Java programs.

## What is JRE?
- JRE stands for Java Runtime Environment.
- It is responsible for providing a runtime environment for the Java programs to run.
- It contains the JVM and other libraries and components required to run Java programs.
- If you have the JRE installed on your system, you can run Java programs, but you cannot develop a Java program.

## What is JDK?
- JDK stands for Java Development Kit.
- It contains the JRE and other development tools like Debugger,Compiler and other tools required for Java development.
- Without JDK you cannot develop  a Java program.

## Bytecode
- Since a Java program written by humans cannot be understood directly by the computer, it is compiled into bytecode by the Java compiler.
- The bytecode consists of instructions that are understandable by the JVM and can be executed by the JVM to produce the output of the program.
- The HelloWorld.Java file will be converted into HelloWorld.class file which is a bytecode file after we compile the program.

## WORA
- WORA stands for Write Once Run Anywhere.
- Java program can be run anywhere no matter what the OS is because the Java program is converted into bytecode and if you have JRE installed the program can be run on any OS.
- Each operating system has its own JVM implementation, which converts the same bytecode into Machine code for that operating system.
- This is one of the major advantages of the Java programming language.

The Overall flow will be :

                HelloWorld.Java
                        │
                      Javac
                        │
                HelloWorld.class (Bytecode)
                        │
                       JVM
                        │
                    Machine Code
                        │
                      Output