package m1sir;

import java.util.Date;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {
    public long numero;
    public double solde;
    public Date datecreation;

    public Compte() {
        numero = 0;
        solde = 0;
        datecreation = new Date();
    }
    
    public Compte(long n, double s, Date d) {
        numero = n;
        solde = s;
        datecreation = d;
    }

    public Compte(long n, double s) {
        numero = n;
        solde = s;
    }

    public long getNumero() {
        return numero;
    }
    
    public void setNumero(long long1) {
        numero = long1;
    }
    
    public double getSolde() {
        return solde;
    }
    
    public void setSolde(double double1) {
        solde = double1;
    }
    
    public Date getDatecreation() {
        return datecreation;
    }
    
    public void setDatecreation(long long1) {
        datecreation = new Date(long1);
    }

	
}