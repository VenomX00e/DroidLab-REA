package p018D2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.L */
/* JADX INFO: loaded from: classes.dex */
public final class C0201L extends GestureDetector.SimpleOnGestureListener {
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "e");
        C0205M.f658b.post(new RunnableC0177F(false));
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        AbstractC3284h.m5898e(motionEvent, "e");
        return true;
    }
}
