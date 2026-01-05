package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Partido {
	
	  private LocalDate fecha;
	    private int puntos;
	    private int tirosLanzados;
	    private int tirosAnotados;
	   
		public Partido(LocalDate fecha, int puntos, int tirosLanzados, int tirosAnotados) {
			super();
			this.fecha = fecha;
			this.puntos = puntos;
			this.tirosLanzados = tirosLanzados;
			this.tirosAnotados = tirosAnotados;
			
		}
		public LocalDate getFecha() {
			return fecha;
		}
		public void setFecha(LocalDate fecha) {
			this.fecha = fecha;
		}
		public int getPuntos() {
			return puntos;
		}
		public void setPuntos(int puntos) {
			this.puntos = puntos;
		}
		public int getTirosLanzados() {
			return tirosLanzados;
		}
		public void setTirosLanzados(int tirosLanzados) {
			this.tirosLanzados = tirosLanzados;
		}
		public int getTirosAnotados() {
			return tirosAnotados;
		}
		public void setTirosAnotados(int tirosAnotados) {
			this.tirosAnotados = tirosAnotados;
		}
		@Override
		public String toString() {
			return "Partido [fecha=" + fecha + ", puntos=" + puntos + ", tirosLanzados=" + tirosLanzados
					+ ", tirosAnotados=" + tirosAnotados + "]";
		}

		
	  


}
