package com.google.android.gms.internal.play_billing;

import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1890K extends AbstractC1541a {
    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: X */
    public final C1881H mo2845X(C1919Z c1919z) {
        C1881H c1881h;
        C1881H c1881h2 = C1881H.f6549d;
        synchronized (c1919z) {
            try {
                c1881h = c1919z.f6592j;
                if (c1881h != c1881h2) {
                    c1919z.f6592j = c1881h2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1881h;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: a0 */
    public final C1894M mo2846a0(C1919Z c1919z) {
        C1894M c1894m;
        C1894M c1894m2 = C1894M.f6582c;
        synchronized (c1919z) {
            try {
                c1894m = c1919z.f6593k;
                if (c1894m != c1894m2) {
                    c1919z.f6593k = c1894m2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1894m;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: c0 */
    public final void mo2847c0(C1894M c1894m, C1894M c1894m2) {
        c1894m.f6584b = c1894m2;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: e0 */
    public final void mo2848e0(C1894M c1894m, Thread thread) {
        c1894m.f6583a = thread;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: f0 */
    public final boolean mo2849f0(C1919Z c1919z, C1881H c1881h, C1881H c1881h2) {
        synchronized (c1919z) {
            try {
                if (c1919z.f6592j != c1881h) {
                    return false;
                }
                c1919z.f6592j = c1881h2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: h0 */
    public final boolean mo2850h0(AbstractC1896N abstractC1896N, Object obj, Object obj2) {
        synchronized (abstractC1896N) {
            try {
                if (abstractC1896N.f6591i != obj) {
                    return false;
                }
                abstractC1896N.f6591i = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: i0 */
    public final boolean mo2851i0(AbstractC1896N abstractC1896N, C1894M c1894m, C1894M c1894m2) {
        synchronized (abstractC1896N) {
            try {
                if (abstractC1896N.f6593k != c1894m) {
                    return false;
                }
                abstractC1896N.f6593k = c1894m2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
