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

public class projetDAO {
	public static projet loadProjetByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadProjetByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet getProjetByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getProjetByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadProjetByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet getProjetByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getProjetByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (projet) session.load(crowddon.projet.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet getProjetByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (projet) session.get(crowddon.projet.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (projet) session.load(crowddon.projet.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet getProjetByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (projet) session.get(crowddon.projet.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryProjet(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryProjet(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryProjet(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryProjet(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet[] listProjetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listProjetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet[] listProjetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listProjetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryProjet(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.projet as projet");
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
	
	public static List queryProjet(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.projet as projet");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("projet", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet[] listProjetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryProjet(session, condition, orderBy);
			return (projet[]) list.toArray(new projet[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet[] listProjetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryProjet(session, condition, orderBy, lockMode);
			return (projet[]) list.toArray(new projet[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadProjetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadProjetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet loadProjetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		projet[] projets = listProjetByQuery(session, condition, orderBy);
		if (projets != null && projets.length > 0)
			return projets[0];
		else
			return null;
	}
	
	public static projet loadProjetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		projet[] projets = listProjetByQuery(session, condition, orderBy, lockMode);
		if (projets != null && projets.length > 0)
			return projets[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateProjetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateProjetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateProjetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateProjetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateProjetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.projet as projet");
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
	
	public static java.util.Iterator iterateProjetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.projet as projet");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("projet", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static projet createProjet() {
		return new crowddon.projet();
	}
	
	public static boolean save(crowddon.projet lprojet) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().saveObject(lprojet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(crowddon.projet lprojet) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().deleteObject(lprojet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean refresh(crowddon.projet lprojet) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().refresh(lprojet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(crowddon.projet lprojet) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().evict(lprojet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
}
