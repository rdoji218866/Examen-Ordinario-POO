package modelo.jugador.buenos;

public class Mago extends Vengador{
    private int cantidadMana;
    private int poderHechizo;

    public Mago(String nombre, int nivel, int cantidadMana, int poderHechizo){
        super(nombre, nivel);
        if(cantidadMana <= 0 || poderHechizo <=0){
            throw new IllegalArgumentException("La cantidad de mana y el poder del mago debe ser mayor a 1");
        }
        this.cantidadMana=cantidadMana;
        this.poderHechizo=poderHechizo;
    }

    public int atacar(){
        if(!estaVivo()){
            throw new IllegalStateException(devolverNombre()+" esta muerto:(");
        }
        if(cantidadMana < 10){
            return 0;
        }
        cantidadMana-=10;
        return 2* poderHechizo + devolverNivel() + devolverDanioBase();
    }
}
