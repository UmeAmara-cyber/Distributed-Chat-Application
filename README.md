# Distributed Chat Application

## Project Overview
The Distributed Chat Application is a Java-based application that allows multiple users to communicate with each other simultaneously through a central server.

The application uses Java Socket Programming and Multithreading to establish connections and handle multiple clients concurrently.

## Objectives
- To establish communication between server and multiple clients.
- To allow multiple users to chat simultaneously.
- To implement Java Socket Programming.
- To understand multithreading in distributed systems.

## Technologies Used
- Java
- Java Socket Programming
- Multithreading
- TCP/IP
- VS Code
- Git and GitHub

## Project Files

| File | Description |
|---|---|
| ChatServer.java | Starts the chat server and accepts client connections. |
| ChatClient.java | Connects users to the server and sends/receives messages. |
| ClientHandler.java | Handles individual client connections using threads. |

## Main Features
- Multiple client connections.
- Simultaneous communication.
- Thread-based client handling.
- Server-client communication using sockets.

## How to Run

### 1. Compile the Java Files
```bash
javac ChatServer.java ChatClient.java ClientHandler.java
```

### 2. Start the Server
```bash
java ChatServer
```

### 3. Start Multiple Clients
Open separate terminals and execute:

```bash
java ChatClient
```

### 4. Start Chatting
Connect multiple clients to the server and exchange messages.

## Conclusion
This project demonstrates distributed communication using Java Socket Programming and Multithreading. It provides practical understanding of concurrent client handling and server-client architecture.

## Author
Ume Amara

BS Cyber Security

Air University, Kharian Campus