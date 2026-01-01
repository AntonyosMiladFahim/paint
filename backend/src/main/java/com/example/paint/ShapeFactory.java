package com.example.paint;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import java.util.ArrayList;

interface Clonable<T> {
    T clone();
}

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Line.class, name = "LINE"),
        @JsonSubTypes.Type(value = Circle.class, name = "CIRCLE"),
        @JsonSubTypes.Type(value = Rectangle.class, name = "RECTANGLE"),
        @JsonSubTypes.Type(value = Square.class, name = "SQUARE"),
        @JsonSubTypes.Type(value = Elipse.class, name = "ELIPSE"),
        @JsonSubTypes.Type(value = Triangle.class, name = "TRIANGLE"),
        @JsonSubTypes.Type(value = Diamond.class, name = "DIAMOND"),
        @JsonSubTypes.Type(value = Pentagon.class, name = "PENTAGON"),
        @JsonSubTypes.Type(value = Hexagon.class, name = "HEXAGON")
})

interface Shape extends Clonable<Shape> {
    void draw();
}

class Point {
    public Double x;
    public Double y;

    public Point() {}

    public Point(Double x, Double y) {
        this.x = x;
        this.y = y;
    }
}

class Line implements Shape {
    public String type = "line";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Double length;
    public ArrayList<Double> points;

    public Line() {} // Required for Jackson

    public Line(String fill, String stroke, Double strokeWidth, Double x, Double y, Double length, ArrayList<Double> points) {
        this.type = "line";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.length = length;
        this.points = points;
    }

    @Override
    public void draw() { System.out.println("line"); }

    @Override
    public Line clone() { return new Line(this.fill, this.stroke, this.strokeWidth, this.x, this.y, this.length, this.points != null ? new ArrayList<>(this.points) : null); }
}

class Circle implements Shape {
    public String type = "circle";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double radius;
    public Double width;
    public Double height;

    public Circle() {} // Jackson constructor

    public Circle(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double radius, Double width, Double height) {
        this.type = "circle";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.radius = radius;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("circle"); }

    @Override
    public Circle clone() {
        return new Circle(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.radius, this.width, this.height);
    }
}

class Rectangle implements Shape {
    public String type = "rectangle";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double width;
    public Double height;

    public Rectangle() {}

    public Rectangle(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double width, Double height) {
        this.type = "rectangle";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("rectangle"); }

    @Override
    public Rectangle clone() {
        return new Rectangle(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.width, this.height);
    }
}

class Square implements Shape {
    public String type = "square";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double width;
    public Double height;

    public Square() {}

    public Square(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double width, Double height) {
        this.type = "square";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("square"); }

    @Override
    public Square clone() {
        return new Square(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.width, this.height);
    }
}

class Elipse implements Shape {
    public String type = "ellipse";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double radiusX;
    public Double radiusY;
    public Double width;
    public Double height;

    public Elipse() {}

    public Elipse(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double radiusX, Double radiusY, Double width, Double height) {
        this.type = "ellipse";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("elipse"); }

    @Override
    public Elipse clone() {
        return new Elipse(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.radiusX, this.radiusY, this.width, this.height);
    }
}

class Triangle implements Shape {
    public String type = "triangle";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double width;
    public Double height;

    public Triangle() {}

    public Triangle(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double width, Double height) {
        this.type = "triangle";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("triangle"); }

    @Override
    public Triangle clone() {
        return new Triangle(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.width, this.height);
    }
}

class Diamond implements Shape {
    public String type = "diamond";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double width;
    public Double height;

    public Diamond() {}

    public Diamond(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double width, Double height) {
        this.type = "diamond";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("diamond"); }

    @Override
    public Diamond clone() {
        return new Diamond(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.width, this.height);
    }
}


class Pentagon implements Shape {
    public String type = "pentagon";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double radius;
    public Double width;
    public Double height;

    public Pentagon() {}

    public Pentagon(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double radius, Double width, Double height) {
        this.type = "pentagon";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.radius = radius;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("pentagon"); }

    @Override
    public Pentagon clone() {
        return new Pentagon(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.radius, this.width, this.height);
    }
}


class Hexagon implements Shape {
    public String type = "hexagon";
    public String fill;
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Point center;
    public Double radius;
    public Double width;
    public Double height;

    public Hexagon() {}

    public Hexagon(String fill, String stroke, Double strokeWidth, Double x, Double y, Point center, Double radius, Double width, Double height) {
        this.type = "hexagon";
        this.fill = fill;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.x = x;
        this.y = y;
        this.center = center;
        this.radius = radius;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() { System.out.println("hexagon"); }

    @Override
    public Hexagon clone() {
        return new Hexagon(this.fill, this.stroke, this.strokeWidth, this.x, this.y, new Point(center.x, center.y), this.radius, this.width, this.height);
    }
}

class ShapeParams {
    public String fill; // Renamed from color
    public String stroke;
    public Double strokeWidth;
    public Double x;
    public Double y;
    public Double width;
    public Double height;
    public Double length;
    public Double radius;
    public Double radiusX;
    public Double radiusY;
    public Point center;
    public ArrayList<Double> points;
}

public class ShapeFactory {

    public ArrayList<Shape> ShapeArray = new ArrayList<>();

    public Shape getShape(String shape, ShapeParams params) {
        if (shape == null || params.fill == null) return null;

        // Set default values for stroke and strokeWidth if not provided
        String stroke = params.stroke != null ? params.stroke : "#000000";
        Double strokeWidth = params.strokeWidth != null ? params.strokeWidth : 3.0;
        Double x = params.x != null ? params.x : 0.0;
        Double y = params.y != null ? params.y : 0.0;

        Point calculatedCenter = null;
        if (params.x != null && params.y != null && params.width != null && params.height != null) {
            calculatedCenter = new Point(params.x + params.width / 2, params.y + params.height / 2);
        }

        switch (shape.toUpperCase()) {
            case "LINE":
                if (params.points != null && params.points.size() >= 4) {
                    double x1 = params.points.get(0);
                    double y1 = params.points.get(1);
                    double x2 = params.points.get(2);
                    double y2 = params.points.get(3);
                    double length = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
                    return new Line(params.fill, stroke, strokeWidth, x, y, length, params.points);
                }
                return new Line(params.fill, stroke, strokeWidth, x, y, params.length != null ? params.length : 0.0, params.points);
            case "CIRCLE":
                Double radius = params.width != null && params.height != null ? Math.min(params.width, params.height) / 2.0 : params.radius;
                return new Circle(params.fill, stroke, strokeWidth, x, y, calculatedCenter, radius, params.width, params.height);
            case "RECTANGLE":
                return new Rectangle(params.fill, stroke, strokeWidth, x, y, calculatedCenter, params.width, params.height);
            case "SQUARE":
                Double side = params.width != null && params.height != null ? Math.min(params.width, params.height) : params.length;
                return new Square(params.fill, stroke, strokeWidth, x, y, calculatedCenter, side, side);
            case "ELLIPSE":
            case "ELIPSE":
                Double rX = params.width != null ? params.width / 2.0 : params.radiusX;
                Double rY = params.height != null ? params.height / 2.0 : params.radiusY;
                return new Elipse(params.fill, stroke, strokeWidth, x, y, calculatedCenter, rX, rY, params.width, params.height);
            case "TRIANGLE":
                return new Triangle(params.fill, stroke, strokeWidth, x, y, calculatedCenter, params.width, params.height);

            case "DIAMOND":
                return new Diamond(params.fill, stroke, strokeWidth, x, y, calculatedCenter, params.width, params.height);

            case "PENTAGON":
                Double pRadius = params.width != null && params.height != null ? Math.min(params.width, params.height) / 2.0 : params.radius;
                return new Pentagon(params.fill, stroke, strokeWidth, x, y, calculatedCenter, pRadius, params.width, params.height);

            case "HEXAGON":
                Double hRadius = params.width != null && params.height != null ? Math.min(params.width, params.height) / 2.0 : params.radius;
                return new Hexagon(params.fill, stroke, strokeWidth, x, y, calculatedCenter, hRadius, params.width, params.height);

            default:
                return null;
        }
    }
}