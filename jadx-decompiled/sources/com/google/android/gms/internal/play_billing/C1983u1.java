package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1983u1 extends AbstractC1985v0 {
    private static final C1983u1 zzb;
    private int zzd;
    private InterfaceC1997z0 zze = C1901P0.f6599m;
    private String zzf = "";
    private boolean zzg;

    static {
        C1983u1 c1983u1 = new C1983u1();
        zzb = c1983u1;
        AbstractC1985v0.m4054k(C1983u1.class, c1983u1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m4048n(C1983u1 c1983u1, boolean z4) {
        c1983u1.zzd |= 2;
        c1983u1.zzg = z4;
    }

    /* JADX INFO: renamed from: o */
    public static C1983u1 m4049o() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C1980t1.class, "zzf", "zzg"});
        }
        if (i5 == 3) {
            return new C1983u1();
        }
        if (i5 == 4) {
            return new C1977s1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
