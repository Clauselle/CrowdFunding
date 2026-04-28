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
public class donProcessor {
	private int id;
	
	private double montant;
	
	private String dateDon;
	
	private String action="";
	
	public void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public void setMontant(double value) {
		this.montant = value;
	}
	
	public double getMontant() {
		return montant;
	}
	
	public void setDateDon(String value) {
		this.dateDon = value;
	}
	
	public String getDateDon() {
		return dateDon == null ? "" : dateDon;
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
				crowddon.don _don = crowddon.donDAO.loadDonByORMID(getId());
				if (_don!= null) {
					copyFromBean(_don);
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
				crowddon.don _don = crowddon.donDAO.createDon();
				copyToBean(_don);
				if (crowddon.donDAO.save(_don)) {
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
				crowddon.don _don= crowddon.donDAO.loadDonByORMID(getId());
				if (_don != null) {
					copyToBean(_don);
					if (crowddon.donDAO.save(_don)) {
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
				crowddon.don _don = crowddon.donDAO.loadDonByORMID(getId());
				if (_don != null && crowddon.donDAO.delete(_don)) {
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
	
	private void copyFromBean(crowddon.don _don) {
		setMontant(_don.getMontant());
		setDateDon(_don.getDateDon());
		setId(_don.getORMID());
	}
	
	private void copyToBean(crowddon.don _don) {
		_don.setMontant(getMontant());
		_don.setDateDon(getDateDon());
	}
	
}

