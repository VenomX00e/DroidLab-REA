package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1998z1 extends AbstractC1985v0 {
    private static final C1998z1 zzb;
    private int zzd;
    private C1947i1 zze;
    private long zzf;

    static {
        C1998z1 c1998z1 = new C1998z1();
        zzb = c1998z1;
        AbstractC1985v0.m4054k(C1998z1.class, c1998z1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m4082n(C1998z1 c1998z1, C1947i1 c1947i1) {
        c1998z1.zze = c1947i1;
        c1998z1.zzd |= 1;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m4083o(C1998z1 c1998z1, long j4) {
        c1998z1.zzd |= 2;
        c1998z1.zzf = j4;
    }

    /* JADX INFO: renamed from: p */
    public static C1995y1 m4084p() {
        return (C1995y1) zzb.m4056f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1985v0
    /* JADX INFO: renamed from: d */
    public final Object mo3806d(int i4) {
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (byte) 1;
        }
        if (i5 == 2) {
            return new C1903Q0(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i5 == 3) {
            return new C1998z1();
        }
        if (i5 == 4) {
            return new C1995y1(zzb);
        }
        if (i5 == 5) {
            return zzb;
        }
        throw null;
    }
}
