package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1950j1 extends AbstractC1985v0 {
    private static final C1950j1 zzb;

    static {
        C1950j1 c1950j1 = new C1950j1();
        zzb = c1950j1;
        AbstractC1985v0.m4054k(C1950j1.class, c1950j1);
    }

    /* JADX INFO: renamed from: n */
    public static C1950j1 m3997n() {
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
            return new C1903Q0(zzb, "\u0004\u0000", null);
        }
        if (i5 == 3) {
            return new C1950j1();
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
