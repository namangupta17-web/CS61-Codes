
public class q1 {
    public class Planet{
        int x;
        int y;
        int mass;
        Planet(int x,int y,int mass){
            this.x=x;
            this.y=y;
            this.mass=mass;
        }
        double distanceTo(Planet b){
            double z=(b.x-this.x)*(b.x-this.x);
            double k=(b.y-this.y)*(b.y-this.y);
            return z+k;
        }
        static int sum_mass(Planet b,Planet a){
            return b.mass+a.mass;
        }

    }
    void main(){
        Planet p1=new Planet(5,10,100);
        Planet p2=new Planet(1,2,200);
        p1.distanceTo(p2);
        Planet.sum_mass(p1,p2);
    }
}
