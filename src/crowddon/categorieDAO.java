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

public class categorieDAO {
	public static categorie loadCategorieByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadCategorieByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie getCategorieByORMID(int id) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getCategorieByORMID(session, id);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadCategorieByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie getCategorieByORMID(int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return getCategorieByORMID(session, id, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (categorie) session.load(crowddon.categorie.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie getCategorieByORMID(PersistentSession session, int id) throws PersistentException {
		try {
			return (categorie) session.get(crowddon.categorie.class, Integer.valueOf(id));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (categorie) session.load(crowddon.categorie.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie getCategorieByORMID(PersistentSession session, int id, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (categorie) session.get(crowddon.categorie.class, Integer.valueOf(id), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryCategorie(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryCategorie(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryCategorie(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return queryCategorie(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie[] listCategorieByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listCategorieByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie[] listCategorieByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return listCategorieByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryCategorie(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.categorie as categorie");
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
	
	public static List queryCategorie(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.categorie as categorie");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("categorie", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie[] listCategorieByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryCategorie(session, condition, orderBy);
			return (categorie[]) list.toArray(new categorie[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie[] listCategorieByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryCategorie(session, condition, orderBy, lockMode);
			return (categorie[]) list.toArray(new categorie[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadCategorieByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return loadCategorieByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie loadCategorieByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		categorie[] categories = listCategorieByQuery(session, condition, orderBy);
		if (categories != null && categories.length > 0)
			return categories[0];
		else
			return null;
	}
	
	public static categorie loadCategorieByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		categorie[] categories = listCategorieByQuery(session, condition, orderBy, lockMode);
		if (categories != null && categories.length > 0)
			return categories[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateCategorieByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateCategorieByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateCategorieByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = CrowdDonPersistentManager.instance().getSession();
			return iterateCategorieByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateCategorieByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.categorie as categorie");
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
	
	public static java.util.Iterator iterateCategorieByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From crowddon.categorie as categorie");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("categorie", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static categorie createCategorie() {
		return new crowddon.categorie();
	}
	
	public static boolean save(crowddon.categorie lcategorie) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().saveObject(lcategorie);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(crowddon.categorie lcategorie) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().deleteObject(lcategorie);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean refresh(crowddon.categorie lcategorie) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().refresh(lcategorie);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(crowddon.categorie lcategorie) throws PersistentException {
		try {
			CrowdDonPersistentManager.instance().getSession().evict(lcategorie);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
}
