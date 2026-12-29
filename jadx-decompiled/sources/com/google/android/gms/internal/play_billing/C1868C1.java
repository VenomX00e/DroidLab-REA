package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1868C1 extends AbstractC1985v0 {
    private static final C1868C1 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        C1868C1 c1868c1 = new C1868C1();
        zzb = c1868c1;
        AbstractC1985v0.m4054k(C1868C1.class, c1868c1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m3811n(C1868C1 c1868c1, boolean z4) {
        c1868c1.zzd |= 8;
        c1868c1.zzh = z4;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m3812o(C1868C1 c1868c1) {
        c1868c1.zzd |= 16;
        c1868c1.zzi = 0;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m3813p(C1868C1 c1868c1, long j4) {
        c1868c1.zzd |= 4;
        c1868c1.zzg = j4;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m3814q(C1868C1 c1868c1) {
        c1868c1.zzd |= 2;
        c1868c1.zzf = true;
    }

    /* JADX INFO: renamed from: r */
    public static C1865B1 m3815r() {
        return (C1865B1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i5 == 3) {
            return new C1868C1();
        }
        if (i5 == 4) {
            return new C1865B1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
