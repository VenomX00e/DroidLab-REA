package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C1697d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p005B.AbstractC0025a;
import p106Y2.AbstractC1489d;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C1961n0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final C1961n0 f6679k = new C1961n0(AbstractC1861A0.f6499b);

    /* JADX INFO: renamed from: i */
    public int f6680i = 0;

    /* JADX INFO: renamed from: j */
    public final byte[] f6681j;

    static {
        int i4 = AbstractC1949j0.f6656a;
    }

    public C1961n0(byte[] bArr) {
        bArr.getClass();
        this.f6681j = bArr;
    }

    /* JADX INFO: renamed from: f */
    public static int m4002f(int i4, int i5, int i6) {
        int i7 = i5 - i4;
        if ((i4 | i5 | i7 | (i6 - i5)) >= 0) {
            return i7;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m46h(i4, "Beginning index: ", " < 0"));
        }
        if (i5 < i4) {
            throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i4, i5, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(AbstractC0025a.m45g(i5, i6, "End index: ", " >= "));
    }

    /* JADX INFO: renamed from: g */
    public static C1961n0 m4003g(byte[] bArr, int i4, int i5) {
        m4002f(i4, i4 + i5, bArr.length);
        byte[] bArr2 = new byte[i5];
        System.arraycopy(bArr, i4, bArr2, 0, i5);
        return new C1961n0(bArr2);
    }

    /* JADX INFO: renamed from: b */
    public byte mo3998b(int i4) {
        return this.f6681j[i4];
    }

    /* JADX INFO: renamed from: c */
    public byte mo3999c(int i4) {
        return this.f6681j[i4];
    }

    /* JADX INFO: renamed from: d */
    public int mo4000d() {
        return this.f6681j.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C1961n0) && mo4000d() == ((C1961n0) obj).mo4000d()) {
            if (mo4000d() == 0) {
                return true;
            }
            if (!(obj instanceof C1961n0)) {
                return obj.equals(this);
            }
            C1961n0 c1961n0 = (C1961n0) obj;
            int i4 = this.f6680i;
            int i5 = c1961n0.f6680i;
            if (i4 == 0 || i5 == 0 || i4 == i5) {
                int iMo4000d = mo4000d();
                if (iMo4000d > c1961n0.mo4000d()) {
                    throw new IllegalArgumentException("Length too large: " + iMo4000d + mo4000d());
                }
                if (iMo4000d > c1961n0.mo4000d()) {
                    throw new IllegalArgumentException(AbstractC0025a.m45g(iMo4000d, c1961n0.mo4000d(), "Ran off end of other: 0, ", ", "));
                }
                byte[] bArr = c1961n0.f6681j;
                int i6 = 0;
                int i7 = 0;
                while (i6 < iMo4000d) {
                    if (this.f6681j[i6] == bArr[i7]) {
                        i6++;
                        i7++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f6680i;
        if (i4 != 0) {
            return i4;
        }
        int iMo4000d = mo4000d();
        int i5 = iMo4000d;
        for (int i6 = 0; i6 < iMo4000d; i6++) {
            i5 = (i5 * 31) + this.f6681j[i6];
        }
        if (i5 == 0) {
            i5 = 1;
        }
        this.f6680i = i5;
        return i5;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1697d(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo4000d = mo4000d();
        if (mo4000d() <= 50) {
            strConcat = AbstractC1541a.m2816Y(this);
        } else {
            int iM4002f = m4002f(0, 47, mo4000d());
            strConcat = AbstractC1541a.m2816Y(iM4002f == 0 ? f6679k : new C1958m0(this.f6681j, iM4002f)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo4000d);
        sb.append(" contents=\"");
        return AbstractC1489d.m2667q(sb, strConcat, "\">");
    }
}
