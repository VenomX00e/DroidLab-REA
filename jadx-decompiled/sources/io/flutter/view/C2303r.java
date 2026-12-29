package io.flutter.view;

import android.hardware.display.DisplayManager;

/* JADX INFO: renamed from: io.flutter.view.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2303r implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final DisplayManager f7978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2305t f7979b;

    public C2303r(C2305t c2305t, DisplayManager displayManager) {
        this.f7979b = c2305t;
        this.f7978a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        if (i4 == 0) {
            float refreshRate = this.f7978a.getDisplay(0).getRefreshRate();
            C2305t c2305t = this.f7979b;
            c2305t.f7984a = (long) (1.0E9d / ((double) refreshRate));
            c2305t.f7985b.setRefreshRateFPS(refreshRate);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
    }
}
