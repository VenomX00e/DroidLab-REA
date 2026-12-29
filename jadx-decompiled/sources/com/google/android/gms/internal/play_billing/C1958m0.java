package com.google.android.gms.internal.play_billing;

import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1958m0 extends C1961n0 {

    /* JADX INFO: renamed from: l */
    public final int f6677l;

    public C1958m0(byte[] bArr, int i4) {
        super(bArr);
        C1961n0.m4002f(0, i4, bArr.length);
        this.f6677l = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.C1961n0
    /* JADX INFO: renamed from: b */
    public final byte mo3998b(int i4) {
        int i5 = this.f6677l;
        if (((i5 - (i4 + 1)) | i4) >= 0) {
            return this.f6681j[i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC1489d.m2665o(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.play_billing.C1961n0
    /* JADX INFO: renamed from: c */
    public final byte mo3999c(int i4) {
        return this.f6681j[i4];
    }

    @Override // com.google.android.gms.internal.play_billing.C1961n0
    /* JADX INFO: renamed from: d */
    public final int mo4000d() {
        return this.f6677l;
    }
}
