package DCD;

/**
 * aaaaaaa
 */
public class Campagne {
	
	private int idCampagne;
	private String dateDebut;
	private String dateFin;
	private int nbreChoixMax;
	
	
	/**
	 * Cobstructeur de campagne
	 * @param idCampagne     Identifiant de la campagne
	 * @param dateDebut      date de début de la campagne
	 * @param dateFin		 date de fin de la campagne
	 * @param nbreChoixMax  Nombre de choix maximum qu'un élève peut faire
	 */
	public Campagne(int idCampagne, String dateDebut, String dateFin, int nbreChoixMax) {
		this.idCampagne = idCampagne;
		this.dateDebut = dateDebut;
		this.dateFin = dateFin;
		this.nbreChoixMax = nbreChoixMax;
	}
	
	
	/**
	 * Récupère l'ID de la campagne
	 * @return idCampagne sous la forme dun entier
	 */
	public int getIdCampagne() {
		return idCampagne;
	}
	
	
	/**
	 * Récupère la date de début de la campagne
	 * @return dateDebut sous la forme d'une chaîne de caractère
	 */
	public String getDateDebut() {
		return dateDebut;
	}
	
	
	/**
	 * Récupère la date de fin de la campagne
	 * @return dateFin sous la forme d'une chaîne de caractère
	 */
	public String getDateFin() {
		return dateFin;
	}
	
	
	/**
	 * Récupère le nombre de choix maximum qu'un élève peut avoir
	 * @return idCampagne sous la forme dun entier
	 */
	public int getNombreMaxChoix(){
		return nbreChoixMax;
	}
	
	
	/**
	 * ?????????
	 * @param idCampagne
	 */
	public void setIdCampagne(int idCampagne) {
		this.idCampagne = idCampagne;
	}
	
	
	/**
	 * Choix du début de la campagne
	 * @param dateDebut sous la forme d'une chaîne de caractère
	 */
	public void setDateDebut(String dateDebut) {
		this.dateDebut = dateDebut;
	}
	
	
	/**
	 * Choix de la fin de la campagne
	 * @param dateFin sous la forme d'une chaîne de caractère
	 */
	public void setDateFin(String dateFin) {
		this.dateFin = dateFin;
	}
	
	
	/**
	 * Choix du nombre maximum de choix qu'un élève peut faire
	 * @param nbrChoixMax sous la forme d'un entier
	 */
	public void setNombreMaxChoix(int nbrChoixMax) {
		this.nbreChoixMax = nbrChoixMax;
	}
	
	
	/**
	 * ???????????
	 */
	public void ouvrir() {
		//Ouverture d'une campagne
	}
	
	
	/**
	 * ???????????
	 */
	public void fermer() {
		//fermeture d'une campagne
	}
	
}
