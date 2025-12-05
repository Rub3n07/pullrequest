import java.util.Scanner;

public class Personaje {
     
 private String nom;
 private int dinero;
 public Personaje(String nom, int dinero) {
 this.nom = nom;
 this.dinero = dinero;
 

 }
 public void mostrarInfo() {
 System.out.println(nom + " tiene " + dinero + "$.");
 }
 public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
 System.out.println("Introduce el nombre de tu personaje ");
 String nom = scanner.nextLine();
 Personaje jugador = new Personaje(nom, 500);
 jugador.mostrarInfo();
 }
}