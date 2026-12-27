package edu.up.cs301.kidnappedrobotproblem;

import android.content.Context;
import android.view.SurfaceView;

import androidx.annotation.NonNull;

public abstract class RoomView extends SurfaceView {

    protected KRP_GameState gameState;


    public RoomView(@NonNull Context context) {
        super(context);

        setWillNotDraw(false); // So onDraw() gets called.
    }


    protected void receiveGameState(KRP_GameState gameState) {
        this.gameState = gameState;
    }
}
