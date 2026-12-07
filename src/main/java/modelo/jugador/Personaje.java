package modelo.jugador;

public abstract class Personaje {
    private String nombre;
    private int vidaActual;
    private static final int VIDA_MAXIMA = 100;
    private int nivel;

    protected Personaje( String nombre, int nivel){
        if(nivel <= 0){
            throw new IllegalArgumentException("El nivel debe ser mayor a 0");
        }
        this.nombre = nombre;
        this.nivel = nivel;
        vidaActual = VIDA_MAXIMA;
    }
    public boolean estaVivo(){
        return vidaActual >= 1;
    }

    public abstract int atacar();

    public String recibirDanio(Personaje v, int danio){
        if(estaVivo()){
            int vida = devolverVidaActual() - danio;
            establecerVidaActual(vida);
            return devolverNombre()+ ": recibi "+danio+"de daño de "+ v.devolverNombre();
        }
        throw new IllegalArgumentException(devolverNombre()+" esta muerto :(");
    }
    public String devolverNombre(){
        return nombre;
    }

    public int devolverVidaActual(){
        return vidaActual;
    }

    public void establecerVidaActual(int vida){
        if(vida < 0) vida = 0;
        if(vida > VIDA_MAXIMA) vida = VIDA_MAXIMA;
        vidaActual = vida;
    }
    public int devolverNivel(){
        return nivel;
    }
}
