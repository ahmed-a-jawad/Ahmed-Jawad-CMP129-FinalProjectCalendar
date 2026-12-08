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
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class TaskApp extends Application{

    public static class Task {          //Task class to hold task information
        private String title;
        private int priority;      
        private String dueDate;
        private boolean done;

        public Task(String title, int priority, String dueDate) {   //task constructor
            this.title = title;
            this.priority = priority;
            this.dueDate = dueDate;
            this.done = false;
        }
        
        public String getTitle()       //getter and setter methods for task attributes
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

    private ArrayList<Task> tasks = new ArrayList<>();  //list to hold tasks
    private String searchText = "";                     //holds search text
    private int priority = 2;                           //default Medium priority
    private String[] priorityLabels = {"High", "Medium", "Low"};        //priority Levels

    private TextField titleBox = new TextField();           //title, date, and search text boxes
    private TextField dateBox = new TextField();
    private TextField searchBox = new TextField();
    Button sortPriorityButton = new Button("Sort by Priority");             //buttons to sort and select priority
    private Label priorityText = new Label("Priority: Medium");
    private Label appTitle = new Label("Task List");
    
    private BorderPane border = new BorderPane();                       //border pane
    

    @Override 
    public void start(Stage primaryStage) {             //start method

        titleBox.setPromptText("Task Name");            //task name prompt text

        dateBox.setPromptText("date (12/25)");          //date prompt text
        Button addButton = new Button("Add Task");

        HBox titleRow = new HBox(8, appTitle);   
        appTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");     
        titleRow.setAlignment(Pos.CENTER);


        HBox inputRow = new HBox(8, titleBox, dateBox);        //row for task title and date box
        inputRow.setAlignment(Pos.CENTER_LEFT);


        Button searchButton = new Button("Search");
        searchBox.setPromptText("Search for a task");       //search prompt text
        HBox searchRow = new HBox(10, searchBox, searchButton, sortPriorityButton);     //row for search box, search button, and sort button
        searchRow.setAlignment(Pos.CENTER_LEFT);
        
        HBox addRow = new HBox(8, addButton);        //row for add task button
        addRow.setAlignment(Pos.CENTER_LEFT);

        AddTaskHandler addHandler = new AddTaskHandler();   //add task handler
        addButton.setOnAction(addHandler);
        titleBox.setOnAction(addHandler);

        PriorityHandler priorityHandler = new PriorityHandler();    //priority handler
        Button highButton = new Button("High");
        Button mediumButton = new Button("Medium");         //priority buttons
        Button lowButton = new Button("Low");
        Button prioritySelection[] = {highButton, mediumButton, lowButton}; //priority buttons
        for(Button p : prioritySelection) {
            p.setOnAction(priorityHandler);
        }
        HBox priorityRow = new HBox(8, highButton, mediumButton, lowButton, priorityText);  //row for priority buttons
        priorityRow.setAlignment(Pos.CENTER_LEFT);

        SearchHandler searchHandler = new SearchHandler();
        searchButton.setOnAction(searchHandler);
        searchBox.setOnAction(searchHandler);

        SortHandler sortHandler = new SortHandler();
        sortPriorityButton.setOnAction(sortHandler);

        VBox vbox = new VBox(10, titleRow, inputRow, priorityRow, searchRow, addRow);   
        
        vbox.setPadding(new Insets(15, 15, 5, 15));
        border.setTop(vbox);
        showTasks();

        Scene scene = new Scene(border,1280,720);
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

    private class DeleteHandler implements EventHandler<ActionEvent> {
        private Task task;

        public DeleteHandler(Task task) {
            this.task = task;
        }

        @Override
        public void handle(ActionEvent event) {
            tasks.remove(task);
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


        currentGrid.add(new Label("        Status          "), 0, 0);
        currentGrid.add(new Label("Name        "), 1, 0);
        currentGrid.add(new Label("Due Date"), 2, 0);
        currentGrid.add(new Label("Priority"), 3, 0);

        GridPane completedGrid = new GridPane();       
        completedGrid.setHgap(15);                      
        completedGrid.setVgap(10);                      
        completedGrid.setPadding(new Insets(5, 15, 15, 15));

        completedGrid.add(new Label("Name    "), 1, 0);
        completedGrid.add(new Label("Due Date"), 2, 0);
        completedGrid.add(new Label("Priority"), 3, 0);
        
        

        int activeRow = 1;                                            
        int doneRow = 1;                                                
        for (Task t : tasks) {
            if (t.getTitle().contains(searchText)) {
                String task = t.getTitle(); 
            
                if (t.taskDone()==true) {
                    Button undoButton = new Button("Undo");
                    undoButton.setOnAction(new DoneHandler(t));
                    completedGrid.add(undoButton, 0, doneRow);
                    completedGrid.add(new Label(task), 1, doneRow);
                    completedGrid.add(new Label(t.getDueDate()), 2, doneRow);
                    completedGrid.add(new Label(priorityLabels[t.getPriority() - 1]), 3, doneRow);
                    Button deleteButton = new Button("Delete");
                    deleteButton.setOnAction(new DeleteHandler(t));
                    completedGrid.add(deleteButton, 4, doneRow);
                    doneRow++;
                } else {
                    Button doneButton = new Button("Mark as Done");                 
                    doneButton.setOnAction(new DoneHandler(t));             
                    currentGrid.add(doneButton, 0, activeRow);                                    
                    currentGrid.add(new Label(task), 1, activeRow);
                    currentGrid.add(new Label(t.getDueDate()), 2, activeRow);
                    currentGrid.add(new Label(priorityLabels[t.getPriority() - 1]), 3, activeRow);
                    Button deleteButton = new Button("Delete");
                    deleteButton.setOnAction(new DeleteHandler(t));
                    currentGrid.add(deleteButton, 4, activeRow);
                    activeRow++;
                }
            }
        }

        if (activeRow == 1) {
            currentGrid.add(new Label("No tasks"), 1, 1);
        }
        String boxStyle = "-fx-border-color: black; -fx-border-width: 1;";
        Label currentTitle = new Label("Current Tasks");
        VBox currentSection = new VBox(10, currentTitle, currentGrid);
        currentSection.setAlignment(Pos.TOP_CENTER);
        currentGrid.setAlignment(Pos.TOP_CENTER);
        currentSection.setPadding(new Insets(15));
        currentGrid.setStyle(boxStyle);

        Label completedTitle = new Label("Completed Tasks");
        VBox completedSection = new VBox(10, completedTitle, completedGrid);
        completedSection.setAlignment(Pos.TOP_CENTER);
        completedGrid.setAlignment(Pos.TOP_CENTER);
        completedSection.setPrefWidth(640);
        completedSection.setPadding(new Insets(15));
        completedGrid.setStyle(boxStyle);

        BorderPane.setMargin(currentSection, new Insets(0, 5, 10, 10));
        BorderPane.setMargin(completedSection, new Insets(0, 10, 10, 5));

        border.setCenter(currentSection);
        border.setRight(completedSection);
    }
         
    public static void main(String[] args) {
        launch(args);
    }
}