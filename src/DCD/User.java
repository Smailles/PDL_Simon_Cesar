package DCD;

/**
 * Représente un utilisateur du systèmeavec ses informations d'authentification.
 * Cette classe gère l'état de connexion etl'accès aux données du profil.
 */
public class User {
	
	private int idUser;
	private String email;
	private String mdp;
	
	
	/**
	 * Constructeur de la classe utilisateur
	 * @param idUser   Unique log
	 * @param email    E-mail.
	 * @param mdp      Password.
	 */
	public User(int idUser, String email, String mdp) {
		this.idUser = idUser;
		this.email = email;
		this.mdp = mdp;
	}
	
	
	/**
	 * Récupère l'adresse mail
	 * @return email sous la forme d'un string
	 */
	public String getEmail() {
		return email;
	}
	
	
	/**
	 * Récupère le mot de passe
	 * @return mdp sous la forme d'un string
	 */
	public String getMdp() {
		return mdp;
	}
	
	
	/**
	 * Récupère l'identifiant de la personne
	 * @return idUser sous la forme d'un entier
	 */
	public int getId() {
		return idUser;
	}
	
	
	/**
	 * Modifie le mot de passe de l'utilisateur
	 * @param mdp le nouveau mot de passe à définir
	 */
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}
	
	
	/**
	 * Permet à l'utilisateur de se connecter au système.
	 */
	public void seConnecter() {
		//Code pour se connecter
	}
	

	/**
	 *Permet à l'utilisateur de se connecter du système. 
	 */
	public void seDeconnecter() {
		//Code pour se déconnecter
	}
	
}
