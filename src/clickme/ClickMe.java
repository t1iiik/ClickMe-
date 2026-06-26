/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */

package clickme;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.event.*;

public class ClickMe extends Application {
    
    private int t = 0;
    
    public void start(Stage primaryStage) {
        
        Pane p = new Pane();
        p.setStyle("-fx-background-color : CADETBLUE;");
        
        Button b = new Button("Try to click me");
        b.setLayoutX(950);
        b.setLayoutY(500);
        b.setStyle("-fx-background-color : WHITE;  -fx-background-radius: 20;");
        b.setScaleX(1.2);
        b.setScaleY(1.2);
        
        Label l = new Label("أتحداك تضغطني");
        l.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        l.setLayoutX(875);
        l.setLayoutY(120);
        
        b.setOnMouseMoved(new EventHandler<MouseEvent>(){
            
            public void handle(MouseEvent e){
                t++;
                
                double RanX =  Math.random() * 600;
                double RanY =  Math.random() * 700;
                b.setLayoutX(RanX);
                b.setLayoutY(RanY);
                
                if(t == 2){
                    Alert m = new Alert(Alert.AlertType.NONE);
                    m.getButtonTypes().add(ButtonType.OK);
                    m.setTitle("");
                    m.setHeaderText(null);
                    m.getDialogPane().setStyle("-fx-font-size: 75px; -fx-font-weight: bold;");
                    m.setContentText(" Try again \n 😝 ");
                    m.show();
                }
                if(t == 5){
                    Alert m = new Alert(Alert.AlertType.NONE);
                    m.getButtonTypes().add(ButtonType.OK);
                    m.setTitle("");
                    m.setHeaderText(null);
                    m.getDialogPane().setStyle("-fx-font-size: 75px; -fx-font-weight: bold;");
                    m.setContentText("hhhhh :)");
                    m.show();
                }
            }
        });
        
        p.getChildren().addAll(b, l);
        Scene s = new Scene(p,4000,4000);
        primaryStage.setScene(s);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}