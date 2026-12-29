package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1980t1 extends AbstractC1985v0 {
    private static final C1980t1 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C1980t1 c1980t1 = new C1980t1();
        zzb = c1980t1;
        AbstractC1985v0.m4054k(C1980t1.class, c1980t1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C1940g0.f6650h, "zzf"});
        }
        if (i5 == 3) {
            return new C1980t1();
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
