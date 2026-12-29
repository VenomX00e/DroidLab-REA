package p117b;

import android.window.BackEvent;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1787a {

    /* JADX INFO: renamed from: a */
    public static final C1787a f6251a = new C1787a();

    /* JADX INFO: renamed from: a */
    public final BackEvent m3666a(float f, float f4, float f5, int i4) {
        return new BackEvent(f, f4, f5, i4);
    }

    /* JADX INFO: renamed from: b */
    public final float m3667b(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* JADX INFO: renamed from: c */
    public final int m3668c(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* JADX INFO: renamed from: d */
    public final float m3669d(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* JADX INFO: renamed from: e */
    public final float m3670e(BackEvent backEvent) {
        AbstractC3284h.m5898e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
