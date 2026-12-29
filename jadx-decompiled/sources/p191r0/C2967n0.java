package p191r0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: r0.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2967n0 {

    /* JADX INFO: renamed from: a */
    public static final C2967n0 f10155a = new C2967n0();

    /* JADX INFO: renamed from: a */
    public final boolean m5645a(MotionEvent motionEvent, int i4) {
        float rawX = motionEvent.getRawX(i4);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        float rawY = motionEvent.getRawY(i4);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
