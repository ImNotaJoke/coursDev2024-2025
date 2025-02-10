package TD_OO.td01;
public class Exercice1{
        
    public static void main(String[] args){
        final char SEP = ';';
        final char SUB = ' ';
        String[] ligneCSV = new String[] { "2-207-3040;Arthur;dent,42" , "2-207-30351;Ford;prefect;224", "2-2027-30369-1;Zaphod;beeblebrox;224", "2-207-30549-X;Marvin;Trillian;256"};
        
        for(int i = 0;i < ligneCSV.length ; i++ ){
            String maChaine = ligneCSV[i];
            int deb = maChaine.indexOf(SEP);
            int fin = maChaine.lastIndexOf(SEP);
            String aTraiter = maChaine.substring(deb, fin);
            String res =aTraiter.replace(SEP, SUB);
            System.out.println("Bonjour" + res);
        }
    }
}

/* Question 1
 *   affiche bonjour + le nom et le prenom soit le 2eme et le 3eme champs 
 */

/* Question 2
 *   c'est le code  
 */