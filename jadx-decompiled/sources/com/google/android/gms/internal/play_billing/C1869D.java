package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.D */
/* JADX INFO: loaded from: classes.dex */
public final class C1869D {

    /* JADX INFO: renamed from: c */
    public static final C1869D f6510c;

    /* JADX INFO: renamed from: d */
    public static final C1869D f6511d;

    /* JADX INFO: renamed from: a */
    public final boolean f6512a;

    /* JADX INFO: renamed from: b */
    public final Throwable f6513b;

    static {
        if (AbstractC1896N.f6589n) {
            f6511d = null;
            f6510c = null;
        } else {
            f6511d = new C1869D(null, false);
            f6510c = new C1869D(null, true);
        }
    }

    public C1869D(Throwable th, boolean z4) {
        this.f6512a = z4;
        this.f6513b = th;
    }
}
