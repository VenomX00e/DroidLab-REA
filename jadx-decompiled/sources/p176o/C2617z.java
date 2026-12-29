package p176o;

import java.util.NoSuchElementException;
import p156j3.AbstractC2348k;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2617z {

    /* JADX INFO: renamed from: a */
    public final long[] f8974a;

    /* JADX INFO: renamed from: b */
    public final Object[] f8975b;

    /* JADX INFO: renamed from: c */
    public final long[] f8976c;

    /* JADX INFO: renamed from: d */
    public final int f8977d;

    public C2617z(int i4) {
        long[] jArr = AbstractC2588G.f8884a;
        this.f8974a = jArr;
        this.f8975b = AbstractC2673a.f9077c;
        this.f8976c = AbstractC2603l.f8914a;
        if (i4 < 0) {
            AbstractC2673a.m5134c("Capacity must be a positive value.");
            throw null;
        }
        int iM5001f = AbstractC2588G.m5001f(i4);
        int iMax = iM5001f > 0 ? Math.max(7, AbstractC2588G.m5000e(iM5001f)) : 0;
        this.f8977d = iMax;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC2348k.m4538t0(jArr);
        }
        this.f8974a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        AbstractC2588G.m4998c(this.f8977d);
        this.f8975b = new Object[iMax];
        this.f8976c = new long[iMax];
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        boolean z4;
        long[] jArr2;
        int i4;
        long j4;
        int iNumberOfTrailingZeros;
        C2617z c2617z = this;
        if (obj != c2617z) {
            if (!(obj instanceof C2617z)) {
                return false;
            }
            C2617z c2617z2 = (C2617z) obj;
            c2617z2.getClass();
            long[] jArr3 = c2617z.f8974a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j5 = jArr3[i5];
                    char c2 = 7;
                    long j6 = -9187201950435737472L;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j5) < 128) {
                                int i9 = (i5 << 3) + i8;
                                Object obj2 = c2617z.f8975b[i9];
                                long j7 = c2617z.f8976c[i9];
                                int iHashCode = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i10 = iHashCode ^ (iHashCode << 16);
                                int i11 = i10 & 127;
                                int i12 = c2617z2.f8977d;
                                int i13 = (i10 >>> 7) & i12;
                                j4 = j6;
                                int i14 = 0;
                                while (true) {
                                    long[] jArr4 = c2617z2.f8974a;
                                    int i15 = i13 >> 3;
                                    i4 = i6;
                                    int i16 = (i13 & 7) << 3;
                                    jArr2 = jArr3;
                                    int i17 = i13;
                                    long j8 = (jArr4[i15] >>> i16) | (((-i16) >> 63) & (jArr4[i15 + 1] << (64 - i16)));
                                    long j9 = (((long) i11) * 72340172838076673L) ^ j8;
                                    for (long j10 = (j9 - 72340172838076673L) & (~j9) & j4; j10 != 0; j10 &= j10 - 1) {
                                        iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j10) >> 3)) & i12;
                                        if (AbstractC3284h.m5894a(c2617z2.f8975b[iNumberOfTrailingZeros], obj2)) {
                                            break;
                                        }
                                    }
                                    if ((j8 & ((~j8) << 6) & j4) != 0) {
                                        iNumberOfTrailingZeros = -1;
                                        break;
                                    }
                                    i14 += 8;
                                    i13 = (i17 + i14) & i12;
                                    jArr3 = jArr2;
                                    i6 = i4;
                                }
                                if (iNumberOfTrailingZeros < 0) {
                                    throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                                }
                                if (j7 != c2617z2.f8976c[iNumberOfTrailingZeros]) {
                                    return false;
                                }
                            } else {
                                jArr2 = jArr3;
                                i4 = i6;
                                j4 = j6;
                            }
                            j5 >>= i4;
                            i8++;
                            c2617z = this;
                            c2 = c2;
                            j6 = j4;
                            jArr3 = jArr2;
                            i6 = i4;
                        }
                        jArr = jArr3;
                        z4 = true;
                        if (i7 != i6) {
                            return true;
                        }
                    } else {
                        jArr = jArr3;
                        z4 = true;
                    }
                    if (i5 == length) {
                        return z4;
                    }
                    i5++;
                    c2617z = this;
                    jArr3 = jArr;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f8974a;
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
                        Object obj = this.f8975b[i7];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(this.f8976c[i7]);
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
        return "{}";
    }
}
