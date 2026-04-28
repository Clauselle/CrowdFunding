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

import org.orm.*;
import org.hibernate.Query;
import org.hibernate.LockMode;
import java.util.List;

public class utilisateurDAO {
	public static utilisateur loadUtilisateurByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadUtilisateurByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur getUtilisateurByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getUtilisateurByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadUtilisateurByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur getUtilisateurByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getUtilisateurByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (utilisateur) session.load(crowddon.utilisateur.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur getUtilisateurByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (utilisateur) session.get(crowddon.utilisateur.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (utilisateur) session.load(crowddon.utilisateur.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur getUtilisateurByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (utilisateur) session.get(crowddon.utilisateur.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUtilisateur(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryUtilisateur(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUtilisateur(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryUtilisateur(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur[] listUtilisateurByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listUtilisateurByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur[] listUtilisateurByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listUtilisateurByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUtilisateur(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.utilisateur as utilisateur");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUtilisateur(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.utilisateur as utilisateur");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("utilisateur", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur[] listUtilisateurByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryUtilisateur(session, condition, orderBy);
			return (utilisateur[]) list.toArray(new utilisateur[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur[] listUtilisateurByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryUtilisateur(session, condition, orderBy, lockMode);
			return (utilisateur[]) list.toArray(new utilisateur[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadUtilisateurByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadUtilisateurByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur loadUtilisateurByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		utilisateur[] utilisateurs = listUtilisateurByQuery(session, condition, orderBy);
		if (utilisateurs != null && utilisateurs.length > 0)
			return utilisateurs[0];
		else
			return null;
	}
	
	public static utilisateur loadUtilisateurByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		utilisateur[] utilisateurs = listUtilisateurByQuery(session, condition, orderBy, lockMode);
		if (utilisateurs != null && utilisateurs.length > 0)
			return utilisateurs[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateUtilisateurByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateUtilisateurByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateUtilisateurByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateUtilisateurByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateUtilisateurByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.utilisateur as utilisateur");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateUtilisateurByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.utilisateur as utilisateur");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("utilisateur", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static utilisateur createUtilisateur() {
		return new crowddon.utilisateur();
	}
	
	public static boolean save(crowddon.utilisateur lutilisateur) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().saveObject(lutilisateur);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(crowddon.utilisateur lutilisateur) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().deleteObject(lutilisateur);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean refresh(crowddon.utilisateur lutilisateur) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().refresh(lutilisateur);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(crowddon.utilisateur lutilisateur) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().evict(lutilisateur);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
}
