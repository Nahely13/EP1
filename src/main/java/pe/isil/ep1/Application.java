package pe.isil.ep1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.*;
@SpringBootApplication
public class Application {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(Application.class, args);

        //Load driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        //Crear conexion
        Connection conexion =
                DriverManager.getConnection("jdbc:mysql://localhost:3306/NahelyEP1",
                        "root",
                        "root");

        //Verificar Conexion llamando a la tabla Productos
        Statement st = conexion.createStatement();

        ResultSet resultado = st.executeQuery("SELECT * FROM PRODUCTOS");

        while (resultado.next()){
            System.out.println(resultado.getString("nombre"));
        }


        //---Insertar Registros con Statement
        Statement stCreate = conexion.createStatement();

        //Insertar Nueva Categoría
        int filasCategoriasAfectadas =
                stCreate.executeUpdate("INSERT INTO Categorias VALUES (3,'LIMPIEZA','Detergentes, Desinfectantes, Accesorios')");

        //Insertar Nueva Producto
        int filasProductosAfectadas =
                stCreate.executeUpdate("INSERT INTO Productos VALUES (5,1,'Caramelo Perita','Bolsa 380gr',6.30,51)");

        System.out.println("Filas de Categorías Afectadas: " + filasCategoriasAfectadas);
        System.out.println("Filas de Productos Afectadas: " + filasProductosAfectadas);


        //---Actualizar el Stock de un Producto con Statement
        Statement stmt= conexion.createStatement();
        int resultUpdate = stmt.executeUpdate("update Productos set stock = '11' where nombre = 'Vizzio Chocolate'") ;
        System.out.println("Filas Actualizadas: " + resultUpdate);


        //---Eliminar Registros con PreparedStatement
        String DeleteSql = "Delete from Productos where nombre =?";
        PreparedStatement DeletePst = conexion.prepareStatement(DeleteSql);
        DeletePst.setString(1, "Vodka ABSOLUT");
        int ResultadoDlt = DeletePst.executeUpdate();

        System.out.println("Filas Eliminadas: "+ResultadoDlt);

        //---Listar Productos Sin Parametros con CallableStatement
        CallableStatement callSp = conexion.prepareCall("{call listarAllProducts()}");
        ResultSet resultadoSp = callSp.executeQuery();

        while (resultadoSp.next()){
            System.out.println(resultadoSp.getString("nombre") +"\n"+
                    resultadoSp.getString("unidadMedida") +"\n"+
                    resultadoSp.getString("precio"));
        }

        //---Listar Productos por Categoría Con Parametros con CallableStatement
        CallableStatement callSp2 = conexion.prepareCall("{call listarProductosPorCat(?)}");
        callSp2.setInt(1,1);
        ResultSet resultadoSp2 = callSp2.executeQuery();

        while (resultadoSp2.next()){
            System.out.println(resultadoSp2.getString("nombre") +"\n"+
                    resultadoSp2.getString("unidadMedida") +"\n"+
                    resultadoSp2.getString("precio"));
        }

        //Cerrar conexión
        conexion.close();
    }
}