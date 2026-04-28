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
@Table(name="categorie")
public class categorie implements Serializable {
	public categorie() {
	}
	
	@Column(name="ID", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="CROWDDON_CATEGORIE_ID_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="CROWDDON_CATEGORIE_ID_GENERATOR", strategy="native")	
	private int id;
	
	@Column(name="NomCategorie", nullable=true, length=255)	
	private String nomCategorie;
	
	private void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public int getORMID() {
		return getId();
	}
	
	public void setNomCategorie(String value) {
		this.nomCategorie = value;
	}
	
	public String getNomCategorie() {
		return nomCategorie;
	}
	
	public String toString() {
		return String.valueOf(getId());
	}
	
}
