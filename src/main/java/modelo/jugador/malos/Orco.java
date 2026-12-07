package modelo.jugador.malos;

public class Orco extends Enemigo{
    private static final int PODER_GOLPE_ORCO = 10;
    public Orco(String nombre, int nivel){
        super(nombre, nivel);
    }
    @Override
    public int atacar(){
        if(!estaVivo()){
            throw new IllegalStateException(devolverNombre()+" esta muerto:(");
        }
        return PODER_GOLPE_ORCO;
    }
}
