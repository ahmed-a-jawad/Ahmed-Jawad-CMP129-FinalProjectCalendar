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
    TextField display = new TextField();
    private double firstOperand;
    private double secondOperand;
    private String operator = ""; 
    private boolean startNewNumber = true;
    private double result=0;
    @Override 
    public void start(Stage primaryStage){
        
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
       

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


        GridPane grid = new GridPane();
        Scene scene = new Scene(grid,300,300);
        primaryStage.setTitle("Calculator App");
        primaryStage.setScene(scene);
        primaryStage.show();
        grid.setHgap(15);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        display.setAlignment(Pos.CENTER);
        display.setMaxWidth(Double.MAX_VALUE);
        grid.add(display,0,0,4,1);
        grid.add(button0, 1, 4);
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

        Handler digitHandler = new Handler();
        Button digiButtons[] = {button0,button1,button2,button3,button4,button5,button6,button7,button8,button9};
        for(Button b : digiButtons) {
            b.setOnAction(digitHandler);
        }

        OperatorHandler oppHandler = new OperatorHandler();
        Button OppButtons[] = {addButton,subButton,multButton,divButton};
        for(Button b : OppButtons) {
            b.setOnAction(oppHandler);
        }

        clear.setOnAction(event -> display.clear());
        
        calculate.setOnAction(event -> {
            secondOperand = Double.parseDouble(display.getText());
            result= 0;
            if (operator.equals("+"))
                result = firstOperand + secondOperand;
            else if (operator.equals("-"))
                result = firstOperand - secondOperand;
            else if (operator.equals("*"))
                result = firstOperand * secondOperand;
            else if (operator.equals("/")) {
                if (secondOperand==0) {
                    display.setText("Cannot divide by zero");
                    operator = "";
                    startNewNumber=true;
                    return;
                }
                result = firstOperand / secondOperand;
            }
            display.setText(String.valueOf(result));
            operator="";
            startNewNumber=true;
        });

    }
    private class Handler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();
            if(startNewNumber==true){
                display.setText(source.getText());
                startNewNumber = false;
            }
            else {
                display.appendText(source.getText());
            }
        }
    }
    
    private class OperatorHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
            Button source = (Button) event.getSource();
            firstOperand = Double.parseDouble(display.getText());
            operator = source.getText();
            display.appendText(operator);
            startNewNumber = true;
        }
    }


}