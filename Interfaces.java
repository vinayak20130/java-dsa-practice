public class Interfaces {
    public static void main(String[] args) {
        Queen q1= new Queen();
        q1.moves();
        Bear binu =new Bear();
        binu.eats();
    }
}

interface  Herbivore{
    void eats();
}

interface Carnivore{
    void eats();
}

class Bear implements Herbivore,Carnivore{
    public void eats(){
        System.out.println("eats grass & meat");
    }
    
}

interface ChessPlayer{
    void moves();
}
class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right,both diagonals");
    }
}
class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right");
    }
}
class King implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right,both diagonals(moves by 1)");
    }
}