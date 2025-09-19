package edu.up.cs301hw1;

import android.graphics.Canvas;
import android.graphics.Paint;

/**
 *
 * @author Josephine Nuxoll
 * 9/18/25
 * an element of the image which can be drawn and can have its color changed
 * contains a method to check if the coordinates of a click was inside its bounds
 *
 */
public class ShapeElement {
    String name; //name of this element
    public Paint myColor = new Paint();
    int red = 255;
    int blue = 0;
    int green = 0;
    boolean isOval = true; //if false, it is a rectangle
    int x; //x coordinate
    int y; //y coordinate
    int width;
    int height;


    /**
     * constructor
     */
    public ShapeElement(int xi, int yi, int wi, int hi, boolean oval, String named) {
        x = xi;
        y = yi;
        width = wi;
        height = hi;
        name = named;
        myColor.setARGB(255, red, green, blue);
        isOval = oval;

    }

    /**
     * draw itself
     */
    public void draw(Canvas canvas) {
        if (isOval) {
            canvas.drawOval(x, y, x + width, y + height, myColor);
        } else {
            canvas.drawRect(x, y, x + width, y + height, myColor);
        }

    }

    /**
     * set this object's color to input rgb values
     */
    public void setRGB(int r, int g, int b)
    {
        red = r;
        green = g;
        blue = b;
        myColor.setARGB(255, red, green, blue);
    }

}

//In progress notes to self:
//a constructor which sets default colors
//a method to draw itself- how do i do different shapes?? make children classes?
//draw takes location variables or they come with location variables when you make them
//a method to determine if a click coordinate was inside it
//make an array of these in myview and iterate through in a for-each loop when theres a click
//in order of frontmost layer to background
//also iterate through in a for-each to draw them
//they should have public color variables used by their draw class
//which can be changed in myview in relation to seekbars

