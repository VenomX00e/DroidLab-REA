package p079R;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p003A2.C0020c;
import p011C0.C0058e;
import p035H.C0665G;
import p035H.C0669I;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0739p;
import p035H.InterfaceC0687R0;
import p044J.C0902d;
import p044J.C0904f;
import p176o.C2582A;
import p176o.C2585D;
import p176o.C2615x;
import p186q0.InterfaceC2774g0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1303u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f4720a;

    /* JADX INFO: renamed from: b */
    public Object f4721b;

    /* JADX INFO: renamed from: c */
    public C2615x f4722c;

    /* JADX INFO: renamed from: j */
    public int f4729j;

    /* JADX INFO: renamed from: d */
    public int f4723d = -1;

    /* JADX INFO: renamed from: e */
    public final C0020c f4724e = new C0020c(9);

    /* JADX INFO: renamed from: f */
    public final C2582A f4725f = new C2582A();

    /* JADX INFO: renamed from: g */
    public final C2585D f4726g = new C2585D();

    /* JADX INFO: renamed from: h */
    public final C0902d f4727h = new C0902d(new C0669I[16]);

    /* JADX INFO: renamed from: i */
    public final C0739p f4728i = new C0739p(1, this);

    /* JADX INFO: renamed from: k */
    public final C0020c f4730k = new C0020c(9);

    /* JADX INFO: renamed from: l */
    public final HashMap f4731l = new HashMap();

    public C1303u(InterfaceC3204c interfaceC3204c) {
        this.f4720a = interfaceC3204c;
    }

    /* JADX INFO: renamed from: a */
    public final void m2335a(Object obj, C0058e c0058e, InterfaceC3202a interfaceC3202a) {
        boolean z4;
        int i4;
        int i5;
        Object obj2 = this.f4721b;
        C2615x c2615x = this.f4722c;
        int i6 = this.f4723d;
        this.f4721b = obj;
        this.f4722c = (C2615x) this.f4725f.m4980e(obj);
        if (this.f4723d == -1) {
            this.f4723d = AbstractC1298p.m2312k().mo2268d();
        }
        C0739p c0739p = this.f4728i;
        C0902d c0902dM1406z = C0713d.m1406z();
        boolean z5 = true;
        try {
            c0902dM1406z.m1675c(c0739p);
            AbstractC1302t.m2332e(c0058e, interfaceC3202a);
            c0902dM1406z.m1687o(c0902dM1406z.f3519k - 1);
            Object obj3 = this.f4721b;
            AbstractC3284h.m5895b(obj3);
            int i7 = this.f4723d;
            C2615x c2615x2 = this.f4722c;
            if (c2615x2 != null) {
                long[] jArr = c2615x2.f8966a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j4 = jArr[i8];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8;
                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                            z4 = z5;
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j4 & 255) < 128) {
                                    int i12 = (i8 << 3) + i11;
                                    i5 = i9;
                                    Object obj4 = c2615x2.f8967b[i12];
                                    i4 = i11;
                                    boolean z6 = c2615x2.f8968c[i12] != i7 ? z4 : false;
                                    if (z6) {
                                        m2338d(obj3, obj4);
                                    }
                                    if (z6) {
                                        c2615x2.m5069e(i12);
                                    }
                                } else {
                                    i4 = i11;
                                    i5 = i9;
                                }
                                j4 >>= i5;
                                i11 = i4 + 1;
                                i9 = i5;
                            }
                            if (i10 != i9) {
                                break;
                            }
                        } else {
                            z4 = z5;
                        }
                        if (i8 == length) {
                            break;
                        }
                        i8++;
                        z5 = z4;
                    }
                }
            }
            this.f4721b = obj2;
            this.f4722c = c2615x;
            this.f4723d = i6;
        } catch (Throwable th) {
            c0902dM1406z.m1687o(c0902dM1406z.f3519k - 1);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0288 A[DONT_INVERT, PHI: r13
      0x0288: PHI (r13v32 boolean) = (r13v31 boolean), (r13v33 boolean) binds: [B:107:0x0260, B:115:0x0286] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x028a A[LOOP:6: B:106:0x0256->B:117:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x04c1 A[DONT_INVERT, PHI: r13
      0x04c1: PHI (r13v11 boolean) = (r13v10 boolean), (r13v12 boolean) binds: [B:208:0x0499, B:216:0x04bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04c3 A[LOOP:20: B:207:0x048f->B:218:0x04c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:239:0x0524 A[DONT_INVERT, PHI: r13
      0x0524: PHI (r13v5 boolean) = (r13v4 boolean), (r13v6 boolean) binds: [B:230:0x04fc, B:238:0x0522] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x0526 A[LOOP:18: B:229:0x04f2->B:240:0x0526, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x0169 A[EDGE_INSN: B:297:0x0169->B:62:0x0169 BREAK  A[LOOP:4: B:46:0x0108->B:58:0x0144], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0291 A[EDGE_INSN: B:302:0x0291->B:119:0x0291 BREAK  A[LOOP:6: B:106:0x0256->B:117:0x028a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0237 A[EDGE_INSN: B:307:0x0237->B:99:0x0237 BREAK  A[LOOP:8: B:84:0x01ed->B:95:0x0221], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x052d A[EDGE_INSN: B:321:0x052d->B:242:0x052d BREAK  A[LOOP:18: B:229:0x04f2->B:240:0x0526], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x04d5 A[EDGE_INSN: B:332:0x04d5->B:222:0x04d5 BREAK  A[LOOP:20: B:207:0x048f->B:218:0x04c3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0142 A[DONT_INVERT, PHI: r33
      0x0142: PHI (r33v17 boolean) = (r33v16 boolean), (r33v18 boolean) binds: [B:47:0x0116, B:56:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0144 A[LOOP:4: B:46:0x0108->B:58:0x0144, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:94:0x021f A[DONT_INVERT, PHI: r13
      0x021f: PHI (r13v41 boolean) = (r13v40 boolean), (r13v42 boolean) binds: [B:85:0x01f7, B:93:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0221 A[LOOP:8: B:84:0x01ed->B:95:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x022d  */
    /* JADX INFO: renamed from: b */
    public final boolean m2336b(Set set) {
        char c2;
        long j4;
        boolean z4;
        Iterator it;
        String str;
        C0020c c0020c;
        Object objM4980e;
        Object[] objArr;
        Iterator it2;
        int i4;
        String str2;
        C0020c c0020c2;
        long j5;
        long[] jArr;
        C0902d c0902d;
        Object[] objArr2;
        int i5;
        C2615x c2615x;
        long[] jArr2;
        C0702Z c0702z;
        Object[] objArr3;
        long[] jArr3;
        C0702Z c0702z2;
        Object[] objArr4;
        int i6;
        int i7;
        int i8;
        long j6;
        Object obj;
        Object objM4980e2;
        Object obj2;
        int i9;
        int i10;
        long j7;
        int i11;
        C0702Z c0702z3 = C0702Z.f2914n;
        boolean z5 = set instanceof C0904f;
        String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        C0902d c0902d2 = this.f4727h;
        C0020c c0020c3 = this.f4730k;
        HashMap map = this.f4731l;
        C0020c c0020c4 = this.f4724e;
        C2585D c2585d = this.f4726g;
        if (z5) {
            C2585D c2585d2 = ((C0904f) set).f3530i;
            Object[] objArr5 = c2585d2.f8878b;
            long[] jArr4 = c2585d2.f8877a;
            c2 = 7;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i12 = 0;
                z4 = false;
                j4 = -9187201950435737472L;
                while (true) {
                    int i13 = 8;
                    long j8 = jArr4[i12];
                    int i14 = i12;
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j8 & 255) < 128) {
                                jArr3 = jArr4;
                                Object obj3 = objArr5[(i14 << 3) + i16];
                                c0702z2 = c0702z3;
                                if (obj3 instanceof AbstractC1308z) {
                                    objArr4 = objArr5;
                                    if (!((AbstractC1308z) obj3).m2351e(2)) {
                                    }
                                    i16 = i8 + 1;
                                    i13 = 8;
                                    c0702z3 = c0702z2;
                                    objArr5 = objArr4;
                                    length = i6;
                                    i15 = i7;
                                    j8 = j6 >> 8;
                                    jArr4 = jArr3;
                                } else {
                                    objArr4 = objArr5;
                                }
                                if (!((C2582A) c0020c3.f43j).m4977b(obj3) || (objM4980e2 = ((C2582A) c0020c3.f43j).m4980e(obj3)) == null) {
                                    obj = obj3;
                                    i6 = length;
                                    i7 = i15;
                                    i8 = i16;
                                    j6 = j8;
                                } else if (objM4980e2 instanceof C2585D) {
                                    C2585D c2585d3 = (C2585D) objM4980e2;
                                    Object[] objArr6 = c2585d3.f8878b;
                                    long[] jArr5 = c2585d3.f8877a;
                                    int length2 = jArr5.length - 2;
                                    if (length2 >= 0) {
                                        i8 = i16;
                                        boolean z6 = z4;
                                        int i17 = 0;
                                        while (true) {
                                            long j9 = jArr5[i17];
                                            j6 = j8;
                                            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                                int i19 = 0;
                                                while (i19 < i18) {
                                                    if ((j9 & 255) < 128) {
                                                        j7 = j9;
                                                        C0669I c0669i = (C0669I) objArr6[(i17 << 3) + i19];
                                                        AbstractC3284h.m5896c(c0669i, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                        Object obj4 = map.get(c0669i);
                                                        i11 = i19;
                                                        InterfaceC0687R0 interfaceC0687R0 = c0669i.f2793k;
                                                        if (interfaceC0687R0 == null) {
                                                            interfaceC0687R0 = c0702z2;
                                                        }
                                                        if (interfaceC0687R0.mo1360a(c0669i.m1293h().f2781f, obj4)) {
                                                            obj2 = obj3;
                                                            i9 = length;
                                                            i10 = i15;
                                                            c0902d2.m1675c(c0669i);
                                                        } else {
                                                            Object objM4980e3 = ((C2582A) c0020c4.f43j).m4980e(c0669i);
                                                            if (objM4980e3 == null) {
                                                                obj2 = obj3;
                                                                i9 = length;
                                                                i10 = i15;
                                                            } else if (objM4980e3 instanceof C2585D) {
                                                                C2585D c2585d4 = (C2585D) objM4980e3;
                                                                Object[] objArr7 = c2585d4.f8878b;
                                                                long[] jArr6 = c2585d4.f8877a;
                                                                int length3 = jArr6.length - 2;
                                                                if (length3 >= 0) {
                                                                    i9 = length;
                                                                    i10 = i15;
                                                                    int i20 = 0;
                                                                    while (true) {
                                                                        long j10 = jArr6[i20];
                                                                        long[] jArr7 = jArr6;
                                                                        obj2 = obj3;
                                                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i20 != length3) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i20++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i13 = 8;
                                                                        } else {
                                                                            int i21 = 8 - ((~(i20 - length3)) >>> 31);
                                                                            for (int i22 = 0; i22 < i21; i22++) {
                                                                                if ((j10 & 255) < 128) {
                                                                                    c2585d.m4985a(objArr7[(i20 << 3) + i22]);
                                                                                    z6 = true;
                                                                                }
                                                                                j10 >>= i13;
                                                                            }
                                                                            if (i21 != i13) {
                                                                                break;
                                                                            }
                                                                            if (i20 != length3) {
                                                                                break;
                                                                            }
                                                                            i20++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i13 = 8;
                                                                        }
                                                                    }
                                                                } else {
                                                                    obj2 = obj3;
                                                                    i9 = length;
                                                                    i10 = i15;
                                                                }
                                                            } else {
                                                                obj2 = obj3;
                                                                i9 = length;
                                                                i10 = i15;
                                                                c2585d.m4985a(objM4980e3);
                                                                z6 = true;
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = obj3;
                                                        i9 = length;
                                                        i10 = i15;
                                                        j7 = j9;
                                                        i11 = i19;
                                                    }
                                                    j9 = j7 >> 8;
                                                    i19 = i11 + 1;
                                                    i13 = 8;
                                                    length = i9;
                                                    i15 = i10;
                                                    obj3 = obj2;
                                                }
                                                obj = obj3;
                                                i6 = length;
                                                i7 = i15;
                                                if (i18 != i13) {
                                                    break;
                                                }
                                            } else {
                                                obj = obj3;
                                                i6 = length;
                                                i7 = i15;
                                            }
                                            if (i17 == length2) {
                                                break;
                                            }
                                            i17++;
                                            i13 = 8;
                                            j8 = j6;
                                            length = i6;
                                            i15 = i7;
                                            obj3 = obj;
                                        }
                                        z4 = z6;
                                    } else {
                                        obj = obj3;
                                        i6 = length;
                                        i7 = i15;
                                        i8 = i16;
                                        j6 = j8;
                                    }
                                } else {
                                    obj = obj3;
                                    i6 = length;
                                    i7 = i15;
                                    i8 = i16;
                                    j6 = j8;
                                    C0669I c0669i2 = (C0669I) objM4980e2;
                                    Object obj5 = map.get(c0669i2);
                                    InterfaceC0687R0 interfaceC0687R1 = c0669i2.f2793k;
                                    if (interfaceC0687R1 == null) {
                                        interfaceC0687R1 = c0702z2;
                                    }
                                    if (interfaceC0687R1.mo1360a(c0669i2.m1293h().f2781f, obj5)) {
                                        c0902d2.m1675c(c0669i2);
                                    } else {
                                        Object objM4980e4 = ((C2582A) c0020c4.f43j).m4980e(c0669i2);
                                        if (objM4980e4 != null) {
                                            if (objM4980e4 instanceof C2585D) {
                                                C2585D c2585d5 = (C2585D) objM4980e4;
                                                Object[] objArr8 = c2585d5.f8878b;
                                                long[] jArr8 = c2585d5.f8877a;
                                                int length4 = jArr8.length - 2;
                                                if (length4 >= 0) {
                                                    int i23 = 0;
                                                    while (true) {
                                                        long j11 = jArr8[i23];
                                                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                            if (i23 != length4) {
                                                                break;
                                                                break;
                                                            }
                                                            i23++;
                                                        } else {
                                                            int i24 = 8 - ((~(i23 - length4)) >>> 31);
                                                            for (int i25 = 0; i25 < i24; i25++) {
                                                                if ((j11 & 255) < 128) {
                                                                    c2585d.m4985a(objArr8[(i23 << 3) + i25]);
                                                                    z4 = true;
                                                                }
                                                                j11 >>= 8;
                                                            }
                                                            if (i24 != 8) {
                                                                break;
                                                            }
                                                            if (i23 != length4) {
                                                                break;
                                                            }
                                                            i23++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                c2585d.m4985a(objM4980e4);
                                                z4 = true;
                                            }
                                        }
                                    }
                                }
                                Object objM4980e5 = ((C2582A) c0020c4.f43j).m4980e(obj);
                                if (objM4980e5 != null) {
                                    if (objM4980e5 instanceof C2585D) {
                                        C2585D c2585d6 = (C2585D) objM4980e5;
                                        Object[] objArr9 = c2585d6.f8878b;
                                        long[] jArr9 = c2585d6.f8877a;
                                        int length5 = jArr9.length - 2;
                                        if (length5 >= 0) {
                                            int i26 = 0;
                                            while (true) {
                                                long j12 = jArr9[i26];
                                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i26 != length5) {
                                                        break;
                                                        break;
                                                    }
                                                    i26++;
                                                } else {
                                                    int i27 = 8 - ((~(i26 - length5)) >>> 31);
                                                    for (int i28 = 0; i28 < i27; i28++) {
                                                        if ((j12 & 255) < 128) {
                                                            c2585d.m4985a(objArr9[(i26 << 3) + i28]);
                                                            z4 = true;
                                                        }
                                                        j12 >>= 8;
                                                    }
                                                    if (i27 != 8) {
                                                        break;
                                                    }
                                                    if (i26 != length5) {
                                                        break;
                                                    }
                                                    i26++;
                                                }
                                            }
                                        }
                                    } else {
                                        c2585d.m4985a(objM4980e5);
                                        z4 = true;
                                    }
                                }
                                i16 = i8 + 1;
                                i13 = 8;
                                c0702z3 = c0702z2;
                                objArr5 = objArr4;
                                length = i6;
                                i15 = i7;
                                j8 = j6 >> 8;
                                jArr4 = jArr3;
                            } else {
                                jArr3 = jArr4;
                                c0702z2 = c0702z3;
                                objArr4 = objArr5;
                            }
                            i6 = length;
                            i7 = i15;
                            i8 = i16;
                            j6 = j8;
                            i16 = i8 + 1;
                            i13 = 8;
                            c0702z3 = c0702z2;
                            objArr5 = objArr4;
                            length = i6;
                            i15 = i7;
                            j8 = j6 >> 8;
                            jArr4 = jArr3;
                        }
                        jArr2 = jArr4;
                        c0702z = c0702z3;
                        objArr3 = objArr5;
                        int i29 = length;
                        if (i15 != i13) {
                            break;
                        }
                        length = i29;
                    } else {
                        jArr2 = jArr4;
                        c0702z = c0702z3;
                        objArr3 = objArr5;
                    }
                    if (i14 == length) {
                        break;
                    }
                    i12 = i14 + 1;
                    c0702z3 = c0702z;
                    jArr4 = jArr2;
                    objArr5 = objArr3;
                }
            } else {
                j4 = -9187201950435737472L;
                z4 = false;
            }
        } else {
            c2 = 7;
            j4 = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z4 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof AbstractC1308z) || ((AbstractC1308z) next).m2351e(2)) {
                    if (!((C2582A) c0020c3.f43j).m4977b(next) || (objM4980e = ((C2582A) c0020c3.f43j).m4980e(next)) == null) {
                        it = it3;
                        str = str3;
                        c0020c = c0020c3;
                    } else if (objM4980e instanceof C2585D) {
                        C2585D c2585d7 = (C2585D) objM4980e;
                        Object[] objArr10 = c2585d7.f8878b;
                        long[] jArr10 = c2585d7.f8877a;
                        int length6 = jArr10.length - 2;
                        if (length6 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j13 = jArr10[i30];
                                long[] jArr11 = jArr10;
                                Object[] objArr11 = objArr10;
                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length6)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j13 & 255) < 128) {
                                            it2 = it3;
                                            C0669I c0669i3 = (C0669I) objArr11[(i30 << 3) + i32];
                                            AbstractC3284h.m5896c(c0669i3, str3);
                                            i4 = i32;
                                            Object obj6 = map.get(c0669i3);
                                            str2 = str3;
                                            InterfaceC0687R0 interfaceC0687R2 = c0669i3.f2793k;
                                            if (interfaceC0687R2 == null) {
                                                interfaceC0687R2 = c0702z3;
                                            }
                                            c0020c2 = c0020c3;
                                            if (interfaceC0687R2.mo1360a(c0669i3.m1293h().f2781f, obj6)) {
                                                j5 = j13;
                                                c0902d2.m1675c(c0669i3);
                                            } else {
                                                Object objM4980e6 = ((C2582A) c0020c4.f43j).m4980e(c0669i3);
                                                if (objM4980e6 != null) {
                                                    if (objM4980e6 instanceof C2585D) {
                                                        C2585D c2585d8 = (C2585D) objM4980e6;
                                                        Object[] objArr12 = c2585d8.f8878b;
                                                        long[] jArr12 = c2585d8.f8877a;
                                                        int length7 = jArr12.length - 2;
                                                        if (length7 >= 0) {
                                                            boolean z7 = z4;
                                                            int i33 = 0;
                                                            while (true) {
                                                                long j14 = jArr12[i33];
                                                                j5 = j13;
                                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                                    int i35 = 0;
                                                                    while (i35 < i34) {
                                                                        if ((j14 & 255) < 128) {
                                                                            c2585d.m4985a(objArr12[(i33 << 3) + i35]);
                                                                            z7 = true;
                                                                        }
                                                                        j14 >>= 8;
                                                                        i35++;
                                                                        jArr12 = jArr12;
                                                                    }
                                                                    jArr = jArr12;
                                                                    if (i34 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr = jArr12;
                                                                }
                                                                if (i33 == length7) {
                                                                    break;
                                                                }
                                                                i33++;
                                                                j13 = j5;
                                                                jArr12 = jArr;
                                                            }
                                                            z4 = z7;
                                                        }
                                                    } else {
                                                        j5 = j13;
                                                        c2585d.m4985a(objM4980e6);
                                                        z4 = true;
                                                    }
                                                }
                                            }
                                            j13 = j5 >> 8;
                                            str3 = str2;
                                            c0020c3 = c0020c2;
                                            objArr11 = objArr11;
                                            i32 = i4 + 1;
                                            it3 = it2;
                                        } else {
                                            it2 = it3;
                                            i4 = i32;
                                            str2 = str3;
                                            c0020c2 = c0020c3;
                                        }
                                        j5 = j13;
                                        j13 = j5 >> 8;
                                        str3 = str2;
                                        c0020c3 = c0020c2;
                                        objArr11 = objArr11;
                                        i32 = i4 + 1;
                                        it3 = it2;
                                    }
                                    it = it3;
                                    str = str3;
                                    c0020c = c0020c3;
                                    objArr = objArr11;
                                    if (i31 != 8) {
                                        break;
                                    }
                                } else {
                                    it = it3;
                                    str = str3;
                                    c0020c = c0020c3;
                                    objArr = objArr11;
                                }
                                if (i30 == length6) {
                                    break;
                                }
                                i30++;
                                it3 = it;
                                jArr10 = jArr11;
                                str3 = str;
                                c0020c3 = c0020c;
                                objArr10 = objArr;
                            }
                        } else {
                            it = it3;
                            str = str3;
                            c0020c = c0020c3;
                        }
                    } else {
                        it = it3;
                        str = str3;
                        c0020c = c0020c3;
                        C0669I c0669i4 = (C0669I) objM4980e;
                        Object obj7 = map.get(c0669i4);
                        InterfaceC0687R0 interfaceC0687R3 = c0669i4.f2793k;
                        if (interfaceC0687R3 == null) {
                            interfaceC0687R3 = c0702z3;
                        }
                        if (interfaceC0687R3.mo1360a(c0669i4.m1293h().f2781f, obj7)) {
                            c0902d2.m1675c(c0669i4);
                        } else {
                            Object objM4980e7 = ((C2582A) c0020c4.f43j).m4980e(c0669i4);
                            if (objM4980e7 != null) {
                                if (objM4980e7 instanceof C2585D) {
                                    C2585D c2585d9 = (C2585D) objM4980e7;
                                    Object[] objArr13 = c2585d9.f8878b;
                                    long[] jArr13 = c2585d9.f8877a;
                                    int length8 = jArr13.length - 2;
                                    if (length8 >= 0) {
                                        int i36 = 0;
                                        while (true) {
                                            long j15 = jArr13[i36];
                                            if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i36 != length8) {
                                                    break;
                                                    break;
                                                }
                                                i36++;
                                            } else {
                                                int i37 = 8 - ((~(i36 - length8)) >>> 31);
                                                for (int i38 = 0; i38 < i37; i38++) {
                                                    if ((j15 & 255) < 128) {
                                                        c2585d.m4985a(objArr13[(i36 << 3) + i38]);
                                                        z4 = true;
                                                    }
                                                    j15 >>= 8;
                                                }
                                                if (i37 != 8) {
                                                    break;
                                                }
                                                if (i36 != length8) {
                                                    break;
                                                }
                                                i36++;
                                            }
                                        }
                                    }
                                } else {
                                    c2585d.m4985a(objM4980e7);
                                    z4 = true;
                                }
                            }
                        }
                    }
                    Object objM4980e8 = ((C2582A) c0020c4.f43j).m4980e(next);
                    if (objM4980e8 != null) {
                        if (objM4980e8 instanceof C2585D) {
                            C2585D c2585d10 = (C2585D) objM4980e8;
                            Object[] objArr14 = c2585d10.f8878b;
                            long[] jArr14 = c2585d10.f8877a;
                            int length9 = jArr14.length - 2;
                            if (length9 >= 0) {
                                int i39 = 0;
                                while (true) {
                                    long j16 = jArr14[i39];
                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i39 != length9) {
                                            break;
                                            break;
                                        }
                                        i39++;
                                    } else {
                                        int i40 = 8 - ((~(i39 - length9)) >>> 31);
                                        for (int i41 = 0; i41 < i40; i41++) {
                                            if ((j16 & 255) < 128) {
                                                c2585d.m4985a(objArr14[(i39 << 3) + i41]);
                                                z4 = true;
                                            }
                                            j16 >>= 8;
                                        }
                                        if (i40 != 8) {
                                            break;
                                        }
                                        if (i39 != length9) {
                                            break;
                                        }
                                        i39++;
                                    }
                                }
                            }
                        } else {
                            c2585d.m4985a(objM4980e8);
                            z4 = true;
                        }
                    }
                } else {
                    it = it3;
                    str = str3;
                    c0020c = c0020c3;
                }
                it3 = it;
                str3 = str;
                c0020c3 = c0020c;
            }
        }
        if (!c0902d2.m1685m()) {
            return z4;
        }
        int i42 = c0902d2.f3519k;
        if (i42 > 0) {
            Object[] objArr15 = c0902d2.f3517i;
            int i43 = 0;
            while (true) {
                C0669I c0669i5 = (C0669I) objArr15[i43];
                int iMo2268d = AbstractC1298p.m2312k().mo2268d();
                Object objM4980e9 = ((C2582A) c0020c4.f43j).m4980e(c0669i5);
                if (objM4980e9 != null) {
                    boolean z8 = objM4980e9 instanceof C2585D;
                    C2582A c2582a = this.f4725f;
                    if (z8) {
                        C2585D c2585d11 = (C2585D) objM4980e9;
                        Object[] objArr16 = c2585d11.f8878b;
                        long[] jArr15 = c2585d11.f8877a;
                        int length10 = jArr15.length - 2;
                        if (length10 >= 0) {
                            int i44 = 0;
                            while (true) {
                                long j17 = jArr15[i44];
                                objArr2 = objArr15;
                                i5 = i43;
                                if ((((~j17) << c2) & j17 & j4) != j4) {
                                    int i45 = 8 - ((~(i44 - length10)) >>> 31);
                                    int i46 = 0;
                                    while (i46 < i45) {
                                        if ((j17 & 255) < 128) {
                                            Object obj8 = objArr16[(i44 << 3) + i46];
                                            C2615x c2615x2 = (C2615x) c2582a.m4980e(obj8);
                                            if (c2615x2 == null) {
                                                c2615x = new C2615x();
                                                c2582a.m4984i(obj8, c2615x);
                                            } else {
                                                c2615x = c2615x2;
                                            }
                                            m2337c(c0669i5, iMo2268d, obj8, c2615x);
                                        }
                                        j17 >>= 8;
                                        i46++;
                                        c0902d2 = c0902d2;
                                    }
                                    c0902d = c0902d2;
                                    if (i45 != 8) {
                                        break;
                                    }
                                } else {
                                    c0902d = c0902d2;
                                }
                                if (i44 == length10) {
                                    break;
                                }
                                i44++;
                                i43 = i5;
                                objArr15 = objArr2;
                                c0902d2 = c0902d;
                            }
                        } else {
                            objArr2 = objArr15;
                            i5 = i43;
                            c0902d = c0902d2;
                        }
                    } else {
                        objArr2 = objArr15;
                        i5 = i43;
                        c0902d = c0902d2;
                        C2615x c2615x3 = (C2615x) c2582a.m4980e(objM4980e9);
                        if (c2615x3 == null) {
                            c2615x3 = new C2615x();
                            c2582a.m4984i(objM4980e9, c2615x3);
                        }
                        m2337c(c0669i5, iMo2268d, objM4980e9, c2615x3);
                    }
                } else {
                    objArr2 = objArr15;
                    i5 = i43;
                    c0902d = c0902d2;
                }
                int i47 = i5 + 1;
                if (i47 >= i42) {
                    break;
                }
                i43 = i47;
                objArr15 = objArr2;
                c0902d2 = c0902d;
            }
        } else {
            c0902d = c0902d2;
        }
        c0902d.m1680h();
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m2337c(Object obj, int i4, Object obj2, C2615x c2615x) {
        int i5;
        if (this.f4729j > 0) {
            return;
        }
        int iM5066b = c2615x.m5066b(obj);
        if (iM5066b < 0) {
            iM5066b = ~iM5066b;
            i5 = -1;
        } else {
            i5 = c2615x.f8968c[iM5066b];
        }
        c2615x.f8967b[iM5066b] = obj;
        c2615x.f8968c[iM5066b] = i4;
        if ((obj instanceof C0669I) && i5 != i4) {
            C0665G c0665gM1293h = ((C0669I) obj).m1293h();
            this.f4731l.put(obj, c0665gM1293h.f2781f);
            C2615x c2615x2 = c0665gM1293h.f2780e;
            C0020c c0020c = this.f4730k;
            c0020c.m28r(obj);
            Object[] objArr = c2615x2.f8967b;
            long[] jArr = c2615x2.f8966a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j4 = jArr[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j4 & 255) < 128) {
                                InterfaceC1307y interfaceC1307y = (InterfaceC1307y) objArr[(i6 << 3) + i8];
                                if (interfaceC1307y instanceof AbstractC1308z) {
                                    ((AbstractC1308z) interfaceC1307y).m2352f(2);
                                }
                                c0020c.m20h(interfaceC1307y, obj);
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        if (i5 == -1) {
            if (obj instanceof AbstractC1308z) {
                ((AbstractC1308z) obj).m2352f(2);
            }
            this.f4724e.m20h(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2338d(Object obj, Object obj2) {
        C0020c c0020c = this.f4724e;
        c0020c.m26p(obj2, obj);
        if (!(obj2 instanceof C0669I) || ((C2582A) c0020c.f43j).m4977b(obj2)) {
            return;
        }
        this.f4730k.m28r(obj2);
        this.f4731l.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[LOOP:2: B:16:0x0066->B:28:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[EDGE_INSN: B:48:0x00b0->B:30:0x00b0 BREAK  A[LOOP:2: B:16:0x0066->B:28:0x00a1], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m2339e() {
        long[] jArr;
        long[] jArr2;
        long j4;
        char c2;
        long j5;
        int i4;
        boolean z4;
        C2582A c2582a = this.f4725f;
        long[] jArr3 = c2582a.f8857a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j6 = jArr3[i5];
            char c4 = 7;
            long j7 = -9187201950435737472L;
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j6 & 255) < 128) {
                        int i9 = (i5 << 3) + i8;
                        c2 = c4;
                        Object obj = c2582a.f8858b[i9];
                        j5 = j7;
                        C2615x c2615x = (C2615x) c2582a.f8859c[i9];
                        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        boolean zMo5259s = ((InterfaceC2774g0) obj).mo5259s();
                        if (zMo5259s) {
                            jArr2 = jArr3;
                            j4 = j6;
                            z4 = zMo5259s;
                        } else {
                            Object[] objArr = c2615x.f8967b;
                            int[] iArr = c2615x.f8968c;
                            long[] jArr4 = c2615x.f8966a;
                            int i10 = i6;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j4 = j6;
                                int i11 = 0;
                                while (true) {
                                    long j8 = jArr4[i11];
                                    long[] jArr5 = jArr4;
                                    z4 = zMo5259s;
                                    if ((((~j8) << c2) & j8 & j5) == j5) {
                                        if (i11 != length2) {
                                            break;
                                            break;
                                        }
                                        i11++;
                                        zMo5259s = z4;
                                        jArr4 = jArr5;
                                        i10 = 8;
                                    } else {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            if ((j8 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                Object obj2 = objArr[i14];
                                                int i15 = iArr[i14];
                                                m2338d(obj, obj2);
                                            }
                                            j8 >>= i10;
                                        }
                                        if (i12 != i10) {
                                            break;
                                        }
                                        if (i11 != length2) {
                                            break;
                                        }
                                        i11++;
                                        zMo5259s = z4;
                                        jArr4 = jArr5;
                                        i10 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j4 = j6;
                                z4 = zMo5259s;
                            }
                        }
                        if (!z4) {
                            c2582a.m4983h(i9);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr3;
                        j4 = j6;
                        c2 = c4;
                        j5 = j7;
                        i4 = i6;
                    }
                    i8++;
                    i6 = i4;
                    j6 = j4 >> i4;
                    c4 = c2;
                    j7 = j5;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i7 != i6) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i5 == length) {
                return;
            }
            i5++;
            jArr3 = jArr;
        }
    }
}
