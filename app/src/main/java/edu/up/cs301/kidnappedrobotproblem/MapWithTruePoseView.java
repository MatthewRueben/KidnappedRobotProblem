package edu.up.cs301.kidnappedrobotproblem;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;

import androidx.annotation.NonNull;

public class MapWithTruePoseView extends RoomView {

    public static String NAME = "Map with True Pose";

    public MapWithTruePoseView(@NonNull Context context) {
        super(context);

        setBackgroundColor(Color.WHITE); // TODO: get from colors.xml.
    }


    @Override
    public void onDraw(Canvas canvas)
    {
        if (this.gameState != null) {
            float mapHorizontalMargin = 50f;
            float mapVerticalMargin = 50f;

            float mapLeft = 0f + mapHorizontalMargin;
            float mapTop = 0f + mapVerticalMargin;

            float canvasWidthAfterMargins = canvas.getWidth() - (mapHorizontalMargin * 2);
            float canvasHeightAfterMargins = canvas.getHeight() - (mapVerticalMargin * 2);

            Map theMap = this.gameState.getMap();
            int numColsInMap = theMap.getNumCols();
            int numRowsInMap = theMap.getNumRows();

            float mapCellSizeFittingToWidth = canvasWidthAfterMargins / numColsInMap;
            float mapCellSizeFittingToHeight = canvasHeightAfterMargins / numRowsInMap;
            float mapCellSize = Math.min(mapCellSizeFittingToWidth, mapCellSizeFittingToHeight);

            float mapRight = mapLeft + numColsInMap * mapCellSize;
            float mapBottom = mapTop + numRowsInMap * mapCellSize;
            RectF mapDrawBounds = new RectF(mapLeft, mapTop, mapRight, mapBottom); // TODO: consider changing to Region so we can check for overlap.
            theMap.drawIn(canvas, mapDrawBounds);

            Robot theRobot = this.gameState.getRobot();
            Map.Pose robotPose = theRobot.getPose();
            float robotLeft = mapLeft + robotPose.location.getColIndex() * mapCellSize;
            float robotTop = mapTop + robotPose.location.getRowIndex() * mapCellSize;
            float robotRight = robotLeft + mapCellSize;
            float robotBottom = robotTop + mapCellSize;
            RectF robotDrawBounds = new RectF(robotLeft, robotTop, robotRight, robotBottom); // TODO: consider changing to Region so we can check for overlap.
            theRobot.drawIn(canvas, robotDrawBounds);

        }
    }
}
