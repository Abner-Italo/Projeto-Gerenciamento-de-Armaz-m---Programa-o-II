package com.example;

import com.example.model.Alimento;
import com.example.model.Armazem;
import com.example.model.Endereco;
import com.example.model.Gerente;
import com.example.model.Produto;

//import javafx.application.Application;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.Parent;
//import javafx.scene.Scene;
//import javafx.stage.Stage;

//import java.io.IOException;
/*
/**
 * JavaFX App
 */ //////////////////////////////////////// 1
/* public class App extends Application { ////////////////////////////////////// 2

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

} */ ////////////////////////////////////// 2

public class App{
    public static void main(String[] args) {
        
        Gerente Abner = new Gerente("Abner", 18);
        Endereco Alcindo = new Endereco(20, "Alcindo", "Belém");
        Armazem a1 = new Armazem(Alcindo, "Localhost", 3);
        Produto sardinha = new Alimento();
        Produto sardinha2 = new Alimento();
        

        Abner.adicionarArmazem(a1);
        a1.adicionarProduto(sardinha);
        a1.adicionarProduto(sardinha2);

        a1.mostrarArmazem();

        

        



    }
}