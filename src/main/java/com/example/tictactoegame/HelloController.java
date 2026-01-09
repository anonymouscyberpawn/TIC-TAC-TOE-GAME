package com.example.tictactoegame;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private Button myButton1, myButton2, myButton3, myButton4, myButton5, myButton6, myButton7, myButton8, myButton9;

    @FXML
    private Button button;

    @FXML
    private Label myLabel;

    private int playerTurn = 0;

    ArrayList<Button> buttons;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        buttons = new ArrayList<>(Arrays.asList(myButton1, myButton2, myButton3, myButton4, myButton5, myButton6, myButton7, myButton8, myButton9));

        buttons.forEach(button ->{
            if(button!= null){
                setUpButton(button);
                button.setFocusTraversable(false);
            }

        });
        myLabel.setText("X turn");
    }

    public void setPlayerText(Button button){

        if(playerTurn %2 == 0){
            button.setText("X");
            myLabel.setText("O turn");
            playerTurn = 1;
        }
        else{
            button.setText("O");
            myLabel.setText("X turn");
            playerTurn = 0;
        }
    }

    public void setUpButton(Button button){

        button.setOnMouseClicked(mouseEvent ->{
            setPlayerText(button);
            button.setDisable(true);
            checkIfGameIsOver();

        });

    }

    public void restartGame(ActionEvent event){

        buttons.forEach(this::resetButton);
    }

    public void resetButton(Button button){
        button.setDisable(false);
        button.setText("");
    }

    public void checkIfGameIsOver(){
        for(int a = 0; a < 8; a++){
            String line = switch(a){
                case 0 -> myButton1.getText() + myButton2.getText() + myButton3.getText();
                case 1 -> myButton4.getText() + myButton5.getText() + myButton6.getText();
                case 2 -> myButton7.getText() + myButton8.getText() + myButton9.getText();
                case 3 -> myButton1.getText() + myButton4.getText() + myButton7.getText();
                case 4 -> myButton2.getText() + myButton5.getText() + myButton8.getText();
                case 5 -> myButton3.getText() + myButton6.getText() + myButton9.getText();
                case 6 -> myButton1.getText() + myButton5.getText() + myButton9.getText();
                case 7 -> myButton3.getText() + myButton5.getText() + myButton7.getText();
                default -> null;
            };

            if(line.equals("XXX")){
                myLabel.setText("X won!");
                buttons.forEach(this::resetButton);
            }
            else if(line.equals("OOO")){
                myLabel.setText("O won!");
                buttons.forEach(this::resetButton);
            }
        }
    }



}