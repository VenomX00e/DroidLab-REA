package com.google.android.gms.internal.play_billing;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1947i1 extends AbstractC1985v0 {
    private static final C1947i1 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        C1947i1 c1947i1 = new C1947i1();
        zzb = c1947i1;
        AbstractC1985v0.m4054k(C1947i1.class, c1947i1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m3990n(C1947i1 c1947i1, String str) {
        c1947i1.zzd |= 8;
        c1947i1.zzh = str;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m3991o(C1947i1 c1947i1, String str) {
        str.getClass();
        c1947i1.zzd |= 2;
        c1947i1.zzf = str;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m3992p(C1947i1 c1947i1, int i4) {
        c1947i1.zzd |= 16;
        c1947i1.zzi = i4;
    }

    /* JADX INFO: renamed from: q */
    public static void m3993q(C1947i1 c1947i1, int i4) {
        c1947i1.zzg = AbstractC1489d.m2656f(i4);
        c1947i1.zzd |= 4;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m3994r(C1947i1 c1947i1, int i4) {
        c1947i1.zzd |= 1;
        c1947i1.zze = i4;
    }

    /* JADX INFO: renamed from: s */
    public static C1944h1 m3995s() {
        return (C1944h1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C1940g0.f6646d, "zzh", "zzi"});
        }
        if (i5 == 3) {
            return new C1947i1();
        }
        if (i5 == 4) {
            return new C1944h1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
