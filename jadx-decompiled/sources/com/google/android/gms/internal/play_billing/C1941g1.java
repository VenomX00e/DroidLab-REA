package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1941g1 extends AbstractC1985v0 {
    private static final C1941g1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        C1941g1 c1941g1 = new C1941g1();
        zzb = c1941g1;
        AbstractC1985v0.m4054k(C1941g1.class, c1941g1);
    }

    /* JADX INFO: renamed from: o */
    public static void m3979o(C1941g1 c1941g1, EnumC1953k1 enumC1953k1) {
        c1941g1.zzh = enumC1953k1.f6667i;
        c1941g1.zzd |= 2;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m3980p(C1941g1 c1941g1, C1971q1 c1971q1) {
        c1941g1.zzf = c1971q1;
        c1941g1.zze = 2;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m3981q(C1941g1 c1941g1, C1983u1 c1983u1) {
        c1941g1.zzf = c1983u1;
        c1941g1.zze = 4;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m3982r(C1941g1 c1941g1, C1868C1 c1868c1) {
        c1941g1.zzf = c1868c1;
        c1941g1.zze = 3;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m3983s(C1941g1 c1941g1, int i4) {
        c1941g1.zzg = i4 - 1;
        c1941g1.zzd |= 1;
    }

    /* JADX INFO: renamed from: t */
    public static C1938f1 m3984t() {
        return (C1938f1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", C1940g0.f6645c, C1971q1.class, C1868C1.class, C1983u1.class, "zzh", C1940g0.f6647e});
        }
        if (i5 == 3) {
            return new C1941g1();
        }
        if (i5 == 4) {
            return new C1938f1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final C1983u1 m3985n() {
        return this.zze == 4 ? (C1983u1) this.zzf : C1983u1.m4049o();
    }
}
