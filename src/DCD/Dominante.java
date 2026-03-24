package DCD;

/**
 * 
 */
public class Dominante {
	
	private int idDom;
	private String nomDom;
	private String descriptionDom;
	
	
	/**
	 * Constructeur d'une dominante
	 * @param idDom            ID de la dominante
	 * @param nomDom           Nom de la dominante
	 * @param descriptionDom   Description de la dominante
	 */
	public Dominante(int idDom, String nomDom, String descriptionDom) {
		this.idDom = idDom;
		this.nomDom = nomDom;
		this.descriptionDom = descriptionDom;
	}
	
	
	/**
	 * Récupère l'ID de la dominante 
	 * @return idDom sous la forme d'un entier
	 */
	public int getIdDom() {
		return idDom;
	}
	
	
	/**
	 * Récupère le nom de la dominante
	 * @return nomDom sous la forme d'une chaîne de caractère
	 */
	public String getNomDom() {
		return nomDom;
	}
	
	
	/**
	 * Récupère la description de la dominante
	 * @return descriptionDom sous la forme d'une chaîne de caractère
	 */
	public String getDescriptionDom() {
		return descriptionDom;
	}

}