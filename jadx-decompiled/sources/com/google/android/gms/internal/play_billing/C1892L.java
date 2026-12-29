package com.google.android.gms.internal.play_billing;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import p111a.AbstractC1541a;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1892L extends AbstractC1541a {

    /* JADX INFO: renamed from: b */
    public static final Unsafe f6565b;

    /* JADX INFO: renamed from: c */
    public static final long f6566c;

    /* JADX INFO: renamed from: d */
    public static final long f6567d;

    /* JADX INFO: renamed from: e */
    public static final long f6568e;

    /* JADX INFO: renamed from: f */
    public static final long f6569f;

    /* JADX INFO: renamed from: g */
    public static final long f6570g;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C1902Q());
        }
        try {
            f6567d = unsafe.objectFieldOffset(AbstractC1896N.class.getDeclaredField("k"));
            f6566c = unsafe.objectFieldOffset(AbstractC1896N.class.getDeclaredField("j"));
            f6568e = unsafe.objectFieldOffset(AbstractC1896N.class.getDeclaredField("i"));
            f6569f = unsafe.objectFieldOffset(C1894M.class.getDeclaredField("a"));
            f6570g = unsafe.objectFieldOffset(C1894M.class.getDeclaredField("b"));
            f6565b = unsafe;
        } catch (NoSuchFieldException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: X */
    public final C1881H mo2845X(C1919Z c1919z) {
        C1881H c1881h;
        C1881H c1881h2 = C1881H.f6549d;
        do {
            c1881h = c1919z.f6592j;
            if (c1881h2 == c1881h) {
                break;
            }
        } while (!mo2849f0(c1919z, c1881h, c1881h2));
        return c1881h;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: a0 */
    public final C1894M mo2846a0(C1919Z c1919z) {
        C1894M c1894m;
        C1894M c1894m2 = C1894M.f6582c;
        do {
            c1894m = c1919z.f6593k;
            if (c1894m2 == c1894m) {
                break;
            }
        } while (!mo2851i0(c1919z, c1894m, c1894m2));
        return c1894m;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: c0 */
    public final void mo2847c0(C1894M c1894m, C1894M c1894m2) {
        f6565b.putObject(c1894m, f6570g, c1894m2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: e0 */
    public final void mo2848e0(C1894M c1894m, Thread thread) {
        f6565b.putObject(c1894m, f6569f, thread);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: f0 */
    public final boolean mo2849f0(C1919Z c1919z, C1881H c1881h, C1881H c1881h2) {
        return AbstractC1900P.m3873a(f6565b, c1919z, f6566c, c1881h, c1881h2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: h0 */
    public final boolean mo2850h0(AbstractC1896N abstractC1896N, Object obj, Object obj2) {
        return AbstractC1900P.m3873a(f6565b, abstractC1896N, f6568e, obj, obj2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: i0 */
    public final boolean mo2851i0(AbstractC1896N abstractC1896N, C1894M c1894m, C1894M c1894m2) {
        return AbstractC1900P.m3873a(f6565b, abstractC1896N, f6567d, c1894m, c1894m2);
    }
}
