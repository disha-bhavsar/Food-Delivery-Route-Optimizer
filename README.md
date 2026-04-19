# Food-Delivery-Route-Optimizer

# 🍔 Food Delivery Route Optimizer

## 📌 About the Project

The **Food Delivery Route Optimizer** is a JavaFX-based desktop application developed for educational purposes.
It demonstrates how **Dijkstra’s Algorithm** is used to find the shortest path between two locations, similar to real-world delivery systems.

---

## 🎯 Problem Statement

In food delivery services, selecting the most efficient route between a restaurant and a customer is essential to reduce delivery time and cost.
This project simulates that problem using graph-based pathfinding.

---

## 🚀 Features

* Create nodes (delivery locations) by clicking on the canvas
* Connect nodes to form a graph
* Automatic distance calculation between nodes
* Select source and destination nodes
* Visualize shortest path using Dijkstra’s Algorithm
* Step-by-step path animation with speed control
* Drag and reposition nodes dynamically
* Display message when no path exists
* Clear/reset the entire graph

---

## 🛠️ Tech Stack

* **Java**
* **JavaFX**
* **Graph Data Structure (Adjacency List)**
* **Dijkstra’s Algorithm**
* **Multithreading**

---

## ⚙️ Workflow

1. User adds nodes on the canvas (representing locations)
2. Nodes are connected to form a weighted graph
3. User selects source (restaurant) and destination (customer)
4. On clicking **Run**, Dijkstra’s algorithm is executed
5. The shortest path is calculated and highlighted visually
6. If no path exists, the system displays an appropriate message

---

## 🧠 Algorithm Used

**Dijkstra’s Algorithm**

* Used for shortest path in weighted graphs
* Works with non-negative edge weights
* Time Complexity: `O((V + E) log V)`

---

## 🧵 Multithreading

* Algorithm runs in a separate thread
* Prevents UI freezing
* UI updates handled using `Platform.runLater()`

---

## 📸 Screenshots

<img width="996" height="639" alt="image" src="https://github.com/user-attachments/assets/9b9a4f82-872e-492f-ba39-c4c7567fffb9" /> <br><br>
<img width="999" height="627" alt="image" src="https://github.com/user-attachments/assets/505ad464-c211-44b7-a29f-4e3f2ef1a251" /> <br><br>
<img width="1000" height="635" alt="image" src="https://github.com/user-attachments/assets/9b7bb150-7f5c-48c6-b4cd-00a300c74791" /><br><br>
<img width="992" height="625" alt="image" src="https://github.com/user-attachments/assets/fdf1929b-416e-48a8-a16d-e070109e87cf" /><br><br>
<img width="995" height="632" alt="image" src="https://github.com/user-attachments/assets/7017af30-6506-47c2-8e60-ab92aafc8184" /><br><br>



---

## ⚠️ Limitations

* Uses manually created graph (not real-world map data)
* Does not consider traffic or live conditions
* Not scalable for very large datasets
* Desktop-based application only

---

## 🔮 Future Enhancements

* Integration with real map APIs (Google Maps)
* Traffic-aware route optimization
* Implementation of A* algorithm for faster performance
* Support for multiple delivery locations
* Convert into web/mobile application

---

## 📚 Learning Outcomes

* Graph algorithms (Dijkstra)
* Data structures (Adjacency List)
* JavaFX UI development
* Multithreading concepts
* Event-driven programming

---

## ▶️ How to Run

1. Install Java (JDK 8 or above)
2. Configure JavaFX
3. Compile and run:

   ```bash
   javac FoodDeliveryOptimizer.java
   java FoodDeliveryOptimizer
   ```

---


