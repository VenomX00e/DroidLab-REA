package p176o;

import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2582A {

    /* JADX INFO: renamed from: a */
    public long[] f8857a;

    /* JADX INFO: renamed from: b */
    public Object[] f8858b;

    /* JADX INFO: renamed from: c */
    public Object[] f8859c;

    /* JADX INFO: renamed from: d */
    public int f8860d;

    /* JADX INFO: renamed from: e */
    public int f8861e;

    /* JADX INFO: renamed from: f */
    public int f8862f;

    public C2582A(int i4) {
        this.f8857a = AbstractC2588G.f8884a;
        Object[] objArr = AbstractC2673a.f9077c;
        this.f8858b = objArr;
        this.f8859c = objArr;
        if (i4 >= 0) {
            m4981f(AbstractC2588G.m5001f(i4));
        } else {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4976a() {
        this.f8861e = 0;
        long[] jArr = this.f8857a;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = this.f8857a;
            int i4 = this.f8860d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        AbstractC2348k.m4537s0(this.f8859c, 0, this.f8860d);
        AbstractC2348k.m4537s0(this.f8858b, 0, this.f8860d);
        this.f8862f = AbstractC2588G.m4998c(this.f8860d) - this.f8861e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4977b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8860d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8857a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (AbstractC3284h.m5894a(this.f8858b[iNumberOfTrailingZeros], obj)) {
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

    /* JADX INFO: renamed from: c */
    public final int m4978c(int i4) {
        int i5 = this.f8860d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8857a;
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

    /* JADX INFO: renamed from: d */
    public final int m4979d(Object obj) {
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
        int i9 = this.f8860d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr2 = this.f8857a;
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
                if (AbstractC3284h.m5894a(this.f8858b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                i5 = i17;
            }
            int i18 = i5;
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iM4978c = m4978c(i7);
                long j10 = 128;
                long j11 = 255;
                if (this.f8862f != 0 || ((this.f8857a[iM4978c >> 3] >> ((iM4978c & 7) << 3)) & 255) == 254) {
                    j4 = 128;
                    j5 = 255;
                } else {
                    int i19 = this.f8860d;
                    if (i19 <= 8 || Long.compareUnsigned(((long) this.f8861e) * 32, ((long) i19) * 25) > 0) {
                        j4 = 128;
                        j5 = 255;
                        int iM4999d = AbstractC2588G.m4999d(this.f8860d);
                        long[] jArr3 = this.f8857a;
                        Object[] objArr2 = this.f8858b;
                        Object[] objArr3 = this.f8859c;
                        int i20 = this.f8860d;
                        m4981f(iM4999d);
                        long[] jArr4 = this.f8857a;
                        Object[] objArr4 = this.f8858b;
                        Object[] objArr5 = this.f8859c;
                        int i21 = this.f8860d;
                        int i22 = 0;
                        while (i22 < i20) {
                            if (((jArr3[i22 >> 3] >> ((i22 & 7) << 3)) & 255) < 128) {
                                Object obj2 = objArr2[i22];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : i16) * i18;
                                int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                int iM4978c2 = m4978c(i23 >>> 7);
                                jArr = jArr4;
                                long j12 = i23 & 127;
                                int i24 = iM4978c2 >> 3;
                                int i25 = (iM4978c2 & 7) << 3;
                                long j13 = (jArr[i24] & (~(255 << i25))) | (j12 << i25);
                                jArr[i24] = j13;
                                jArr[(((iM4978c2 - 7) & i21) + (i21 & 7)) >> 3] = j13;
                                objArr4[iM4978c2] = obj2;
                                objArr5[iM4978c2] = objArr3[i22];
                            } else {
                                jArr = jArr4;
                            }
                            i22++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                            i16 = 0;
                        }
                    } else {
                        long[] jArr5 = this.f8857a;
                        int i26 = this.f8860d;
                        Object[] objArr6 = this.f8858b;
                        Object[] objArr7 = this.f8859c;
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
                                Object obj3 = objArr6[i27];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i18;
                                int i31 = iHashCode3 ^ (iHashCode3 << 16);
                                long j15 = j10;
                                int i32 = i31 >>> 7;
                                int iM4978c3 = m4978c(i32);
                                int i33 = i32 & i26;
                                long j16 = j11;
                                if (((iM4978c3 - i33) & i26) / 8 == ((i27 - i33) & i26) / 8) {
                                    jArr5[i28] = (((long) (i31 & 127)) << i29) | (jArr5[i28] & (~(j16 << i29)));
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i27++;
                                    j10 = j15;
                                    j11 = j16;
                                } else {
                                    int i34 = i27;
                                    int i35 = iM4978c3 >> 3;
                                    long j17 = jArr5[i35];
                                    int i36 = (iM4978c3 & 7) << 3;
                                    if (((j17 >> i36) & j16) == j15) {
                                        objArr = objArr6;
                                        jArr5[i35] = ((~(j16 << i36)) & j17) | (((long) (i31 & 127)) << i36);
                                        jArr5[i28] = (jArr5[i28] & (~(j16 << i29))) | (j15 << i29);
                                        objArr[iM4978c3] = objArr[i34];
                                        objArr[i34] = null;
                                        objArr7[iM4978c3] = objArr7[i34];
                                        objArr7[i34] = null;
                                        iM4997b = i34;
                                        i4 = iM4997b;
                                    } else {
                                        objArr = objArr6;
                                        jArr5[i35] = ((~(j16 << i36)) & j17) | (((long) (i31 & 127)) << i36);
                                        if (iM4997b == -1) {
                                            iM4997b = AbstractC2588G.m4997b(jArr5, i34 + 1, i26);
                                        }
                                        objArr[iM4997b] = objArr[iM4978c3];
                                        objArr[iM4978c3] = objArr[i34];
                                        objArr[i34] = objArr[iM4997b];
                                        objArr7[iM4997b] = objArr7[iM4978c3];
                                        objArr7[iM4978c3] = objArr7[i34];
                                        objArr7[i34] = objArr7[iM4997b];
                                        i4 = i34 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    objArr6 = objArr;
                                    j11 = j16;
                                    i27 = i4 + 1;
                                    j10 = j15;
                                }
                            }
                        }
                        j4 = j10;
                        j5 = j11;
                        this.f8862f = AbstractC2588G.m4998c(this.f8860d) - this.f8861e;
                    }
                    iM4978c = m4978c(i7);
                }
                this.f8861e++;
                int i37 = this.f8862f;
                long[] jArr6 = this.f8857a;
                int i38 = iM4978c >> 3;
                long j18 = jArr6[i38];
                int i39 = (iM4978c & 7) << 3;
                if (((j18 >> i39) & j5) != j4) {
                    i14 = 0;
                }
                this.f8862f = i37 - i14;
                int i40 = this.f8860d;
                long j19 = (j18 & (~(j5 << i39))) | (j7 << i39);
                jArr6[i38] = j19;
                jArr6[(((iM4978c - 7) & i40) + (i40 & 7)) >> 3] = j19;
                return ~iM4978c;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i15;
            i5 = i18;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m4980e(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8860d;
        int i8 = i5 >>> 7;
        loop0: while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8857a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (AbstractC3284h.m5894a(this.f8858b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8859c[iNumberOfTrailingZeros];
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
        if (!(obj instanceof C2582A)) {
            return false;
        }
        C2582A c2582a = (C2582A) obj;
        if (c2582a.f8861e != this.f8861e) {
            return false;
        }
        Object[] objArr = this.f8858b;
        Object[] objArr2 = this.f8859c;
        long[] jArr = this.f8857a;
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
                            Object obj2 = objArr[i7];
                            Object obj3 = objArr2[i7];
                            if (obj3 == null) {
                                if (c2582a.m4980e(obj2) != null || !c2582a.m4977b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(c2582a.m4980e(obj2))) {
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
    public final void m4981f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, AbstractC2588G.m5000e(i4)) : 0;
        this.f8860d = iMax;
        if (iMax == 0) {
            jArr = AbstractC2588G.f8884a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8857a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8862f = AbstractC2588G.m4998c(this.f8860d) - this.f8861e;
        this.f8858b = new Object[iMax];
        this.f8859c = new Object[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final void m4982g(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8860d;
        int i8 = i5 >>> 7;
        loop0: while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8857a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (AbstractC3284h.m5894a(this.f8858b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i4 += 8;
                i8 = i9 + i4;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            m4983h(iNumberOfTrailingZeros);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m4983h(int i4) {
        this.f8861e--;
        long[] jArr = this.f8857a;
        int i5 = this.f8860d;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8858b[i4] = null;
        Object[] objArr = this.f8859c;
        Object obj = objArr[i4];
        objArr[i4] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f8858b;
        Object[] objArr2 = this.f8859c;
        long[] jArr = this.f8857a;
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
                        Object obj2 = objArr2[i7];
                        iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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
    public final void m4984i(Object obj, Object obj2) {
        int iM4979d = m4979d(obj);
        if (iM4979d < 0) {
            iM4979d = ~iM4979d;
        }
        this.f8858b[iM4979d] = obj;
        this.f8859c[iM4979d] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
      0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.f8861e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f8858b;
        Object[] objArr2 = this.f8859c;
        long[] jArr = this.f8857a;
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
                            Object obj2 = objArr2[i8];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i5++;
                            if (i5 < this.f8861e) {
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

    public /* synthetic */ C2582A() {
        this(6);
    }
}
