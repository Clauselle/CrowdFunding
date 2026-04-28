/**
 * Licensee: 
 * License Type: Purchased
 */
package ormsamples;

import org.orm.*;
public class CreateCrowdDonData {
	public void createTestData() throws PersistentException {
		PersistentTransaction t = crowddon.CrowdDonPersistentManager.instance().getSession().beginTransaction();
		try {
			crowddon.utilisateur lcrowddonutilisateur = crowddon.utilisateurDAO.createUtilisateur();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : dons, projets
			crowddon.utilisateurDAO.save(lcrowddonutilisateur);
			crowddon.projet lcrowddonprojet = crowddon.projetDAO.createProjet();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : dons, montantCible, categorie
			crowddon.projetDAO.save(lcrowddonprojet);
			crowddon.don lcrowddondon = crowddon.donDAO.createDon();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : montant
			crowddon.donDAO.save(lcrowddondon);
			crowddon.categorie lcrowddoncategorie = crowddon.categorieDAO.createCategorie();
			// Initialize the properties of the persistent object here
			crowddon.categorieDAO.save(lcrowddoncategorie);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			CreateCrowdDonData createCrowdDonData = new CreateCrowdDonData();
			try {
				createCrowdDonData.createTestData();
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
