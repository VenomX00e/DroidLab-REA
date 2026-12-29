package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1962n1 extends AbstractC1985v0 {
    private static final C1962n1 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        C1962n1 c1962n1 = new C1962n1();
        zzb = c1962n1;
        AbstractC1985v0.m4054k(C1962n1.class, c1962n1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m4004n(C1962n1 c1962n1, int i4) {
        c1962n1.zzd |= 128;
        c1962n1.zzl = i4;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m4005o(C1962n1 c1962n1, int i4) {
        c1962n1.zzd |= 256;
        c1962n1.zzm = i4;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m4006p(C1962n1 c1962n1, int i4) {
        c1962n1.zzd |= 8;
        c1962n1.zzh = i4;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m4007q(C1962n1 c1962n1, long j4) {
        c1962n1.zzd |= 16;
        c1962n1.zzi = j4;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m4008r(C1962n1 c1962n1, long j4) {
        c1962n1.zzd |= 32;
        c1962n1.zzj = j4;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m4009s(C1962n1 c1962n1) {
        c1962n1.zzd |= 512;
        c1962n1.zzn = 772604006L;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m4010t(C1962n1 c1962n1, String str) {
        str.getClass();
        c1962n1.zzd |= 4;
        c1962n1.zzg = str;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m4011u(C1962n1 c1962n1) {
        c1962n1.zzd |= 64;
        c1962n1.zzk = false;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m4012v(C1962n1 c1962n1) {
        c1962n1.zzd |= 1;
        c1962n1.zze = "8.0.0";
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m4013w(C1962n1 c1962n1, String str) {
        c1962n1.zzd |= 2;
        c1962n1.zzf = str;
    }

    /* JADX INFO: renamed from: x */
    public static C1959m1 m4014x() {
        return (C1959m1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i5 == 3) {
            return new C1962n1();
        }
        if (i5 == 4) {
            return new C1959m1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
