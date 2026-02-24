import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
public class Main extends Application {
    private int carritoCount = 0;
    private Label carritoLabel;
    @Override
    public void start(Stage primaryStage) {
        // 🔹 Título superior
        Label titulo = new Label("TIENDA ONLINE DE ROPA");
        titulo.setFont(new Font("Arial", 24));
        titulo.setTextFill(Color.WHITE);
        HBox header = new HBox(titulo);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #111827;");
        // 🔹 Productos
        VBox producto1 = crearProducto("Camiseta Negra", "$299");
        VBox producto2 = crearProducto("Sudadera Blanca", "$599");
        VBox producto3 = crearProducto("Jeans Azul", "$799");
        HBox productos = new HBox(30, producto1, producto2, producto3);
        productos.setAlignment(Pos.CENTER);
        productos.setPadding(new Insets(20));
        // 🔹 Carrito
        carritoLabel = new Label("Carrito: 0 artículos");
        carritoLabel.setFont(new Font(16));
        Button pagarBtn = new Button("Pagar");
        pagarBtn.setStyle("-fx-background-color: 
                #10B981; -fx-text-fill: white;");
        pagarBtn.setOnAction(e -> mostrarMensaje());
        VBox carritoBox = new VBox(10, carritoLabel, pagarBtn);
        carritoBox.setAlignment(Pos.CENTER);
        carritoBox.setPadding(new Insets(20));
        carritoBox.setStyle("-fx-background-color: 
                #F3F4F6;");
        // 🔹 Layout principal
        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(productos);
        root.setBottom(carritoBox);
        Scene scene = new Scene(root, 900, 500);
        primaryStage.setTitle("Tienda Online");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private VBox crearProducto(String nombre, String precio) {
        Label nombreLabel = new Label(nombre);
        nombreLabel.setFont(new Font(16));
        Label precioLabel = new Label(precio);
        precioLabel.setTextFill(Color.GRAY);
        Button agregarBtn = new Button("Agregar al carrito");
        agregarBtn.setStyle("-fx-background-color: 
                #3B82F6; -fx-text-fill: white;");
        agregarBtn.setOnAction(e -> agregarAlCarrito());
        VBox productoBox = new VBox(10, nombreLabel, precioLabel, agregarBtn);
        productoBox.setAlignment(Pos.CENTER);
        productoBox.setPadding(new Insets(15));
        productoBox.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color:
                #E5E7EB;" +
        "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;"
        );
        return productoBox;
    }
    private void agregarAlCarrito() {
        carritoCount++;
        carritoLabel.setText("Carrito: " + carritoCount + " artículos");
    }
    private void mostrarMensaje() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pago");
        alert.setHeaderText(null);
        alert.setContentText("Compra realizada con éxito 🛍️");
        alert.showAndWait();
    }
    public static void main(String[] args) {
        launch(args);
    }
}