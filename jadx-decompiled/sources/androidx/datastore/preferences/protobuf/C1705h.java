package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1705h extends AbstractC1709j {

    /* JADX INFO: renamed from: c */
    public final byte[] f5983c;

    /* JADX INFO: renamed from: d */
    public int f5984d;

    /* JADX INFO: renamed from: e */
    public int f5985e;

    /* JADX INFO: renamed from: f */
    public int f5986f;

    /* JADX INFO: renamed from: g */
    public final int f5987g;

    /* JADX INFO: renamed from: h */
    public int f5988h;

    /* JADX INFO: renamed from: i */
    public int f5989i = Integer.MAX_VALUE;

    public C1705h(byte[] bArr, int i4, int i5, boolean z4) {
        this.f5983c = bArr;
        this.f5984d = i5 + i4;
        this.f5986f = i4;
        this.f5987g = i4;
    }

    /* JADX INFO: renamed from: A */
    public final long m3433A() throws C1736z {
        int i4 = this.f5986f;
        if (this.f5984d - i4 < 8) {
            throw C1736z.m3565e();
        }
        this.f5986f = i4 + 8;
        byte[] bArr = this.f5983c;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: B */
    public final int m3434B() {
        int i4;
        int i5 = this.f5986f;
        int i6 = this.f5984d;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f5983c;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                this.f5986f = i7;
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
                this.f5986f = i8;
                return i4;
            }
        }
        return (int) m3436D();
    }

    /* JADX INFO: renamed from: C */
    public final long m3435C() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.f5986f;
        int i5 = this.f5984d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f5983c;
            byte b4 = bArr[i4];
            if (b4 >= 0) {
                this.f5986f = i6;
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
                this.f5986f = i7;
                return j4;
            }
        }
        return m3436D();
    }

    /* JADX INFO: renamed from: D */
    public final long m3436D() throws C1736z {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i5 = this.f5986f;
            if (i5 == this.f5984d) {
                throw C1736z.m3565e();
            }
            this.f5986f = i5 + 1;
            byte b4 = this.f5983c[i5];
            j4 |= ((long) (b4 & 127)) << i4;
            if ((b4 & 128) == 0) {
                return j4;
            }
        }
        throw C1736z.m3563c();
    }

    /* JADX INFO: renamed from: E */
    public final void m3437E() {
        int i4 = this.f5984d + this.f5985e;
        this.f5984d = i4;
        int i5 = i4 - this.f5987g;
        int i6 = this.f5989i;
        if (i5 <= i6) {
            this.f5985e = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f5985e = i7;
        this.f5984d = i4 - i7;
    }

    /* JADX INFO: renamed from: F */
    public final void m3438F(int i4) throws C1736z {
        if (i4 >= 0) {
            int i5 = this.f5984d;
            int i6 = this.f5986f;
            if (i4 <= i5 - i6) {
                this.f5986f = i6 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw C1736z.m3565e();
        }
        throw C1736z.m3564d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: a */
    public final void mo3439a(int i4) throws C1736z {
        if (this.f5988h != i4) {
            throw new C1736z("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: b */
    public final int mo3440b() {
        return this.f5986f - this.f5987g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: c */
    public final boolean mo3441c() {
        return this.f5986f == this.f5984d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: d */
    public final void mo3442d(int i4) {
        this.f5989i = i4;
        m3437E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: e */
    public final int mo3443e(int i4) throws C1736z {
        if (i4 < 0) {
            throw C1736z.m3564d();
        }
        int iMo3440b = mo3440b() + i4;
        if (iMo3440b < 0) {
            throw new C1736z("Failed to parse the message.");
        }
        int i5 = this.f5989i;
        if (iMo3440b > i5) {
            throw C1736z.m3565e();
        }
        this.f5989i = iMo3440b;
        m3437E();
        return i5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: f */
    public final boolean mo3444f() {
        return m3435C() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: g */
    public final C1703g mo3445g() throws C1736z {
        byte[] bArrCopyOfRange;
        int iM3434B = m3434B();
        byte[] bArr = this.f5983c;
        if (iM3434B > 0) {
            int i4 = this.f5984d;
            int i5 = this.f5986f;
            if (iM3434B <= i4 - i5) {
                C1703g c1703gM3431d = C1703g.m3431d(bArr, i5, iM3434B);
                this.f5986f += iM3434B;
                return c1703gM3431d;
            }
        }
        if (iM3434B == 0) {
            return C1703g.f5979k;
        }
        if (iM3434B > 0) {
            int i6 = this.f5984d;
            int i7 = this.f5986f;
            if (iM3434B <= i6 - i7) {
                int i8 = iM3434B + i7;
                this.f5986f = i8;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i8);
            } else {
                if (iM3434B <= 0) {
                    throw C1736z.m3565e();
                }
                if (iM3434B == 0) {
                    throw C1736z.m3564d();
                }
                bArrCopyOfRange = AbstractC1734x.f6053b;
            }
        } else {
            if (iM3434B <= 0) {
                throw C1736z.m3565e();
            }
            if (iM3434B == 0) {
                throw C1736z.m3564d();
            }
            bArrCopyOfRange = AbstractC1734x.f6053b;
        }
        C1703g c1703g = C1703g.f5979k;
        return new C1703g(bArrCopyOfRange);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: h */
    public final double mo3446h() {
        return Double.longBitsToDouble(m3433A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: i */
    public final int mo3447i() {
        return m3434B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: j */
    public final int mo3448j() {
        return m3463z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: k */
    public final long mo3449k() {
        return m3433A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: l */
    public final float mo3450l() {
        return Float.intBitsToFloat(m3463z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: m */
    public final int mo3451m() {
        return m3434B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: n */
    public final long mo3452n() {
        return m3435C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: o */
    public final int mo3453o() {
        return m3463z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: p */
    public final long mo3454p() {
        return m3433A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: q */
    public final int mo3455q() {
        int iM3434B = m3434B();
        return (-(iM3434B & 1)) ^ (iM3434B >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: r */
    public final long mo3456r() {
        long jM3435C = m3435C();
        return (-(jM3435C & 1)) ^ (jM3435C >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: s */
    public final String mo3457s() throws C1736z {
        int iM3434B = m3434B();
        if (iM3434B > 0) {
            int i4 = this.f5984d;
            int i5 = this.f5986f;
            if (iM3434B <= i4 - i5) {
                String str = new String(this.f5983c, i5, iM3434B, AbstractC1734x.f6052a);
                this.f5986f += iM3434B;
                return str;
            }
        }
        if (iM3434B == 0) {
            return "";
        }
        if (iM3434B < 0) {
            throw C1736z.m3564d();
        }
        throw C1736z.m3565e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: t */
    public final String mo3458t() throws C1736z {
        int iM3434B = m3434B();
        if (iM3434B > 0) {
            int i4 = this.f5984d;
            int i5 = this.f5986f;
            if (iM3434B <= i4 - i5) {
                String strMo3541w = AbstractC1718n0.f6020a.mo3541w(this.f5983c, i5, iM3434B);
                this.f5986f += iM3434B;
                return strMo3541w;
            }
        }
        if (iM3434B == 0) {
            return "";
        }
        if (iM3434B <= 0) {
            throw C1736z.m3564d();
        }
        throw C1736z.m3565e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: u */
    public final int mo3459u() throws C1736z {
        if (mo3441c()) {
            this.f5988h = 0;
            return 0;
        }
        int iM3434B = m3434B();
        this.f5988h = iM3434B;
        if ((iM3434B >>> 3) != 0) {
            return iM3434B;
        }
        throw new C1736z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: v */
    public final int mo3460v() {
        return m3434B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: w */
    public final long mo3461w() {
        return m3435C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1709j
    /* JADX INFO: renamed from: x */
    public final boolean mo3462x(int i4) throws C1736z {
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 != 0) {
            if (i5 == 1) {
                m3438F(8);
                return true;
            }
            if (i5 == 2) {
                m3438F(m3434B());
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
            m3438F(4);
            return true;
        }
        int i7 = this.f5984d - this.f5986f;
        byte[] bArr = this.f5983c;
        if (i7 >= 10) {
            while (i6 < 10) {
                int i8 = this.f5986f;
                this.f5986f = i8 + 1;
                if (bArr[i8] < 0) {
                    i6++;
                }
            }
            throw C1736z.m3563c();
        }
        while (i6 < 10) {
            int i9 = this.f5986f;
            if (i9 == this.f5984d) {
                throw C1736z.m3565e();
            }
            this.f5986f = i9 + 1;
            if (bArr[i9] < 0) {
                i6++;
            }
        }
        throw C1736z.m3563c();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final int m3463z() throws C1736z {
        int i4 = this.f5986f;
        if (this.f5984d - i4 < 4) {
            throw C1736z.m3565e();
        }
        this.f5986f = i4 + 4;
        byte[] bArr = this.f5983c;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }
}
