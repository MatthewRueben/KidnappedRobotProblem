package edu.up.cs301.kidnappedrobotproblem;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public class Map implements Drawable {

    public enum Cell implements Drawable {
        CHARGER (true, true),
        EMPTY   (true, false),
        BLOCKED (false, false);

        private final boolean canEnter;
        private final boolean isCharger;
        Cell(boolean canEnter, boolean isCharger) {
            this.canEnter = canEnter;
            this.isCharger = isCharger;
        }

        @Override
        public void drawIn(Canvas canvas, RectF cellBounds) {
            Paint edgePaint = new Paint();
            edgePaint.setColor(R.color.black); // FIXME: set up cellEdge color.
            edgePaint.setStyle(Paint.Style.STROKE); // FIXME: don't use alpha; it's causing overlapping lines to be darker.
            edgePaint.setStrokeWidth(5f);

            // TODO: set up different fill colors for empty cell, blocked cell, or charger cell (based on query of cell type).
            Paint fillPaint = new Paint();
            fillPaint.setColor(R.color.robotEdge);
            fillPaint.setStyle(Paint.Style.FILL);

            canvas.drawRect(cellBounds, fillPaint);
            canvas.drawRect(cellBounds, edgePaint);
        }
    }

    private final int numCols;
    private final int numRows;
    private final Cell[][] map;

    public Map() {
        this.numCols = 3;
        this.numRows = 1;
        this.map = new Cell[this.numCols][this.numRows];
        this.map[0][0] = Cell.EMPTY;
        this.map[1][0] = Cell.CHARGER;
        this.map[2][0] = Cell.BLOCKED;
//        for (int colIndex = 0; colIndex < numCols; colIndex++) {
//            for (int rowIndex = 0; rowIndex < numRows; rowIndex++) {
//                this.map[colIndex][rowIndex] = Cell.EMPTY;
//            }
//        }
    }

    public Map(Map other) {
        this.numCols = other.numCols;
        this.numRows = other.numRows;
        this.map = new Cell[this.numCols][this.numRows];
        for (int colIndex = 0; colIndex < numCols; colIndex++) {
            for (int rowIndex = 0; rowIndex < numRows; rowIndex++) {
                this.map[colIndex][rowIndex] = other.map[colIndex][rowIndex];
            }
        }
    }

    /* Getters */
    public int getNumCols() { return this.numCols; }
    public int getNumRows() { return this.numRows; }
    private Cell getCellAt(Location location) {
        Cell theCell = this.map[location.colIndex][location.rowIndex];
        return theCell;
    }
    public boolean canEnterAt(Location location) {
        Cell theCell = this.getCellAt(location);
        boolean canEnter = theCell.canEnter;
        return canEnter;
    }
    public boolean isChargerAt(Location location) {
        Cell theCell = this.getCellAt(location);
        boolean isCharger = theCell.isCharger;
        return isCharger;
    }

    @Override
    public void drawIn(Canvas canvas, RectF mapBounds) {
        // Get current aspect ratios.
        float mapBoundsWidth = mapBounds.width();
        float mapBoundsHeight = mapBounds.height();
        float mapBoundsCurrentAspectRatio = mapBoundsWidth / mapBoundsHeight;
        float mapAspectRatio = (float) this.numCols / this.numRows;

        // Make the bounds for the map match the actual aspect ratio of the map.
        float newMapBoundsAspectRatio = mapAspectRatio;
        float newMapBoundsWidth;
        float newMapBoundsHeight;
        RectF newMapBounds;
        if (mapBoundsCurrentAspectRatio < mapAspectRatio) { // If the limiting factor is the *width* of the bounds for the map, ...
            // ... reduce the height of the bounds for the map.
            newMapBoundsWidth = mapBoundsWidth;
            newMapBoundsHeight = mapBoundsWidth / newMapBoundsAspectRatio;
            float mapBoundsHeightDecrease = mapBoundsHeight - newMapBoundsHeight;
            float newMapBoundsTop = mapBounds.top + mapBoundsHeightDecrease / 2; // Lower the top.
            float newMapBoundsBottom = mapBounds.bottom - mapBoundsHeightDecrease / 2; // Raise the bottom.
            newMapBounds = new RectF(mapBounds.left, newMapBoundsTop, mapBounds.right, newMapBoundsBottom);
        } else if (mapBoundsCurrentAspectRatio > mapAspectRatio) { // If the limiting factor is the *height* of the bounds for the map, ...
            // ... reduce the width of the bounds for the map.
            newMapBoundsWidth = newMapBoundsAspectRatio * mapBoundsHeight;
            newMapBoundsHeight = mapBoundsHeight;
            float mapBoundsWidthDecrease = mapBoundsWidth - newMapBoundsWidth;
            float newMapBoundsLeft = mapBounds.left + mapBoundsWidthDecrease / 2; // Advance the left.
            float newMapBoundsRight = mapBounds.right - mapBoundsWidthDecrease / 2; // Retreat the right.
            newMapBounds = new RectF(newMapBoundsLeft, mapBounds.top, newMapBoundsRight, mapBounds.bottom);
        } else { // If the two aspect ratios are equal, ...
            newMapBoundsWidth = mapBoundsWidth;
            newMapBoundsHeight = mapBoundsHeight;
            newMapBounds = new RectF(mapBounds); // ... just copy the bounds for the map without modifying them.
        }

        float newMapColSize = newMapBoundsWidth / this.numCols;
        float newMapRowSize = newMapBoundsHeight / this.numRows;

        RectF currentCellBounds;
        for (int colIndex = 0; colIndex < this.map.length; colIndex++) {
            for (int rowIndex = 0; rowIndex < this.map[colIndex].length; rowIndex++) {
                float currentCellLeft = newMapBounds.left + colIndex * newMapColSize;
                float currentCellTop = newMapBounds.top + rowIndex * newMapRowSize;
                float currentCellRight = currentCellLeft + newMapColSize;
                float currentCellBottom = currentCellTop + newMapRowSize;
                currentCellBounds = new RectF(currentCellLeft, currentCellTop, currentCellRight, currentCellBottom);

                Cell currentCell = this.map[colIndex][rowIndex];

                currentCell.drawIn(canvas, currentCellBounds);
            }
        }
    }

    /* Immutable class. */
    public final class Location {
        private final int colIndex;
        private final int rowIndex;

        public Location(int colIndex, int rowIndex) throws OutsideOfMapBoundsException {
            boolean indicesAreOnMap = this.checkIfIndicesAreOnMap(colIndex, rowIndex);
            if (!indicesAreOnMap) {
                throw new OutsideOfMapBoundsException();
            }

            this.colIndex = colIndex;
            this.rowIndex = rowIndex;
        }

        private boolean checkIfIndicesAreOnMap(int colIndex, int rowIndex) {
            if (    colIndex >= 0 &&
                    rowIndex >= 0 &&
                    colIndex < Map.this.map.length &&
                    rowIndex < Map.this.map[colIndex].length) {
                return true;
            }
            else {
                return false;
            }
        }

        /* Assumes the other Location has valid indices. */
        public Location(Location other) {
            this.colIndex = other.colIndex;
            this.rowIndex = other.rowIndex;
        }

        public int getColIndex() { return this.colIndex; }
        public int getRowIndex() { return this.rowIndex; }
    }

    public enum Direction {
        UP      ( 0,-1, 270f),
        DOWN    ( 0, 1, 90f),
        LEFT    (-1, 0, 180f),
        RIGHT   ( 1, 0, 0f);

        public final int dColIndex;
        public final int dRowIndex;
        public final float angle;
        Direction(int dColIndex, int dRowIndex, float angle) {
            this.dColIndex = dColIndex;
            this.dRowIndex = dRowIndex;
            this.angle = angle;
        }

        public Direction getLeftTurnResult() {
            switch (this) {
                case UP:    return LEFT;
                case LEFT:  return DOWN;
                case DOWN:  return RIGHT;
                case RIGHT: return UP;
                default:    return null; // E.g., if (this == null).
            }
        }

        public Direction getRightTurnResult() {
            switch (this) {
                case UP:    return RIGHT;
                case RIGHT: return DOWN;
                case DOWN:  return LEFT;
                case LEFT:  return UP;
                default:    return null; // E.g., if (this == null).
            }
        }
    }

    public class Pose {
        public Location location;
        public Direction heading;

        public Pose(Location location, Direction heading) {
            this.location = location;
            this.heading = heading;
        }

        public Pose(Pose other) {
            this.location = new Location(other.location);
            this.heading = other.heading; // Deep copy not needed because it's a constant.
        }

        public void move(MoveAction.Movement movement) throws UnenterableCellException, OutsideOfMapBoundsException {
            switch (movement) {
                case GO_FORWARD:
                    int newColIndex = this.location.getColIndex() + this.heading.dColIndex;
                    int newRowIndex = this.location.getRowIndex() + this.heading.dRowIndex;
                    Location newLocation = new Location(newColIndex, newRowIndex);

                    if (!Map.this.canEnterAt(newLocation)) {
                        throw new UnenterableCellException();
                    }

                    this.location = newLocation;
                    break;
                case TURN_LEFT:
                    Direction headingTurnedLeft = this.heading.getLeftTurnResult();
                    this.heading = headingTurnedLeft;
                    break;
                case TURN_RIGHT:
                    Direction headingTurnedRight = this.heading.getRightTurnResult();
                    this.heading = headingTurnedRight;
                    break;
            }
        }
    }
}
