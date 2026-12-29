package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1989w1 extends AbstractC1985v0 {
    private static final C1989w1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C1962n1 zzg;
    private C1965o1 zzh;

    static {
        C1989w1 c1989w1 = new C1989w1();
        zzb = c1989w1;
        AbstractC1985v0.m4054k(C1989w1.class, c1989w1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m4075n(C1989w1 c1989w1, C1935e1 c1935e1) {
        c1989w1.zzf = c1935e1;
        c1989w1.zze = 2;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m4076o(C1989w1 c1989w1, C1941g1 c1941g1) {
        c1989w1.zzf = c1941g1;
        c1989w1.zze = 3;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m4077p(C1989w1 c1989w1, C1950j1 c1950j1) {
        c1950j1.getClass();
        c1989w1.zzf = c1950j1;
        c1989w1.zze = 7;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m4078q(C1989w1 c1989w1, C1962n1 c1962n1) {
        c1962n1.getClass();
        c1989w1.zzg = c1962n1;
        c1989w1.zzd |= 1;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m4079r(C1989w1 c1989w1, C1998z1 c1998z1) {
        c1989w1.zzf = c1998z1;
        c1989w1.zze = 8;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m4080s(C1989w1 c1989w1, C1862A1 c1862a1) {
        c1989w1.zzf = c1862a1;
        c1989w1.zze = 4;
    }

    /* JADX INFO: renamed from: t */
    public static C1986v1 m4081t() {
        return (C1986v1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C1935e1.class, C1941g1.class, C1862A1.class, C1956l1.class, "zzh", C1950j1.class, C1998z1.class});
        }
        if (i5 == 3) {
            return new C1989w1();
        }
        if (i5 == 4) {
            return new C1986v1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
