package edu.up.cs301.kidnappedrobotproblem;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.SurfaceView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MapView extends SurfaceView {

    private KRP_GameState gameState;


    public MapView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        setWillNotDraw(false); // So onDraw() gets called.

        setBackgroundColor(Color.WHITE);
    }

    protected void receiveGameState(KRP_GameState gameState) {
        this.gameState = gameState;
    }

    @Override
    public void onDraw(Canvas canvas)
    {
        if (this.gameState != null) {
            float mapHorizontalMargin = 50f;
            float mapVerticalMargin = 50f;
            float mapLeft = 0f + mapHorizontalMargin;
            float mapTop = 0f + mapVerticalMargin;
            float mapCellSize = 100f; // TODO: instead, calculate this based on aspect ratio by adapting the code from Map here, and then use this map cell size for both Map and Robot without doing all the aspect ratio calcs in Map.

            Map theMap = this.gameState.getMap();
            int numColsInMap = theMap.getNumCols();
            int numRowsInMap = theMap.getNumRows();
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
