package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1992x1 extends AbstractC1985v0 {
    private static final C1992x1 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC1997z0 zze = C1901P0.f6599m;
    private String zzg = "";

    static {
        C1992x1 c1992x1 = new C1992x1();
        zzb = c1992x1;
        AbstractC1985v0.m4054k(C1992x1.class, c1992x1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i5 == 3) {
            return new C1992x1();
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
