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
@Table(name="don")
public class don implements Serializable {
	public don() {
	}
	
	@Column(name="ID", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="CROWDDON_DON_ID_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="CROWDDON_DON_ID_GENERATOR", strategy="native")	
	private int id;
	
	@Column(name="Montant", nullable=false)	
	private double montant;
	
	@Column(name="DateDon", nullable=true, length=255)	
	private String dateDon;
	
	private void setId(int value) {
		this.id = value;
	}
	
	public int getId() {
		return id;
	}
	
	public int getORMID() {
		return getId();
	}
	
	public void setMontant(double value) {
		this.montant = value;
	}
	
	public double getMontant() {
		return montant;
	}
	
	public void setDateDon(String value) {
		this.dateDon = value;
	}
	
	public String getDateDon() {
		return dateDon;
	}
	
	public String toString() {
		return String.valueOf(getId());
	}
	
}
