package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1928c0 extends AbstractC1985v0 {
    private static final C1928c0 zzb;
    private int zzd;
    private C1937f0 zze;
    private C1937f0 zzf;
    private int zzg;

    static {
        C1928c0 c1928c0 = new C1928c0();
        zzb = c1928c0;
        AbstractC1985v0.m4054k(C1928c0.class, c1928c0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", C1940g0.f6644b});
        }
        if (i5 == 3) {
            return new C1928c0();
        }
        if (i5 == 4) {
            return new C1925b0(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
