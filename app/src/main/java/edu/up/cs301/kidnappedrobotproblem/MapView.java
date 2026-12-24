package edu.up.cs301.kidnappedrobotproblem;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.SurfaceView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class MapView extends SurfaceView {

    protected KRP_GameState gameState;


    public MapView(@NonNull Context context) {
        super(context);

        setWillNotDraw(false); // So onDraw() gets called.
    }

    protected void receiveGameState(KRP_GameState gameState) {
        this.gameState = gameState;
    }
}
