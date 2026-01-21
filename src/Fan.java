public class Fan {
    public static final int SLOW=1;
    public static final int MEDIUM =2;
    public static final int FAST =3;
    private int speed;
    private boolean on;
    private double radius;
    private String color;
    public Fan(){
        this.on =false;
        this.speed = SLOW;
        this.radius =5;
        this.color = "blue";
    }
    public String getColor(){
        return this.color;
    }
    public void setColor(String color){
        this.color =color;
    }
    public String toString(){
            if(this.on == true){
                return "Fan is on: speed = "+ this.speed+", color =" + this.color+", radius= "+this.radius;
            }else{
                return "Fan is off";
            }

    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public boolean isOn(){
        return on;
    }
    public  void setOn(boolean On){
        this.on = On;
    }
}
