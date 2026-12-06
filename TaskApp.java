import java.util.ArrayList;

import javax.crypto.AEADBadTagException;
import javax.print.event.PrintEvent;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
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
    //private boolean sortByPriority = false;
    private int priority = 2;

    private TextField titleBox = new TextField();
    private TextField dateBox = new TextField();
    private TextField searchBox = new TextField();
    Button sortPriorityButton = new Button("Sort by Priority");
    private Label priorityLabel = new Label("Priority: Medium");
    private VBox taskBox = new VBox(10);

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
        HBox priorityRow = new HBox(8, highButton, mediumButton, lowButton);
        priorityRow.setAlignment(Pos.CENTER_LEFT);
        highButton.setOnAction(priorityHandler);
        mediumButton.setOnAction(priorityHandler);
        lowButton.setOnAction(priorityHandler);

        SearchHandler searchHandler = new SearchHandler();
        searchButton.setOnAction(searchHandler);
        searchBox.setOnAction(searchHandler);

        SortHandler sortHandler = new SortHandler();
        sortPriorityButton.setOnAction(sortHandler);

        VBox vbox = new VBox(10, addRow, priorityRow, searchRow);
        Scene scene = new Scene(vbox,1280,720);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Task Scheduler");
        primaryStage.show();


    }

    private class AddTaskHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
            String title = titleBox.getText();
            if(title.equals("")){
                titleBox.setText("Enter a Task Name");      //showError.
                return;
            }

            String dueDate = dateBox.getText();
            
            tasks.add(new Task(title, priority, dueDate));

            titleBox.clear();
            dateBox.clear();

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
            //priorityLabel.setText("Priority: " + level);
           
        }
    }

    private class SearchHandler implements EventHandler<ActionEvent> {
        @Override 
        public void handle(ActionEvent event) {
            searchText = searchBox.getText();
        }
    }

    private class SortHandler implements EventHandler<ActionEvent> {
        @Override 
        public void handle(ActionEvent event) {
            if(event.getSource() == sortPriorityButton) 
                sortByPriority = true;
            else
                sortByPriority = false;
            }
        }
    
    public static void main(String[] args) {
        launch(args);
    }

}
        