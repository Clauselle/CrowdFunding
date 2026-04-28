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
public class projetProcessor {
	private int id;
	
	private String titre;
	
	private String description;
	
	private double montantCible;
	
	private String dateDebut;
	
	private String dateFin;
	
	private String statut;
	
	private String action="";
	
	public void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public void setTitre(String value) {
		this.titre = value;
	}
	
	public String getTitre() {
		return titre == null ? "" : titre;
	}
	
	public void setDescription(String value) {
		this.description = value;
	}
	
	public String getDescription() {
		return description == null ? "" : description;
	}
	
	public void setMontantCible(double value) {
		this.montantCible = value;
	}
	
	public double getMontantCible() {
		return montantCible;
	}
	
	public void setDateDebut(String value) {
		this.dateDebut = value;
	}
	
	public String getDateDebut() {
		return dateDebut == null ? "" : dateDebut;
	}
	
	public void setDateFin(String value) {
		this.dateFin = value;
	}
	
	public String getDateFin() {
		return dateFin == null ? "" : dateFin;
	}
	
	public void setStatut(String value) {
		this.statut = value;
	}
	
	public String getStatut() {
		return statut == null ? "" : statut;
	}
	
	public String getAction() {
		return action;
	}
	
	public void setAction(String action) {
		this.action = action;
	}
	
	private int categorie_categorieid;
	
	public void setCategorie_categorieid(int value) {
		this.categorie_categorieid = value;
	}
	
	public int getCategorie_categorieid() {
		return categorie_categorieid;
	}
	
	public String process() {
		String result = "Unexcepted result";
		if (action.equals("search")) {
			try {
				crowddon.projet _projet = crowddon.projetDAO.loadProjetByORMID(getId());
				if (_projet!= null) {
					copyFromBean(_projet);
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
				crowddon.projet _projet = crowddon.projetDAO.createProjet();
				copyToBean(_projet);
				if (crowddon.projetDAO.save(_projet)) {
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
				crowddon.projet _projet= crowddon.projetDAO.loadProjetByORMID(getId());
				if (_projet != null) {
					copyToBean(_projet);
					if (crowddon.projetDAO.save(_projet)) {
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
				crowddon.projet _projet = crowddon.projetDAO.loadProjetByORMID(getId());
				if (_projet != null && crowddon.projetDAO.delete(_projet)) {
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
	
	private void copyFromBean(crowddon.projet _projet) {
		setTitre(_projet.getTitre());
		setDescription(_projet.getDescription());
		setMontantCible(_projet.getMontantCible());
		setDateDebut(_projet.getDateDebut());
		setDateFin(_projet.getDateFin());
		setStatut(_projet.getStatut());
		setId(_projet.getORMID());
		
		{
			crowddon.categorie _categorie = _projet.getCategorie();
			if (_categorie != null) {
				setCategorie_categorieid(_categorie.getORMID());
			}
		}
		
	}
	
	private void copyToBean(crowddon.projet _projet) {
		_projet.setTitre(getTitre());
		_projet.setDescription(getDescription());
		_projet.setMontantCible(getMontantCible());
		_projet.setDateDebut(getDateDebut());
		_projet.setDateFin(getDateFin());
		_projet.setStatut(getStatut());
		try  {
			crowddon.categorie _categorie = crowddon.categorieDAO.loadCategorieByORMID(getCategorie_categorieid());
			_projet.setCategorie(_categorie);
		}
		catch (PersistentException e) {
		}
		
	}
	
}

