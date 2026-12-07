package modelo.arsenal;

import modelo.jugador.buenos.Vengador;

public class Pocion extends Objeto{
    private int vidaAOtorgar;
    public Pocion(int peso, int vidaAOtorgar){
        super(peso);
        if(vidaAOtorgar <= 0){
            throw new IllegalArgumentException("La vida a otorgar debe ser mayor a 0");
        }
        this.vidaAOtorgar = vidaAOtorgar;
    }

    public String mostrarMensaje(){
        return "Una pocion para otorgar "+ vidaAOtorgar+" de vida";
    }


    @Override
    public String usar(Vengador el){
        if(el.devolverVidaActual() == 100){
            return el.devolverNombre()+ "intento tomar una pocion con la vida al 100 XD";
        }else{
            int vidaSig = el.devolverVidaActual() + vidaAOtorgar;
            el.establecerVidaActual(vidaSig);
            el.accederInventario().soltarObjeto(this);
            return "Pocion utilizada. "+ el.devolverNombre()+" tiene ahora "+ el.devolverVidaActual()+" de vida";
        }
    }
}
