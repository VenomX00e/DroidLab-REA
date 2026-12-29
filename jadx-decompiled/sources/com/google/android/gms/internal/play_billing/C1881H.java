package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.H */
/* JADX INFO: loaded from: classes.dex */
public final class C1881H {

    /* JADX INFO: renamed from: d */
    public static final C1881H f6549d = new C1881H();

    /* JADX INFO: renamed from: a */
    public final Runnable f6550a;

    /* JADX INFO: renamed from: b */
    public final Executor f6551b;

    /* JADX INFO: renamed from: c */
    public C1881H f6552c;

    public C1881H() {
        this.f6550a = null;
        this.f6551b = null;
    }

    public C1881H(Runnable runnable, Executor executor) {
        this.f6550a = runnable;
        this.f6551b = executor;
    }
}
