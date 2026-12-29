package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C1711k;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p005B.AbstractC0025a;
import p080R0.AbstractC1312d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1964o0 extends AbstractC1312d {

    /* JADX INFO: renamed from: i */
    public static final Logger f6686i = Logger.getLogger(C1964o0.class.getName());

    /* JADX INFO: renamed from: j */
    public static final boolean f6687j = AbstractC1923a1.f6634e;

    /* JADX INFO: renamed from: e */
    public C1879G0 f6688e;

    /* JADX INFO: renamed from: f */
    public final byte[] f6689f;

    /* JADX INFO: renamed from: g */
    public final int f6690g;

    /* JADX INFO: renamed from: h */
    public int f6691h;

    public C1964o0(byte[] bArr, int i4) {
        int length = bArr.length;
        if (((length - i4) | i4) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(AbstractC0025a.m45g(length, i4, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f6689f = bArr;
        this.f6691h = 0;
        this.f6690g = i4;
    }

    /* JADX INFO: renamed from: V */
    public static int m4016V(String str) {
        int length;
        try {
            length = AbstractC1929c1.m3954c(str);
        } catch (C1926b1 unused) {
            length = str.getBytes(AbstractC1861A0.f6498a).length;
        }
        return m4017W(length) + length;
    }

    /* JADX INFO: renamed from: W */
    public static int m4017W(int i4) {
        return (352 - (Integer.numberOfLeadingZeros(i4) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: X */
    public static int m4018X(long j4) {
        return (640 - (Long.numberOfLeadingZeros(j4) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: Y */
    public final void m4019Y(byte[] bArr, int i4) throws C1711k {
        try {
            System.arraycopy(bArr, 0, this.f6689f, this.f6691h, i4);
            this.f6691h += i4;
        } catch (IndexOutOfBoundsException e2) {
            throw new C1711k(this.f6691h, this.f6690g, i4, e2);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m4020Z(int i4, C1961n0 c1961n0) throws C1711k {
        m4030j0((i4 << 3) | 2);
        m4030j0(c1961n0.mo4000d());
        m4019Y(c1961n0.f6681j, c1961n0.mo4000d());
    }

    /* JADX INFO: renamed from: a0 */
    public final void m4021a0(int i4, int i5) throws C1711k {
        m4030j0((i4 << 3) | 5);
        m4022b0(i5);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m4022b0(int i4) throws C1711k {
        int i5 = this.f6691h;
        try {
            byte[] bArr = this.f6689f;
            bArr[i5] = (byte) i4;
            bArr[i5 + 1] = (byte) (i4 >> 8);
            bArr[i5 + 2] = (byte) (i4 >> 16);
            bArr[i5 + 3] = (byte) (i4 >> 24);
            this.f6691h = i5 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new C1711k(i5, this.f6690g, 4, e2);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m4023c0(long j4, int i4) throws C1711k {
        m4030j0((i4 << 3) | 1);
        m4024d0(j4);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4024d0(long j4) throws C1711k {
        int i4 = this.f6691h;
        try {
            byte[] bArr = this.f6689f;
            bArr[i4] = (byte) j4;
            bArr[i4 + 1] = (byte) (j4 >> 8);
            bArr[i4 + 2] = (byte) (j4 >> 16);
            bArr[i4 + 3] = (byte) (j4 >> 24);
            bArr[i4 + 4] = (byte) (j4 >> 32);
            bArr[i4 + 5] = (byte) (j4 >> 40);
            bArr[i4 + 6] = (byte) (j4 >> 48);
            bArr[i4 + 7] = (byte) (j4 >> 56);
            this.f6691h = i4 + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new C1711k(i4, this.f6690g, 8, e2);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4025e0(int i4, int i5) throws C1711k {
        m4030j0(i4 << 3);
        m4026f0(i5);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4026f0(int i4) throws C1711k {
        if (i4 >= 0) {
            m4030j0(i4);
        } else {
            m4032l0(i4);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m4027g0(int i4, String str) throws C1711k {
        m4030j0((i4 << 3) | 2);
        int i5 = this.f6691h;
        try {
            int iM4017W = m4017W(str.length() * 3);
            int iM4017W2 = m4017W(str.length());
            int i6 = this.f6690g;
            byte[] bArr = this.f6689f;
            if (iM4017W2 != iM4017W) {
                m4030j0(AbstractC1929c1.m3954c(str));
                int i7 = this.f6691h;
                this.f6691h = AbstractC1929c1.m3953b(str, bArr, i7, i6 - i7);
            } else {
                int i8 = i5 + iM4017W2;
                this.f6691h = i8;
                int iM3953b = AbstractC1929c1.m3953b(str, bArr, i8, i6 - i8);
                this.f6691h = i5;
                m4030j0((iM3953b - i5) - iM4017W2);
                this.f6691h = iM3953b;
            }
        } catch (C1926b1 e2) {
            this.f6691h = i5;
            f6686i.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(AbstractC1861A0.f6498a);
            try {
                int length = bytes.length;
                m4030j0(length);
                m4019Y(bytes, length);
            } catch (IndexOutOfBoundsException e4) {
                throw new C1711k(e4);
            }
        } catch (IndexOutOfBoundsException e5) {
            throw new C1711k(e5);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m4028h0(int i4, int i5) throws C1711k {
        m4030j0((i4 << 3) | i5);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m4029i0(int i4, int i5) throws C1711k {
        m4030j0(i4 << 3);
        m4030j0(i5);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m4030j0(int i4) throws C1711k {
        int i5;
        int i6 = this.f6691h;
        while (true) {
            int i7 = i4 & (-128);
            byte[] bArr = this.f6689f;
            if (i7 == 0) {
                i5 = i6 + 1;
                bArr[i6] = (byte) i4;
                this.f6691h = i5;
                return;
            } else {
                i5 = i6 + 1;
                try {
                    bArr[i6] = (byte) (i4 | 128);
                    i4 >>>= 7;
                    i6 = i5;
                } catch (IndexOutOfBoundsException e2) {
                    throw new C1711k(i5, this.f6690g, 1, e2);
                }
            }
            throw new C1711k(i5, this.f6690g, 1, e2);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4031k0(long j4, int i4) throws C1711k {
        m4030j0(i4 << 3);
        m4032l0(j4);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4032l0(long j4) throws C1711k {
        int i4;
        int i5 = this.f6691h;
        boolean z4 = f6687j;
        int i6 = this.f6690g;
        byte[] bArr = this.f6689f;
        if (!z4 || i6 - i5 < 10) {
            long j5 = j4;
            while ((j5 & (-128)) != 0) {
                i4 = i5 + 1;
                try {
                    bArr[i5] = (byte) (((int) j5) | 128);
                    j5 >>>= 7;
                    i5 = i4;
                } catch (IndexOutOfBoundsException e2) {
                    throw new C1711k(i4, i6, 1, e2);
                }
            }
            i4 = i5 + 1;
            bArr[i5] = (byte) j5;
        } else {
            long j6 = j4;
            while ((j6 & (-128)) != 0) {
                AbstractC1923a1.f6632c.mo3912d(bArr, AbstractC1923a1.f6635f + ((long) i5), (byte) (((int) j6) | 128));
                j6 >>>= 7;
                i5++;
            }
            i4 = i5 + 1;
            AbstractC1923a1.f6632c.mo3912d(bArr, AbstractC1923a1.f6635f + ((long) i5), (byte) j6);
        }
        this.f6691h = i4;
    }
}
