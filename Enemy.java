
public class Enemy {

    private int x; // column
    private int y; // row

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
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
}