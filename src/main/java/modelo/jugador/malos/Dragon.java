package modelo.jugador.malos;

public class Dragon extends Enemigo{
    private static final int PODER_LLAMA_DRAGOM = 30;
    public Dragon(String nombre, int nivel){
        super(nombre, nivel);
    }
    @Override
    public int atacar(){
        if(!estaVivo()){
            throw new IllegalStateException(devolverNombre()+" esta muerto:(");
        }
        return PODER_LLAMA_DRAGOM;
    }
}
