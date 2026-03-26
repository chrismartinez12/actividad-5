package Actividad5Martinez;

public class main {

	public static void main(String[] args) {
		
		// Pedido original
				libro cliente1 = new libro("MATADERO", "Miguel",231712438,1);

				System.out.println("=== PEDIDO 1 ===");
				
				System.out.println("libro que quiere el cliente: ");
				 cliente1.mostrarDatos();
		        if (cliente1.prestamo()) {
		            System.out.println("Cliente se lleva 1 libro");
		            cliente1.mostrarDatos();

		            System.out.println("Cliente devuelve el libro");
		            cliente1.devolucion();
		            cliente1.mostrarDatos();
		        } else {
		            System.out.println("No hay ejemplares disponibles");
		        }
				
				System.out.println("---------------------");
					
				libro cliente2 = new libro(cliente1);
				System.out.println("=== PEDIDO 2 ===");
				cliente2.setTitulo("MELLI Y CHRIS");
				cliente2.setAutor("diego");
				cliente2.setISBN(235232214);
				cliente2.setEjemplares(16);
				System.out.println("libro que quiere el cliente: ");
				 cliente2.mostrarDatos();
				
				 if (cliente2.prestamo()) {
			            System.out.println("vuelve otra vez el mismo cliente y se lleva 2 libros distintos");
			            cliente2.prestamo();
			            cliente2.mostrarDatos();

			            System.out.println("el mismo cliente tiempo despues devuelve el otro libro:");
			            cliente2.devolucion();
			            cliente2.mostrarDatos();
			        } else {
			            System.out.println("No hay ejemplares disponibles");
			        }
				
				System.out.println("---------------------");
				
				libro cliente3 = new libro();
				System.out.println("=== PEDIDO 3 ===");
				cliente3.setTitulo("LA MANCHA");
				cliente3.setAutor("mayta");
				cliente3.setISBN(1232232214);
				cliente3.setEjemplares(10);
				
				System.out.println("libro que quiere el cliente: ");
				 cliente3.mostrarDatos();
				
				 if (cliente3.prestamo()) {
			            System.out.println("otro cliente viene y se lleva un libro distintos");
			            
			            cliente3.mostrarDatos();

			            System.out.println("el mismo cliente tiempo despues devuelve el otro libro:");
			            cliente3.devolucion();
			            cliente3.mostrarDatos();
			        } else {
			            System.out.println("No hay ejemplares disponibles");
			        }
				
				System.out.println("---------------------");
				
				libro cliente4 = new libro(cliente3);
				System.out.println("=== PEDIDO 4 ===");
				cliente4.setTitulo("LOS LOCOS DEL C++");
				cliente4.setAutor("ALE");
				cliente4.setISBN(235678214);
				cliente4.setEjemplares(46);
				
				System.out.println("libro que quiere el cliente: ");
				 cliente4.mostrarDatos();
				
				if (cliente4.prestamo()) {
		            System.out.println("vuelve otra vez el mismo cliente y se lleva un libro distinto");
		        
		            cliente4.mostrarDatos();

		            System.out.println("Cliente devuelve el libro:");
		            cliente4.devolucion();
		            cliente4.mostrarDatos();
		        } else {
		            System.out.println("No hay ejemplares disponibles");
		        }
				
				System.out.println("---------------------");
				
				libro cliente5 = new libro();
				System.out.println("=== PEDIDO 3 ===");
				cliente5.setTitulo("EL ULTIMO LIBRO");
				cliente5.setAutor("messi");
				cliente5.setISBN(1968732214);
				cliente5.setEjemplares(54);
				
				System.out.println("libro que quiere el cliente: ");
				 cliente5.mostrarDatos();
				
				if (cliente5.prestamo()) {
		            System.out.println("otro cliente viene y se lleva un libro distintos");
		            cliente5.mostrarDatos();

		            System.out.println("Cliente devuelve el libro tiempo despues:");
		            cliente5.devolucion();
		            cliente5.mostrarDatos();
		        } else {
		            System.out.println("No hay ejemplares disponibles");
		        }
				
				System.out.println("---------------------");
				
				System.out.println("todo lo que quedo de los libros que compraron:");
				cliente1.mostrarDatos();
				cliente2.mostrarDatos();
				cliente3.mostrarDatos();
				cliente4.mostrarDatos();
				cliente5.mostrarDatos();
			   
				
	}

}
