package p176o;

import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2585D {

    /* JADX INFO: renamed from: a */
    public long[] f8877a;

    /* JADX INFO: renamed from: b */
    public Object[] f8878b;

    /* JADX INFO: renamed from: c */
    public int f8879c;

    /* JADX INFO: renamed from: d */
    public int f8880d;

    /* JADX INFO: renamed from: e */
    public int f8881e;

    public C2585D(int i4) {
        this.f8877a = AbstractC2588G.f8884a;
        this.f8878b = AbstractC2673a.f9077c;
        if (i4 >= 0) {
            m4990f(AbstractC2588G.m5001f(i4));
        } else {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4985a(Object obj) {
        int i4 = this.f8880d;
        this.f8878b[m4988d(obj)] = obj;
        return this.f8880d != i4;
    }

    /* JADX INFO: renamed from: b */
    public final void m4986b() {
        this.f8880d = 0;
        long[] jArr = this.f8877a;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = this.f8877a;
            int i4 = this.f8879c;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        AbstractC2348k.m4537s0(this.f8878b, 0, this.f8879c);
        this.f8881e = AbstractC2588G.m4998c(this.f8879c) - this.f8880d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4987c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8879c;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8877a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (AbstractC3284h.m5894a(this.f8878b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m4988d(Object obj) {
        long j4;
        long j5;
        long j6;
        long[] jArr;
        Object[] objArr;
        int i4 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f8879c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr2 = this.f8877a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j7 = ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr2[i11] >>> i12);
            long j8 = i7;
            int i13 = i7;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (j10 != 0) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j10) >> 3)) & i8;
                int i14 = i4;
                if (AbstractC3284h.m5894a(this.f8878b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j10 &= j10 - 1;
                i4 = i14;
            }
            int i15 = i4;
            char c2 = '\b';
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iM4989e = m4989e(i6);
                long j11 = 128;
                long j12 = 255;
                if (this.f8881e != 0 || ((this.f8877a[iM4989e >> 3] >> ((iM4989e & 7) << 3)) & 255) == 254) {
                    j4 = 128;
                    j5 = 255;
                    j6 = j8;
                } else {
                    int i16 = this.f8879c;
                    if (i16 <= 8 || Long.compareUnsigned(((long) this.f8880d) * 32, ((long) i16) * 25) > 0) {
                        j4 = 128;
                        j5 = 255;
                        j6 = j8;
                        int iM4999d = AbstractC2588G.m4999d(this.f8879c);
                        long[] jArr3 = this.f8877a;
                        Object[] objArr2 = this.f8878b;
                        int i17 = this.f8879c;
                        m4990f(iM4999d);
                        long[] jArr4 = this.f8877a;
                        Object[] objArr3 = this.f8878b;
                        int i18 = this.f8879c;
                        int i19 = 0;
                        while (i19 < i17) {
                            if (((jArr3[i19 >> 3] >> ((i19 & 7) << 3)) & 255) < 128) {
                                Object obj2 = objArr2[i19];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i15;
                                int i20 = iHashCode2 ^ (iHashCode2 << 16);
                                int iM4989e2 = m4989e(i20 >>> 7);
                                long j13 = i20 & 127;
                                int i21 = iM4989e2 >> 3;
                                int i22 = (iM4989e2 & 7) << 3;
                                jArr = jArr4;
                                long j14 = (jArr4[i21] & (~(255 << i22))) | (j13 << i22);
                                jArr[i21] = j14;
                                jArr[(((iM4989e2 - 7) & i18) + (i18 & 7)) >> 3] = j14;
                                objArr3[iM4989e2] = obj2;
                            } else {
                                jArr = jArr4;
                            }
                            i19++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.f8877a;
                        int i23 = this.f8879c;
                        Object[] objArr4 = this.f8878b;
                        AbstractC2588G.m4996a(jArr5, i23);
                        int i24 = 0;
                        int iM4997b = -1;
                        while (i24 != i23) {
                            int i25 = i24 >> 3;
                            int i26 = (i24 & 7) << 3;
                            long j15 = (jArr5[i25] >> i26) & j12;
                            if (j15 == j11) {
                                iM4997b = i24;
                                i24++;
                            } else if (j15 != 254) {
                                i24++;
                            } else {
                                Object obj3 = objArr4[i24];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i15;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                char c4 = c2;
                                int i28 = i27 >>> 7;
                                int iM4989e3 = m4989e(i28);
                                int i29 = i28 & i23;
                                long j16 = j11;
                                if (((iM4989e3 - i29) & i23) / 8 == ((i24 - i29) & i23) / 8) {
                                    long j17 = j12;
                                    jArr5[i25] = (((long) (i27 & 127)) << i26) | (jArr5[i25] & (~(j17 << i26)));
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i24++;
                                    c2 = c4;
                                    j11 = j16;
                                    j12 = j17;
                                } else {
                                    long j18 = j12;
                                    int i30 = iM4989e3 >> 3;
                                    long j19 = jArr5[i30];
                                    int i31 = (iM4989e3 & 7) << 3;
                                    if (((j19 >> i31) & j18) == j16) {
                                        objArr = objArr4;
                                        jArr5[i30] = ((~(j18 << i31)) & j19) | (((long) (i27 & 127)) << i31);
                                        jArr5[i25] = (jArr5[i25] & (~(j18 << i26))) | (j16 << i26);
                                        objArr[iM4989e3] = objArr[i24];
                                        objArr[i24] = null;
                                        iM4997b = i24;
                                    } else {
                                        objArr = objArr4;
                                        jArr5[i30] = (((long) (i27 & 127)) << i31) | (j19 & (~(j18 << i31)));
                                        if (iM4997b == -1) {
                                            iM4997b = AbstractC2588G.m4997b(jArr5, i24 + 1, i23);
                                        }
                                        objArr[iM4997b] = objArr[iM4989e3];
                                        objArr[iM4989e3] = objArr[i24];
                                        objArr[i24] = objArr[iM4997b];
                                        i24--;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i24++;
                                    objArr4 = objArr;
                                    c2 = c4;
                                    j11 = j16;
                                    j12 = j18;
                                    j8 = j8;
                                }
                            }
                        }
                        j4 = j11;
                        j5 = j12;
                        j6 = j8;
                        this.f8881e = AbstractC2588G.m4998c(this.f8879c) - this.f8880d;
                    }
                    iM4989e = m4989e(i6);
                }
                this.f8880d++;
                int i32 = this.f8881e;
                long[] jArr6 = this.f8877a;
                int i33 = iM4989e >> 3;
                long j20 = jArr6[i33];
                int i34 = (iM4989e & 7) << 3;
                this.f8881e = i32 - (((j20 >> i34) & j5) == j4 ? 1 : 0);
                int i35 = this.f8879c;
                long j21 = (j20 & (~(j5 << i34))) | (j6 << i34);
                jArr6[i33] = j21;
                jArr6[(((iM4989e - 7) & i35) + (i35 & 7)) >> 3] = j21;
                return iM4989e;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
            i4 = i15;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m4989e(int i4) {
        int i5 = this.f8879c;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8877a;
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

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2585D)) {
            return false;
        }
        C2585D c2585d = (C2585D) obj;
        if (c2585d.f8880d != this.f8880d) {
            return false;
        }
        Object[] objArr = this.f8878b;
        long[] jArr = this.f8877a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128 && !c2585d.m4987c(objArr[(i4 << 3) + i6])) {
                            return false;
                        }
                        j4 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m4990f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8879c = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8877a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8881e = AbstractC2588G.m4998c(this.f8879c) - this.f8880d;
        this.f8878b = new Object[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4991g() {
        return this.f8880d == 0;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4992h() {
        return this.f8880d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f8878b;
        long[] jArr = this.f8877a;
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
                        Object obj = objArr[(i4 << 3) + i6];
                        iHashCode += obj != null ? obj.hashCode() : 0;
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

    /* JADX INFO: renamed from: i */
    public final void m4993i(C2585D c2585d) {
        AbstractC3284h.m5898e(c2585d, "elements");
        Object[] objArr = c2585d.f8878b;
        long[] jArr = c2585d.f8877a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        Object obj = objArr[(i4 << 3) + i6];
                        this.f8878b[m4988d(obj)] = obj;
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4994j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8879c;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8877a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (AbstractC3284h.m5894a(this.f8878b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        boolean z4 = iNumberOfTrailingZeros >= 0;
        if (z4) {
            m4995k(iNumberOfTrailingZeros);
        }
        return z4;
    }

    /* JADX INFO: renamed from: k */
    public final void m4995k(int i4) {
        this.f8880d--;
        long[] jArr = this.f8877a;
        int i5 = this.f8879c;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8878b[i4] = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[DONT_INVERT, PHI: r7
      0x0066: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:21:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[LOOP:0: B:5:0x0018->B:23:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f8878b;
        long[] jArr = this.f8877a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j4) < 128) {
                        Object obj = objArr[(i4 << 3) + i7];
                        if (i5 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                        i5++;
                    }
                    j4 >>= 8;
                }
                if (i6 == 8) {
                    if (i4 == length) {
                        i4++;
                    }
                }
                sb.append((CharSequence) "]");
                break;
            }
            if (i4 == length) {
                sb.append((CharSequence) "]");
                break;
            }
            i4++;
        }
        String string = sb.toString();
        AbstractC3284h.m5897d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ C2585D() {
        this(6);
    }
}
