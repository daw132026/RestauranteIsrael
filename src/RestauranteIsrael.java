
/**
 * La clase RestauranteIsrael gestion el stock y los comensales del restaurante de Israel.
 * 
 * @author Oscar Rubio	
 * @version 1.0
 */

public class RestauranteIsrael {
	private int patatas;
	private int calamares;
	private static RestauranteIsrael miRestaurante;
	
	/**
	 * Constructor para la clase RestauranteIsrael
	 * @param a representa el stock de patatas inicial
	 * @param b representa el stock de calamares inicial
	 */
	public RestauranteIsrael(int a, int b) {
		this.setPatatas(a);
		this.setCalamares(b);
	}

	/**
	 * Métodos por el que se calcula el número de raciones en funcion del stock de patatas existente
	 * @return Devuelve el número de raciones de patatas
	 */
	int cantP() {
		int a = this.getPatatas() * 3;
		return a;
	}

	/**
	 * Métodos por el que se calcula el número de raciones en funcion del stock de calamares existente
	 * @return Devuelve el número de raciones de calamares
	 */
	int cantC() {
		int ch = this.getCalamares() * 6;
		return ch;
	}

	/**
	 * Método por el que se añade al stock de calamares una cantidad de calamares
	 * @param c Cantidad de calamares que se añaden al stock
	 */
	public void addCalamares(int c) {
		this.setCalamares(this.getCalamares() + c);
	}

	/**
	 * Método por el que se añade al stock de patatas una cantidad de patatas
	 * @param d Cantidad de patatas que se añaden al stock
	 */
	public void addPatatas(int d) {
		this.setPatatas(this.getPatatas() + d);
	}

	/**
	 * 
	 * @hidden
	 */
	public static void main(String[] args) {
		miRestaurante = new RestauranteIsrael(50, 60);
		System.out.println("Cantidad de calamares: " + miRestaurante.getCalamares());
		System.out.println("Cantidad de patatas: " + miRestaurante.getPatatas());
		calculaComensales(miRestaurante);
		miRestaurante.addCalamares(1);
		miRestaurante.addPatatas(80);
		System.out.println("\nPedido Recibido!! Stock actual: ");
		System.out.println(miRestaurante.getPatatas() + " patatas.\n" + miRestaurante.getCalamares() + " calamares");
		calculaComensales(miRestaurante);
	}

	/**
	 * Método que calcula el numero de comensales en función de las raciones disponibles existentes, mostrando por pantalla el resultado
	 * @param r1 Representa el restaurante del que se desea conocer el número de comensales que puede antender
	 */
	private static void calculaComensales(RestauranteIsrael r1) {
		if (r1.cantP() <= r1.cantC()) {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantP() + " personas con raciones de patatas máximo");
		} else {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantC() + " personas con raciones de calamares máximo");
		}
	}

	/**
	 * Método que nos devuelve la cantidad de calamares disponibles en el stock del restaurate
	 * @return Devuelve la cantidad de calamares disponibles en el stock del restaurate, en forma de número entero
	 */
	public int getCalamares() {
		return calamares;
	}

	/**
	 * Método que se utiliza para introducir la cantidad de stock de calamares que tenemos en el restaurante
	 * @param calamares Cantidad de stock disponible de calamares del restaurante
	 */
	public void setCalamares(int calamares) {
		this.calamares = calamares;
	}

	/**
	 * Método que nos devuelve la cantidad de patatas disponibles en el stock del restaurate
	 * @return Devuelve la cantidad de patatas disponibles en el stock del restaurate, en forma de número entero
	 */
	public int getPatatas() {
		return patatas;
	}

	/**
	 * Método que se utiliza para introducir la cantidad de stock de patatas que tenemos en el restaurante
	 * @param patatas Cantidad de stock disponible de patatas del restaurante
	 */
	public void setPatatas(int patatas) {
		this.patatas = patatas;
	}
}