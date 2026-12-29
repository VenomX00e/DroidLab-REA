package p176o;

import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2610s {

    /* JADX INFO: renamed from: a */
    public long[] f8938a;

    /* JADX INFO: renamed from: b */
    public int[] f8939b;

    /* JADX INFO: renamed from: c */
    public Object[] f8940c;

    /* JADX INFO: renamed from: d */
    public int f8941d;

    /* JADX INFO: renamed from: e */
    public int f8942e;

    /* JADX INFO: renamed from: f */
    public int f8943f;

    public C2610s(int i4) {
        this.f8938a = AbstractC2588G.f8884a;
        this.f8939b = AbstractC2602k.f8913a;
        this.f8940c = AbstractC2673a.f9077c;
        if (i4 >= 0) {
            m5045f(AbstractC2588G.m5001f(i4));
        } else {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5040a() {
        this.f8942e = 0;
        long[] jArr = this.f8938a;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = this.f8938a;
            int i4 = this.f8941d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        AbstractC2348k.m4537s0(this.f8940c, 0, this.f8941d);
        this.f8943f = AbstractC2588G.m4998c(this.f8941d) - this.f8942e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5041b(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8941d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8938a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8939b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5042c(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8941d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8938a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8939b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m5043d(int i4) {
        int i5 = this.f8941d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8938a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = j4 & ((~j4) << 7) & (-9187201950435737472L);
            if (j5 != 0) {
                return (i6 + (Long.numberOfTrailingZeros(j5) >> 3)) & i5;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m5044e(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8941d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8938a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8939b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8940c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2610s)) {
            return false;
        }
        C2610s c2610s = (C2610s) obj;
        if (c2610s.f8942e != this.f8942e) {
            return false;
        }
        int[] iArr = this.f8939b;
        Object[] objArr = this.f8940c;
        long[] jArr = this.f8938a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            int i8 = iArr[i7];
                            Object obj2 = objArr[i7];
                            if (obj2 == null) {
                                if (c2610s.m5044e(i8) != null || !c2610s.m5042c(i8)) {
                                    return false;
                                }
                            } else if (!obj2.equals(c2610s.m5044e(i8))) {
                                return false;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m5045f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8941d = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8938a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8943f = AbstractC2588G.m4998c(this.f8941d) - this.f8942e;
        this.f8939b = new int[iMax];
        this.f8940c = new Object[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final Object m5046g(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8941d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8938a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8939b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f8942e--;
        long[] jArr2 = this.f8938a;
        int i12 = this.f8941d;
        int i13 = iNumberOfTrailingZeros >> 3;
        int i14 = (iNumberOfTrailingZeros & 7) << 3;
        long j7 = (jArr2[i13] & (~(255 << i14))) | (254 << i14);
        jArr2[i13] = j7;
        jArr2[(((iNumberOfTrailingZeros - 7) & i12) + (i12 & 7)) >> 3] = j7;
        Object[] objArr = this.f8940c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public final void m5047h(int i4, Object obj) {
        long j4;
        long j5;
        int i5;
        int i6;
        long j6;
        int iM5043d;
        long[] jArr;
        int i7;
        int i8 = i4;
        int i9 = -862048943;
        int iHashCode = Integer.hashCode(i8) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f8941d;
        int i14 = i11 & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f8938a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            int i18 = 1;
            int i19 = i15;
            int i20 = 0;
            long j7 = (((-i17) >> 63) & (jArr2[i16 + 1] << (64 - i17))) | (jArr2[i16] >>> i17);
            long j8 = i12;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L);
            while (j10 != 0) {
                iM5043d = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i13;
                int i21 = i9;
                if (this.f8939b[iM5043d] == i8) {
                    break loop0;
                }
                j10 &= j10 - 1;
                i9 = i21;
            }
            int i22 = i9;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                int iM5043d2 = m5043d(i11);
                long j11 = 255;
                if (this.f8943f != 0 || ((this.f8938a[iM5043d2 >> 3] >> ((iM5043d2 & 7) << 3)) & 255) == 254) {
                    j4 = j8;
                    j5 = 255;
                    i5 = 1;
                    i6 = 0;
                    j6 = 128;
                    iM5043d = iM5043d2;
                } else {
                    int i23 = this.f8941d;
                    if (i23 > 8) {
                        j6 = 128;
                        if (Long.compareUnsigned(((long) this.f8942e) * 32, ((long) i23) * 25) <= 0) {
                            long[] jArr3 = this.f8938a;
                            int i24 = this.f8941d;
                            int[] iArr = this.f8939b;
                            Object[] objArr = this.f8940c;
                            AbstractC2588G.m4996a(jArr3, i24);
                            int i25 = 0;
                            int iM4997b = -1;
                            while (i25 != i24) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j12 = (jArr3[i26] >> i27) & j11;
                                if (j12 == 128) {
                                    int i28 = i25;
                                    i25++;
                                    iM4997b = i28;
                                } else if (j12 != 254) {
                                    i25++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr[i25]) * i22;
                                    int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                    long j13 = j11;
                                    int i30 = i29 >>> 7;
                                    int iM5043d3 = m5043d(i30);
                                    int i31 = i30 & i24;
                                    int i32 = i18;
                                    if (((iM5043d3 - i31) & i24) / 8 == ((i25 - i31) & i24) / 8) {
                                        jArr3[i26] = (jArr3[i26] & (~(j13 << i27))) | (((long) (i29 & 127)) << i27);
                                        jArr3[jArr3.length - 1] = (jArr3[i20] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                    } else {
                                        int i33 = iM5043d3 >> 3;
                                        long j14 = jArr3[i33];
                                        int i34 = (iM5043d3 & 7) << 3;
                                        if (((j14 >> i34) & j13) == 128) {
                                            i7 = i20;
                                            jArr3[i33] = (((long) (i29 & 127)) << i34) | (j14 & (~(j13 << i34)));
                                            jArr3[i26] = (jArr3[i26] & (~(j13 << i27))) | (128 << i27);
                                            iArr[iM5043d3] = iArr[i25];
                                            iArr[i25] = i7;
                                            objArr[iM5043d3] = objArr[i25];
                                            objArr[i25] = null;
                                            iM4997b = i25;
                                        } else {
                                            i7 = i20;
                                            jArr3[i33] = (((long) (i29 & 127)) << i34) | (j14 & (~(j13 << i34)));
                                            if (iM4997b == -1) {
                                                iM4997b = AbstractC2588G.m4997b(jArr3, i25 + 1, i24);
                                            }
                                            iArr[iM4997b] = iArr[iM5043d3];
                                            iArr[iM5043d3] = iArr[i25];
                                            iArr[i25] = iArr[iM4997b];
                                            objArr[iM4997b] = objArr[iM5043d3];
                                            objArr[iM5043d3] = objArr[i25];
                                            objArr[i25] = objArr[iM4997b];
                                            i25--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i7] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                        i20 = i7;
                                    }
                                    j11 = j13;
                                    i18 = i32;
                                    j8 = j8;
                                }
                            }
                            j4 = j8;
                            j5 = j11;
                            i5 = i18;
                            i6 = i20;
                            this.f8943f = AbstractC2588G.m4998c(this.f8941d) - this.f8942e;
                        }
                        iM5043d = m5043d(i11);
                    } else {
                        j6 = 128;
                    }
                    j4 = j8;
                    j5 = 255;
                    i5 = 1;
                    i6 = 0;
                    int iM4999d = AbstractC2588G.m4999d(this.f8941d);
                    long[] jArr4 = this.f8938a;
                    int[] iArr2 = this.f8939b;
                    Object[] objArr2 = this.f8940c;
                    int i35 = this.f8941d;
                    m5045f(iM4999d);
                    long[] jArr5 = this.f8938a;
                    int[] iArr3 = this.f8939b;
                    Object[] objArr3 = this.f8940c;
                    int i36 = this.f8941d;
                    int i37 = 0;
                    while (i37 < i35) {
                        if (((jArr4[i37 >> 3] >> ((i37 & 7) << 3)) & 255) < j6) {
                            int i38 = iArr2[i37];
                            int iHashCode3 = Integer.hashCode(i38) * i22;
                            int i39 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM5043d4 = m5043d(i39 >>> 7);
                            jArr = jArr5;
                            long j15 = i39 & 127;
                            int i40 = iM5043d4 >> 3;
                            int i41 = (iM5043d4 & 7) << 3;
                            long j16 = (jArr[i40] & (~(255 << i41))) | (j15 << i41);
                            jArr[i40] = j16;
                            jArr[(((iM5043d4 - 7) & i36) + (i36 & 7)) >> 3] = j16;
                            iArr3[iM5043d4] = i38;
                            objArr3[iM5043d4] = objArr2[i37];
                        } else {
                            jArr = jArr5;
                        }
                        i37++;
                        jArr5 = jArr;
                    }
                    iM5043d = m5043d(i11);
                }
                this.f8942e++;
                int i42 = this.f8943f;
                long[] jArr6 = this.f8938a;
                int i43 = iM5043d >> 3;
                long j17 = jArr6[i43];
                int i44 = (iM5043d & 7) << 3;
                this.f8943f = i42 - (((j17 >> i44) & j5) == j6 ? i5 : i6);
                int i45 = this.f8941d;
                long j18 = (j17 & (~(j5 << i44))) | (j4 << i44);
                jArr6[i43] = j18;
                jArr6[(((iM5043d - 7) & i45) + (i45 & 7)) >> 3] = j18;
                break;
            }
            i15 = i19 + 8;
            i14 = (i14 + i15) & i13;
            i8 = i4;
            i9 = i22;
        }
        this.f8939b[iM5043d] = i4;
        this.f8940c[iM5043d] = obj;
    }

    public final int hashCode() {
        int[] iArr = this.f8939b;
        Object[] objArr = this.f8940c;
        long[] jArr = this.f8938a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i4 = 0;
        int iHashCode = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        int i8 = iArr[i7];
                        Object obj = objArr[i7];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i8);
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return iHashCode;
                }
            }
            if (i4 == length) {
                return iHashCode;
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f8942e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f8939b;
        Object[] objArr = this.f8940c;
        long[] jArr = this.f8938a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i4 << 3) + i7;
                            int i9 = iArr[i8];
                            Object obj = objArr[i8];
                            sb.append(i9);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i5++;
                            if (i5 < this.f8942e) {
                                sb.append(", ");
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ C2610s() {
        this(6);
    }
}
