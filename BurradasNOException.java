
public class BurradasNOException extends Exception {

	public BurradasNOException(String palabraProhibida) {
		super("Error no se permite lenguaje obsceno. Se detecto la palabra: " +palabraProhibida);
	}

}
