package tp3;
import java.lang.Math; 
class Point {
	 private double x;
	 private double y;
	 public Point() {
		 this.x = 0;
	     this.y = 0;
	 }
	 public Point(double x, double y) {
	     this.x = x;
	     this.y = y;
	 }
	 public void afficherlepoint() {
		 System.out.println("les coordonnées du point : point ("+x+","+y+")");
	 }
	 public void deplacerpoint(double a,double b) {
		 this.x += a;
	    	 this.y += b;
	 }
	 public void distanceorigine() {
		 double d= Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
		 System.out.printf("la distance entre le point  et l'origine est :%.2f \n",d);
	 }
	 public void distanceopoints(double xa,double xb) {
		 double di= Math.sqrt((Math.pow(x,2)-Math.pow(xa, 2))+(Math.pow(y,2)-Math.pow(xb,2)));
		 System.out.printf("la distance entre les deux points est :%.2f ",di);
	 }   
}
public class Ex1{
	    
	public static void main(String[] args) {
		Point p=new Point(3,4);
		p.afficherlepoint();
		p.deplacerpoint(2, 9);
		p.distanceorigine();
		p.distanceopoints(6.4 , 0.5);
	}

}

    
    