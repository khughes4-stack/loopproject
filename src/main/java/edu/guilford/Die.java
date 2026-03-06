package edu.guilford;

import java.util.Random;

public class Die {
    // attributes
    private int nFaces;
    private int values;

    private Random rand = new Random();

// Default constructors 
    public Die() { 
    }

    public Die(int nFaces, int values) {
        this.nFaces = nFaces;
        this.values = values;
    }

    public int getnFaces() {
        return nFaces;
    }

    public void setnFaces(int nFaces) {
        this.nFaces = nFaces;
    }

    public int getValues() {
        return values;
    }

    public void setValues(int values) {
        this.values = values;
    }


    public void roll() {
        // roll the die and update value 
        values = rand.nextInt(1, nFaces +1); 
        }



@Override 
public String toString(){
    return "values =" + values; 


    }
    

}
