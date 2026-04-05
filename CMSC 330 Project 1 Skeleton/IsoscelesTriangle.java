/*
Student Name: Stefan Nikolov
Project: CMSC 330 Project 1
Date: 2026-04-05
Description: Contains the IsoscelesTriangle class for Project 1 scene parsing/drawing functionality.
*/

// CMSC 330 Advanced Programming Languages
// Project 1
// UMGC CITE
// April 2026

import java.awt.*;

// Class that defines a solid isosceles triangle

class IsoscelesTriangle extends SolidPolygon {

    // Constructor that initializes the vertices of the isosceles triangle

    public IsoscelesTriangle(Color color, Point top, int height, int width) {
        super(color, 3);
        int halfWidth = width / 2;
        int[] x_points = {top.x, top.x - halfWidth, top.x + halfWidth};
        int[] y_points = {top.y, top.y + height, top.y + height};
        createPolygon(x_points, y_points);
    }
}

