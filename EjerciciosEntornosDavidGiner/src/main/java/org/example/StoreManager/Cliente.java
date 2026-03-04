package org.example.StoreManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {
    static Scanner entrada = new Scanner(System.in);

    private static int contador = 0;
    private static final String formato_fecha = "d{1,2}\\/d{1,2}\\/d{1,4}";
    private static final String formato_email = "^[A-Z][a-z]@gmail.com$";

    private int id;
    private String nombre;
    private String apellidos;
    private String email;
    private LocalDate fecha_registro;
    private int dia;
    private int mes;
    private int año;
    private ArrayList<Videojuego> listaVideojuegos;

    public Cliente(String nombre, String apellidos, String email) {

        contador++;
        setId();
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        introducirFecha();
        fecha_registro = LocalDate.of(año, mes, dia);
        listaVideojuegos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId() {
        id = contador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(LocalDate fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public void introducirFecha() {

        String fecha;

        do {

            System.out.println("Introduce la fecha de registro (dd/mm/yyyy):");
            fecha = entrada.next();

            if(fecha.matches(formato_fecha)) {

                String[] array = fecha.split("/");

                dia = Integer.parseInt(array[0]);
                mes = Integer.parseInt(array[1]);
                año = Integer.parseInt(array[2]);

            }else{
                System.out.println("ERROR: Formato incorrecto.");
            }
        }while(!fecha.matches(formato_fecha));
    }

    public void introducirEmail() {

        String email;

        do {

            System.out.println("Introduce el email del cliente:");
            email = entrada.next();

            if (email.matches(formato_email)) {
                this.email = email;
            }else{
                System.out.println("ERROR: Formato incorrecto.");
            }
        }while(!email.matches(formato_email));
    }

    public void comprarVideojuego(Videojuego videojuego) {

        if (videojuego.getStock() <= 0) {
            System.out.println("Se han acabado todas las copias a la venta de " + videojuego.getTitulo());
        }else{
            System.out.println("El cliente " + nombre + " ha comprado " + videojuego.getTitulo());
            listaVideojuegos.add(videojuego);
            videojuego.setStock(videojuego.getStock() - 1);
        }
    }

    public void venderVideojuego(Videojuego videojuego) {

        for(Videojuego v : listaVideojuegos) {

            if(videojuego == v) {

                System.out.println("El cliente " + nombre + " ha vendido " + videojuego.getTitulo());
                listaVideojuegos.remove(videojuego);
                videojuego.setStock(videojuego.getStock() + 1);
                return;
            }
        }

        System.out.println("El cliente " + nombre + " no puede vender un videojuego que no tiene.");
    }

    public void mostrarVideojuegos() {

        System.out.println("Videojuegos comprados por " + nombre);

        for(Videojuego videojuego : listaVideojuegos) {

            System.out.println("- " + videojuego.getTitulo());
        }
    }

    @Override

    public String toString() {
        return "[ID = " + id + ", nombre = " + nombre + ", apellidos = " + apellidos + ", email = " + email + ", fecha de registro = " + fecha_registro + "]";
    }
}
