package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1937f0 extends AbstractC1985v0 {
    private static final C1937f0 zzb;
    private int zzd;
    private String zze = "";

    static {
        C1937f0 c1937f0 = new C1937f0();
        zzb = c1937f0;
        AbstractC1985v0.m4054k(C1937f0.class, c1937f0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i5 == 3) {
            return new C1937f0();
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
