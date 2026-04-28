/**
 * Licensee: 
 * License Type: Purchased
 */
package ormsamples;

import org.orm.*;
public class RetrieveAndUpdateCrowdDonData {
	public void retrieveAndUpdateTestData() throws PersistentException {
		PersistentTransaction t = crowddon.CrowdDonPersistentManager.instance().getSession().beginTransaction();
		try {
			crowddon.utilisateur lcrowddonutilisateur = crowddon.utilisateurDAO.loadUtilisateurByQuery(null, null);
			// Update the properties of the persistent object
			crowddon.utilisateurDAO.save(lcrowddonutilisateur);
			crowddon.projet lcrowddonprojet = crowddon.projetDAO.loadProjetByQuery(null, null);
			// Update the properties of the persistent object
			crowddon.projetDAO.save(lcrowddonprojet);
			crowddon.don lcrowddondon = crowddon.donDAO.loadDonByQuery(null, null);
			// Update the properties of the persistent object
			crowddon.donDAO.save(lcrowddondon);
			crowddon.categorie lcrowddoncategorie = crowddon.categorieDAO.loadCategorieByQuery(null, null);
			// Update the properties of the persistent object
			crowddon.categorieDAO.save(lcrowddoncategorie);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			RetrieveAndUpdateCrowdDonData retrieveAndUpdateCrowdDonData = new RetrieveAndUpdateCrowdDonData();
			try {
				retrieveAndUpdateCrowdDonData.retrieveAndUpdateTestData();
			}
			finally {
				crowddon.CrowdDonPersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
