package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p111a.AbstractC1541a;
import p150i1.C2202h0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1713l extends AbstractC1541a {

    /* JADX INFO: renamed from: g */
    public static final Logger f6009g = Logger.getLogger(C1713l.class.getName());

    /* JADX INFO: renamed from: h */
    public static final boolean f6010h = AbstractC1712k0.f6006e;

    /* JADX INFO: renamed from: b */
    public C1671F f6011b;

    /* JADX INFO: renamed from: c */
    public final byte[] f6012c;

    /* JADX INFO: renamed from: d */
    public final int f6013d;

    /* JADX INFO: renamed from: e */
    public int f6014e;

    /* JADX INFO: renamed from: f */
    public final C2202h0 f6015f;

    public C1713l(C2202h0 c2202h0, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f6012c = new byte[iMax];
        this.f6013d = iMax;
        this.f6015f = c2202h0;
    }

    /* JADX INFO: renamed from: o0 */
    public static int m3510o0(int i4, C1703g c1703g) {
        int iM3512q0 = m3512q0(i4);
        int size = c1703g.size();
        return m3513r0(size) + size + iM3512q0;
    }

    /* JADX INFO: renamed from: p0 */
    public static int m3511p0(String str) {
        int length;
        try {
            length = AbstractC1718n0.m3544a(str);
        } catch (C1716m0 unused) {
            length = str.getBytes(AbstractC1734x.f6052a).length;
        }
        return m3513r0(length) + length;
    }

    /* JADX INFO: renamed from: q0 */
    public static int m3512q0(int i4) {
        return m3513r0(i4 << 3);
    }

    /* JADX INFO: renamed from: r0 */
    public static int m3513r0(int i4) {
        return (352 - (Integer.numberOfLeadingZeros(i4) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: s0 */
    public static int m3514s0(long j4) {
        return (640 - (Long.numberOfLeadingZeros(j4) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m3515A0(int i4, int i5) {
        m3535u0(14);
        m3531l0(i4, 5);
        m3529j0(i5);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m3516B0(int i4) throws IOException {
        m3535u0(4);
        m3529j0(i4);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m3517C0(long j4, int i4) {
        m3535u0(18);
        m3531l0(i4, 1);
        m3530k0(j4);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m3518D0(long j4) throws IOException {
        m3535u0(8);
        m3530k0(j4);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m3519E0(int i4, int i5) throws IOException {
        m3535u0(20);
        m3531l0(i4, 0);
        if (i5 >= 0) {
            m3532m0(i5);
        } else {
            m3533n0(i5);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m3520F0(int i4) throws IOException {
        if (i4 >= 0) {
            m3526L0(i4);
        } else {
            m3528N0(i4);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m3521G0(int i4, AbstractC1691a abstractC1691a, InterfaceC1688X interfaceC1688X) throws IOException {
        m3524J0(i4, 2);
        m3526L0(abstractC1691a.mo3415a(interfaceC1688X));
        interfaceC1688X.mo3357b(abstractC1691a, this.f6011b);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m3522H0(int i4, String str) throws IOException {
        m3524J0(i4, 2);
        m3523I0(str);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m3523I0(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM3513r0 = m3513r0(length);
            int i4 = iM3513r0 + length;
            int i5 = this.f6013d;
            if (i4 > i5) {
                byte[] bArr = new byte[length];
                int iMo3542z = AbstractC1718n0.f6020a.mo3542z(str, bArr, 0, length);
                m3526L0(iMo3542z);
                m3537w0(bArr, 0, iMo3542z);
                return;
            }
            if (i4 > i5 - this.f6014e) {
                m3534t0();
            }
            int iM3513r1 = m3513r0(str.length());
            int i6 = this.f6014e;
            byte[] bArr2 = this.f6012c;
            try {
                if (iM3513r1 == iM3513r0) {
                    int i7 = i6 + iM3513r1;
                    this.f6014e = i7;
                    int iMo3542z2 = AbstractC1718n0.f6020a.mo3542z(str, bArr2, i7, i5 - i7);
                    this.f6014e = i6;
                    m3532m0((iMo3542z2 - i6) - iM3513r1);
                    this.f6014e = iMo3542z2;
                } else {
                    int iM3544a = AbstractC1718n0.m3544a(str);
                    m3532m0(iM3544a);
                    this.f6014e = AbstractC1718n0.f6020a.mo3542z(str, bArr2, this.f6014e, iM3544a);
                }
            } catch (C1716m0 e2) {
                this.f6014e = i6;
                throw e2;
            } catch (ArrayIndexOutOfBoundsException e4) {
                throw new C1711k(e4);
            }
        } catch (C1716m0 e5) {
            f6009g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
            byte[] bytes = str.getBytes(AbstractC1734x.f6052a);
            try {
                m3526L0(bytes.length);
                mo2844W(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e6) {
                throw new C1711k(e6);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m3524J0(int i4, int i5) {
        m3526L0((i4 << 3) | i5);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m3525K0(int i4, int i5) throws IOException {
        m3535u0(20);
        m3531l0(i4, 0);
        m3532m0(i5);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m3526L0(int i4) throws IOException {
        m3535u0(5);
        m3532m0(i4);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m3527M0(long j4, int i4) {
        m3535u0(20);
        m3531l0(i4, 0);
        m3533n0(j4);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m3528N0(long j4) throws IOException {
        m3535u0(10);
        m3533n0(j4);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: W */
    public final void mo2844W(byte[] bArr, int i4, int i5) throws IOException {
        m3537w0(bArr, i4, i5);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3529j0(int i4) {
        int i5 = this.f6014e;
        int i6 = i5 + 1;
        this.f6014e = i6;
        byte[] bArr = this.f6012c;
        bArr[i5] = (byte) (i4 & 255);
        int i7 = i5 + 2;
        this.f6014e = i7;
        bArr[i6] = (byte) ((i4 >> 8) & 255);
        int i8 = i5 + 3;
        this.f6014e = i8;
        bArr[i7] = (byte) ((i4 >> 16) & 255);
        this.f6014e = i5 + 4;
        bArr[i8] = (byte) ((i4 >> 24) & 255);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m3530k0(long j4) {
        int i4 = this.f6014e;
        int i5 = i4 + 1;
        this.f6014e = i5;
        byte[] bArr = this.f6012c;
        bArr[i4] = (byte) (j4 & 255);
        int i6 = i4 + 2;
        this.f6014e = i6;
        bArr[i5] = (byte) ((j4 >> 8) & 255);
        int i7 = i4 + 3;
        this.f6014e = i7;
        bArr[i6] = (byte) ((j4 >> 16) & 255);
        int i8 = i4 + 4;
        this.f6014e = i8;
        bArr[i7] = (byte) (255 & (j4 >> 24));
        int i9 = i4 + 5;
        this.f6014e = i9;
        bArr[i8] = (byte) (((int) (j4 >> 32)) & 255);
        int i10 = i4 + 6;
        this.f6014e = i10;
        bArr[i9] = (byte) (((int) (j4 >> 40)) & 255);
        int i11 = i4 + 7;
        this.f6014e = i11;
        bArr[i10] = (byte) (((int) (j4 >> 48)) & 255);
        this.f6014e = i4 + 8;
        bArr[i11] = (byte) (((int) (j4 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m3531l0(int i4, int i5) {
        m3532m0((i4 << 3) | i5);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m3532m0(int i4) {
        boolean z4 = f6010h;
        byte[] bArr = this.f6012c;
        if (z4) {
            while ((i4 & (-128)) != 0) {
                int i5 = this.f6014e;
                this.f6014e = i5 + 1;
                AbstractC1712k0.m3504j(bArr, i5, (byte) ((i4 | 128) & 255));
                i4 >>>= 7;
            }
            int i6 = this.f6014e;
            this.f6014e = i6 + 1;
            AbstractC1712k0.m3504j(bArr, i6, (byte) i4);
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i7 = this.f6014e;
            this.f6014e = i7 + 1;
            bArr[i7] = (byte) ((i4 | 128) & 255);
            i4 >>>= 7;
        }
        int i8 = this.f6014e;
        this.f6014e = i8 + 1;
        bArr[i8] = (byte) i4;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m3533n0(long j4) {
        boolean z4 = f6010h;
        byte[] bArr = this.f6012c;
        if (z4) {
            while ((j4 & (-128)) != 0) {
                int i4 = this.f6014e;
                this.f6014e = i4 + 1;
                AbstractC1712k0.m3504j(bArr, i4, (byte) ((((int) j4) | 128) & 255));
                j4 >>>= 7;
            }
            int i5 = this.f6014e;
            this.f6014e = i5 + 1;
            AbstractC1712k0.m3504j(bArr, i5, (byte) j4);
            return;
        }
        while ((j4 & (-128)) != 0) {
            int i6 = this.f6014e;
            this.f6014e = i6 + 1;
            bArr[i6] = (byte) ((((int) j4) | 128) & 255);
            j4 >>>= 7;
        }
        int i7 = this.f6014e;
        this.f6014e = i7 + 1;
        bArr[i7] = (byte) j4;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m3534t0() throws IOException {
        this.f6015f.write(this.f6012c, 0, this.f6014e);
        this.f6014e = 0;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m3535u0(int i4) throws IOException {
        if (this.f6013d - this.f6014e < i4) {
            m3534t0();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m3536v0(byte b4) throws IOException {
        if (this.f6014e == this.f6013d) {
            m3534t0();
        }
        int i4 = this.f6014e;
        this.f6014e = i4 + 1;
        this.f6012c[i4] = b4;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3537w0(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f6014e;
        int i7 = this.f6013d;
        int i8 = i7 - i6;
        byte[] bArr2 = this.f6012c;
        if (i8 >= i5) {
            System.arraycopy(bArr, i4, bArr2, i6, i5);
            this.f6014e += i5;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i6, i8);
        int i9 = i4 + i8;
        int i10 = i5 - i8;
        this.f6014e = i7;
        m3534t0();
        if (i10 > i7) {
            this.f6015f.write(bArr, i9, i10);
        } else {
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            this.f6014e = i10;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m3538x0(int i4, boolean z4) throws IOException {
        m3535u0(11);
        m3531l0(i4, 0);
        byte b4 = z4 ? (byte) 1 : (byte) 0;
        int i5 = this.f6014e;
        this.f6014e = i5 + 1;
        this.f6012c[i5] = b4;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m3539y0(int i4, C1703g c1703g) {
        m3524J0(i4, 2);
        m3540z0(c1703g);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m3540z0(C1703g c1703g) throws IOException {
        m3526L0(c1703g.size());
        mo2844W(c1703g.f5982j, c1703g.mo3426g(), c1703g.size());
    }
}
