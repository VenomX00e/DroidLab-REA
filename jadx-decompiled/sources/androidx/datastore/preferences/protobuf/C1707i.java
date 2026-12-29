package androidx.datastore.preferences.protobuf;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import p005B.AbstractC0025a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1707i extends AbstractC1709j {

    /* JADX INFO: renamed from: c */
    public final FileInputStream f5991c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5992d;

    /* JADX INFO: renamed from: e */
    public int f5993e;

    /* JADX INFO: renamed from: f */
    public int f5994f;

    /* JADX INFO: renamed from: g */
    public int f5995g;

    /* JADX INFO: renamed from: h */
    public int f5996h;

    /* JADX INFO: renamed from: i */
    public int f5997i;

    /* JADX INFO: renamed from: j */
    public int f5998j = Integer.MAX_VALUE;

    public C1707i(FileInputStream fileInputStream) {
        Charset charset = AbstractC1734x.f6052a;
        this.f5991c = fileInputStream;
        this.f5992d = new byte[4096];
        this.f5993e = 0;
        this.f5995g = 0;
        this.f5997i = 0;
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m3472A(int i4) throws IOException {
        if (i4 == 0) {
            return AbstractC1734x.f6053b;
        }
        if (i4 < 0) {
            throw C1736z.m3564d();
        }
        int i5 = this.f5997i;
        int i6 = this.f5995g;
        int i7 = i5 + i6 + i4;
        if (i7 - Integer.MAX_VALUE > 0) {
            throw new C1736z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i8 = this.f5998j;
        if (i7 > i8) {
            m3481J((i8 - i5) - i6);
            throw C1736z.m3565e();
        }
        int i9 = this.f5993e - i6;
        int i10 = i4 - i9;
        FileInputStream fileInputStream = this.f5991c;
        if (i10 >= 4096) {
            try {
                if (i10 > fileInputStream.available()) {
                    return null;
                }
            } catch (C1736z e2) {
                e2.f6054i = true;
                throw e2;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f5992d, this.f5995g, bArr, 0, i9);
        this.f5997i += this.f5993e;
        this.f5995g = 0;
        this.f5993e = 0;
        while (i9 < i4) {
            try {
                int i11 = fileInputStream.read(bArr, i9, i4 - i9);
                if (i11 == -1) {
                    throw C1736z.m3565e();
                }
                this.f5997i += i11;
                i9 += i11;
            } catch (C1736z e4) {
                e4.f6054i = true;
                throw e4;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: B */
    public final ArrayList m3473B(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, 4096);
            byte[] bArr = new byte[iMin];
            int i5 = 0;
            while (i5 < iMin) {
                int i6 = this.f5991c.read(bArr, i5, iMin - i5);
                if (i6 == -1) {
                    throw C1736z.m3565e();
                }
                this.f5997i += i6;
                i5 += i6;
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public final int m3474C() throws C1736z {
        int i4 = this.f5995g;
        if (this.f5993e - i4 < 4) {
            m3480I(4);
            i4 = this.f5995g;
        }
        this.f5995g = i4 + 4;
        byte[] bArr = this.f5992d;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: D */
    public final long m3475D() throws C1736z {
        int i4 = this.f5995g;
        if (this.f5993e - i4 < 8) {
            m3480I(8);
            i4 = this.f5995g;
        }
        this.f5995g = i4 + 8;
        byte[] bArr = this.f5992d;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: E */
    public final int m3476E() {
        int i4;
        int i5 = this.f5995g;
        int i6 = this.f5993e;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f5992d;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                this.f5995g = i7;
                return b4;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b4;
                if (i9 < 0) {
                    i4 = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        i4 = i11 ^ 16256;
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            i4 = (-2080896) ^ i13;
                        } else {
                            i10 = i5 + 5;
                            byte b5 = bArr[i12];
                            int i14 = (i13 ^ (b5 << 28)) ^ 266354560;
                            if (b5 < 0) {
                                i12 = i5 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i5 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i5 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i5 + 9;
                                            if (bArr[i12] < 0) {
                                                int i15 = i5 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i8 = i15;
                                                    i4 = i14;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4 = i14;
                            }
                            i4 = i14;
                        }
                        i8 = i12;
                    }
                    i8 = i10;
                }
                this.f5995g = i8;
                return i4;
            }
        }
        return (int) m3478G();
    }

    /* JADX INFO: renamed from: F */
    public final long m3477F() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.f5995g;
        int i5 = this.f5993e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f5992d;
            byte b4 = bArr[i4];
            if (b4 >= 0) {
                this.f5995g = i6;
                return b4;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b4;
                if (i8 < 0) {
                    j4 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        j4 = i10 ^ 16256;
                        i7 = i9;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            j7 = (-2080896) ^ i12;
                        } else {
                            long j8 = i12;
                            i7 = i4 + 5;
                            long j9 = j8 ^ (((long) bArr[i11]) << 28);
                            if (j9 >= 0) {
                                j6 = 266354560;
                            } else {
                                i11 = i4 + 6;
                                long j10 = j9 ^ (((long) bArr[i7]) << 35);
                                if (j10 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i7 = i4 + 7;
                                    j9 = j10 ^ (((long) bArr[i11]) << 42);
                                    if (j9 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i11 = i4 + 8;
                                        j10 = j9 ^ (((long) bArr[i7]) << 49);
                                        if (j10 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i7 = i4 + 9;
                                            long j11 = (j10 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j11 < 0) {
                                                int i13 = i4 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i7 = i13;
                                                }
                                            }
                                            j4 = j11;
                                        }
                                    }
                                }
                                j7 = j5 ^ j10;
                            }
                            j4 = j6 ^ j9;
                        }
                        i7 = i11;
                        j4 = j7;
                    }
                }
                this.f5995g = i7;
                return j4;
            }
        }
        return m3478G();
    }

    /* JADX INFO: renamed from: G */
    public final long m3478G() throws C1736z {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f5995g == this.f5993e) {
                m3480I(1);
            }
            int i5 = this.f5995g;
            this.f5995g = i5 + 1;
            byte b4 = this.f5992d[i5];
            j4 |= ((long) (b4 & 127)) << i4;
            if ((b4 & 128) == 0) {
                return j4;
            }
        }
        throw C1736z.m3563c();
    }

    /* JADX INFO: renamed from: H */
    public final void m3479H() {
        int i4 = this.f5993e + this.f5994f;
        this.f5993e = i4;
        int i5 = this.f5997i + i4;
        int i6 = this.f5998j;
        if (i5 <= i6) {
            this.f5994f = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f5994f = i7;
        this.f5993e = i4 - i7;
    }

    /* JADX INFO: renamed from: I */
    public final void m3480I(int i4) throws C1736z {
        if (m3482K(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.f5997i) - this.f5995g) {
            throw C1736z.m3565e();
        }
        throw new C1736z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: J */
    public final void m3481J(int i4) throws C1736z {
        int i5 = this.f5993e;
        int i6 = this.f5995g;
        int i7 = i5 - i6;
        if (i4 <= i7 && i4 >= 0) {
            this.f5995g = i6 + i4;
            return;
        }
        FileInputStream fileInputStream = this.f5991c;
        if (i4 < 0) {
            throw C1736z.m3564d();
        }
        int i8 = this.f5997i;
        int i9 = i8 + i6;
        int i10 = i9 + i4;
        int i11 = this.f5998j;
        if (i10 > i11) {
            m3481J((i11 - i8) - i6);
            throw C1736z.m3565e();
        }
        this.f5997i = i9;
        this.f5993e = 0;
        this.f5995g = 0;
        while (i7 < i4) {
            long j4 = i4 - i7;
            try {
                try {
                    long jSkip = fileInputStream.skip(j4);
                    if (jSkip < 0 || jSkip > j4) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i7 += (int) jSkip;
                    }
                } catch (C1736z e2) {
                    e2.f6054i = true;
                    throw e2;
                }
            } catch (Throwable th) {
                this.f5997i += i7;
                m3479H();
                throw th;
            }
        }
        this.f5997i += i7;
        m3479H();
        if (i7 >= i4) {
            return;
        }
        int i12 = this.f5993e;
        int i13 = i12 - this.f5995g;
        this.f5995g = i12;
        m3480I(1);
        while (true) {
            int i14 = i4 - i13;
            int i15 = this.f5993e;
            if (i14 <= i15) {
                this.f5995g = i14;
                return;
            } else {
                i13 += i15;
                this.f5995g = i15;
                m3480I(1);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m3482K(int i4) throws IOException {
        FileInputStream fileInputStream = this.f5991c;
        int i5 = this.f5995g;
        int i6 = i5 + i4;
        int i7 = this.f5993e;
        if (i6 <= i7) {
            throw new IllegalStateException(AbstractC0025a.m46h(i4, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i8 = this.f5997i;
        if (i4 <= (Integer.MAX_VALUE - i8) - i5 && i8 + i5 + i4 <= this.f5998j) {
            byte[] bArr = this.f5992d;
            if (i5 > 0) {
                if (i7 > i5) {
                    System.arraycopy(bArr, i5, bArr, 0, i7 - i5);
                }
                this.f5997i += i5;
                this.f5993e -= i5;
                this.f5995g = 0;
            }
            int i9 = this.f5993e;
            try {
                int i10 = fileInputStream.read(bArr, i9, Math.min(bArr.length - i9, (Integer.MAX_VALUE - this.f5997i) - i9));
                if (i10 == 0 || i10 < -1 || i10 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i10 + "\nThe InputStream implementation is buggy.");
                }
                if (i10 > 0) {
                    this.f5993e += i10;
                    m3479H();
                    if (this.f5993e >= i4) {
                        return true;
                    }
                    return m3482K(i4);
                }
            } catch (C1736z e2) {
                e2.f6054i = true;
                throw e2;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: a */
    public final void mo3439a(int i4) throws C1736z {
        if (this.f5996h != i4) {
            throw new C1736z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: b */
    public final int mo3440b() {
        return this.f5997i + this.f5995g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: c */
    public final boolean mo3441c() {
        return this.f5995g == this.f5993e && !m3482K(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: d */
    public final void mo3442d(int i4) {
        this.f5998j = i4;
        m3479H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: e */
    public final int mo3443e(int i4) throws C1736z {
        if (i4 < 0) {
            throw C1736z.m3564d();
        }
        int i5 = this.f5997i + this.f5995g + i4;
        if (i5 < 0) {
            throw new C1736z("Failed to parse the message.");
        }
        int i6 = this.f5998j;
        if (i5 > i6) {
            throw C1736z.m3565e();
        }
        this.f5998j = i5;
        m3479H();
        return i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: f */
    public final boolean mo3444f() {
        return m3477F() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: g */
    public final C1703g mo3445g() throws IOException {
        int iM3476E = m3476E();
        int i4 = this.f5993e;
        int i5 = this.f5995g;
        int i6 = i4 - i5;
        byte[] bArr = this.f5992d;
        if (iM3476E <= i6 && iM3476E > 0) {
            C1703g c1703gM3431d = C1703g.m3431d(bArr, i5, iM3476E);
            this.f5995g += iM3476E;
            return c1703gM3431d;
        }
        if (iM3476E == 0) {
            return C1703g.f5979k;
        }
        if (iM3476E < 0) {
            throw C1736z.m3564d();
        }
        byte[] bArrM3472A = m3472A(iM3476E);
        if (bArrM3472A != null) {
            return C1703g.m3431d(bArrM3472A, 0, bArrM3472A.length);
        }
        int i7 = this.f5995g;
        int i8 = this.f5993e;
        int length = i8 - i7;
        this.f5997i += i8;
        this.f5995g = 0;
        this.f5993e = 0;
        ArrayList arrayListM3473B = m3473B(iM3476E - length);
        byte[] bArr2 = new byte[iM3476E];
        System.arraycopy(bArr, i7, bArr2, 0, length);
        int size = arrayListM3473B.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayListM3473B.get(i9);
            i9++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1703g c1703g = C1703g.f5979k;
        return new C1703g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: h */
    public final double mo3446h() {
        return Double.longBitsToDouble(m3475D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: i */
    public final int mo3447i() {
        return m3476E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: j */
    public final int mo3448j() {
        return m3474C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: k */
    public final long mo3449k() {
        return m3475D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: l */
    public final float mo3450l() {
        return Float.intBitsToFloat(m3474C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: m */
    public final int mo3451m() {
        return m3476E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: n */
    public final long mo3452n() {
        return m3477F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: o */
    public final int mo3453o() {
        return m3474C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: p */
    public final long mo3454p() {
        return m3475D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: q */
    public final int mo3455q() {
        int iM3476E = m3476E();
        return (-(iM3476E & 1)) ^ (iM3476E >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: r */
    public final long mo3456r() {
        long jM3477F = m3477F();
        return (-(jM3477F & 1)) ^ (jM3477F >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: s */
    public final String mo3457s() throws C1736z {
        int iM3476E = m3476E();
        byte[] bArr = this.f5992d;
        if (iM3476E > 0) {
            int i4 = this.f5993e;
            int i5 = this.f5995g;
            if (iM3476E <= i4 - i5) {
                String str = new String(bArr, i5, iM3476E, AbstractC1734x.f6052a);
                this.f5995g += iM3476E;
                return str;
            }
        }
        if (iM3476E == 0) {
            return "";
        }
        if (iM3476E < 0) {
            throw C1736z.m3564d();
        }
        if (iM3476E > this.f5993e) {
            return new String(m3483z(iM3476E), AbstractC1734x.f6052a);
        }
        m3480I(iM3476E);
        String str2 = new String(bArr, this.f5995g, iM3476E, AbstractC1734x.f6052a);
        this.f5995g += iM3476E;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: t */
    public final String mo3458t() throws IOException {
        int iM3476E = m3476E();
        int i4 = this.f5995g;
        int i5 = this.f5993e;
        int i6 = i5 - i4;
        byte[] bArrM3483z = this.f5992d;
        if (iM3476E <= i6 && iM3476E > 0) {
            this.f5995g = i4 + iM3476E;
        } else {
            if (iM3476E == 0) {
                return "";
            }
            if (iM3476E < 0) {
                throw C1736z.m3564d();
            }
            i4 = 0;
            if (iM3476E <= i5) {
                m3480I(iM3476E);
                this.f5995g = iM3476E;
            } else {
                bArrM3483z = m3483z(iM3476E);
            }
        }
        return AbstractC1718n0.f6020a.mo3541w(bArrM3483z, i4, iM3476E);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: u */
    public final int mo3459u() throws C1736z {
        if (mo3441c()) {
            this.f5996h = 0;
            return 0;
        }
        int iM3476E = m3476E();
        this.f5996h = iM3476E;
        if ((iM3476E >>> 3) != 0) {
            return iM3476E;
        }
        throw new C1736z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: v */
    public final int mo3460v() {
        return m3476E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: w */
    public final long mo3461w() {
        return m3477F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: x */
    public final boolean mo3462x(int i4) throws C1736z {
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 != 0) {
            if (i5 == 1) {
                m3481J(8);
                return true;
            }
            if (i5 == 2) {
                m3481J(m3476E());
                return true;
            }
            if (i5 == 3) {
                m3485y();
                mo3439a(((i4 >>> 3) << 3) | 4);
                return true;
            }
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C1736z.m3562b();
            }
            m3481J(4);
            return true;
        }
        int i7 = this.f5993e - this.f5995g;
        byte[] bArr = this.f5992d;
        if (i7 >= 10) {
            while (i6 < 10) {
                int i8 = this.f5995g;
                this.f5995g = i8 + 1;
                if (bArr[i8] < 0) {
                    i6++;
                }
            }
            throw C1736z.m3563c();
        }
        while (i6 < 10) {
            if (this.f5995g == this.f5993e) {
                m3480I(1);
            }
            int i9 = this.f5995g;
            this.f5995g = i9 + 1;
            if (bArr[i9] < 0) {
                i6++;
            }
        }
        throw C1736z.m3563c();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m3483z(int i4) throws IOException {
        byte[] bArrM3472A = m3472A(i4);
        if (bArrM3472A != null) {
            return bArrM3472A;
        }
        int i5 = this.f5995g;
        int i6 = this.f5993e;
        int length = i6 - i5;
        this.f5997i += i6;
        this.f5995g = 0;
        this.f5993e = 0;
        ArrayList arrayListM3473B = m3473B(i4 - length);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f5992d, i5, bArr, 0, length);
        int size = arrayListM3473B.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListM3473B.get(i7);
            i7++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }
}
