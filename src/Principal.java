import java.sql.*;

public class Principal {
    public static void main(String[] args) 
    {
        String usuario= "root";
        String password= "Vale.2020";
        String url= "jdbc:mysql://localhost:3306/sgi";
        
        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conexion= DriverManager.getConnection(url,usuario,password);
            System.out.println("conexión exitosa");
            
            Statement statement= conexion.createStatement();

           // PRIMER INSERT
            String insertar = "INSERT INTO usuario(nombre_usuario, identificacion, correo_electronico, telefono, contraseña, rol)"
             + " VALUES('Juan Hoyos', '1020345890', 'juanhoyos@gmail.com', '3204561234', 'JuanF#987', 'Gerente')";
            statement.execute(insertar);
            System.out.println("Registro insertado");

            // SEGUNDO INSERT 
            String insertar2 = "INSERT INTO usuario(nombre_usuario, identificacion, correo_electronico, telefono, contraseña, rol)" 
             +  " VALUES('Sandra Ortiz', '39785412', 'sandra.ortiz@email.com', '3149632587', 'SandraO!22', 'Cajero')";
            statement.execute(insertar2);
            System.out.println("Segundo registro insertado");

            // TERCER INSERT
            String insertar3 = "INSERT INTO usuario(nombre_usuario, identificacion, correo_electronico, telefono, contraseña, rol)"
             + " Values('Mauricio Castro', '1010234895', 'mauricio.castro@email.com', '3171593574', 'MauriC_2026', 'Almacenista')";
            statement.execute(insertar3);
            System.out.println("Tercer registro insertado");

            // PRIMERA CONSULTA 
            ResultSet rs= statement.executeQuery("SELECT * FROM usuario");

            System.out.println("Consulta de usuarios");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_usuario") + "|"
                    + rs.getString("nombre_usuario") +"|"
                    + rs.getString("identificacion") +"|"
                    + rs.getString("correo_electronico") +"|"
                    + rs.getString("telefono") +"|"
                    + rs.getString("contraseña") + "|"
                    + rs.getString("rol")
                );
            }

            // SEGUNDA CONSULTA 
            ResultSet rs1= statement.executeQuery("SELECT * FROM usuario WHERE identificacion ='1020345890'");
            
            if (rs1.next()){
                String nombre = rs1.getString("nombre_usuario");
                String identificacion = rs1.getString("identificacion");
                String correo = rs1.getString("correo_electronico");
                String telefono = rs1.getString("telefono");
                String rol = rs1.getString("rol");

                System.out.println("USUARIO ENCONTRADO");
                System.out.println("Nombre: " + nombre);
                System.out.println("Identificacion: " + identificacion);
                System.out.println("Correo: " + correo);
                System.out.println("Telefono: " + telefono);
                System.out.println("Rol: " + rol);
            }
            else{
                System.out.println("No se encontro ningun usuario con esa identificación");
            }
            // ACTUALIZAR
            String actualizar = "UPDATE usuario SET nombre_usuario='Sandra Actulizado', "
                + "contraseña='s20008'WHERE nombre_usuario= 'Sandra Ortiz'";
            statement.executeUpdate(actualizar);
            System.out.println("Registro Actualizado");
            
            // ELIMINAR
            String eliminar= "DELETE FROM usuario WHERE nombre_usuario = 'Mauricio Castro'";
            statement.executeUpdate(eliminar);
            System.out.println("Registro eliminado");

            rs.close();
            statement.close();
            conexion.close();

            System.out.println("Conexión cerrada");
        }
        catch(ClassNotFoundException e){
            System.out.println("Error Driver: " + e.getMessage());
        }
        catch(SQLException e){
            System.out.println("Error SQL: " + e.getMessage());
        }
    
    }
}
