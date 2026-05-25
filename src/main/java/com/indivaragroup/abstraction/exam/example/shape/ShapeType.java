package com.indivaragroup.abstraction.exam.example.shape;

public abstract class ShapeType {
    String shapeType;
    int shapeSize;

    public abstract int getShapeSize();


    /* CONCRETE METHOD */
    void printInfo() {
        System.out.println("SIZE SHAPE FOR TYPE --- ()" + shapeType);
        System.out.println("SIZE SHAPE FOR SIZE --- ()" + shapeSize);
    }
}