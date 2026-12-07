import java.util.ArrayList;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TaskApp extends Application{

    public static class Task {   
        private String title;
        private int priority;      
        private String dueDate;
        private boolean done;

        public Task(String title, int priority, String dueDate) {
            this.title = title;
            this.priority = priority;
            this.dueDate = dueDate;
            this.done = false;
        }
        
        public String getTitle()       
        { 
            return title; 
        }
        public int getPriority()       
        { 
            return priority; 
        }
        public String getDueDate()  
        { 
            return dueDate; 
        }
        public boolean taskDone()        
        { 
            return done; 
        }
        public void setDone(boolean d) 
        { 
            done = d; 
        }
    }

    private ArrayList<Task> tasks = new ArrayList<>();
    private String searchText = "";
    private int priority = 2;
    private String[] prioritySelect = {"High", "Medium", "Low"};

    private TextField titleBox = new TextField();
    private TextField dateBox = new TextField();
    private TextField searchBox = new TextField();
    Button sortPriorityButton = new Button("Sort by Priority");
    private Text priorityText = new Text("Priority: Medium");
    
    private BorderPane root = new BorderPane();  
    

    @Override 
    public void start(Stage primaryStage) {

        titleBox.setPromptText("Task Name");

        dateBox.setPromptText("date (12/25)");
        Button addButton = new Button("Add Task");

        HBox addRow = new HBox(8, titleBox, dateBox, addButton);
        addRow.setAlignment(Pos.CENTER_LEFT);


        Button searchButton = new Button("Search");
        searchBox.setPromptText("Search for a task");
        HBox searchRow = new HBox(10, searchBox, searchButton, sortPriorityButton);
        searchRow.setAlignment(Pos.CENTER_LEFT);
        

        AddTaskHandler addHandler = new AddTaskHandler();
        addButton.setOnAction(addHandler);
        titleBox.setOnAction(addHandler);

        PriorityHandler priorityHandler = new PriorityHandler();
        Button highButton = new Button("High");
        Button mediumButton = new Button("Medium");
        Button lowButton = new Button("Low");
        Button prioritySelection[] = {highButton, mediumButton, lowButton};
        for(Button p : prioritySelection){
            p.setOnAction(priorityHandler);
        }
        HBox priorityRow = new HBox(8, highButton, mediumButton, lowButton, priorityText);
        priorityRow.setAlignment(Pos.CENTER_LEFT);

        

        SearchHandler searchHandler = new SearchHandler();
        searchButton.setOnAction(searchHandler);
        searchBox.setOnAction(searchHandler);

        SortHandler sortHandler = new SortHandler();
        sortPriorityButton.setOnAction(sortHandler);

        VBox vbox = new VBox(10, addRow, priorityRow, searchRow);   
        
        vbox.setPadding(new Insets(15, 15, 5, 15));
        root.setTop(vbox);
        showTasks();

        Scene scene = new Scene(root,1280,720);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Task Scheduler");
        primaryStage.show();

    }

    private class AddTaskHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
            String title = titleBox.getText();
            if(title.equals("")){
                showError("Enter a Task Name");    
                return;
            }

            String dueDate = dateBox.getText();
            
            tasks.add(new Task(title, priority, dueDate));

            titleBox.clear();
            dateBox.clear();
            showTasks();

        }
    }

    private class PriorityHandler implements EventHandler<ActionEvent> {
        @Override 
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();
            String level = source.getText();

            if (level.equals("High")) 
                priority = 1;
            else if (level.equals("Medium"))
                priority = 2;
            else
                priority = 3;

            priorityText.setText("Priority: " + level);
           
        }
    }

    private class SearchHandler implements EventHandler<ActionEvent> {
        @Override 
        public void handle(ActionEvent event) {
            searchText = searchBox.getText();
            showTasks();
        }
    }

    private class SortHandler implements EventHandler<ActionEvent> {
        @Override 
        public void handle(ActionEvent event) {
            sortTasks();
            showTasks();
        }
    }

    private class DoneHandler implements EventHandler<ActionEvent> {
        private Task task;
        
        public DoneHandler(Task task) {
            this.task = task;
        }

        @Override
        public void handle(ActionEvent event) {
            if (task.taskDone() == true) {
                task.setDone(false);
            } else {
                task.setDone(true);
            }
            showTasks();
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }

    
    private void sortTasks() {
        for(int i = 0; i < tasks.size() - 1; i++) {
            int leastPriority = i;
            for(int j = i + 1; j < tasks.size(); j++) {
                if (tasks.get(j).getPriority() < tasks.get(leastPriority).getPriority()) 
                    leastPriority = j;  
            }

            Task temp = tasks.get(i);
            tasks.set(i, tasks.get(leastPriority));
            tasks.set(leastPriority , temp);
        }
    }
    

    private void showTasks() {
        GridPane currentGrid = new GridPane();      
        currentGrid.setHgap(15);
        currentGrid.setVgap(10);
        currentGrid.setPadding(new Insets(5, 15, 15, 15));


        currentGrid.add(new Text("Status               "), 0, 0);      
        currentGrid.add(new Text("Name"), 1, 0);        
        currentGrid.add(new Text("Due Date"), 2, 0);    
        currentGrid.add(new Text("Priority"), 3, 0);    

        GridPane completedGrid = new GridPane();       
        completedGrid.setHgap(15);                      
        completedGrid.setVgap(10);                      
        completedGrid.setPadding(new Insets(5, 15, 15, 15));

        completedGrid.add(new Text("Name    "), 0, 0);
        completedGrid.add(new Text("Due Date"), 1, 0);
        completedGrid.add(new Text("Priority"), 2, 0);
        
        

        int activeRow = 1;                                            
        int doneRow = 1;                                                
        for (Task t : tasks) {
            if (!t.getTitle().toLowerCase().contains(searchText))
                continue;

            String text = t.getTitle();            

            if (t.taskDone()==true) {                    //completed tasks go in the right side grid
                completedGrid.add(new Text(text), 0, doneRow);                             
                completedGrid.add(new Text(t.getDueDate()), 1, doneRow);                       
                completedGrid.add(new Text(prioritySelect[t.getPriority() - 1]), 2, doneRow);   
                doneRow++;
            } else {
                Button doneButton = new Button("Mark as Done");                 
                doneButton.setOnAction(new DoneHandler(t));             
                currentGrid.add(doneButton, 0, activeRow);                                    
                currentGrid.add(new Text(text), 1, activeRow);                                 
                currentGrid.add(new Text(t.getDueDate()), 2, activeRow);                       
                currentGrid.add(new Text(prioritySelect[t.getPriority() - 1]), 3, activeRow);   
                activeRow++;                       //next task goes one row down
            }
        }

        //Text completedTitle = new Text("Completed Tasks");              //header for the right side section
        
        String boxStyle = "-fx-border-color: black; -fx-border-width: 1;";
        Text currentTitle = new Text("Current Tasks");
        VBox currentSection = new VBox(10, currentTitle, currentGrid);
        currentSection.setAlignment(Pos.TOP_CENTER);
        currentSection.setPadding(new Insets(15));
        currentGrid.setStyle(boxStyle);

        // right box
        Text completedTitle = new Text("Completed Tasks");
        VBox completedSection = new VBox(10, completedTitle, completedGrid);
        completedSection.setAlignment(Pos.TOP_CENTER);
        completedGrid.setAlignment(Pos.TOP_CENTER);
        completedSection.setPrefWidth(400);
        completedSection.setPadding(new Insets(15));
        completedGrid.setStyle(boxStyle);

        // space around the boxes so they don't touch each other or the window edge
        BorderPane.setMargin(currentSection, new Insets(0, 5, 10, 10));
        BorderPane.setMargin(completedSection, new Insets(0, 10, 10, 5));

        root.setCenter(currentSection);   // the box goes in the center, not the bare grid
        root.setRight(completedSection);
    }
         
    public static void main(String[] args) {
        launch(args);
    }
}