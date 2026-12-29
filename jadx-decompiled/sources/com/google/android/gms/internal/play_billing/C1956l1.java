package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1956l1 extends AbstractC1985v0 {
    private static final C1956l1 zzb;
    private int zzd;
    private int zzf;
    private C1947i1 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private InterfaceC1994y0 zzg = C1988w0.f6723m;
    private InterfaceC1997z0 zzh = C1901P0.f6599m;

    static {
        C1956l1 c1956l1 = new C1956l1();
        zzb = c1956l1;
        AbstractC1985v0.m4054k(C1956l1.class, c1956l1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", C1940g0.f6648f, "zzg", C1940g0.f6647e, "zzh", C1992x1.class, "zzi", "zzj", "zzk"});
        }
        if (i5 == 3) {
            return new C1956l1();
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
