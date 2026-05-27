# Java Socket Chat Application

A multi-client realtime chat application built using Java Sockets and multithreading.

This project was created to understand how low-level networking and client-server communication work in Java before moving to modern backend frameworks like Spring Boot and WebSockets.

The application allows multiple users to connect to a server and communicate in realtime through chat rooms and private messaging.

---

# Features

* Multi-client socket communication
* Multithreaded server handling
* Realtime messaging
* Chat rooms
* Private messaging
* Username system
* Online user listing
* Message persistence using MySQL
* Command-based interaction

---

# Commands

## Show Online Users

```text id="a82x"
/users
```

---

## Private Message

```text id="b41m"
/pm username message
```

Example:

```text id="c75q"
/pm Arnav Hello
```

---

## Join Chat Room

```text id="d28n"
/join coding
```

Users inside the same room receive each other's messages.

---

# Tech Stack

* Java
* Java Sockets
* Multithreading
* MySQL
* JDBC

---

# Project Architecture

```text id="e64p"
Client
   ↕
Socket Connection
   ↕
Multithreaded Java Server
   ↕
MySQL Database
```

---

# Project Structure

```text id="f19v"
src
│
├── Server.java
├── Client.java
├── ClientHandler.java
├── ChatRoom.java
├── RoomManager.java
├── CommandHandler.java
├── Message.java
├── MessageDAO.java
├── DatabaseConnection.java
```

---

# How To Run

## 1. Clone Repository

```bash id="g52k"
git clone https://github.com/your-username/java-socket-chat-application.git
```

---

## 2. Configure MySQL

Create a MySQL database and update credentials inside:

```text id="h88r"
DatabaseConnection.java
```

---

## 3. Start Server

Run:

```bash id="i23m"
Server.java
```

---

## 4. Start Clients

Run:

```bash id="j74x"
Client.java
```

Open multiple clients to test realtime messaging.

---

# What I Learned

This project helped me understand:

* socket programming
* client-server architecture
* multithreading
* realtime communication
* networking fundamentals
* message broadcasting
* room-based messaging
* database persistence using JDBC

Building this project helped me understand how realtime systems work internally before moving to Spring Boot WebSockets.

---

# Future Improvements

* JavaFX GUI
* Better UI/UX
* File sharing
* Encryption
* Voice chat
* WebSocket migration
* React frontend integration

---

# Author

Arnav Thapliyal
