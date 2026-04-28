/**
 * "Visual Paradigm: DO NOT MODIFY THIS FILE!"
 * 
 * This is an automatic generated file. It will be regenerated every time 
 * you generate persistence class.
 * 
 * Modifying its content may cause the program not work, or your work may lost.
 */

/**
 * Licensee: 
 * License Type: Purchased
 */
package crowddon;

import org.orm.PersistentException;
public class utilisateurProcessor {
	private int id;
	
	private String nom;
	
	private String email;
	
	private String motDePasse;
	
	private String role;
	
	private String action="";
	
	public void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public void setNom(String value) {
		this.nom = value;
	}
	
	public String getNom() {
		return nom == null ? "" : nom;
	}
	
	public void setEmail(String value) {
		this.email = value;
	}
	
	public String getEmail() {
		return email == null ? "" : email;
	}
	
	public void setMotDePasse(String value) {
		this.motDePasse = value;
	}
	
	public String getMotDePasse() {
		return motDePasse == null ? "" : motDePasse;
	}
	
	public void setRole(String value) {
		this.role = value;
	}
	
	public String getRole() {
		return role == null ? "" : role;
	}
	
	public String getAction() {
		return action;
	}
	
	public void setAction(String action) {
		this.action = action;
	}
	
	public String process() {
		String result = "Unexcepted result";
		if (action.equals("search")) {
			try {
				crowddon.utilisateur _utilisateur = crowddon.utilisateurDAO.loadUtilisateurByORMID(getId());
				if (_utilisateur!= null) {
					copyFromBean(_utilisateur);
					result = "Search success";
				}
				else {
					result = "Search failed";
				}
			}
			catch (PersistentException e) {
				result = "Search error: " + e.toString();
			}
		}
		else if(action.equals("insert"))  {
			try {
				crowddon.utilisateur _utilisateur = crowddon.utilisateurDAO.createUtilisateur();
				copyToBean(_utilisateur);
				if (crowddon.utilisateurDAO.save(_utilisateur)) {
					result = "Insert success";
				}
				else {
					result = "Insert failed";
				}
			}
			catch (Exception e) {
				result = "Insert error: " + e.toString();
			}
		}
		else if (action.equals("update")) {
			try {
				crowddon.utilisateur _utilisateur= crowddon.utilisateurDAO.loadUtilisateurByORMID(getId());
				if (_utilisateur != null) {
					copyToBean(_utilisateur);
					if (crowddon.utilisateurDAO.save(_utilisateur)) {
						result = "Update success";
					}
					 else {
						result = "Update failed";
					}
				}
				 else  {
					result = "Update failed";
				}
				
			}
			catch (PersistentException e) {
				result = "Update error: " + e.toString();
			}
		}
		else if (action.equals("delete")) {
			try {
				crowddon.utilisateur _utilisateur = crowddon.utilisateurDAO.loadUtilisateurByORMID(getId());
				if (_utilisateur != null && crowddon.utilisateurDAO.delete(_utilisateur)) {
					result = "Delete success";
				}
				else {
					result = "Delete failed";
				}
			}
			catch (PersistentException e)  {
				result = "Delete error: " + e.toString();
			}
		}
		else if (action.equals("")) {
			result = "";
		}
		action = "";
		return result;
	}
	
	private void copyFromBean(crowddon.utilisateur _utilisateur) {
		setNom(_utilisateur.getNom());
		setEmail(_utilisateur.getEmail());
		setMotDePasse(_utilisateur.getMotDePasse());
		setRole(_utilisateur.getRole());
		setId(_utilisateur.getORMID());
	}
	
	private void copyToBean(crowddon.utilisateur _utilisateur) {
		_utilisateur.setNom(getNom());
		_utilisateur.setEmail(getEmail());
		_utilisateur.setMotDePasse(getMotDePasse());
		_utilisateur.setRole(getRole());
	}
	
}

