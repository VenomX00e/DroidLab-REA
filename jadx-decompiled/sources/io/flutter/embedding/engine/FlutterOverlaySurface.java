package io.flutter.embedding.engine;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class FlutterOverlaySurface {

    /* JADX INFO: renamed from: id */
    private final int f7697id;
    private final Surface surface;

    public FlutterOverlaySurface(int i4, Surface surface) {
        this.f7697id = i4;
        this.surface = surface;
    }

    public int getId() {
        return this.f7697id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
