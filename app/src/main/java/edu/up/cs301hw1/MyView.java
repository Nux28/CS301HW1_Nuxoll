/**
 * @author Josephine Nuxoll
 * 9/18/25
 */

package edu.up.cs301hw1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;

import androidx.annotation.NonNull;

import java.util.ArrayList;


public class MyView extends SurfaceView implements View.OnTouchListener {

    //arraylist of the shape elements in the drawing
    private ArrayList<ShapeElement> shapes;



    @SuppressLint("ClickableViewAccessibility")
    public MyView(Context context, AttributeSet attrs) {
        super(context, attrs);

        //have color textviews display rgb values: (still working on this)
        //findViewById(R.id.textView6).setText()

        //important:
        setWillNotDraw(false);

        int fx = 1100; //flower center x coordinate
        int fy = 300; //flower center y coordinate


        //initialize list of elements in drawing
        shapes = new ArrayList<>();

        //stem
        ShapeElement stem = new ShapeElement(fx+40, fy+50, 20, 500, false, "stem");
        stem.setRGB(100,255,80);
        shapes.add(stem);

        //leaf
        ShapeElement leaf = new ShapeElement(fx+60, fy+250, 120, 80, false, "leaf");
        leaf.setRGB(100,200,140);
        shapes.add(leaf);

        //petal 1
        ShapeElement p1 = new ShapeElement(fx, fy+80, 100, 100, true, "bottom petal");
        p1.setRGB(240, 29, 71);
        shapes.add(p1);

        //petal 2
        ShapeElement p2 = new ShapeElement(fx-80, fy+40, 100, 100, true, "bottom left petal");
        p2.setRGB(255, 120, 23);
        shapes.add(p2);

        //petal 3
        ShapeElement p3 = new ShapeElement(fx-80, fy-40, 100, 100, true, "left petal");
        p3.setRGB(255, 224, 0);
        shapes.add(p3);

        //petal 4
        ShapeElement p4 = new ShapeElement(fx, fy-80, 100, 100, true, "top petal");
        p4.setRGB(23, 255, 178);
        shapes.add(p4);

        //petal 5
        ShapeElement p5 = new ShapeElement(fx+80, fy+40, 100, 100, true, "bottom right petal");
        p5.setRGB(205, 23, 255);
        shapes.add(p5);

        //petal 6
        ShapeElement p6 = new ShapeElement(fx+80, fy-40, 100, 100, true, "right petal");
        p6.setRGB(23, 127, 255);
        shapes.add(p6);

        //flower center
        ShapeElement center = new ShapeElement(fx, fy, 100, 100, true, "center");
        center.setRGB(255,255,80);
        shapes.add(center);





        this.setOnTouchListener(this);
    }

    //draw the picture
    @Override
    public void onDrawForeground(@NonNull Canvas canvas) {
        super.onDrawForeground(canvas);

        //background?
        canvas.drawRGB(200,230,255);

        Paint sun = new Paint();
        sun.setARGB(255,255,255,180);
        canvas.drawCircle(200,200,50,sun);

        //draw array of modifiable shape elements
        for(ShapeElement s : shapes) {
            s.draw(canvas);
        }

    }

    @Override
    public boolean onTouch(View v, MotionEvent motionEvent) {
        //know if this is a new tap (ACTION_DOWN?)
        if(motionEvent.getAction() == MotionEvent.ACTION_DOWN) {
            // find the coordinate of the tap
            float x = motionEvent.getX();
            float y = motionEvent.getY();

            invalidate(); //redraw

            return true;
        }
        return false;
    }
}
