package p176o;

import java.util.NoSuchElementException;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2348k;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2608q {

    /* JADX INFO: renamed from: a */
    public long[] f8930a = AbstractC2588G.f8884a;

    /* JADX INFO: renamed from: b */
    public int[] f8931b;

    /* JADX INFO: renamed from: c */
    public int[] f8932c;

    /* JADX INFO: renamed from: d */
    public int f8933d;

    /* JADX INFO: renamed from: e */
    public int f8934e;

    /* JADX INFO: renamed from: f */
    public int f8935f;

    public C2608q() {
        int[] iArr = AbstractC2602k.f8913a;
        this.f8931b = iArr;
        this.f8932c = iArr;
        m5034e(AbstractC2588G.m5001f(6));
    }

    /* JADX INFO: renamed from: a */
    public final void m5030a() {
        this.f8934e = 0;
        long[] jArr = this.f8930a;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = this.f8930a;
            int i4 = this.f8933d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        this.f8935f = AbstractC2588G.m4998c(this.f8933d) - this.f8934e;
    }

    /* JADX INFO: renamed from: b */
    public final int m5031b(int i4) {
        int i5 = this.f8933d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8930a;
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

    /* JADX INFO: renamed from: c */
    public final int m5032c(int i4) {
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8933d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.f8930a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8931b[iNumberOfTrailingZeros] == i4) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m5033d(int i4) {
        int iM5032c = m5032c(i4);
        if (iM5032c >= 0) {
            return this.f8932c[iM5032c];
        }
        throw new NoSuchElementException(AbstractC1489d.m2665o(i4, "Cannot find value for key "));
    }

    /* JADX INFO: renamed from: e */
    public final void m5034e(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8933d = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8930a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8935f = AbstractC2588G.m4998c(this.f8933d) - this.f8934e;
        this.f8931b = new int[iMax];
        this.f8932c = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0023->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2608q)) {
            return false;
        }
        C2608q c2608q = (C2608q) obj;
        if (c2608q.f8934e != this.f8934e) {
            return false;
        }
        int[] iArr = this.f8931b;
        int[] iArr2 = this.f8932c;
        long[] jArr = this.f8930a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            if (iArr2[i7] != c2608q.m5033d(iArr[i7])) {
                                return false;
                            }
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
    public final void m5035f(int i4, int i5) {
        long j4;
        long j5;
        int i6;
        int i7;
        long j6;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int i8;
        int i9 = i4;
        int i10 = -862048943;
        int iHashCode = Integer.hashCode(i9) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f8933d;
        int i15 = i12 & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f8930a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = 1;
            int i20 = i16;
            int i21 = 0;
            long j7 = (((-i18) >> 63) & (jArr2[i17 + 1] << (64 - i18))) | (jArr2[i17] >>> i18);
            long j8 = i13;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L);
            while (j10 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i15) & i14;
                int i22 = i10;
                if (this.f8931b[iNumberOfTrailingZeros] == i9) {
                    break loop0;
                }
                j10 &= j10 - 1;
                i10 = i22;
            }
            int i23 = i10;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                int iM5031b = m5031b(i12);
                long j11 = 255;
                if (this.f8935f != 0 || ((this.f8930a[iM5031b >> 3] >> ((iM5031b & 7) << 3)) & 255) == 254) {
                    j4 = j8;
                    j5 = 255;
                    i6 = 1;
                    i7 = 0;
                    j6 = 128;
                } else {
                    int i24 = this.f8933d;
                    if (i24 > 8) {
                        j6 = 128;
                        if (Long.compareUnsigned(((long) this.f8934e) * 32, ((long) i24) * 25) <= 0) {
                            long[] jArr3 = this.f8930a;
                            int i25 = this.f8933d;
                            int[] iArr = this.f8931b;
                            int[] iArr2 = this.f8932c;
                            AbstractC2588G.m4996a(jArr3, i25);
                            int i26 = 0;
                            int iM4997b = -1;
                            while (i26 != i25) {
                                int i27 = i26 >> 3;
                                int i28 = (i26 & 7) << 3;
                                long j12 = (jArr3[i27] >> i28) & j11;
                                if (j12 == 128) {
                                    int i29 = i26;
                                    i26++;
                                    iM4997b = i29;
                                } else if (j12 != 254) {
                                    i26++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr[i26]) * i23;
                                    int i30 = iHashCode2 ^ (iHashCode2 << 16);
                                    long j13 = j11;
                                    int i31 = i30 >>> 7;
                                    int iM5031b2 = m5031b(i31);
                                    int i32 = i31 & i25;
                                    int i33 = i19;
                                    if (((iM5031b2 - i32) & i25) / 8 == ((i26 - i32) & i25) / 8) {
                                        jArr3[i27] = (jArr3[i27] & (~(j13 << i28))) | (((long) (i30 & 127)) << i28);
                                        jArr3[jArr3.length - 1] = (jArr3[i21] & 72057594037927935L) | Long.MIN_VALUE;
                                        i26++;
                                    } else {
                                        int i34 = iM5031b2 >> 3;
                                        long j14 = jArr3[i34];
                                        int i35 = (iM5031b2 & 7) << 3;
                                        if (((j14 >> i35) & j13) == 128) {
                                            i8 = i21;
                                            jArr3[i34] = (((long) (i30 & 127)) << i35) | (j14 & (~(j13 << i35)));
                                            jArr3[i27] = (jArr3[i27] & (~(j13 << i28))) | (128 << i28);
                                            iArr[iM5031b2] = iArr[i26];
                                            iArr[i26] = i8;
                                            iArr2[iM5031b2] = iArr2[i26];
                                            iArr2[i26] = i8;
                                            iM4997b = i26;
                                        } else {
                                            i8 = i21;
                                            jArr3[i34] = (((long) (i30 & 127)) << i35) | (j14 & (~(j13 << i35)));
                                            if (iM4997b == -1) {
                                                iM4997b = AbstractC2588G.m4997b(jArr3, i26 + 1, i25);
                                            }
                                            iArr[iM4997b] = iArr[iM5031b2];
                                            iArr[iM5031b2] = iArr[i26];
                                            iArr[i26] = iArr[iM4997b];
                                            iArr2[iM4997b] = iArr2[iM5031b2];
                                            iArr2[iM5031b2] = iArr2[i26];
                                            iArr2[i26] = iArr2[iM4997b];
                                            i26--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i8] & 72057594037927935L) | Long.MIN_VALUE;
                                        i26++;
                                        i21 = i8;
                                    }
                                    j11 = j13;
                                    i19 = i33;
                                    j8 = j8;
                                }
                            }
                            j4 = j8;
                            j5 = j11;
                            i6 = i19;
                            i7 = i21;
                            this.f8935f = AbstractC2588G.m4998c(this.f8933d) - this.f8934e;
                        }
                        iM5031b = m5031b(i12);
                    } else {
                        j6 = 128;
                    }
                    j4 = j8;
                    j5 = 255;
                    i6 = 1;
                    i7 = 0;
                    int iM4999d = AbstractC2588G.m4999d(this.f8933d);
                    long[] jArr4 = this.f8930a;
                    int[] iArr3 = this.f8931b;
                    int[] iArr4 = this.f8932c;
                    int i36 = this.f8933d;
                    m5034e(iM4999d);
                    long[] jArr5 = this.f8930a;
                    int[] iArr5 = this.f8931b;
                    int[] iArr6 = this.f8932c;
                    int i37 = this.f8933d;
                    int i38 = 0;
                    while (i38 < i36) {
                        if (((jArr4[i38 >> 3] >> ((i38 & 7) << 3)) & 255) < j6) {
                            int i39 = iArr3[i38];
                            int iHashCode3 = Integer.hashCode(i39) * i23;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM5031b3 = m5031b(i40 >>> 7);
                            jArr = jArr5;
                            long j15 = i40 & 127;
                            int i41 = iM5031b3 >> 3;
                            int i42 = (iM5031b3 & 7) << 3;
                            long j16 = (jArr[i41] & (~(255 << i42))) | (j15 << i42);
                            jArr[i41] = j16;
                            jArr[(((iM5031b3 - 7) & i37) + (i37 & 7)) >> 3] = j16;
                            iArr5[iM5031b3] = i39;
                            iArr6[iM5031b3] = iArr4[i38];
                        } else {
                            jArr = jArr5;
                        }
                        i38++;
                        jArr5 = jArr;
                    }
                    iM5031b = m5031b(i12);
                }
                this.f8934e++;
                int i43 = this.f8935f;
                long[] jArr6 = this.f8930a;
                int i44 = iM5031b >> 3;
                long j17 = jArr6[i44];
                int i45 = (iM5031b & 7) << 3;
                if (((j17 >> i45) & j5) == j6) {
                    i7 = i6;
                }
                this.f8935f = i43 - i7;
                int i46 = this.f8933d;
                long j18 = (j17 & (~(j5 << i45))) | (j4 << i45);
                jArr6[i44] = j18;
                jArr6[(((iM5031b - 7) & i46) + (i46 & 7)) >> 3] = j18;
                iNumberOfTrailingZeros = ~iM5031b;
                break;
            }
            i16 = i20 + 8;
            i15 = (i15 + i16) & i14;
            i9 = i4;
            i10 = i23;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.f8931b[iNumberOfTrailingZeros] = i4;
        this.f8932c[iNumberOfTrailingZeros] = i5;
    }

    public final int hashCode() {
        int[] iArr = this.f8931b;
        int[] iArr2 = this.f8932c;
        long[] jArr = this.f8930a;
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
                        iHashCode += Integer.hashCode(iArr2[i7]) ^ Integer.hashCode(i8);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f8934e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f8931b;
        int[] iArr2 = this.f8932c;
        long[] jArr = this.f8930a;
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
                            int i10 = iArr2[i8];
                            sb.append(i9);
                            sb.append("=");
                            sb.append(i10);
                            i5++;
                            if (i5 < this.f8934e) {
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
}
