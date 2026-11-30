package mispaquetes;

public class Cola {
    private int numero;
    private boolean disponibleConsumidor = false;//inicialmente cola vacia
    private boolean disponibleProductor = true;//inicialmente cola vacia

    public synchronized int get() {
    	  while (!disponibleConsumidor) { // !disponibleProductor
    	    try {
    	          wait();
    	    } catch (InterruptedException e) { }
    	  }
    	  //visualize valor
    	  disponibleConsumidor = false;
    	  disponibleProductor = true;
    	  notify();
    	  return numero;
    	}

    public synchronized void put(int valor) {
    	  while (!disponibleProductor){ //!disponibleConsumidor
    	    try {
    	          wait();
    	    } catch (InterruptedException e) { }
    	  }
    	  numero = valor;
    	  disponibleProductor = false;
    	  disponibleConsumidor = true;
    	  //visualiza valor
    	  notify();
    	}          
}
