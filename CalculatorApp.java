import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;

public class CalculatorApp extends Application{
    TextField display = new TextField();    //display textbox
    private double firstOperand;
    private double secondOperand;       //declares variables
    private String operator = ""; 
    private boolean startNewNumber = true;  //if true,next digit replaces number on display. if false next digit is added to display
    private double result=0;
    @Override 
    public void start(Stage primaryStage){
        
        display.setEditable(false);     //only use buttons
        display.setAlignment(Pos.CENTER_RIGHT);     //centers text in display
       
                                                    //creates and labels buttons for operators and digits                                        
        Button button0 = new Button("0");
        Button button1 = new Button("1");
        Button button2 = new Button("2");
        Button button3 = new Button("3");
        Button button4 = new Button("4");
        Button button5 = new Button("5");
        Button button6 = new Button("6");
        Button button7 = new Button("7");
        Button button8 = new Button("8");
        Button button9 = new Button("9");
        Button addButton = new Button("+");
        Button subButton = new Button("-");
        Button multButton = new Button("*");
        Button divButton = new Button("/");
        Button calculate = new Button("=");
        Button clear = new Button("C");


        GridPane grid = new GridPane();     //rows and columns
        Scene scene = new Scene(grid,300,300);      //window size
        primaryStage.setTitle("Calculator App");
        primaryStage.setScene(scene);
        primaryStage.show();
        grid.setHgap(15);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);      //centers everything in middle of window
        display.setAlignment(Pos.CENTER);
        display.setMaxWidth(Double.MAX_VALUE);      //extends display width
        grid.add(display,0,0,4,1);  //positions display on grid
        grid.add(button0, 1, 4);    //positions buttons on grid by row and column
        grid.add(button1, 0, 1);
        grid.add(button2, 1, 1);
        grid.add(button3, 2, 1);
        grid.add(button4, 0, 2);
        grid.add(button5, 1, 2);
        grid.add(button6, 2, 2);
        grid.add(button7, 0, 3);
        grid.add(button8, 1, 3);
        grid.add(button9, 2, 3);
        grid.add(addButton, 3, 4);
        grid.add(subButton, 3, 3);
        grid.add(multButton, 3, 2);
        grid.add(divButton, 3, 1);
        grid.add(calculate, 2, 4);
        grid.add(clear, 0, 4);

        Handler digitHandler = new Handler();       //digit handler to pass object to all digit buttons
        Button digiButtons[] = {button0,button1,button2,button3,button4,button5,button6,button7,button8,button9};
        for(Button b : digiButtons) {
            b.setOnAction(digitHandler);
        }

        OperatorHandler oppHandler = new OperatorHandler();     //opperator handler to pass object to all operator buttons
        Button OppButtons[] = {addButton,subButton,multButton,divButton};
        for(Button b : OppButtons) {
            b.setOnAction(oppHandler);
        }

        clear.setOnAction(event -> display.clear());        //clears display when clear button is clicked
        
        calculate.setOnAction(event -> {        //runs when equal button is clicked
            secondOperand = Double.parseDouble(display.getText());      //read second number from display
            result= 0;
            if (operator.equals("+"))                           //checks which operator button was clicked and does calculation
                result = firstOperand + secondOperand;
            else if (operator.equals("-"))
                result = firstOperand - secondOperand;
            else if (operator.equals("*"))
                result = firstOperand * secondOperand;
            else if (operator.equals("/")) {
                if (secondOperand==0) {                             //cannot divide by zero error if 0 is second number
                    display.setText("Cannot divide by zero");
                    operator = "";
                    startNewNumber=true;
                    return;
                }
                result = firstOperand / secondOperand;
            }
            display.setText(String.valueOf(result));        //prints result 
            operator="";
            startNewNumber=true;        //resets to allow another calculation
        });

    }
    private class Handler implements EventHandler<ActionEvent> {            //event handler for digit buttons every time a button using this handler is clicked
        @Override
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();         //links number button to its label
            if(startNewNumber==true){           //replaces number on display
                display.setText(source.getText());
                startNewNumber = false;
            }
            else {
                display.appendText(source.getText());       //appends number 
            }
        }
    }
    
    private class OperatorHandler implements EventHandler<ActionEvent> {       //event handler for operator buttons every time a button using this handler is clicked
        @Override
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();     //links operator button to operator
            firstOperand = Double.parseDouble(display.getText());   //stores first number
            operator = source.getText();                        //stores operator
            display.appendText(operator);                   //appends operator label
            startNewNumber = true;                  //starts new number
        }
    }
}