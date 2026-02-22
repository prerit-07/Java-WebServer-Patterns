# Java Web Server: Concurrency Patterns

A deep-dive into how web servers handle multiple users. This project implements three distinct architectural patterns—**Single-Threaded**, **Multi-Threaded**, and **Thread Pool**—to analyze and compare system performance, resource management, and scalability under load.

## 📁 Project Structure
* **SingleThread/**: A foundational implementation of a **Blocking I/O** server. It processes requests sequentially, illustrating the "Head-of-Line Blocking" limitation where one slow request stalls all subsequent users.
* **MultiThread/**: Implements a **Thread-per-Request** model. While it achieves parallelism by spawning a new execution thread for every connection, it demonstrates the risks of **Resource Exhaustion** and high **Context Switching** overhead under heavy concurrency.
* **ThreadPool/**: Utilizes Java's `ExecutorService` to manage a fixed set of reusable worker threads. This model optimizes resource allocation, minimizes thread creation latency, and prevents system crashes by decoupling request acceptance from processing.

[Image of Thread Pool architecture with task queue and worker threads]

## 🚀 Getting Started
1. **Clone the repository:** `git clone https://github.com/YourUsername/Java-WebServer-Patterns.git`
2. **Open in IntelliJ IDEA**: Ensure you have JDK 17 or higher configured.
3. **Run the Server**: Navigate to a pattern folder (e.g., `ThreadPool`) and run the `Server.java` class first.
4. **Run the Client**: Execute the `Client.java` class to simulate a request and receive the server's response.

## 🧠 Key Learnings
* **Architecture Evolution**: Understanding the transition from **Sequential Processing** to high-performance **Thread Management** and how they compare to **Event Loop** models.
* **TCP/IP Fundamentals**: Managing reliable networking connections using `ServerSocket` and `Socket` via the **TCP Three-Way Handshake** (`SYN`, `SYN-ACK`, `ACK`).
* **Resource Optimization**: Preventing system failure by limiting active threads to avoid the creation of excessive **Thread Control Blocks (TCBs)** and memory spikes.
* **Performance Analysis**: Utilizing **Apache JMeter** to identify system breaking points through **Stress Testing** and analyzing **Throughput** versus **Latency**.

[Image of TCP three-way handshake diagram]