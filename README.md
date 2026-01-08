# Chat Application

A simple Java-based chat application with client-server architecture.

## Author

NABIL GHENISSA  
GitHub: [@NaBil-GHE](https://github.com/NaBil-GHE)

## Description

This is a multi-client chat application built with Java. It allows multiple users to connect to a server and communicate with each other in real-time.

## Project Structure

```
src/
├── App.java                    # Main application entry point
├── client/
│   ├── ChatClient.java        # Client connection logic
│   ├── ChatView.java          # Main chat interface
│   └── LoginView.java         # Login interface
└── server/
    ├── ClientHandler.java     # Handles individual client connections
    └── ServerMain.java        # Server main class
```

## Features

- Multi-client support
- Real-time messaging
- Client-server architecture
- GUI interface for chat and login

## Requirements

- Java Development Kit (JDK) 8 or higher

## How to Run

### Starting the Server

1. Compile the server files:
   ```bash
   javac src/server/*.java
   ```

2. Run the server:
   ```bash
   java src.server.ServerMain
   ```

### Starting the Client

1. Compile the client files:
   ```bash
   javac src/client/*.java src/App.java
   ```

2. Run the client:
   ```bash
   java src.App
   ```

## Usage

1. Start the server first
2. Launch one or more client instances
3. Enter your username in the login screen
4. Start chatting!

## License

This project is open source and available for educational purposes.

## Contributing

Feel free to fork this project and submit pull requests for any improvements.
