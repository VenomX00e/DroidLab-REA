package com.google.android.gms.internal.play_billing;

import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.D1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1871D1 extends AbstractC2686a {
    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: U */
    public final void mo3816U(C1874E1 c1874e1, C1874E1 c1874e2) {
        c1874e1.f6530b = c1874e2;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: W */
    public final void mo3817W(C1874E1 c1874e1, Thread thread) {
        c1874e1.f6529a = thread;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: X */
    public final boolean mo3818X(C1877F1 c1877f1, C1908T0 c1908t0, C1908T0 c1908t1) {
        synchronized (c1877f1) {
            try {
                if (c1877f1.f6538j != c1908t0) {
                    return false;
                }
                c1877f1.f6538j = c1908t1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: Y */
    public final boolean mo3819Y(C1877F1 c1877f1, Object obj, Object obj2) {
        synchronized (c1877f1) {
            try {
                if (c1877f1.f6537i != obj) {
                    return false;
                }
                c1877f1.f6537i = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: Z */
    public final boolean mo3820Z(C1877F1 c1877f1, C1874E1 c1874e1, C1874E1 c1874e2) {
        synchronized (c1877f1) {
            try {
                if (c1877f1.f6539k != c1874e1) {
                    return false;
                }
                c1877f1.f6539k = c1874e2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
