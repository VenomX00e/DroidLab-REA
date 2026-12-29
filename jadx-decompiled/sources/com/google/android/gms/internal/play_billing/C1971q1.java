package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1971q1 extends AbstractC1985v0 {
    private static final C1971q1 zzb;
    private int zzd;
    private int zze;

    static {
        C1971q1 c1971q1 = new C1971q1();
        zzb = c1971q1;
        AbstractC1985v0.m4054k(C1971q1.class, c1971q1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m4036n(C1971q1 c1971q1, int i4) {
        c1971q1.zze = i4 - 1;
        c1971q1.zzd |= 1;
    }

    /* JADX INFO: renamed from: o */
    public static C1968p1 m4037o() {
        return (C1968p1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1940g0.f6649g});
        }
        if (i5 == 3) {
            return new C1971q1();
        }
        if (i5 == 4) {
            return new C1968p1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
