package org.example.model;

import org.example.model.fill.Fill;
import org.example.model.fill.FillBehavior;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

public class MyShape {
    private final Color color;
    private RectangularShape shape;
    private FillBehavior fb;
    private Point2D firstPoint;
    private Point2D secondPoint;

    public Point2D getFirstPoint() {
        return firstPoint;
    }

    public void setFirstPoint(Point2D firstPoint) {
        this.firstPoint = firstPoint;
    }

    public Point2D getSecondPoint() {
        return secondPoint;
    }

    public void setSecondPoint(Point2D secondPoint) {
        this.secondPoint = secondPoint;
    }

    public MyShape(Color color, FillBehavior fb, RectangularShape shape){
        this.shape=shape;
        this.color=color;
        this.fb = fb;
        this.fb.setShape(this.shape);
        this.fb.setColor(this.color);
    }

    public MyShape(RectangularShape shape) {
        this.shape = shape;
        color = Color.GRAY;
        fb = new Fill();
        fb.setColor(color);
        fb.setShape(shape);
    }

    // TODO: Попробовать вызовы через разные конструкторы, затем переделать создание через фабрику
    public MyShape() {
        color = Color.BLUE;
        shape = new Rectangle2D.Double();
        fb = new Fill();
        fb.setColor(color);
        fb.setShape(shape);
    }

    // TODO: Попробовать вызовы через разные конструкторы, затем переделать создание через фабрику
    public MyShape(Color color, RectangularShape shape, FillBehavior fb) {
        this.color = color;
        this.shape = shape;
        this.fb = fb;
        this.fb.setShape(shape);
        this.fb.setColor(color);
    }

    public void setFb(FillBehavior fb) {
        this.fb = fb;
        fb.setShape(shape);
        fb.setColor(color);
    }

    public void setShape(RectangularShape shape) {
        this.shape = shape;
    }

    public void setFrame(Point2D x, Point2D y) {
        this.firstPoint=x;
        this.secondPoint=y;
        shape.setFrameFromDiagonal(x, y);
    }

    public boolean contains(Point point) {
        return shape.contains(point);
    }

    public void translate(double dx, double dy) {
        Rectangle2D frame = shape.getFrame();
        shape.setFrame(frame.getX() + dx, frame.getY() + dy,
                frame.getWidth(), frame.getHeight());
        Point fp = new Point((int) getFirstPoint().getX(), (int) getFirstPoint().getY());
        Point sp = new Point((int) getSecondPoint().getX(), (int) getSecondPoint().getY());
        fp.translate((int) dx, (int) dy);
        sp.translate((int) dx, (int) dy);
        setFirstPoint(fp);
        setSecondPoint(sp);
    }

    void draw(Graphics2D g) {
        fb.draw(g);

    }

}
