package com.tabledemo;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrimaryController {

    @FXML
    private Button addbutton;

    @FXML
    private TableColumn<Students, String> col_name;

    @FXML
    private TableColumn<Students, Integer> col_semester;

    @FXML
    private TableColumn<Students, Integer> col_studentid;

    @FXML
    private Button editbutton;

    @FXML
    private Button removebutton;

    @FXML
    private TableView<Students> studentstable;

    @FXML
    private TextField tf_name;

    @FXML
    private TextField tf_semester;

    @FXML
    private TextField tf_studentid;

    @FXML
    public void initialize(){
        col_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        col_studentid.setCellValueFactory(new PropertyValueFactory<>("studentid"));
        col_semester.setCellValueFactory(new PropertyValueFactory<>("semester"));
        loadData();
    }
    @FXML
    private void loadData(){
        ObservableList<Students> data = DatabaseConnections.getStudentsFromDatabase();
        studentstable.setItems(data);
    }

}
