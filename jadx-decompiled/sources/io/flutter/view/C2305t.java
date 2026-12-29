package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* JADX INFO: renamed from: io.flutter.view.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2305t {

    /* JADX INFO: renamed from: e */
    public static C2305t f7982e;

    /* JADX INFO: renamed from: f */
    public static C2303r f7983f;

    /* JADX INFO: renamed from: b */
    public final FlutterJNI f7985b;

    /* JADX INFO: renamed from: a */
    public long f7984a = -1;

    /* JADX INFO: renamed from: c */
    public ChoreographerFrameCallbackC2304s f7986c = new ChoreographerFrameCallbackC2304s(this, 0);

    /* JADX INFO: renamed from: d */
    public final C2288c f7987d = new C2288c(this);

    public C2305t(FlutterJNI flutterJNI) {
        this.f7985b = flutterJNI;
    }

    /* JADX INFO: renamed from: a */
    public static C2305t m4477a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f7982e == null) {
            f7982e = new C2305t(flutterJNI);
        }
        if (f7983f == null) {
            C2305t c2305t = f7982e;
            Objects.requireNonNull(c2305t);
            C2303r c2303r = new C2303r(c2305t, displayManager);
            f7983f = c2303r;
            displayManager.registerDisplayListener(c2303r, null);
        }
        if (f7982e.f7984a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f7982e.f7984a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f7982e;
    }
}
