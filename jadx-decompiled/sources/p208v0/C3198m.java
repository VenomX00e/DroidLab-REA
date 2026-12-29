package p208v0;

import p045J0.C0912h;
import p186q0.AbstractC2760Z;
import p213w0.C3252m;

/* JADX INFO: renamed from: v0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3198m {

    /* JADX INFO: renamed from: a */
    public final C3252m f10908a;

    /* JADX INFO: renamed from: b */
    public final int f10909b;

    /* JADX INFO: renamed from: c */
    public final C0912h f10910c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2760Z f10911d;

    public C3198m(C3252m c3252m, int i4, C0912h c0912h, AbstractC2760Z abstractC2760Z) {
        this.f10908a = c3252m;
        this.f10909b = i4;
        this.f10910c = c0912h;
        this.f10911d = abstractC2760Z;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.f10908a + ", depth=" + this.f10909b + ", viewportBoundsInWindow=" + this.f10910c + ", coordinates=" + this.f10911d + ')';
    }
}
