package edu.up.cs301.kidnappedrobotproblem;

import android.content.Context;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.up.cs301.game.GamePlayer;

public final class RoomViewCatalog {

    public interface RoomViewFactory {
        RoomView create(Context context);
    }

    public static final Map<String, RoomViewFactory> ROOM_VIEW_FACTORIES = new LinkedHashMap<>();


    static {
        ROOM_VIEW_FACTORIES.put(MapWithTruePoseView.NAME, MapWithTruePoseView::new);
    }


    public static List<String> getNames() {
        return new ArrayList<>(ROOM_VIEW_FACTORIES.keySet());
    }


    public static RoomView create(String name, Context context) {
        RoomViewFactory roomViewFactory = ROOM_VIEW_FACTORIES.get(name);

        if (roomViewFactory == null) {
            throw new IllegalArgumentException("No room view with name: " + name);
        }

        return roomViewFactory.create(context);
    }
}
