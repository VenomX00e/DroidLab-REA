package p176o;

import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2612u {

    /* JADX INFO: renamed from: a */
    public long[] f8949a;

    /* JADX INFO: renamed from: b */
    public long[] f8950b;

    /* JADX INFO: renamed from: c */
    public Object[] f8951c;

    /* JADX INFO: renamed from: d */
    public int f8952d;

    /* JADX INFO: renamed from: e */
    public int f8953e;

    /* JADX INFO: renamed from: f */
    public int f8954f;

    /* JADX INFO: renamed from: a */
    public final int m5054a(int i4) {
        int i5 = this.f8952d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8949a;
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

    /* JADX INFO: renamed from: b */
    public final Object m5055b(long j4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j4) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8952d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8949a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j6 = (((long) i5) * 72340172838076673L) ^ j5;
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i7) & i6;
                if (this.f8950b[iNumberOfTrailingZeros] == j4) {
                    break loop0;
                }
            }
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8951c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m5056c(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8952d = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8949a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8954f = AbstractC2588G.m4998c(this.f8952d) - this.f8953e;
        this.f8950b = new long[iMax];
        this.f8951c = new Object[iMax];
    }

    /* JADX INFO: renamed from: d */
    public final void m5057d(long j4, C2616y c2616y) {
        long j5;
        int i4;
        int i5;
        long j6;
        int iNumberOfTrailingZeros;
        long[] jArr;
        long[] jArr2;
        int i6;
        int i7 = -862048943;
        int iHashCode = Long.hashCode(j4) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f8952d;
        int i12 = i9 & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr3 = this.f8949a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            int i16 = 1;
            long j7 = ((jArr3[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr3[i14] >>> i15);
            long j8 = i10;
            int i17 = i13;
            int i18 = 0;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (j10 != 0) {
                iNumberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j10) >> 3)) & i11;
                int i19 = i7;
                if (this.f8950b[iNumberOfTrailingZeros] == j4) {
                    break loop0;
                }
                j10 &= j10 - 1;
                i7 = i19;
            }
            int i20 = i7;
            char c2 = '\b';
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iM5054a = m5054a(i9);
                long j11 = 255;
                if (this.f8954f != 0 || ((this.f8949a[iM5054a >> 3] >> ((iM5054a & 7) << 3)) & 255) == 254) {
                    j5 = 255;
                    i4 = 0;
                    i5 = 1;
                    j6 = 128;
                } else {
                    int i21 = this.f8952d;
                    if (i21 <= 8 || Long.compareUnsigned(((long) this.f8953e) * 32, ((long) i21) * 25) > 0) {
                        j5 = 255;
                        i4 = 0;
                        i5 = 1;
                        j6 = 128;
                        int iM4999d = AbstractC2588G.m4999d(this.f8952d);
                        long[] jArr4 = this.f8949a;
                        long[] jArr5 = this.f8950b;
                        Object[] objArr = this.f8951c;
                        int i22 = this.f8952d;
                        m5056c(iM4999d);
                        long[] jArr6 = this.f8949a;
                        long[] jArr7 = this.f8950b;
                        Object[] objArr2 = this.f8951c;
                        int i23 = this.f8952d;
                        int i24 = 0;
                        while (i24 < i22) {
                            if (((jArr4[i24 >> 3] >> ((i24 & 7) << 3)) & 255) < 128) {
                                long j12 = jArr5[i24];
                                int iHashCode2 = Long.hashCode(j12) * i20;
                                int i25 = iHashCode2 ^ (iHashCode2 << 16);
                                jArr = jArr6;
                                int iM5054a2 = m5054a(i25 >>> 7);
                                long j13 = i25 & 127;
                                int i26 = iM5054a2 >> 3;
                                int i27 = (iM5054a2 & 7) << 3;
                                long j14 = (jArr[i26] & (~(255 << i27))) | (j13 << i27);
                                jArr[i26] = j14;
                                jArr[(((iM5054a2 - 7) & i23) + (i23 & 7)) >> 3] = j14;
                                jArr7[iM5054a2] = j12;
                                objArr2[iM5054a2] = objArr[i24];
                            } else {
                                jArr = jArr6;
                            }
                            i24++;
                            jArr6 = jArr;
                            jArr4 = jArr4;
                        }
                    } else {
                        long[] jArr8 = this.f8949a;
                        int i28 = this.f8952d;
                        long[] jArr9 = this.f8950b;
                        Object[] objArr3 = this.f8951c;
                        AbstractC2588G.m4996a(jArr8, i28);
                        int i29 = 0;
                        int iM4997b = -1;
                        j6 = 128;
                        while (i29 != i28) {
                            int i30 = i29 >> 3;
                            int i31 = (i29 & 7) << 3;
                            long j15 = (jArr8[i30] >> i31) & j11;
                            if (j15 == 128) {
                                iM4997b = i29;
                                i29++;
                            } else if (j15 != 254) {
                                i29++;
                            } else {
                                int iHashCode3 = Long.hashCode(jArr9[i29]) * i20;
                                int i32 = iHashCode3 ^ (iHashCode3 << 16);
                                char c4 = c2;
                                int i33 = i32 >>> 7;
                                int iM5054a3 = m5054a(i33);
                                int i34 = i33 & i28;
                                long j16 = j11;
                                if (((iM5054a3 - i34) & i28) / 8 == ((i29 - i34) & i28) / 8) {
                                    int i35 = i18;
                                    int i36 = i16;
                                    jArr8[i30] = (((long) (i32 & 127)) << i31) | (jArr8[i30] & (~(j16 << i31)));
                                    jArr8[jArr8.length - i36] = (jArr8[i35] & 72057594037927935L) | Long.MIN_VALUE;
                                    i29++;
                                    i16 = i36;
                                    c2 = c4;
                                    j11 = j16;
                                    i18 = i35;
                                } else {
                                    int i37 = i18;
                                    int i38 = i16;
                                    int i39 = iM5054a3 >> 3;
                                    long j17 = jArr8[i39];
                                    int i40 = (iM5054a3 & 7) << 3;
                                    if (((j17 >> i40) & j16) == 128) {
                                        jArr2 = jArr9;
                                        int i41 = i29;
                                        jArr8[i39] = ((~(j16 << i40)) & j17) | (((long) (i32 & 127)) << i40);
                                        jArr8[i30] = (jArr8[i30] & (~(j16 << i31))) | (128 << i31);
                                        jArr2[iM5054a3] = jArr2[i41];
                                        jArr2[i41] = 0;
                                        objArr3[iM5054a3] = objArr3[i41];
                                        objArr3[i41] = null;
                                        i6 = i41;
                                        iM4997b = i6;
                                    } else {
                                        int i42 = i29;
                                        jArr2 = jArr9;
                                        jArr8[i39] = ((~(j16 << i40)) & j17) | (((long) (i32 & 127)) << i40);
                                        if (iM4997b == -1) {
                                            iM4997b = AbstractC2588G.m4997b(jArr8, i42 + 1, i28);
                                        }
                                        jArr2[iM4997b] = jArr2[iM5054a3];
                                        jArr2[iM5054a3] = jArr2[i42];
                                        jArr2[i42] = jArr2[iM4997b];
                                        objArr3[iM4997b] = objArr3[iM5054a3];
                                        objArr3[iM5054a3] = objArr3[i42];
                                        objArr3[i42] = objArr3[iM4997b];
                                        i6 = i42 - 1;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[i37] & 72057594037927935L) | Long.MIN_VALUE;
                                    i29 = i6 + 1;
                                    c2 = c4;
                                    jArr9 = jArr2;
                                    j11 = j16;
                                    i18 = i37;
                                    i16 = i38;
                                }
                            }
                        }
                        j5 = j11;
                        i4 = i18;
                        i5 = i16;
                        this.f8954f = AbstractC2588G.m4998c(this.f8952d) - this.f8953e;
                    }
                    iM5054a = m5054a(i9);
                }
                iNumberOfTrailingZeros = iM5054a;
                this.f8953e++;
                int i43 = this.f8954f;
                long[] jArr10 = this.f8949a;
                int i44 = iNumberOfTrailingZeros >> 3;
                long j18 = jArr10[i44];
                int i45 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j18 >> i45) & j5) == j6) {
                    i4 = i5;
                }
                this.f8954f = i43 - i4;
                int i46 = this.f8952d;
                long j19 = (j18 & (~(j5 << i45))) | (j8 << i45);
                jArr10[i44] = j19;
                jArr10[(((iNumberOfTrailingZeros - 7) & i46) + (i46 & 7)) >> 3] = j19;
                break;
            }
            i13 = i17 + 8;
            i12 = (i12 + i13) & i11;
            i7 = i20;
        }
        this.f8950b[iNumberOfTrailingZeros] = j4;
        this.f8951c[iNumberOfTrailingZeros] = c2616y;
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        Object[] objArr;
        boolean z4;
        int i4;
        Object[] objArr2;
        long j4;
        char c2;
        long j5;
        long[] jArr2;
        int i5;
        if (obj != this) {
            if (obj instanceof C2612u) {
                C2612u c2612u = (C2612u) obj;
                if (c2612u.f8953e == this.f8953e) {
                    long[] jArr3 = this.f8950b;
                    Object[] objArr3 = this.f8951c;
                    long[] jArr4 = this.f8949a;
                    int length = jArr4.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j6 = jArr4[i6];
                            char c4 = 7;
                            long j7 = -9187201950435737472L;
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = 0;
                                z4 = true;
                                while (i9 < i8) {
                                    if ((j6 & 255) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        objArr2 = objArr3;
                                        long j8 = jArr3[i10];
                                        c2 = c4;
                                        Object obj2 = objArr2[i10];
                                        if (obj2 != null) {
                                            i4 = i9;
                                            j4 = j6;
                                            j5 = j7;
                                            jArr2 = jArr3;
                                            if (!obj2.equals(c2612u.m5055b(j8))) {
                                                return false;
                                            }
                                        } else {
                                            if (c2612u.m5055b(j8) != null) {
                                                return false;
                                            }
                                            int iHashCode = Long.hashCode(j8) * (-862048943);
                                            int i11 = iHashCode ^ (iHashCode << 16);
                                            j5 = j7;
                                            int i12 = i11 & 127;
                                            int i13 = c2612u.f8952d;
                                            int i14 = (i11 >>> 7) & i13;
                                            int i15 = 0;
                                            while (true) {
                                                long[] jArr5 = c2612u.f8949a;
                                                int i16 = i14 >> 3;
                                                int i17 = (i14 & 7) << 3;
                                                long j9 = jArr5[i16] >>> i17;
                                                long j10 = jArr5[i16 + 1] << (64 - i17);
                                                i4 = i9;
                                                jArr2 = jArr3;
                                                long j11 = j9 | (j10 & ((-i17) >> 63));
                                                j4 = j6;
                                                long j12 = (((long) i12) * 72340172838076673L) ^ j11;
                                                for (long j13 = (j12 - 72340172838076673L) & (~j12) & j5; j13 != 0; j13 &= j13 - 1) {
                                                    int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                                                    if (c2612u.f8950b[iNumberOfTrailingZeros] == j8) {
                                                        i5 = iNumberOfTrailingZeros;
                                                        break;
                                                    }
                                                }
                                                if ((j11 & ((~j11) << 6) & j5) != 0) {
                                                    i5 = -1;
                                                    break;
                                                }
                                                i15 += 8;
                                                i14 = (i14 + i15) & i13;
                                                jArr3 = jArr2;
                                                i9 = i4;
                                                j6 = j4;
                                            }
                                            if (!(i5 >= 0)) {
                                                return false;
                                            }
                                        }
                                    } else {
                                        i4 = i9;
                                        objArr2 = objArr3;
                                        j4 = j6;
                                        c2 = c4;
                                        j5 = j7;
                                        jArr2 = jArr3;
                                    }
                                    j6 = j4 >> i7;
                                    i9 = i4 + 1;
                                    c4 = c2;
                                    jArr3 = jArr2;
                                    objArr3 = objArr2;
                                    j7 = j5;
                                    i7 = i7;
                                }
                                objArr = objArr3;
                                int i18 = i7;
                                jArr = jArr3;
                                if (i8 != i18) {
                                    return true;
                                }
                            } else {
                                jArr = jArr3;
                                objArr = objArr3;
                                z4 = true;
                            }
                            if (i6 == length) {
                                return z4;
                            }
                            i6++;
                            jArr3 = jArr;
                            objArr3 = objArr;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f8950b;
        Object[] objArr = this.f8951c;
        long[] jArr2 = this.f8949a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i4 = 0;
        int iHashCode = 0;
        while (true) {
            long j4 = jArr2[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        long j5 = jArr[i7];
                        Object obj = objArr[i7];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j5);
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

    public final String toString() {
        int i4;
        int i5;
        if (this.f8953e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f8950b;
        Object[] objArr = this.f8951c;
        long[] jArr2 = this.f8949a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                long j4 = jArr2[i6];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((255 & j4) < 128) {
                            int i10 = (i6 << 3) + i9;
                            i5 = i6;
                            long j5 = jArr[i10];
                            Object obj = objArr[i10];
                            sb.append(j5);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i7++;
                            if (i7 < this.f8953e) {
                                sb.append(", ");
                            }
                        } else {
                            i5 = i6;
                        }
                        j4 >>= 8;
                        i9++;
                        i6 = i5;
                    }
                    int i11 = i6;
                    if (i8 != 8) {
                        break;
                    }
                    i4 = i11;
                } else {
                    i4 = i6;
                }
                if (i4 == length) {
                    break;
                }
                i6 = i4 + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "s.append('}').toString()");
        return string;
    }
}
