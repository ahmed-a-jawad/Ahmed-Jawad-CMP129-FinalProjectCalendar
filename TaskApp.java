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
    Button sortHighPriorityButton = new Button("Sort Priority High-Low");             //buttons to sort and select priority
    Button sortLowPriorityButton = new Button("Sort Priority Low-High"); 
    private Label priorityText = new Label("Priority: Medium");
    private Label appTitle = new Label("Task Organizer");
    
    private BorderPane border = new BorderPane();                       //border pane
    

    @Override 
    public void start(Stage primaryStage) {             //start method

        titleBox.setPromptText("Task Name");            //task name prompt text

        dateBox.setPromptText("date (12/25)");          //date prompt text
        Button addButton = new Button("Add Task");

        HBox titleRow = new HBox(8, appTitle);                              //row for app title
        appTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");     
        titleRow.setAlignment(Pos.CENTER);

        HBox inputRow = new HBox(8, titleBox, dateBox);        //row for task title and date box
        inputRow.setAlignment(Pos.CENTER_LEFT);

        Button searchButton = new Button("Search");
        searchBox.setPromptText("Search for a task");       //search prompt text
        HBox searchRow = new HBox(20, searchBox, searchButton, sortHighPriorityButton, sortLowPriorityButton);     //row for search box, search button, and sort button
        searchRow.setAlignment(Pos.CENTER_LEFT);

        //HBox prioritySortRow = new HBox(10, sortHighPriorityButton, sortLowPriorityButton);     //row for search box, search button, and sort button
        //prioritySortRow.setAlignment(Pos.CENTER_LEFT);
        
        HBox addRow = new HBox(10, addButton);        //row for add task button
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
        HBox priorityButtonRow = new HBox(8, highButton, mediumButton, lowButton, priorityText);  //row for priority buttons
        priorityButtonRow.setAlignment(Pos.CENTER_LEFT);

        SearchHandler searchHandler = new SearchHandler();  //search handler 
        searchButton.setOnAction(searchHandler);
        searchBox.setOnAction(searchHandler);

        SortHandlerHigh sortHandlerHigh = new SortHandlerHigh();        //sort handler
        sortHighPriorityButton.setOnAction(sortHandlerHigh);

        SortHandlerLow sortHandlerLow = new SortHandlerLow();          //sort handler
        sortLowPriorityButton.setOnAction(sortHandlerLow);

        VBox vbox = new VBox(10, titleRow, inputRow, priorityButtonRow, searchRow, addRow);   //vertical box for all rows
        
        vbox.setPadding(new Insets(15, 15, 5, 15));             //space around boxes
        border.setTop(vbox);                                //set vbox to top of border pane
        showTasks();                                        //show tasks method call

        Scene scene = new Scene(border,1280,720);       //window size
        primaryStage.setScene(scene);
        primaryStage.setTitle("Task Organizer");        //app title
        primaryStage.show();

    }

    private class AddTaskHandler implements EventHandler<ActionEvent> {     //add task handler 
        @Override
        public void handle(ActionEvent event) {
            String title = titleBox.getText();                  //gets task title from text box
            if(title.equals("")){                               //no task name error if text is empty
                showError("Enter a Task Name");    
                return;
            }

            String dueDate = dateBox.getText();             //gets due date from text box
            
            tasks.add(new Task(title, priority, dueDate));  //uses constructor to add task to list

            titleBox.clear();           //clears text boxes after task/date is added
            dateBox.clear();
            showTasks();

        }
    }

    private class PriorityHandler implements EventHandler<ActionEvent> {        //priority handler
        @Override 
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();     //gets button name from event
            String level = source.getText();                //assigns to level variable

            if (level.equals("High"))               //assigns priority level based on button
                priority = 1;
            else if (level.equals("Medium"))
                priority = 2;
            else
                priority = 3;

            priorityText.setText("Priority: " + level);
           
        }
    }

    private class SearchHandler implements EventHandler<ActionEvent> {          //search handler
        @Override 
        public void handle(ActionEvent event) {
            searchText = searchBox.getText();       //gets search text from search box
            showTasks();
        }
    }

    private class SortHandlerHigh implements EventHandler<ActionEvent> {        //sort handler 
        @Override 
        public void handle(ActionEvent event) {                 //calls sort method and shows tasks highest first
            sortTasksHigh();
            showTasks();
        }
    }

    private class SortHandlerLow implements EventHandler<ActionEvent> {          //sort handler
        @Override 
        public void handle(ActionEvent event) {                 //calls sort method and shows tasks lowest first
            sortTasksLow();
            showTasks();
        }
    }

    private class DoneHandler implements EventHandler<ActionEvent> {        //handler for when task is marked as done
        private Task task;
        
        public DoneHandler(Task task) {                     //constructor for done tasks       
            this.task = task;
        }

        @Override
        public void handle(ActionEvent event) {     //if task marked as done reset boolean for next task
            if (task.taskDone() == true) {
                task.setDone(false);
            } else {
                task.setDone(true);     //keep as current task
            }
            showTasks();
        }
    }

    private class DeleteHandler implements EventHandler<ActionEvent> {      //delete handler
        private Task task;

        public DeleteHandler(Task task) {       //constructor for deleting tasks
            this.task = task;
        }

        @Override
        public void handle(ActionEvent event) {     //removes task when delete button clicked
            tasks.remove(task);
            showTasks();
        }
    }

    private void showError(String message) {            //error message if task name is empty
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();                    //waits for an ok
    }

    
    private void sortTasksHigh() {                          //selection sort to sort tasks by priority high to low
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

    private void sortTasksLow() {                          //selection sort to sort tasks by priority low to high
        for(int i = 0; i < tasks.size() - 1; i++) {
            int leastPriority = i;
            for(int j = i + 1; j < tasks.size(); j++) {
                if (tasks.get(j).getPriority() > tasks.get(leastPriority).getPriority()) 
                    leastPriority = j;  
            }

            Task temp = tasks.get(i);
            tasks.set(i, tasks.get(leastPriority));
            tasks.set(leastPriority , temp);
        }
    }
    

    private void showTasks() {
        GridPane currentGrid = new GridPane();      //grid pane for current tasks
        currentGrid.setHgap(15);
        currentGrid.setVgap(10);
        currentGrid.setPadding(new Insets(5, 15, 15, 15));


        currentGrid.add(new Label("        Status          "), 0, 0);
        currentGrid.add(new Label("Name        "), 1, 0);                           //detail labels for current tasks
        currentGrid.add(new Label("Due Date"), 2, 0);
        currentGrid.add(new Label("Priority"), 3, 0);

        GridPane completedGrid = new GridPane();       
        completedGrid.setHgap(15);                      
        completedGrid.setVgap(10);                                  //grid pane for completed tasks
        completedGrid.setPadding(new Insets(5, 15, 15, 15));

        completedGrid.add(new Label("Name    "), 1, 0);
        completedGrid.add(new Label("Due Date"), 2, 0);                             //detail labels for completed tasks
        completedGrid.add(new Label("Priority"), 3, 0);
        
        

        int activeRow = 1;                                           //initialize rows to 1 
        int doneRow = 1;                                                
        for (Task t : tasks) {                              //check if task is in search text and finds if theres a match
            if (t.getTitle().contains(searchText)) {
                String task = t.getTitle(); 
            
                if (t.taskDone()==true) {                                   //if task is marked as done move to completed tasks
                    Button undoButton = new Button("Undo");                 //undo button
                    undoButton.setOnAction(new DoneHandler(t));             //returns task to curren tasks when clicked
                    completedGrid.add(undoButton, 0, doneRow);
                    completedGrid.add(new Label(task), 1, doneRow);
                    completedGrid.add(new Label(t.getDueDate()), 2, doneRow);           //adds rows of details to grid in completed tasks
                    completedGrid.add(new Label(priorityLabels[t.getPriority() - 1]), 3, doneRow);
                    Button deleteCompleted = new Button("Delete");         //delete button in completed section
                    deleteCompleted.setOnAction(new DeleteHandler(t));         //deletes tasks when clicked
                    completedGrid.add(deleteCompleted, 4, doneRow);
                    doneRow++;
                } else {
                    Button doneButton = new Button("Mark as Done");            //mark task complete button     
                    doneButton.setOnAction(new DoneHandler(t));             //when marked as done reset isDone boolean to true and move to completed tasks
                    currentGrid.add(doneButton, 0, activeRow);                                    
                    currentGrid.add(new Label(task), 1, activeRow);
                    currentGrid.add(new Label(t.getDueDate()), 2, activeRow);       //adds rows of details to grid in current tasks
                    currentGrid.add(new Label(priorityLabels[t.getPriority() - 1]), 3, activeRow);
                    Button deleteCurrent = new Button("Delete");                    //delete button in current section
                    deleteCurrent.setOnAction(new DeleteHandler(t));            //deletes task 
                    currentGrid.add(deleteCurrent, 4, activeRow);
                    activeRow++;
                }
            }
        }

        if (activeRow == 1) {                       //No tasks text if none are added
            currentGrid.add(new Label("No Tasks"), 1, 1);
        }

        if (doneRow == 1) {                                 //No tasks text if none are completed
            completedGrid.add(new Label("                   No Tasks"), 1, 1);

        }
        String boxStyle = "-fx-border-color: black; -fx-border-width: 1;";          //box border for tasks section
        Label currentTitle = new Label("Current Tasks");                        //label text
        VBox currentSection = new VBox(10, currentTitle, currentGrid);
        currentSection.setAlignment(Pos.TOP_CENTER);
        currentGrid.setAlignment(Pos.TOP_CENTER);
        currentSection.setPadding(new Insets(15));
        currentGrid.setStyle(boxStyle);

        Label completedTitle = new Label("Completed Tasks");            //label text
        VBox completedSection = new VBox(10, completedTitle, completedGrid);
        completedSection.setAlignment(Pos.TOP_CENTER);
        completedGrid.setAlignment(Pos.TOP_CENTER);
        completedSection.setPrefWidth(640);                     //width of completed tasks section
        completedSection.setPadding(new Insets(15));
        completedGrid.setStyle(boxStyle);

        BorderPane.setMargin(currentSection, new Insets(0, 5, 10, 10));         //borderpane margins
        BorderPane.setMargin(completedSection, new Insets(0, 10, 10, 5));

        border.setCenter(currentSection);                       //set section to center of border 
        border.setRight(completedSection);                      //set section to right of border
    }
         
    public static void main(String[] args) {        //launch program
        launch(args);
    }
}