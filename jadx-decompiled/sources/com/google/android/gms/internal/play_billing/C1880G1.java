package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1880G1 {

    /* JADX INFO: renamed from: a */
    public Object f6545a;

    /* JADX INFO: renamed from: b */
    public C1886I1 f6546b;

    /* JADX INFO: renamed from: c */
    public C1889J1 f6547c;

    /* JADX INFO: renamed from: d */
    public boolean f6548d;

    /* JADX INFO: renamed from: a */
    public final void m3832a(Object obj) {
        this.f6548d = true;
        C1886I1 c1886i1 = this.f6546b;
        if (c1886i1 != null) {
            C1883H1 c1883h1 = c1886i1.f6558j;
            c1883h1.getClass();
            if (obj == null) {
                obj = C1877F1.f6536o;
            }
            if (C1877F1.f6535n.mo3819Y(c1883h1, null, obj)) {
                C1877F1.m3821c(c1883h1);
                this.f6545a = null;
                this.f6546b = null;
                this.f6547c = null;
            }
        }
    }

    public final void finalize() {
        C1889J1 c1889j1;
        C1886I1 c1886i1 = this.f6546b;
        if (c1886i1 != null) {
            C1883H1 c1883h1 = c1886i1.f6558j;
            if (!c1883h1.isDone()) {
                if (C1877F1.f6535n.mo3819Y(c1883h1, null, new C1876F0(new C1973r0(1, "The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f6545a)))))) {
                    C1877F1.m3821c(c1883h1);
                }
            }
        }
        if (this.f6548d || (c1889j1 = this.f6547c) == null) {
            return;
        }
        c1889j1.m3835h(null);
    }
}
