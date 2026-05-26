package com.anthonynsimon.algorithms.arrays;

public final class MatrixRotation {

    /*
    * Iterate over each "layer", starting from the corners swap each cell in-place.
    *
    * Layers move from the outside-in.
    *
    * [X][X][X][X]  ->  [ ][ ][ ][ ]
    * [X][ ][ ][X]  ->  [ ][X][X][ ]
    * [X][ ][ ][X]  ->  [ ][X][X][ ]
    * [X][X][X][X]  ->  [ ][ ][ ][ ]
    *
    * Positions move from each segment's start until one unit before the last,
    * as that has already been rotated.
    *
    * A <= B <= C <= D <= A
    *
    * [D][ ][ ][C]  ->  [ ][ ][C][ ]  ->  [ ][C][ ][ ]  ->  [ ][ ][ ][ ]
    * [ ][ ][ ][ ]  ->  [D][ ][ ][ ]  ->  [ ][ ][ ][B]  ->  [ ][D][C][ ]
    * [ ][ ][ ][ ]  ->  [ ][ ][ ][B]  ->  [D][ ][ ][ ]  ->  [ ][A][B][ ]
    * [A][ ][ ][B]  ->  [ ][A][ ][ ]  ->  [ ][ ][A][ ]  ->  [ ][ ][ ][ ]
    *
    */
    public static int[][] rotate(int[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
