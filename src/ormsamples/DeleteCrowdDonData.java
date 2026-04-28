/**
 * Licensee: 
 * License Type: Purchased
 */
package ormsamples;

import org.orm.*;
public class DeleteCrowdDonData {
	public void deleteTestData() throws PersistentException {
		PersistentTransaction t = crowddon.CrowdDonPersistentManager.instance().getSession().beginTransaction();
		try {
			crowddon.utilisateur lcrowddonutilisateur = crowddon.utilisateurDAO.loadUtilisateurByQuery(null, null);
			// Delete the persistent object
			crowddon.utilisateurDAO.delete(lcrowddonutilisateur);
			crowddon.projet lcrowddonprojet = crowddon.projetDAO.loadProjetByQuery(null, null);
			// Delete the persistent object
			crowddon.projetDAO.delete(lcrowddonprojet);
			crowddon.don lcrowddondon = crowddon.donDAO.loadDonByQuery(null, null);
			// Delete the persistent object
			crowddon.donDAO.delete(lcrowddondon);
			crowddon.categorie lcrowddoncategorie = crowddon.categorieDAO.loadCategorieByQuery(null, null);
			// Delete the persistent object
			crowddon.categorieDAO.delete(lcrowddoncategorie);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			DeleteCrowdDonData deleteCrowdDonData = new DeleteCrowdDonData();
			try {
				deleteCrowdDonData.deleteTestData();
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
