package p117b;

import android.window.BackEvent;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1788b {

    /* JADX INFO: renamed from: a */
    public final float f6252a;

    /* JADX INFO: renamed from: b */
    public final float f6253b;

    /* JADX INFO: renamed from: c */
    public final float f6254c;

    /* JADX INFO: renamed from: d */
    public final int f6255d;

    public C1788b(BackEvent backEvent) {
        C1787a c1787a = C1787a.f6251a;
        float fM3669d = c1787a.m3669d(backEvent);
        float fM3670e = c1787a.m3670e(backEvent);
        float fM3667b = c1787a.m3667b(backEvent);
        int iM3668c = c1787a.m3668c(backEvent);
        this.f6252a = fM3669d;
        this.f6253b = fM3670e;
        this.f6254c = fM3667b;
        this.f6255d = iM3668c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f6252a + ", touchY=" + this.f6253b + ", progress=" + this.f6254c + ", swipeEdge=" + this.f6255d + '}';
    }
}
