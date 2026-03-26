package Actividad5Martinez;

public class libro {
	     String titulo;
	     String Autor;
	     int ISBN ;
	     int Ejemplares ;
	


          

	      public libro() {
			
		  }

		  protected libro(String titulo, String autor, int iSBN, int ejemplares) {
			super();
			this.titulo = titulo;
			this.Autor = autor;
			this.ISBN = iSBN;
			this.Ejemplares = ejemplares;
			
		}


		  public libro(libro p) {
		        this.titulo = p.titulo;
		        this.Autor = p.Autor;
		        this.ISBN = p.ISBN;
		        this.Ejemplares = p.Ejemplares;
		       
		    }






		  public String getTitulo() {
			  return titulo;
		  }






		  public void setTitulo(String titulo) {
			  this.titulo = titulo;
		  }






		  public String getAutor() {
			  return Autor;
		  }






		  public void setAutor(String autor) {
			  Autor = autor;
		  }






		  public int getISBN() {
			  return ISBN;
		  }






		  public void setISBN(int iSBN) {
			  ISBN = iSBN;
		  }






		  public int getEjemplares() {
			  return Ejemplares;
		  }

		  
		  public void setEjemplares(int ejemplares) {
			  Ejemplares = ejemplares;
		  }


		


		  public boolean prestamo() {
		        if (Ejemplares > 0) {
		            Ejemplares--;
		            return true;
		        }
		        return false;
		    }
		 
			  public void devolucion() {
			        Ejemplares++;
			    }

		  

		  @Override
		  public String toString() {
			return "libro [titulo=" + titulo + ", Autor=" + Autor + ", ISBN=" + ISBN + ", Ejemplares=" + Ejemplares + "]";
		  }

		  public void mostrarDatos() {
				System.out.println( toString()  );
			}

		
}
