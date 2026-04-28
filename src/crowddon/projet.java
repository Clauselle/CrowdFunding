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
@Table(name="projet")
public class projet implements Serializable {
	public projet() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_PROJET_DONS) {
			return ORM_dons;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_PROJET_CATEGORIE) {
			this.categorie = (crowddon.categorie) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@Column(name="ID", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="CROWDDON_PROJET_ID_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="CROWDDON_PROJET_ID_GENERATOR", strategy="native")	
	private int id;
	
	@ManyToOne(targetEntity=crowddon.categorie.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="categorieID", referencedColumnName="ID", nullable=false) }, foreignKey=@ForeignKey(name="appartenir"))	
	private crowddon.categorie categorie;
	
	@Column(name="Titre", nullable=true, length=255)	
	private String titre;
	
	@Column(name="Description", nullable=true, length=255)	
	private String description;
	
	@Column(name="MontantCible", nullable=false)	
	private double montantCible;
	
	@Column(name="DateDebut", nullable=true, length=255)	
	private String dateDebut;
	
	@Column(name="DateFin", nullable=true, length=255)	
	private String dateFin;
	
	@Column(name="Statut", nullable=true, length=255)	
	private String statut;
	
	@OneToMany(targetEntity=crowddon.don.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns({ @JoinColumn(name="projetID", nullable=false) })	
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
	
	public void setTitre(String value) {
		this.titre = value;
	}
	
	public String getTitre() {
		return titre;
	}
	
	public void setDescription(String value) {
		this.description = value;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setMontantCible(double value) {
		this.montantCible = value;
	}
	
	public double getMontantCible() {
		return montantCible;
	}
	
	public void setDateDebut(String value) {
		this.dateDebut = value;
	}
	
	public String getDateDebut() {
		return dateDebut;
	}
	
	public void setDateFin(String value) {
		this.dateFin = value;
	}
	
	public String getDateFin() {
		return dateFin;
	}
	
	public void setStatut(String value) {
		this.statut = value;
	}
	
	public String getStatut() {
		return statut;
	}
	
	private void setORM_Dons(java.util.Set value) {
		this.ORM_dons = value;
	}
	
	private java.util.Set getORM_Dons() {
		return ORM_dons;
	}
	
	@Transient	
	public final crowddon.donSetCollection dons = new crowddon.donSetCollection(this, _ormAdapter, ORMConstants.KEY_PROJET_DONS, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public void setCategorie(crowddon.categorie value) {
		this.categorie = value;
	}
	
	public crowddon.categorie getCategorie() {
		return categorie;
	}
	
	public String toString() {
		return String.valueOf(getId());
	}
	
}
