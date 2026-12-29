package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p005B.AbstractC0025a;
import p019D3.AbstractC0388i;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: loaded from: classes.dex */
public class C1703g implements Iterable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final C1703g f5979k = new C1703g(AbstractC1734x.f6053b);

    /* JADX INFO: renamed from: l */
    public static final C1699e f5980l;

    /* JADX INFO: renamed from: i */
    public int f5981i = 0;

    /* JADX INFO: renamed from: j */
    public final byte[] f5982j;

    static {
        f5980l = AbstractC1695c.m3419a() ? new C1699e(1) : new C1699e(0);
    }

    public C1703g(byte[] bArr) {
        bArr.getClass();
        this.f5982j = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static int m3430c(int i4, int i5, int i6) {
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

    /* JADX INFO: renamed from: d */
    public static C1703g m3431d(byte[] bArr, int i4, int i5) {
        byte[] bArrCopyOfRange;
        m3430c(i4, i4 + i5, bArr.length);
        switch (f5980l.f5970a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5 + i4);
                break;
            default:
                bArrCopyOfRange = new byte[i5];
                System.arraycopy(bArr, i4, bArrCopyOfRange, 0, i5);
                break;
        }
        return new C1703g(bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: b */
    public byte mo3424b(int i4) {
        return this.f5982j[i4];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1703g) || size() != ((C1703g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1703g)) {
            return obj.equals(this);
        }
        C1703g c1703g = (C1703g) obj;
        int i4 = this.f5981i;
        int i5 = c1703g.f5981i;
        if (i4 != 0 && i5 != 0 && i4 != i5) {
            return false;
        }
        int size = size();
        if (size > c1703g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1703g.size()) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(size, "Ran off end of other: 0, ", ", ");
            sbM2668r.append(c1703g.size());
            throw new IllegalArgumentException(sbM2668r.toString());
        }
        byte[] bArr = c1703g.f5982j;
        int iMo3426g = mo3426g() + size;
        int iMo3426g2 = mo3426g();
        int iMo3426g3 = c1703g.mo3426g();
        while (iMo3426g2 < iMo3426g) {
            if (this.f5982j[iMo3426g2] != bArr[iMo3426g3]) {
                return false;
            }
            iMo3426g2++;
            iMo3426g3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public void mo3425f(byte[] bArr, int i4) {
        System.arraycopy(this.f5982j, 0, bArr, 0, i4);
    }

    /* JADX INFO: renamed from: g */
    public int mo3426g() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public byte mo3427h(int i4) {
        return this.f5982j[i4];
    }

    public final int hashCode() {
        int i4 = this.f5981i;
        if (i4 != 0) {
            return i4;
        }
        int size = size();
        int iMo3426g = mo3426g();
        int i5 = size;
        for (int i6 = iMo3426g; i6 < iMo3426g + size; i6++) {
            i5 = (i5 * 31) + this.f5982j[i6];
        }
        if (i5 == 0) {
            i5 = 1;
        }
        this.f5981i = i5;
        return i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1697d(this);
    }

    public int size() {
        return this.f5982j.length;
    }

    public final String toString() {
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC0388i.m951w(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iM3430c = m3430c(0, 47, size());
            sb.append(AbstractC0388i.m951w(iM3430c == 0 ? f5979k : new C1701f(this.f5982j, mo3426g(), iM3430c)));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return AbstractC1489d.m2667q(sb2, string, "\">");
    }
}
