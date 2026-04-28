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
public class categorieProcessor {
	private int id;
	
	private String nomCategorie;
	
	private String action="";
	
	public void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public void setNomCategorie(String value) {
		this.nomCategorie = value;
	}
	
	public String getNomCategorie() {
		return nomCategorie == null ? "" : nomCategorie;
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
				crowddon.categorie _categorie = crowddon.categorieDAO.loadCategorieByORMID(getId());
				if (_categorie!= null) {
					copyFromBean(_categorie);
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
				crowddon.categorie _categorie = crowddon.categorieDAO.createCategorie();
				copyToBean(_categorie);
				if (crowddon.categorieDAO.save(_categorie)) {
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
				crowddon.categorie _categorie= crowddon.categorieDAO.loadCategorieByORMID(getId());
				if (_categorie != null) {
					copyToBean(_categorie);
					if (crowddon.categorieDAO.save(_categorie)) {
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
				crowddon.categorie _categorie = crowddon.categorieDAO.loadCategorieByORMID(getId());
				if (_categorie != null && crowddon.categorieDAO.delete(_categorie)) {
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
	
	private void copyFromBean(crowddon.categorie _categorie) {
		setNomCategorie(_categorie.getNomCategorie());
		setId(_categorie.getORMID());
	}
	
	private void copyToBean(crowddon.categorie _categorie) {
		_categorie.setNomCategorie(getNomCategorie());
	}
	
}

