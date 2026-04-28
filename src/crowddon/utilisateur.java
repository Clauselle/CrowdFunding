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

import java.io.Serializable;
import javax.persistence.*;
@Entity
@org.hibernate.annotations.Proxy(lazy=false)
@Table(name="utilisateur")
public class utilisateur implements Serializable {
	public utilisateur() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_UTILISATEUR_PROJETS) {
			return ORM_projets;
		}
		else if (key == ORMConstants.KEY_UTILISATEUR_DONS) {
			return ORM_dons;
		}
		
		return null;
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	@Column(name="ID", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="CROWDDON_UTILISATEUR_ID_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="CROWDDON_UTILISATEUR_ID_GENERATOR", strategy="native")	
	private int id;
	
	@Column(name="Nom", nullable=true, length=255)	
	private String nom;
	
	@Column(name="Email", nullable=true, length=255)	
	private String email;
	
	@Column(name="MotDePasse", nullable=true, length=255)	
	private String motDePasse;
	
	@Column(name="Role", nullable=true, length=255)	
	private String role;
	
	@OneToMany(targetEntity=crowddon.projet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns({ @JoinColumn(name="utilisateurID", nullable=false) })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_projets = new java.util.HashSet();
	
	@OneToMany(targetEntity=crowddon.don.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns({ @JoinColumn(name="utilisateurID", nullable=false) })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_dons = new java.util.HashSet();
	
	private void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public int getORMID() {
		return getId();
	}
	
	public void setNom(String value) {
		this.nom = value;
	}
	
	public String getNom() {
		return nom;
	}
	
	public void setEmail(String value) {
		this.email = value;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setMotDePasse(String value) {
		this.motDePasse = value;
	}
	
	public String getMotDePasse() {
		return motDePasse;
	}
	
	public void setRole(String value) {
		this.role = value;
	}
	
	public String getRole() {
		return role;
	}
	
	private void setORM_Projets(java.util.Set value) {
		this.ORM_projets = value;
	}
	
	private java.util.Set getORM_Projets() {
		return ORM_projets;
	}
	
	@Transient	
	public final crowddon.projetSetCollection projets = new crowddon.projetSetCollection(this, _ormAdapter, ORMConstants.KEY_UTILISATEUR_PROJETS, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Dons(java.util.Set value) {
		this.ORM_dons = value;
	}
	
	private java.util.Set getORM_Dons() {
		return ORM_dons;
	}
	
	@Transient	
	public final crowddon.donSetCollection dons = new crowddon.donSetCollection(this, _ormAdapter, ORMConstants.KEY_UTILISATEUR_DONS, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public String toString() {
		return String.valueOf(getId());
	}
	
}
