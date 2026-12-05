
public class Robot {

    private String name;
    private int x;
    private int y;
    private boolean alive;

    public Robot(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.alive = true;
    }
    
    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }
    
    public void setX(int col){
        this.x = col;
    }
    
    public void setY(int row){
        this.y = row;
    }    
    
    public boolean isAlive(){
        return alive;
    }
    
    public void setAlive(boolean alive){
        this.alive = alive;
    }
}