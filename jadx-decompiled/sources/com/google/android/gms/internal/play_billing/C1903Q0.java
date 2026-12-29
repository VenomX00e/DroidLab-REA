package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1903Q0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1943h0 f6602a;

    /* JADX INFO: renamed from: b */
    public final String f6603b;

    /* JADX INFO: renamed from: c */
    public final Object[] f6604c;

    /* JADX INFO: renamed from: d */
    public final int f6605d;

    public C1903Q0(AbstractC1943h0 abstractC1943h0, String str, Object[] objArr) {
        this.f6602a = abstractC1943h0;
        this.f6603b = str;
        this.f6604c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f6605d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i5 = 1;
        int i6 = 13;
        while (true) {
            int i7 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f6605d = i4 | (cCharAt2 << i6);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i6;
                i6 += 13;
                i5 = i7;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3876a() {
        int i4 = this.f6605d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}
