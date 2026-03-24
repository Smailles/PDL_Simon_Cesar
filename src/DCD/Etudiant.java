package DCD;

/**
 * Représente un étudiant, hérite de l'utilisateur
 */
public class Etudiant extends User{
	
	private String niveauEtude;
	
	/**
	 * Constructeur de la classe Etudiant
	 * @param idUser
	 * @param email
	 * @param mdp
	 * @param niveauEtude
	 */
	public Etudiant(int idUser, String email, String mdp, String niveauEtude) {
		super(idUser, email, mdp);
		this.niveauEtude = niveauEtude;
	}
	
	
	/**
	 * Récupère le 
	 * @return niveau d'étude
	 */
	public String getNiveauEtude() {
		return niveauEtude;
	}
	
	
	/**
	 * Modifie le niveau de l'étudiant
	 * @param nivEtude
	 */
	public void setNiveau(String nivEtude) {
		this.niveauEtude = niveauEtude;
	}
	
	
	/**
	 * Création d'une liste pour connaître le choix des étudiants
	 * @param listeDom
	 */
	public void saisirChoix(List<Dominante> listeDom) {
		// -------Code à remplir-------
	}
	
	
	/**
	 * Modifie la liste des choix des dominantes de l'étudiant
	 * @param listeDom
	 */
	public void modifierChoix(List<Dominante> listeDom) {
		// -------Code à remplir-------
	}
	
	/**
	 * Permet de voir ce l'inscription de l'étudiant
	 * @param listeInsc
	 */
	public void consulterInscription(List<Inscription> listeInsc) {
		// -------Code à remplir-------
	}

}
