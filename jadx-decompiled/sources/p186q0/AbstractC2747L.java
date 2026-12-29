package p186q0;

import java.util.Map;
import p035H.C0758y0;
import p156j3.AbstractC2350m;
import p176o.AbstractC2588G;
import p176o.C2614w;
import p177o0.AbstractC2624G;
import p177o0.C2643i;
import p177o0.C2655u;
import p177o0.InterfaceC2644j;
import p177o0.InterfaceC2659y;
import p177o0.InterfaceC2660z;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.L */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2747L extends AbstractC2624G implements InterfaceC2660z, InterfaceC2752Q {

    /* JADX INFO: renamed from: n */
    public boolean f9427n;

    /* JADX INFO: renamed from: o */
    public boolean f9428o;

    /* JADX INFO: renamed from: p */
    public final C2655u f9429p = new C2655u(0, this);

    /* JADX INFO: renamed from: q */
    public C2614w f9430q;

    /* JADX INFO: renamed from: r */
    public C2614w f9431r;

    /* JADX INFO: renamed from: s0 */
    public static void m5329s0(AbstractC2760Z abstractC2760Z) {
        C2737B c2737b;
        AbstractC2760Z abstractC2760Z2 = abstractC2760Z.f9492t;
        C2736A c2736a = abstractC2760Z.f9491s;
        if (!AbstractC3284h.m5894a(abstractC2760Z2 != null ? abstractC2760Z2.f9491s : null, c2736a)) {
            c2736a.f9310D.f9417r.f9374A.m5272f();
            return;
        }
        InterfaceC2761a interfaceC2761aMo5310l = c2736a.f9310D.f9417r.mo5310l();
        if (interfaceC2761aMo5310l == null || (c2737b = ((C2743H) interfaceC2761aMo5310l).f9374A) == null) {
            return;
        }
        c2737b.m5272f();
    }

    @Override // p186q0.InterfaceC2752Q
    /* JADX INFO: renamed from: H */
    public final void mo5300H() {
    }

    /* JADX INFO: renamed from: a0 */
    public abstract int mo5330a0(C2643i c2643i);

    /* JADX INFO: renamed from: b0 */
    public final void m5331b0(C2780j0 c2780j0) {
        long j4;
        long j5;
        long j6;
        Object obj;
        Object obj2;
        Object obj3;
        AbstractC2747L abstractC2747LMo5338q0;
        C2776h0 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        long[] jArr2;
        long j7;
        int i4;
        Object obj4;
        int i5;
        int i6;
        int i7;
        if (this.f9428o || c2780j0.f9543i.mo5114d() == null) {
            return;
        }
        C2614w c2614w = this.f9431r;
        if (c2614w == null) {
            c2614w = new C2614w();
            this.f9431r = c2614w;
        }
        C2614w c2614w2 = this.f9430q;
        if (c2614w2 == null) {
            c2614w2 = new C2614w();
            this.f9430q = c2614w2;
        }
        Object[] objArr2 = c2614w2.f8961b;
        float[] fArr2 = c2614w2.f8962c;
        long[] jArr3 = c2614w2.f8960a;
        int length = jArr3.length - 2;
        int i8 = 8;
        if (length >= 0) {
            int i9 = 0;
            j4 = 255;
            j5 = 128;
            while (true) {
                long j8 = jArr3[i9];
                j6 = -9187201950435737472L;
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j8 & 255) < 128) {
                            int i12 = (i9 << 3) + i11;
                            Object obj5 = objArr2[i12];
                            float f = fArr2[i12];
                            int iHashCode = (obj5 != null ? obj5.hashCode() : 0) * (-862048943);
                            int i13 = iHashCode ^ (iHashCode << 16);
                            int i14 = i13 >>> 7;
                            int i15 = i13 & 127;
                            int i16 = c2614w.f8963d;
                            int i17 = i14 & i16;
                            int i18 = 0;
                            while (true) {
                                long[] jArr4 = c2614w.f8960a;
                                int i19 = i17 >> 3;
                                int i20 = (i17 & 7) << 3;
                                long j9 = jArr4[i19] >>> i20;
                                long j10 = jArr4[i19 + 1] << (64 - i20);
                                jArr2 = jArr3;
                                long j11 = j9 | (j10 & ((-i20) >> 63));
                                j7 = j8;
                                long j12 = i15;
                                long j13 = j11 ^ (j12 * 72340172838076673L);
                                long j14 = (j13 - 72340172838076673L) & (~j13) & (-9187201950435737472L);
                                while (j14 != 0) {
                                    int iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j14) >> 3)) & i16;
                                    int i21 = i15;
                                    if (AbstractC3284h.m5894a(c2614w.f8961b[iNumberOfTrailingZeros], obj5)) {
                                        obj4 = obj5;
                                        i5 = iNumberOfTrailingZeros;
                                        break;
                                    } else {
                                        j14 &= j14 - 1;
                                        i15 = i21;
                                    }
                                }
                                int i22 = i15;
                                if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                                    int iM5062b = c2614w.m5062b(i14);
                                    if (c2614w.f8965f != 0 || ((c2614w.f8960a[iM5062b >> 3] >> ((iM5062b & 7) << 3)) & 255) == 254) {
                                        obj4 = obj5;
                                    } else {
                                        int i23 = c2614w.f8963d;
                                        if (i23 <= 8 || Long.compareUnsigned(((long) c2614w.f8964e) * 32, ((long) i23) * 25) > 0) {
                                            obj4 = obj5;
                                            int iM4999d = AbstractC2588G.m4999d(c2614w.f8963d);
                                            long[] jArr5 = c2614w.f8960a;
                                            Object[] objArr3 = c2614w.f8961b;
                                            float[] fArr3 = c2614w.f8962c;
                                            int i24 = c2614w.f8963d;
                                            c2614w.m5064d(iM4999d);
                                            long[] jArr6 = c2614w.f8960a;
                                            Object[] objArr4 = c2614w.f8961b;
                                            float[] fArr4 = c2614w.f8962c;
                                            int i25 = c2614w.f8963d;
                                            int i26 = 0;
                                            while (i26 < i24) {
                                                if (((jArr5[i26 >> 3] >> ((i26 & 7) << 3)) & 255) < 128) {
                                                    Object obj6 = objArr3[i26];
                                                    int iHashCode2 = (obj6 != null ? obj6.hashCode() : 0) * (-862048943);
                                                    int i27 = iHashCode2 ^ (iHashCode2 << 16);
                                                    i6 = i26;
                                                    int iM5062b2 = c2614w.m5062b(i27 >>> 7);
                                                    int i28 = iM5062b2 >> 3;
                                                    int i29 = (iM5062b2 & 7) << 3;
                                                    long j15 = (jArr6[i28] & (~(255 << i29))) | (((long) (i27 & 127)) << i29);
                                                    jArr6[i28] = j15;
                                                    jArr6[(((iM5062b2 - 7) & i25) + (i25 & 7)) >> 3] = j15;
                                                    objArr4[iM5062b2] = obj6;
                                                    fArr4[iM5062b2] = fArr3[i6];
                                                } else {
                                                    i6 = i26;
                                                }
                                                i26 = i6 + 1;
                                                jArr5 = jArr5;
                                            }
                                        } else {
                                            long[] jArr7 = c2614w.f8960a;
                                            int i30 = c2614w.f8963d;
                                            Object[] objArr5 = c2614w.f8961b;
                                            float[] fArr5 = c2614w.f8962c;
                                            AbstractC2588G.m4996a(jArr7, i30);
                                            int i31 = 0;
                                            int iM4997b = -1;
                                            while (i31 != i30) {
                                                int i32 = i31 >> 3;
                                                int i33 = (i31 & 7) << 3;
                                                long j16 = (jArr7[i32] >> i33) & 255;
                                                if (j16 == 128) {
                                                    int i34 = i31;
                                                    i31++;
                                                    iM4997b = i34;
                                                } else if (j16 != 254) {
                                                    i31++;
                                                } else {
                                                    Object obj7 = objArr5[i31];
                                                    int iHashCode3 = (obj7 != null ? obj7.hashCode() : 0) * (-862048943);
                                                    int i35 = iHashCode3 ^ (iHashCode3 << 16);
                                                    Object obj8 = obj5;
                                                    int i36 = i35 >>> 7;
                                                    int iM5062b3 = c2614w.m5062b(i36);
                                                    int i37 = i36 & i30;
                                                    float[] fArr6 = fArr5;
                                                    if (((iM5062b3 - i37) & i30) / 8 == ((i31 - i37) & i30) / 8) {
                                                        jArr7[i32] = (jArr7[i32] & (~(255 << i33))) | (((long) (i35 & 127)) << i33);
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i31++;
                                                    } else {
                                                        int i38 = i31;
                                                        int i39 = iM5062b3 >> 3;
                                                        long j17 = jArr7[i39];
                                                        int i40 = (iM5062b3 & 7) << 3;
                                                        if (((j17 >> i40) & 255) == 128) {
                                                            jArr7[i39] = (j17 & (~(255 << i40))) | (((long) (i35 & 127)) << i40);
                                                            jArr7[i32] = (jArr7[i32] & (~(255 << i33))) | (128 << i33);
                                                            objArr5[iM5062b3] = objArr5[i38];
                                                            objArr5[i38] = null;
                                                            fArr6[iM5062b3] = fArr6[i38];
                                                            fArr6[i38] = 0.0f;
                                                            iM4997b = i38;
                                                            i7 = iM4997b;
                                                        } else {
                                                            jArr7[i39] = (j17 & (~(255 << i40))) | (((long) (i35 & 127)) << i40);
                                                            if (iM4997b == -1) {
                                                                iM4997b = AbstractC2588G.m4997b(jArr7, i38 + 1, i30);
                                                            }
                                                            objArr5[iM4997b] = objArr5[iM5062b3];
                                                            objArr5[iM5062b3] = objArr5[i38];
                                                            objArr5[i38] = objArr5[iM4997b];
                                                            fArr6[iM4997b] = fArr6[iM5062b3];
                                                            fArr6[iM5062b3] = fArr6[i38];
                                                            fArr6[i38] = fArr6[iM4997b];
                                                            i7 = i38 - 1;
                                                        }
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i31 = i7 + 1;
                                                    }
                                                    obj5 = obj8;
                                                    fArr5 = fArr6;
                                                }
                                            }
                                            obj4 = obj5;
                                            c2614w.f8965f = AbstractC2588G.m4998c(c2614w.f8963d) - c2614w.f8964e;
                                        }
                                        iM5062b = c2614w.m5062b(i14);
                                    }
                                    c2614w.f8964e++;
                                    int i41 = c2614w.f8965f;
                                    long[] jArr8 = c2614w.f8960a;
                                    int i42 = iM5062b >> 3;
                                    long j18 = jArr8[i42];
                                    int i43 = (iM5062b & 7) << 3;
                                    c2614w.f8965f = i41 - (((j18 >> i43) & 255) != 128 ? 0 : 1);
                                    int i44 = c2614w.f8963d;
                                    long j19 = ((~(255 << i43)) & j18) | (j12 << i43);
                                    jArr8[i42] = j19;
                                    jArr8[(((iM5062b - 7) & i44) + (i44 & 7)) >> 3] = j19;
                                    i5 = ~iM5062b;
                                    break;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i16;
                                jArr3 = jArr2;
                                j8 = j7;
                                i15 = i22;
                            }
                            if (i5 < 0) {
                                i5 = ~i5;
                            }
                            c2614w.f8961b[i5] = obj4;
                            c2614w.f8962c[i5] = f;
                            i4 = 8;
                        } else {
                            jArr2 = jArr3;
                            j7 = j8;
                            i4 = i8;
                        }
                        j8 = j7 >> i4;
                        i11++;
                        i8 = i4;
                        fArr2 = fArr2;
                        objArr2 = objArr2;
                        jArr3 = jArr2;
                    }
                    objArr = objArr2;
                    fArr = fArr2;
                    jArr = jArr3;
                    obj = null;
                    if (i10 != i8) {
                        break;
                    }
                } else {
                    objArr = objArr2;
                    fArr = fArr2;
                    jArr = jArr3;
                    obj = null;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                fArr2 = fArr;
                objArr2 = objArr;
                jArr3 = jArr;
                i8 = 8;
            }
        } else {
            j4 = 255;
            j5 = 128;
            j6 = -9187201950435737472L;
            obj = null;
        }
        c2614w2.m5061a();
        InterfaceC2772f0 interfaceC2772f0 = mo5336i0().f9328q;
        if (interfaceC2772f0 != null && (snapshotObserver = ((C2974r) interfaceC2772f0).getSnapshotObserver()) != null) {
            snapshotObserver.m5420a(c2780j0, C2765c.f9504l, new C0758y0(c2780j0, 7, this));
        }
        Object[] objArr6 = c2614w2.f8961b;
        long[] jArr9 = c2614w2.f8960a;
        int length2 = jArr9.length - 2;
        if (length2 >= 0) {
            int i45 = 0;
            while (true) {
                long j20 = jArr9[i45];
                if ((((~j20) << 7) & j20 & j6) != j6) {
                    int i46 = 8 - ((~(i45 - length2)) >>> 31);
                    int i47 = 0;
                    while (i47 < i46) {
                        if ((j20 & j4) >= j5) {
                            obj3 = obj;
                        } else {
                            if (objArr6[(i45 << 3) + i47] != null) {
                                throw new ClassCastException();
                            }
                            obj3 = obj;
                            if (c2614w.m5063c(obj3) < 0 && (abstractC2747LMo5338q0 = mo5338q0()) != null) {
                                do {
                                    C2614w c2614w3 = abstractC2747LMo5338q0.f9430q;
                                    if (c2614w3 != null && c2614w3.m5063c(obj3) >= 0) {
                                        break;
                                    } else {
                                        abstractC2747LMo5338q0 = abstractC2747LMo5338q0.mo5338q0();
                                    }
                                } while (abstractC2747LMo5338q0 != null);
                            }
                        }
                        j20 >>= 8;
                        i47++;
                        obj = obj3;
                    }
                    obj2 = obj;
                    if (i46 != 8) {
                        break;
                    }
                } else {
                    obj2 = obj;
                }
                if (i45 == length2) {
                    break;
                }
                i45++;
                obj = obj2;
            }
        }
        c2614w.m5061a();
    }

    /* JADX INFO: renamed from: c0 */
    public final int m5332c0(C2643i c2643i) {
        int iMo5330a0;
        if (mo5335g0() && (iMo5330a0 = mo5330a0(c2643i)) != Integer.MIN_VALUE) {
            return iMo5330a0 + ((int) (this.f8989m & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: e0 */
    public abstract AbstractC2747L mo5333e0();

    /* JADX INFO: renamed from: f0 */
    public abstract InterfaceC2644j mo5334f0();

    /* JADX INFO: renamed from: g0 */
    public abstract boolean mo5335g0();

    /* JADX INFO: renamed from: i0 */
    public abstract C2736A mo5336i0();

    /* JADX INFO: renamed from: j0 */
    public abstract InterfaceC2659y mo5337j0();

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: o */
    public boolean mo5109o() {
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public abstract AbstractC2747L mo5338q0();

    /* JADX INFO: renamed from: r0 */
    public abstract long mo5339r0();

    /* JADX INFO: renamed from: t0 */
    public abstract void mo5340t0();

    @Override // p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: w */
    public final InterfaceC2659y mo5111w(int i4, int i5, Map map, InterfaceC3204c interfaceC3204c) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i5) == 0) {
            return new C2745J(i4, i5, map, interfaceC3204c, this);
        }
        AbstractC2350m.m4566D("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }
}
