/*
Student Name: Stefan Nikolov
Project: CMSC 330 Project 1
Date: 2026-04-05
Description: Contains the Parallelogram class for Project 1 scene parsing/drawing functionality.
*/

// CMSC 330 Advanced Programming Languages
// Project 1
// UMGC CITE
// April 2026

import java.awt.*;

// Class that defines a solid parallelogram

class Parallelogram extends SolidPolygon {

    // Constructor that initializes the vertices of the parallelogram

    public Parallelogram(Color color, Point upperLeft, Point lowerRight, int offset) {
        super(color, 4);
        int[] x_points = {upperLeft.x, lowerRight.x + offset, lowerRight.x, upperLeft.x - offset};
        int[] y_points = {upperLeft.y, upperLeft.y, lowerRight.y, lowerRight.y};
        createPolygon(x_points, y_points);
    }
}

