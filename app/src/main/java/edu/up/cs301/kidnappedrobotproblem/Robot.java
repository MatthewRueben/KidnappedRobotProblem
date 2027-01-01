package edu.up.cs301.kidnappedrobotproblem;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public class Robot implements Drawable {

    private final Map.Pose pose;

    public Robot(Map.Pose startingPose) {
        this.pose = startingPose;
    }

    /* Getters */
    public Map.Pose getPose() { return this.pose; }

    /* Setters */
    public void move(MoveAction.Movement movement) throws UnenterableCellException, OutsideOfMapBoundsException {
        this.pose.move(movement);
    }

    @Override
    public void drawIn(Canvas canvas, RectF bounds) {
        float robotScale = Math.min(bounds.width(), bounds.height());

        Paint edgePaint = new Paint();
        edgePaint.setColor(R.color.robotEdge);
        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(0.05f * robotScale);

        float centerX = (bounds.left + bounds.right) / 2;
        float centerY = (bounds.top + bounds.bottom) / 2;
        canvas.drawCircle(centerX, centerY, 0.30f * robotScale, edgePaint);

        float arcSweepDegrees = 40f;
        float arcRadius = 0.20f * robotScale;
        canvas.drawArc(centerX - arcRadius, centerY - arcRadius, centerX + arcRadius, centerY + arcRadius, this.pose.heading.angle - (arcSweepDegrees / 2), arcSweepDegrees, false, edgePaint);
    }


}
