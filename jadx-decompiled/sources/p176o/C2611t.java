package p176o;

import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2611t {

    /* JADX INFO: renamed from: a */
    public long[] f8944a;

    /* JADX INFO: renamed from: b */
    public int[] f8945b;

    /* JADX INFO: renamed from: c */
    public int f8946c;

    /* JADX INFO: renamed from: d */
    public int f8947d;

    /* JADX INFO: renamed from: e */
    public int f8948e;

    public C2611t(int i4) {
        this.f8944a = AbstractC2588G.f8884a;
        this.f8945b = AbstractC2602k.f8913a;
        if (i4 >= 0) {
            m5052e(AbstractC2588G.m5001f(i4));
        } else {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: a */
    public final boolean m5048a(int i4) {
        long j4;
        boolean z4;
        long j5;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int i5 = this.f8947d;
        int i6 = -862048943;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.f8946c;
        int i11 = i8 & i10;
        int i12 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f8944a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            boolean z5 = true;
            int i15 = i12;
            long j6 = (((-i14) >> 63) & (jArr2[i13 + 1] << (64 - i14))) | (jArr2[i13] >>> i14);
            long j7 = i9;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
            while (j9 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i11) & i10;
                int i16 = i6;
                if (this.f8945b[iNumberOfTrailingZeros] == i4) {
                    z4 = true;
                    break loop0;
                }
                j9 &= j9 - 1;
                i6 = i16;
            }
            int i17 = i6;
            long j10 = j6 & ((~j6) << 6) & (-9187201950435737472L);
            char c2 = '\b';
            if (j10 != 0) {
                int iM5051d = m5051d(i8);
                long j11 = 255;
                if (this.f8948e != 0 || ((this.f8944a[iM5051d >> 3] >> ((iM5051d & 7) << 3)) & 255) == 254) {
                    j4 = 255;
                    z4 = true;
                    j5 = 128;
                } else {
                    int i18 = this.f8946c;
                    if (i18 > 8) {
                        j5 = 128;
                        if (Long.compareUnsigned(((long) this.f8947d) * 32, ((long) i18) * 25) <= 0) {
                            long[] jArr3 = this.f8944a;
                            int i19 = this.f8946c;
                            int[] iArr2 = this.f8945b;
                            AbstractC2588G.m4996a(jArr3, i19);
                            int i20 = 0;
                            int iM4997b = -1;
                            while (i20 != i19) {
                                int i21 = i20 >> 3;
                                int i22 = (i20 & 7) << 3;
                                long j12 = (jArr3[i21] >> i22) & j11;
                                if (j12 == 128) {
                                    iM4997b = i20;
                                    i20++;
                                } else if (j12 != 254) {
                                    i20++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i20]) * i17;
                                    int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                    c2 = c2;
                                    int i24 = i23 >>> 7;
                                    int iM5051d2 = m5051d(i24);
                                    int i25 = i24 & i19;
                                    long j13 = j11;
                                    if (((iM5051d2 - i25) & i19) / 8 == ((i20 - i25) & i19) / 8) {
                                        jArr3[i21] = (jArr3[i21] & (~(j13 << i22))) | (((long) (i23 & 127)) << i22);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20++;
                                    } else {
                                        int i26 = iM5051d2 >> 3;
                                        long j14 = jArr3[i26];
                                        int i27 = (iM5051d2 & 7) << 3;
                                        if (((j14 >> i27) & j13) == 128) {
                                            iArr = iArr2;
                                            jArr3[i26] = ((~(j13 << i27)) & j14) | (((long) (i23 & 127)) << i27);
                                            jArr3[i21] = (jArr3[i21] & (~(j13 << i22))) | (128 << i22);
                                            iArr[iM5051d2] = iArr[i20];
                                            iArr[i20] = 0;
                                            iM4997b = i20;
                                        } else {
                                            iArr = iArr2;
                                            jArr3[i26] = ((~(j13 << i27)) & j14) | (((long) (i23 & 127)) << i27);
                                            if (iM4997b == -1) {
                                                iM4997b = AbstractC2588G.m4997b(jArr3, i20 + 1, i19);
                                            }
                                            iArr[iM4997b] = iArr[iM5051d2];
                                            iArr[iM5051d2] = iArr[i20];
                                            iArr[i20] = iArr[iM4997b];
                                            i20--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20++;
                                        iArr2 = iArr;
                                    }
                                    j11 = j13;
                                }
                            }
                            j4 = j11;
                            this.f8948e = AbstractC2588G.m4998c(this.f8946c) - this.f8947d;
                        }
                        z4 = z5;
                        iM5051d = m5051d(i8);
                    } else {
                        j5 = 128;
                    }
                    j4 = 255;
                    int iM4999d = AbstractC2588G.m4999d(this.f8946c);
                    long[] jArr4 = this.f8944a;
                    int[] iArr3 = this.f8945b;
                    int i28 = this.f8946c;
                    m5052e(iM4999d);
                    long[] jArr5 = this.f8944a;
                    int[] iArr4 = this.f8945b;
                    int i29 = this.f8946c;
                    int i30 = 0;
                    while (i30 < i28) {
                        if (((jArr4[i30 >> 3] >> ((i30 & 7) << 3)) & 255) < j5) {
                            int i31 = iArr3[i30];
                            int iHashCode3 = Integer.hashCode(i31) * i17;
                            int i32 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM5051d3 = m5051d(i32 >>> 7);
                            jArr = jArr5;
                            long j15 = i32 & 127;
                            int i33 = iM5051d3 >> 3;
                            int i34 = (iM5051d3 & 7) << 3;
                            long j16 = (jArr[i33] & (~(255 << i34))) | (j15 << i34);
                            jArr[i33] = j16;
                            jArr[(((iM5051d3 - 7) & i29) + (i29 & 7)) >> 3] = j16;
                            iArr4[iM5051d3] = i31;
                        } else {
                            jArr = jArr5;
                        }
                        i30++;
                        z5 = z5;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    z4 = z5;
                    iM5051d = m5051d(i8);
                }
                iNumberOfTrailingZeros = iM5051d;
                this.f8947d++;
                int i35 = this.f8948e;
                long[] jArr6 = this.f8944a;
                int i36 = iNumberOfTrailingZeros >> 3;
                long j17 = jArr6[i36];
                int i37 = (iNumberOfTrailingZeros & 7) << 3;
                this.f8948e = i35 - (((j17 >> i37) & j4) == j5 ? z4 : 0);
                int i38 = this.f8946c;
                long j18 = (j17 & (~(j4 << i37))) | (j7 << i37);
                jArr6[i36] = j18;
                jArr6[(((iNumberOfTrailingZeros - 7) & i38) + (i38 & 7)) >> 3] = j18;
                break;
            }
            i12 = i15 + 8;
            i11 = (i11 + i12) & i10;
            i6 = i17;
        }
        this.f8945b[iNumberOfTrailingZeros] = i4;
        if (this.f8947d != i5) {
            return z4;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m5049b() {
        this.f8947d = 0;
        long[] jArr = this.f8944a;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = this.f8944a;
            int i4 = this.f8946c;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        this.f8948e = AbstractC2588G.m4998c(this.f8946c) - this.f8947d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5050c(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8946c;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8944a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8945b[iNumberOfTrailingZeros] == i4) {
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
    public final int m5051d(int i4) {
        int i5 = this.f8946c;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8944a;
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
    public final void m5052e(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8946c = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8944a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8948e = AbstractC2588G.m4998c(this.f8946c) - this.f8947d;
        this.f8945b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2611t)) {
            return false;
        }
        C2611t c2611t = (C2611t) obj;
        if (c2611t.f8947d != this.f8947d) {
            return false;
        }
        int[] iArr = this.f8945b;
        long[] jArr = this.f8944a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128 && !c2611t.m5050c(iArr[(i4 << 3) + i6])) {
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
    public final void m5053f(int i4) {
        this.f8947d--;
        long[] jArr = this.f8944a;
        int i5 = this.f8946c;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
    }

    public final int hashCode() {
        int[] iArr = this.f8945b;
        long[] jArr = this.f8944a;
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
                        iHashCode = Integer.hashCode(iArr[(i4 << 3) + i6]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT, PHI: r7
      0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:18:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:0: B:5:0x0018->B:20:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f8945b;
        long[] jArr = this.f8944a;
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
                        int i8 = iArr[(i4 << 3) + i7];
                        if (i5 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i8);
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

    public /* synthetic */ C2611t() {
        this(6);
    }
}
