# Java Socket Threading Examples

A collection of simple Java socket server examples demonstrating how different threading models handle multiple clients:

| Example | Model | Description |
| --- | --- | --- |
| `SingleThreaded` | Sequential | Handles one client connection at a time |
| `MultiThreaded` | One thread per client | Creates a new thread for every accepted connection |
| `ThreadPool` | Fixed thread pool | Uses 10 reusable worker threads |

All servers listen on TCP port `8010` and send a welcome message to connected clients.

## Project Structure

```text
java-threads/
├── SingleThreaded/
│   ├── Server.java
│   └── Client.java
├── MultiThreaded/
│   ├── Server.java
│   └── Client.java
└── ThreadPool/
    └── Server.java
```

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal or command prompt
- No third-party libraries

Check your Java installation:

```powershell
java -version
javac -version
```

## Running the Examples

Open a terminal in the project root directory.

### 1. Single-threaded server

Compile and run the server:

```powershell
javac -d out SingleThreaded\Server.java
java -cp out SingleThreaded.Server
```

In a second terminal, compile and run the client:

```powershell
javac -d out SingleThreaded\Client.java
java -cp out SingleThreaded.Client
```

The client should print:

```text
Response from the socke is : Hello from the server
```

### 2. Multi-threaded server

Compile and run the server:

```powershell
javac -d out MultiThreaded\Server.java
java -cp out MultiThreaded.Server
```

In a second terminal, start the client. This client creates 100 client threads:

```powershell
javac -d out MultiThreaded\Client.java
java -cp out MultiThreaded.Client
```

### 3. Thread pool server

Compile and run the fixed 10-thread pool server:

```powershell
javac -d out ThreadPool\Server.java
java -cp out ThreadPool.Server
```

The multi-threaded client can also be used with this server:

```powershell
java -cp out MultiThreaded.Client
```

Make sure that no other example is using port `8010` before starting a server. Stop a running server with `Ctrl+C`.

## How It Works

- The server listens for TCP connections using `ServerSocket`.
- The client connects to `localhost` on port `8010` using `Socket`.
- PrintWriter sends text responses over each connection.
- BufferedReader reads responses on the client side.

### Threading Models

**Single-threaded**

The server uses its accept loop directly to handle each client before accepting another connection.

**Multi-threaded**

The server accepts a socket and creates a separate thread for each client connection.

**Thread pool**

The server submits each client to a fixed pool of 10 executor threads. This limits the number of simultaneous worker threads and is generally more resource-efficient than creating one thread per client.

## Push to GitHub

If this repository is not on GitHub yet:

```powershell
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/<YOUR_USERNAME>/<YOUR_REPOSITORY>.git
git push -u origin main
```

Replace `<YOUR_USERNAME>` and `<YOUR_REPOSITORY>` with your GitHub details.

## License

This project is available for educational use.
