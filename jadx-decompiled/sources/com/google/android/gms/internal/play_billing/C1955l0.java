package com.google.android.gms.internal.play_billing;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1955l0 {

    /* JADX INFO: renamed from: b */
    public static final C1955l0 f6672b;

    /* JADX INFO: renamed from: c */
    public static final C1955l0 f6673c;

    /* JADX INFO: renamed from: a */
    public final Throwable f6674a;

    static {
        if (C1877F1.f6533l) {
            f6673c = null;
            f6672b = null;
        } else {
            f6673c = new C1955l0(null);
            f6672b = new C1955l0(null);
        }
    }

    public C1955l0(CancellationException cancellationException) {
        this.f6674a = cancellationException;
    }
}
