/**
 * Licensee: 
 * License Type: Purchased
 */
package ormsamples;

import org.orm.*;
public class ListCrowdDonData {
	private static final int ROW_COUNT = 100;
	
	public void listTestData() throws PersistentException {
		System.out.println("Listing utilisateur...");
		crowddon.utilisateur[] crowddonutilisateurs = crowddon.utilisateurDAO.listUtilisateurByQuery(null, null);
		int length = Math.min(crowddonutilisateurs.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(crowddonutilisateurs[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing projet...");
		crowddon.projet[] crowddonprojets = crowddon.projetDAO.listProjetByQuery(null, null);
		length = Math.min(crowddonprojets.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(crowddonprojets[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing don...");
		crowddon.don[] crowddondons = crowddon.donDAO.listDonByQuery(null, null);
		length = Math.min(crowddondons.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(crowddondons[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing categorie...");
		crowddon.categorie[] crowddoncategories = crowddon.categorieDAO.listCategorieByQuery(null, null);
		length = Math.min(crowddoncategories.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(crowddoncategories[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
	}
	
	public static void main(String[] args) {
		try {
			ListCrowdDonData listCrowdDonData = new ListCrowdDonData();
			try {
				listCrowdDonData.listTestData();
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
