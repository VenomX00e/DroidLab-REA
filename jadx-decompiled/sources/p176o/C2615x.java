package p176o;

import java.util.NoSuchElementException;
import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2615x {

    /* JADX INFO: renamed from: a */
    public long[] f8966a;

    /* JADX INFO: renamed from: b */
    public Object[] f8967b;

    /* JADX INFO: renamed from: c */
    public int[] f8968c;

    /* JADX INFO: renamed from: d */
    public int f8969d;

    /* JADX INFO: renamed from: e */
    public int f8970e;

    /* JADX INFO: renamed from: f */
    public int f8971f;

    public C2615x(int i4) {
        this.f8966a = AbstractC2588G.f8884a;
        this.f8967b = AbstractC2673a.f9077c;
        this.f8968c = AbstractC2602k.f8913a;
        if (i4 >= 0) {
            m5068d(AbstractC2588G.m5001f(i4));
        } else {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5065a(int i4) {
        int i5 = this.f8969d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8966a;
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
    public final int m5066b(Object obj) {
        long j4;
        long j5;
        long[] jArr;
        Object[] objArr;
        int i4;
        int i5 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f8969d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr2 = this.f8966a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            long j6 = ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr2[i12] >>> i13);
            long j7 = i8;
            int i15 = i8;
            int i16 = 0;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                int i17 = i5;
                if (AbstractC3284h.m5894a(this.f8967b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                i5 = i17;
            }
            int i18 = i5;
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iM5065a = m5065a(i7);
                long j10 = 128;
                long j11 = 255;
                if (this.f8971f != 0 || ((this.f8966a[iM5065a >> 3] >> ((iM5065a & 7) << 3)) & 255) == 254) {
                    j4 = 128;
                    j5 = 255;
                } else {
                    int i19 = this.f8969d;
                    if (i19 <= 8 || Long.compareUnsigned(((long) this.f8970e) * 32, ((long) i19) * 25) > 0) {
                        j4 = 128;
                        j5 = 255;
                        int iM4999d = AbstractC2588G.m4999d(this.f8969d);
                        long[] jArr3 = this.f8966a;
                        Object[] objArr2 = this.f8967b;
                        int[] iArr = this.f8968c;
                        int i20 = this.f8969d;
                        m5068d(iM4999d);
                        long[] jArr4 = this.f8966a;
                        Object[] objArr3 = this.f8967b;
                        int[] iArr2 = this.f8968c;
                        int i21 = this.f8969d;
                        int i22 = 0;
                        while (i22 < i20) {
                            if (((jArr3[i22 >> 3] >> ((i22 & 7) << 3)) & 255) < 128) {
                                Object obj2 = objArr2[i22];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : i16) * i18;
                                int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                int iM5065a2 = m5065a(i23 >>> 7);
                                jArr = jArr4;
                                long j12 = i23 & 127;
                                int i24 = iM5065a2 >> 3;
                                int i25 = (iM5065a2 & 7) << 3;
                                long j13 = (jArr[i24] & (~(255 << i25))) | (j12 << i25);
                                jArr[i24] = j13;
                                jArr[(((iM5065a2 - 7) & i21) + (i21 & 7)) >> 3] = j13;
                                objArr3[iM5065a2] = obj2;
                                iArr2[iM5065a2] = iArr[i22];
                            } else {
                                jArr = jArr4;
                            }
                            i22++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                            i16 = 0;
                        }
                    } else {
                        long[] jArr5 = this.f8966a;
                        int i26 = this.f8969d;
                        Object[] objArr4 = this.f8967b;
                        int[] iArr3 = this.f8968c;
                        AbstractC2588G.m4996a(jArr5, i26);
                        int i27 = 0;
                        int iM4997b = -1;
                        while (i27 != i26) {
                            int i28 = i27 >> 3;
                            int i29 = (i27 & 7) << 3;
                            long j14 = (jArr5[i28] >> i29) & j11;
                            if (j14 == j10) {
                                int i30 = i27;
                                i27++;
                                iM4997b = i30;
                            } else if (j14 != 254) {
                                i27++;
                            } else {
                                Object obj3 = objArr4[i27];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i18;
                                int i31 = iHashCode3 ^ (iHashCode3 << 16);
                                long j15 = j10;
                                int i32 = i31 >>> 7;
                                int iM5065a3 = m5065a(i32);
                                int i33 = i32 & i26;
                                long j16 = j11;
                                if (((iM5065a3 - i33) & i26) / 8 == ((i27 - i33) & i26) / 8) {
                                    jArr5[i28] = (((long) (i31 & 127)) << i29) | (jArr5[i28] & (~(j16 << i29)));
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i27++;
                                    j10 = j15;
                                    j11 = j16;
                                } else {
                                    int i34 = i27;
                                    int i35 = iM5065a3 >> 3;
                                    long j17 = jArr5[i35];
                                    int i36 = (iM5065a3 & 7) << 3;
                                    if (((j17 >> i36) & j16) == j15) {
                                        objArr = objArr4;
                                        jArr5[i35] = ((~(j16 << i36)) & j17) | (((long) (i31 & 127)) << i36);
                                        jArr5[i28] = (jArr5[i28] & (~(j16 << i29))) | (j15 << i29);
                                        objArr[iM5065a3] = objArr[i34];
                                        objArr[i34] = null;
                                        iArr3[iM5065a3] = iArr3[i34];
                                        iArr3[i34] = 0;
                                        iM4997b = i34;
                                        i4 = iM4997b;
                                    } else {
                                        objArr = objArr4;
                                        jArr5[i35] = ((~(j16 << i36)) & j17) | (((long) (i31 & 127)) << i36);
                                        if (iM4997b == -1) {
                                            iM4997b = AbstractC2588G.m4997b(jArr5, i34 + 1, i26);
                                        }
                                        objArr[iM4997b] = objArr[iM5065a3];
                                        objArr[iM5065a3] = objArr[i34];
                                        objArr[i34] = objArr[iM4997b];
                                        iArr3[iM4997b] = iArr3[iM5065a3];
                                        iArr3[iM5065a3] = iArr3[i34];
                                        iArr3[i34] = iArr3[iM4997b];
                                        i4 = i34 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    objArr4 = objArr;
                                    j11 = j16;
                                    i27 = i4 + 1;
                                    j10 = j15;
                                }
                            }
                        }
                        j4 = j10;
                        j5 = j11;
                        this.f8971f = AbstractC2588G.m4998c(this.f8969d) - this.f8970e;
                    }
                    iM5065a = m5065a(i7);
                }
                this.f8970e++;
                int i37 = this.f8971f;
                long[] jArr6 = this.f8966a;
                int i38 = iM5065a >> 3;
                long j18 = jArr6[i38];
                int i39 = (iM5065a & 7) << 3;
                if (((j18 >> i39) & j5) != j4) {
                    i14 = 0;
                }
                this.f8971f = i37 - i14;
                int i40 = this.f8969d;
                long j19 = (j18 & (~(j5 << i39))) | (j7 << i39);
                jArr6[i38] = j19;
                jArr6[(((iM5065a - 7) & i40) + (i40 & 7)) >> 3] = j19;
                return ~iM5065a;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i15;
            i5 = i18;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m5067c(Object obj) {
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8969d;
        int i8 = i5 >>> 7;
        while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8966a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (AbstractC3284h.m5894a(this.f8967b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5068d(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8969d = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8966a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8971f = AbstractC2588G.m4998c(this.f8969d) - this.f8970e;
        this.f8967b = new Object[iMax];
        this.f8968c = new int[iMax];
    }

    /* JADX INFO: renamed from: e */
    public final void m5069e(int i4) {
        this.f8970e--;
        long[] jArr = this.f8966a;
        int i5 = this.f8969d;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8967b[i4] = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2615x) {
            C2615x c2615x = (C2615x) obj;
            if (c2615x.f8970e == this.f8970e) {
                Object[] objArr = this.f8967b;
                int[] iArr = this.f8968c;
                long[] jArr = this.f8966a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return true;
                }
                int i4 = 0;
                while (true) {
                    long j4 = jArr[i4];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j4) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj2 = objArr[i7];
                                int i8 = iArr[i7];
                                int iM5067c = c2615x.m5067c(obj2);
                                if (iM5067c < 0) {
                                    throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                                }
                                if (i8 != c2615x.f8968c[iM5067c]) {
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i5 != 8) {
                            return true;
                        }
                    }
                    if (i4 == length) {
                        return true;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m5070f(int i4, Object obj) {
        int iM5066b = m5066b(obj);
        if (iM5066b < 0) {
            iM5066b = ~iM5066b;
        }
        this.f8967b[iM5066b] = obj;
        this.f8968c[iM5066b] = i4;
    }

    public final int hashCode() {
        Object[] objArr = this.f8967b;
        int[] iArr = this.f8968c;
        long[] jArr = this.f8966a;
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
                        Object obj = objArr[i7];
                        iHashCode += Integer.hashCode(iArr[i7]) ^ (obj != null ? obj.hashCode() : 0);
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
        if (this.f8970e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f8967b;
        int[] iArr = this.f8968c;
        long[] jArr = this.f8966a;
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
                            Object obj = objArr[i8];
                            int i9 = iArr[i8];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i9);
                            i5++;
                            if (i5 < this.f8970e) {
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

    public /* synthetic */ C2615x() {
        this(6);
    }
}
