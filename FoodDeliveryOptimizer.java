/*// FINAL ENHANCED UI + NO PATH MESSAGE
import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.*;

public class FoodDeliveryOptimizer extends Application {

    static class Node {
        int id; double x,y; Circle view;
        Node(int id,double x,double y,Circle v){this.id=id;this.x=x;this.y=y;this.view=v;}
    }

    private Pane canvas=new Pane();
    private List<Node> nodes=new ArrayList<>();
    private Map<Integer,List<int[]>> graph=new HashMap<>();

    private Node source=null,destination=null,selected=null;
    private int id=0;

    private Label status=new Label("Click to add nodes");
    private Label info=new Label("Ready");

    private Slider speed=new Slider(1,100,40);
    private boolean connectMode=false;

    public static void main(String[] args){launch(args);}    

    public void start(Stage stage){

        canvas.setPrefSize(800,550);
        canvas.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc;");

        canvas.setOnMouseClicked(e->{
            if(e.getTarget()==canvas) addNode(e.getX(),e.getY());
        });

        Label title=new Label("Food Delivery Route Optimizer");
        title.setFont(new Font("Segoe UI",22));

        Button run=new Button("Run");
        Button clear=new Button("Clear");
        Button connectBtn=new Button("Connect Mode");

        styleButton(run);
        styleButton(clear);
        styleButton(connectBtn);

        run.setOnAction(e->run());
        clear.setOnAction(e->clearAll());

        connectBtn.setOnAction(e->{
            connectMode=!connectMode;
            connectBtn.setText(connectMode?"Exit Connect Mode":"Connect Mode");
        });

        VBox sidebar=new VBox(15,title,run,clear,connectBtn,new Label("Speed"),speed,status,info);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color:#f4f6f7; -fx-border-color:#dcdcdc;");

        BorderPane root=new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(canvas);

        Scene scene=new Scene(root,1000,600);
        stage.setScene(scene);
        stage.setTitle("Delivery Optimizer");
        stage.show();
    }

    private void styleButton(Button btn){
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color:#2c7be5; -fx-text-fill:white; -fx-font-weight:bold;");
        btn.setOnMouseEntered(e->btn.setStyle("-fx-background-color:#1a5fd0; -fx-text-fill:white;"));
        btn.setOnMouseExited(e->btn.setStyle("-fx-background-color:#2c7be5; -fx-text-fill:white;"));
    }

    private void addNode(double x,double y){
        Circle c=new Circle(x,y,8,Color.web("#2c7be5"));
        Node n=new Node(id++,x,y,c);
        nodes.add(n);
        graph.put(n.id,new ArrayList<>());
        canvas.getChildren().add(c);

        c.setOnMouseClicked(e->{

            if(connectMode){
                if(selected==null){
                    selected=n;
                    c.setFill(Color.ORANGE);
                } else {
                    connectNodes(selected,n);
                    selected.view.setFill(Color.web("#2c7be5"));
                    selected=null;
                }
                return;
            }

            if(source==null){
                source=n; c.setFill(Color.GREEN);
                status.setText("Source selected");
            }
            else if(destination==null){
                destination=n; c.setFill(Color.RED);
                status.setText("Destination selected");
            }
        });

        c.setOnMouseDragged(e->{
            n.x=e.getX(); n.y=e.getY();
            c.setCenterX(n.x); c.setCenterY(n.y);
        });
    }

    private void connectNodes(Node a,Node b){
        int w=(int)Math.hypot(a.x-b.x,a.y-b.y);
        graph.get(a.id).add(new int[]{b.id,w});
        graph.get(b.id).add(new int[]{a.id,w});

        Line l=new Line(a.x,a.y,b.x,b.y);
        l.setStroke(Color.GRAY);
        canvas.getChildren().add(0,l);

        status.setText("Nodes connected");
    }

    private void run(){
        if(source==null||destination==null){
            status.setText("Select source and destination");
            return;
        }

        new Thread(()->{
            Map<Integer,Integer> dist=new HashMap<>();
            Map<Integer,Integer> parent=new HashMap<>();

            for(Node n:nodes) dist.put(n.id,Integer.MAX_VALUE);
            dist.put(source.id,0);

            PriorityQueue<int[]> pq=new PriorityQueue<>(Comparator.comparingInt(a->a[1]));
            pq.add(new int[]{source.id,0});

            while(!pq.isEmpty()){
                int[] cur=pq.poll();
                int u=cur[0];

                for(int[] e:graph.get(u)){
                    int v=e[0],w=e[1];
                    if(dist.get(u)+w<dist.get(v)){
                        dist.put(v,dist.get(u)+w);
                        parent.put(v,u);
                        pq.add(new int[]{v,dist.get(v)});
                    }
                }
                sleep();
            }

            if(!parent.containsKey(destination.id)){
                Platform.runLater(()->{
                    info.setText("No path exists to reach destination");
                    status.setText("Failed");
                });
                return;
            }

            draw(parent);

            Platform.runLater(()->{
                info.setText("Path found successfully");
                status.setText("Completed");
            });
        }).start();
    }

    private void draw(Map<Integer,Integer> parent){
        int cur=destination.id;
        while(parent.containsKey(cur)){
            int prev=parent.get(cur);
            Node a=find(prev),b=find(cur);

            Platform.runLater(()->{
                Line l=new Line(a.x,a.y,b.x,b.y);
                l.setStroke(Color.RED);
                l.setStrokeWidth(3);
                canvas.getChildren().add(l);
            });

            cur=prev;
            sleep();
        }
    }

    private Node find(int id){for(Node n:nodes) if(n.id==id) return n; return null;}

    private void clearAll(){nodes.clear();graph.clear();canvas.getChildren().clear();source=destination=null;info.setText("Cleared");}

    private void sleep(){try{Thread.sleep((long)(101-speed.getValue()));}catch(Exception e){}}
}*/

// Importing JavaFX and utility libraries
import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.*;

// Main class extending JavaFX Application
public class FoodDeliveryOptimizer extends Application {

    // Node class represents each location (graph node)
    static class Node {
        int id;              // unique id of node
        double x, y;         // coordinates on canvas
        Circle view;         // visual representation

        // constructor
        Node(int id, double x, double y, Circle v) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.view = v;
        }
    }

    // UI components and data structures
    private Pane canvas = new Pane();                         // drawing area
    private List<Node> nodes = new ArrayList<>();             // list of nodes
    private Map<Integer, List<int[]>> graph = new HashMap<>();// adjacency list graph

    private Node source = null, destination = null, selected = null;
    private int id = 0;                                       // node id counter

    // Labels to show status
    private Label status = new Label("Click to add nodes");
    private Label info = new Label("Ready");

    // Speed control slider
    private Slider speed = new Slider(1, 100, 40);

    // Flag for connect mode
    private boolean connectMode = false;

    // Main method
    public static void main(String[] args) {
        launch(args); // launch JavaFX application
    }

    // Start method (entry point of JavaFX UI)
    public void start(Stage stage) {

        // Set canvas size and style
        canvas.setPrefSize(800, 550);
        canvas.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc;");

        // Mouse click on canvas → add node
        canvas.setOnMouseClicked(e -> {
            if (e.getTarget() == canvas) // ensure click is on empty area
                addNode(e.getX(), e.getY());
        });

        // Title label
        Label title = new Label("Food Delivery Route Optimizer");
        title.setFont(new Font("Segoe UI", 22));

        // Buttons
        Button run = new Button("Run");
        Button clear = new Button("Clear");
        Button connectBtn = new Button("Connect Mode");

        // Apply styling
        styleButton(run);
        styleButton(clear);
        styleButton(connectBtn);

        // Button actions
        run.setOnAction(e -> run());         // start algorithm
        clear.setOnAction(e -> clearAll());  // clear everything

        // Toggle connect mode
        connectBtn.setOnAction(e -> {
            connectMode = !connectMode;
            connectBtn.setText(connectMode ? "Exit Connect Mode" : "Connect Mode");
        });

        // Sidebar layout
        VBox sidebar = new VBox(15, title, run, clear, connectBtn,
                new Label("Speed"), speed, status, info);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color:#f4f6f7; -fx-border-color:#dcdcdc;");

        // Main layout
        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(canvas);

        // Scene setup
        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Delivery Optimizer");
        stage.show();
    }

    // Styling for buttons
    private void styleButton(Button btn) {
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color:#2c7be5; -fx-text-fill:white; -fx-font-weight:bold;");

        // Hover effect
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color:#1a5fd0; -fx-text-fill:white;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color:#2c7be5; -fx-text-fill:white;"));
    }

    // Add new node on canvas
    private void addNode(double x, double y) {

        // Create circle for node
        Circle c = new Circle(x, y, 8, Color.web("#2c7be5"));

        // Create Node object
        Node n = new Node(id++, x, y, c);

        nodes.add(n);                  // store node
        graph.put(n.id, new ArrayList<>()); // initialize adjacency list
        canvas.getChildren().add(c);  // add to UI

        // Mouse click on node
        c.setOnMouseClicked(e -> {

            // CONNECT MODE
            if (connectMode) {
                if (selected == null) {
                    selected = n;
                    c.setFill(Color.ORANGE); // highlight selected
                } else {
                    connectNodes(selected, n); // connect two nodes
                    selected.view.setFill(Color.web("#2c7be5"));
                    selected = null;
                }
                return;
            }

            // SOURCE selection
            if (source == null) {
                source = n;
                c.setFill(Color.GREEN);
                status.setText("Source selected");
            }

            // DESTINATION selection
            else if (destination == null) {
                destination = n;
                c.setFill(Color.RED);
                status.setText("Destination selected");
            }
        });

        // Drag node to move
        c.setOnMouseDragged(e -> {
            n.x = e.getX();
            n.y = e.getY();
            c.setCenterX(n.x);
            c.setCenterY(n.y);
        });
    }

    // Connect two nodes (add edge)
    private void connectNodes(Node a, Node b) {

        // Calculate distance (weight)
        int w = (int) Math.hypot(a.x - b.x, a.y - b.y);

        // Add edge in both directions (undirected graph)
        graph.get(a.id).add(new int[]{b.id, w});
        graph.get(b.id).add(new int[]{a.id, w});

        // Draw line between nodes
        Line l = new Line(a.x, a.y, b.x, b.y);
        l.setStroke(Color.GRAY);

        // Add line behind nodes
        canvas.getChildren().add(0, l);

        status.setText("Nodes connected");
    }

    // Run Dijkstra algorithm
    private void run() {

        // Check if source/destination selected
        if (source == null || destination == null) {
            status.setText("Select source and destination");
            return;
        }

        // Run algorithm in new thread (to avoid UI freeze)
        new Thread(() -> {

            Map<Integer, Integer> dist = new HashMap<>();   // distance map
            Map<Integer, Integer> parent = new HashMap<>(); // parent map

            // Initialize distances
            for (Node n : nodes) dist.put(n.id, Integer.MAX_VALUE);
            dist.put(source.id, 0);

            // Priority Queue (min heap)
            PriorityQueue<int[]> pq =
                    new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

            pq.add(new int[]{source.id, 0});

            // Dijkstra algorithm
            while (!pq.isEmpty()) {

                int[] cur = pq.poll();
                int u = cur[0];

                // Traverse neighbors
                for (int[] e : graph.get(u)) {
                    int v = e[0], w = e[1];

                    // Relaxation step
                    if (dist.get(u) + w < dist.get(v)) {
                        dist.put(v, dist.get(u) + w);
                        parent.put(v, u);
                        pq.add(new int[]{v, dist.get(v)});
                    }
                }
                sleep(); // delay for animation
            }

            // No path case
            if (!parent.containsKey(destination.id)) {
                Platform.runLater(() -> {
                    info.setText("No path exists to reach destination");
                    status.setText("Failed");
                });
                return;
            }

            // Draw shortest path
            draw(parent);

            Platform.runLater(() -> {
                info.setText("Path found successfully");
                status.setText("Completed");
            });

        }).start();
    }

    // Draw path using parent map
    private void draw(Map<Integer, Integer> parent) {

        int cur = destination.id;

        // Trace back path
        while (parent.containsKey(cur)) {

            int prev = parent.get(cur);

            Node a = find(prev);
            Node b = find(cur);

            // Draw red line for shortest path
            Platform.runLater(() -> {
                Line l = new Line(a.x, a.y, b.x, b.y);
                l.setStroke(Color.RED);
                l.setStrokeWidth(3);
                canvas.getChildren().add(l);
            });

            cur = prev;
            sleep();
        }
    }

    // Find node by id
    private Node find(int id) {
        for (Node n : nodes)
            if (n.id == id)
                return n;
        return null;
    }

    // Clear everything
    private void clearAll() {
        nodes.clear();
        graph.clear();
        canvas.getChildren().clear();
        source = destination = null;
        info.setText("Cleared");
    }

    // Sleep for animation speed
    private void sleep() {
        try {
            Thread.sleep((long) (101 - speed.getValue()));
        } catch (Exception e) {}
    }
}
