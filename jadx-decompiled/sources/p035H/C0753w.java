package p035H;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.C0020c;
import p019D3.C0384e;
import p039I.C0794a;
import p044J.C0904f;
import p071P.C1192b;
import p079R.AbstractC1308z;
import p079R.InterfaceC1307y;
import p152i3.C2239f;
import p162l.C2488j0;
import p176o.C2582A;
import p176o.C2584C;
import p176o.C2585D;
import p176o.C2610s;
import p176o.C2615x;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0753w implements InterfaceC0745s {

    /* JADX INFO: renamed from: i */
    public final AbstractC0747t f3057i;

    /* JADX INFO: renamed from: j */
    public final C2488j0 f3058j;

    /* JADX INFO: renamed from: k */
    public final AtomicReference f3059k = new AtomicReference(null);

    /* JADX INFO: renamed from: l */
    public final Object f3060l = new Object();

    /* JADX INFO: renamed from: m */
    public final C2584C f3061m;

    /* JADX INFO: renamed from: n */
    public final C0674K0 f3062n;

    /* JADX INFO: renamed from: o */
    public final C0020c f3063o;

    /* JADX INFO: renamed from: p */
    public final C2585D f3064p;

    /* JADX INFO: renamed from: q */
    public final C2585D f3065q;

    /* JADX INFO: renamed from: r */
    public final C0020c f3066r;

    /* JADX INFO: renamed from: s */
    public final C0794a f3067s;

    /* JADX INFO: renamed from: t */
    public final C0794a f3068t;

    /* JADX INFO: renamed from: u */
    public final C0020c f3069u;

    /* JADX INFO: renamed from: v */
    public C0020c f3070v;

    /* JADX INFO: renamed from: w */
    public boolean f3071w;

    /* JADX INFO: renamed from: x */
    public final C0702Z f3072x;

    /* JADX INFO: renamed from: y */
    public final C0741q f3073y;

    /* JADX INFO: renamed from: z */
    public boolean f3074z;

    public C0753w(AbstractC0747t abstractC0747t, C2488j0 c2488j0) {
        this.f3057i = abstractC0747t;
        this.f3058j = c2488j0;
        C2584C c2584c = new C2584C(new C2585D());
        this.f3061m = c2584c;
        C0674K0 c0674k0 = new C0674K0();
        if (abstractC0747t.mo1269c()) {
            c0674k0.f2821r = new C2610s();
        }
        if (abstractC0747t.mo1271e()) {
            c0674k0.m1310c();
        }
        this.f3062n = c0674k0;
        this.f3063o = new C0020c(9);
        this.f3064p = new C2585D();
        this.f3065q = new C2585D();
        this.f3066r = new C0020c(9);
        C0794a c0794a = new C0794a();
        this.f3067s = c0794a;
        C0794a c0794a2 = new C0794a();
        this.f3068t = c0794a2;
        this.f3069u = new C0020c(9);
        this.f3070v = new C0020c(9);
        this.f3072x = new C0702Z(6);
        C0741q c0741q = new C0741q(c2488j0, abstractC0747t, c0674k0, c2584c, c0794a, c0794a2, this);
        abstractC0747t.mo1421k(c0741q);
        this.f3073y = c0741q;
        C1192b c1192b = AbstractC0727j.f2953a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1505a() {
        this.f3059k.set(null);
        this.f3067s.f3187e.m1602W();
        this.f3068t.f3187e.m1602W();
        C2584C c2584c = this.f3061m;
        if (c2584c.f8875i.m4991g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (c2584c.f8875i.m4991g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c2584c.iterator();
            while (true) {
                C0384e c0384e = (C0384e) it;
                if (!c0384e.hasNext()) {
                    Trace.endSection();
                    return;
                } else {
                    InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                    c0384e.remove();
                    interfaceC0664F0.mo1256b();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX INFO: renamed from: b */
    public final void m1506b(Object obj, boolean z4) {
        int i4;
        Object objM4980e = ((C2582A) this.f3063o.f43j).m4980e(obj);
        if (objM4980e == null) {
            return;
        }
        boolean z5 = objM4980e instanceof C2585D;
        C2585D c2585d = this.f3064p;
        C2585D c2585d2 = this.f3065q;
        C0020c c0020c = this.f3069u;
        if (!z5) {
            C0752v0 c0752v0 = (C0752v0) objM4980e;
            if (c0020c.m26p(obj, c0752v0) || c0752v0.m1502c(obj) == 1) {
                return;
            }
            if (c0752v0.f3056g == null || z4) {
                c2585d.m4985a(c0752v0);
                return;
            } else {
                c2585d2.m4985a(c0752v0);
                return;
            }
        }
        C2585D c2585d3 = (C2585D) objM4980e;
        Object[] objArr = c2585d3.f8878b;
        long[] jArr = c2585d3.f8877a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j4 = jArr[i5];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j4 & 255) < 128) {
                        C0752v0 c0752v1 = (C0752v0) objArr[(i5 << 3) + i8];
                        if (c0020c.m26p(obj, c0752v1)) {
                            i4 = i6;
                        } else {
                            i4 = i6;
                            if (c0752v1.m1502c(obj) != 1) {
                                if (c0752v1.f3056g == null || z4) {
                                    c2585d.m4985a(c0752v1);
                                } else {
                                    c2585d2.m4985a(c0752v1);
                                }
                            }
                        }
                    } else {
                        i4 = i6;
                    }
                    j4 >>= i4;
                    i8++;
                    i6 = i4;
                }
                if (i7 != i6) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0248 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x024a A[LOOP:6: B:94:0x01f6->B:111:0x024a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0257 A[EDGE_INSN: B:204:0x0257->B:113:0x0257 BREAK  A[LOOP:6: B:94:0x01f6->B:111:0x024a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0126 A[EDGE_INSN: B:224:0x0126->B:219:0x0126 BREAK  A[LOOP:13: B:63:0x0159->B:74:0x018d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[LOOP:13: B:63:0x0159->B:74:0x018d, LOOP_END] */
    /* JADX INFO: renamed from: c */
    public final void m1507c(Set set, boolean z4) {
        long j4;
        long j5;
        long j6;
        char c2;
        long[] jArr;
        String str;
        String str2;
        long j7;
        boolean zM4987c;
        String str3;
        long j8;
        long[] jArr2;
        long[] jArr3;
        int i4;
        long j9;
        boolean zM4991g;
        int i5;
        long j10;
        long[] jArr4;
        long[] jArr5;
        char c4;
        long j11;
        int i6;
        int i7;
        boolean z5 = set instanceof C0904f;
        C0020c c0020c = this.f3066r;
        Object obj = null;
        int i8 = 8;
        if (z5) {
            C2585D c2585d = ((C0904f) set).f3530i;
            Object[] objArr = c2585d.f8878b;
            long[] jArr6 = c2585d.f8877a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i9 = 0;
                j4 = 128;
                j5 = 255;
                while (true) {
                    long j12 = jArr6[i9];
                    char c5 = 7;
                    j6 = -9187201950435737472L;
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j12 & 255) < 128) {
                                Object obj2 = objArr[(i9 << 3) + i11];
                                c4 = c5;
                                if (obj2 instanceof C0752v0) {
                                    ((C0752v0) obj2).m1502c(obj);
                                } else {
                                    m1506b(obj2, z4);
                                    Object objM4980e = ((C2582A) c0020c.f43j).m4980e(obj2);
                                    if (objM4980e != null) {
                                        if (objM4980e instanceof C2585D) {
                                            C2585D c2585d2 = (C2585D) objM4980e;
                                            Object[] objArr2 = c2585d2.f8878b;
                                            long[] jArr7 = c2585d2.f8877a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                int i12 = i8;
                                                i6 = length;
                                                int i13 = 0;
                                                while (true) {
                                                    long j13 = jArr7[i13];
                                                    j11 = j12;
                                                    long[] jArr8 = jArr7;
                                                    if ((((~j13) << c4) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                        int i15 = 0;
                                                        while (i15 < i14) {
                                                            if ((j13 & 255) < 128) {
                                                                m1506b((C0669I) objArr2[(i13 << 3) + i15], z4);
                                                            }
                                                            j13 >>= i12;
                                                            i15++;
                                                            jArr6 = jArr6;
                                                        }
                                                        jArr5 = jArr6;
                                                        if (i14 != i12) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr5 = jArr6;
                                                    }
                                                    if (i13 == length2) {
                                                        break;
                                                    }
                                                    i13++;
                                                    jArr7 = jArr8;
                                                    j12 = j11;
                                                    jArr6 = jArr5;
                                                    i12 = 8;
                                                }
                                            }
                                        } else {
                                            jArr5 = jArr6;
                                            j11 = j12;
                                            i6 = length;
                                            m1506b((C0669I) objM4980e, z4);
                                        }
                                    }
                                    i7 = 8;
                                }
                                jArr5 = jArr6;
                                j11 = j12;
                                i6 = length;
                                i7 = 8;
                            } else {
                                jArr5 = jArr6;
                                c4 = c5;
                                j11 = j12;
                                i6 = length;
                                i7 = i8;
                            }
                            j12 = j11 >> i7;
                            i11++;
                            length = i6;
                            i8 = i7;
                            c5 = c4;
                            jArr6 = jArr5;
                            obj = null;
                        }
                        jArr4 = jArr6;
                        c2 = c5;
                        int i16 = length;
                        if (i10 != i8) {
                            break;
                        } else {
                            length = i16;
                        }
                    } else {
                        jArr4 = jArr6;
                        c2 = 7;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    jArr6 = jArr4;
                    obj = null;
                    i8 = 8;
                }
            } else {
                j4 = 128;
                j5 = 255;
                j6 = -9187201950435737472L;
                c2 = 7;
            }
        } else {
            j4 = 128;
            j5 = 255;
            j6 = -9187201950435737472L;
            c2 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C0752v0) {
                    ((C0752v0) obj3).m1502c(null);
                } else {
                    m1506b(obj3, z4);
                    Object objM4980e2 = ((C2582A) c0020c.f43j).m4980e(obj3);
                    if (objM4980e2 != null) {
                        if (objM4980e2 instanceof C2585D) {
                            C2585D c2585d3 = (C2585D) objM4980e2;
                            Object[] objArr3 = c2585d3.f8878b;
                            long[] jArr9 = c2585d3.f8877a;
                            int length3 = jArr9.length - 2;
                            if (length3 >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j14 = jArr9[i17];
                                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i17 != length3) {
                                            break;
                                            break;
                                        }
                                        i17++;
                                    } else {
                                        int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                        for (int i19 = 0; i19 < i18; i19++) {
                                            if ((j14 & 255) < 128) {
                                                m1506b((C0669I) objArr3[(i17 << 3) + i19], z4);
                                            }
                                            j14 >>= 8;
                                        }
                                        if (i18 != 8) {
                                            break;
                                        } else if (i17 != length3) {
                                            break;
                                        } else {
                                            i17++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m1506b((C0669I) objM4980e2, z4);
                        }
                    }
                }
            }
        }
        String str4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        C0020c c0020c2 = this.f3063o;
        C2585D c2585d4 = this.f3064p;
        if (z4) {
            C2585D c2585d5 = this.f3065q;
            if (c2585d5.m4992h()) {
                C2582A c2582a = (C2582A) c0020c2.f43j;
                long[] jArr10 = c2582a.f8857a;
                int length4 = jArr10.length - 2;
                if (length4 >= 0) {
                    int i20 = 0;
                    while (true) {
                        long j15 = jArr10[i20];
                        if ((((~j15) << c2) & j15 & j6) != j6) {
                            int i21 = 8 - ((~(i20 - length4)) >>> 31);
                            int i22 = 0;
                            while (i22 < i21) {
                                if ((j15 & j5) < j4) {
                                    int i23 = (i20 << 3) + i22;
                                    Object obj4 = c2582a.f8858b[i23];
                                    Object obj5 = c2582a.f8859c[i23];
                                    if (obj5 instanceof C2585D) {
                                        AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                        C2585D c2585d6 = (C2585D) obj5;
                                        Object[] objArr4 = c2585d6.f8878b;
                                        long[] jArr11 = c2585d6.f8877a;
                                        int length5 = jArr11.length - 2;
                                        if (length5 >= 0) {
                                            j9 = j15;
                                            int i24 = 0;
                                            while (true) {
                                                long j16 = jArr11[i24];
                                                jArr3 = jArr10;
                                                i4 = length4;
                                                if ((((~j16) << c2) & j16 & j6) != j6) {
                                                    int i25 = 8 - ((~(i24 - length5)) >>> 31);
                                                    for (int i26 = 0; i26 < i25; i26 = i5 + 1) {
                                                        if ((j16 & j5) < j4) {
                                                            i5 = i26;
                                                            int i27 = (i24 << 3) + i5;
                                                            j10 = j16;
                                                            C0752v0 c0752v0 = (C0752v0) objArr4[i27];
                                                            if (c2585d5.m4987c(c0752v0) || c2585d4.m4987c(c0752v0)) {
                                                                c2585d6.m4995k(i27);
                                                            }
                                                        } else {
                                                            i5 = i26;
                                                            j10 = j16;
                                                        }
                                                        j16 = j10 >> 8;
                                                    }
                                                    if (i25 != 8) {
                                                        break;
                                                    }
                                                    if (i24 != length5) {
                                                        break;
                                                    }
                                                    i24++;
                                                    length4 = i4;
                                                    jArr10 = jArr3;
                                                } else if (i24 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i24++;
                                                    length4 = i4;
                                                    jArr10 = jArr3;
                                                }
                                            }
                                        } else {
                                            jArr3 = jArr10;
                                            i4 = length4;
                                            j9 = j15;
                                        }
                                        zM4991g = c2585d6.m4991g();
                                    } else {
                                        jArr3 = jArr10;
                                        i4 = length4;
                                        j9 = j15;
                                        AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C0752v0 c0752v1 = (C0752v0) obj5;
                                        zM4991g = c2585d5.m4987c(c0752v1) || c2585d4.m4987c(c0752v1);
                                    }
                                    if (zM4991g) {
                                        c2582a.m4983h(i23);
                                    }
                                } else {
                                    jArr3 = jArr10;
                                    i4 = length4;
                                    j9 = j15;
                                }
                                j15 = j9 >> 8;
                                i22++;
                                length4 = i4;
                                jArr10 = jArr3;
                            }
                            jArr2 = jArr10;
                            int i28 = length4;
                            if (i21 != 8) {
                                break;
                            } else {
                                length4 = i28;
                            }
                        } else {
                            jArr2 = jArr10;
                        }
                        if (i20 == length4) {
                            break;
                        }
                        i20++;
                        jArr10 = jArr2;
                    }
                }
                c2585d5.m4986b();
                m1512h();
                return;
            }
        }
        if (c2585d4.m4992h()) {
            C2582A c2582a2 = (C2582A) c0020c2.f43j;
            long[] jArr12 = c2582a2.f8857a;
            int length6 = jArr12.length - 2;
            if (length6 >= 0) {
                int i29 = 0;
                while (true) {
                    long j17 = jArr12[i29];
                    if ((((~j17) << c2) & j17 & j6) != j6) {
                        int i30 = 8 - ((~(i29 - length6)) >>> 31);
                        int i31 = 0;
                        while (i31 < i30) {
                            if ((j17 & j5) < j4) {
                                int i32 = (i29 << 3) + i31;
                                Object obj6 = c2582a2.f8858b[i32];
                                Object obj7 = c2582a2.f8859c[i32];
                                if (obj7 instanceof C2585D) {
                                    AbstractC3284h.m5896c(obj7, str4);
                                    C2585D c2585d7 = (C2585D) obj7;
                                    Object[] objArr5 = c2585d7.f8878b;
                                    long[] jArr13 = c2585d7.f8877a;
                                    int length7 = jArr13.length - 2;
                                    if (length7 >= 0) {
                                        j7 = j17;
                                        int i33 = 0;
                                        while (true) {
                                            long j18 = jArr13[i33];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr14 = jArr13;
                                            if ((((~j18) << c2) & j18 & j6) != j6) {
                                                int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                int i35 = 0;
                                                while (i35 < i34) {
                                                    if ((j18 & j5) < j4) {
                                                        str3 = str4;
                                                        int i36 = (i33 << 3) + i35;
                                                        j8 = j18;
                                                        if (c2585d4.m4987c((C0752v0) objArr6[i36])) {
                                                            c2585d7.m4995k(i36);
                                                        }
                                                    } else {
                                                        str3 = str4;
                                                        j8 = j18;
                                                    }
                                                    i35++;
                                                    str4 = str3;
                                                    j18 = j8 >> 8;
                                                }
                                                str2 = str4;
                                                if (i34 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str4;
                                            }
                                            if (i33 == length7) {
                                                break;
                                            }
                                            i33++;
                                            objArr5 = objArr6;
                                            jArr13 = jArr14;
                                            str4 = str2;
                                        }
                                    } else {
                                        str2 = str4;
                                        j7 = j17;
                                    }
                                    zM4987c = c2585d7.m4991g();
                                } else {
                                    str2 = str4;
                                    j7 = j17;
                                    AbstractC3284h.m5896c(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zM4987c = c2585d4.m4987c((C0752v0) obj7);
                                }
                                if (zM4987c) {
                                    c2582a2.m4983h(i32);
                                }
                            } else {
                                jArr12 = jArr12;
                                str2 = str4;
                                j7 = j17;
                            }
                            i31++;
                            j17 = j7 >> 8;
                            jArr12 = jArr12;
                            str4 = str2;
                        }
                        jArr = jArr12;
                        str = str4;
                        if (i30 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr12;
                        str = str4;
                    }
                    if (i29 == length6) {
                        break;
                    }
                    i29++;
                    jArr12 = jArr;
                    str4 = str;
                }
            }
            m1512h();
            c2585d4.m4986b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1508d() {
        synchronized (this.f3060l) {
            try {
                m1509e(this.f3067s);
                m1518n();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f3061m.f8875i.m4991g()) {
                            C2584C c2584c = this.f3061m;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2584c.f8875i.m4991g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2584c.iterator();
                                    while (true) {
                                        C0384e c0384e = (C0384e) it;
                                        if (!c0384e.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                        c0384e.remove();
                                        interfaceC0664F0.mo1256b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        m1505a();
                        throw e2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:128:0x0127 A[EDGE_INSN: B:128:0x0127->B:62:0x0127 BREAK  A[LOOP:3: B:115:0x00dc->B:60:0x011c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011c A[Catch: all -> 0x010c, LOOP:3: B:115:0x00dc->B:60:0x011c, LOOP_END, TryCatch #5 {all -> 0x010c, blocks: (B:45:0x00dc, B:47:0x00ea, B:49:0x00f4, B:51:0x00fa, B:53:0x0108, B:56:0x010f, B:62:0x0127, B:70:0x014b, B:73:0x015e, B:60:0x011c, B:65:0x0131, B:79:0x017e, B:81:0x018c), top: B:115:0x00dc }] */
    /* JADX INFO: renamed from: e */
    public final void m1509e(C0794a c0794a) throws Throwable {
        C0751v c0751v;
        long[] jArr;
        int i4;
        C0751v c0751v2;
        long[] jArr2;
        long j4;
        char c2;
        long j5;
        int i5;
        boolean zM4991g;
        C2488j0 c2488j0 = this.f3058j;
        C0794a c0794a2 = this.f3068t;
        C0751v c0751v3 = new C0751v(this.f3061m);
        try {
            if (c0794a.f3187e.m1604Y()) {
                if (c0794a2.f3187e.m1604Y()) {
                    c0751v3.m1492d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    C0678M0 c0678m0M1312f = this.f3062n.m1312f();
                    int i6 = 0;
                    try {
                        c0794a.f3187e.m1603X(c2488j0, c0678m0M1312f, c0751v3);
                        c0678m0M1312f.m1330e(true);
                        c2488j0.m4830l();
                        Trace.endSection();
                        c0751v3.m1493e();
                        ArrayList arrayList = (ArrayList) c0751v3.f3045e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ((InterfaceC3202a) arrayList.get(i7)).mo135a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f3071w) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f3071w = false;
                                C2582A c2582a = (C2582A) this.f3063o.f43j;
                                long[] jArr3 = c2582a.f8857a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j6 = jArr3[i8];
                                        char c4 = 7;
                                        long j7 = -9187201950435737472L;
                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8;
                                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                                            int i11 = i6;
                                            while (i11 < i10) {
                                                if ((j6 & 255) < 128) {
                                                    c2 = c4;
                                                    int i12 = (i8 << 3) + i11;
                                                    j5 = j7;
                                                    Object obj = c2582a.f8858b[i12];
                                                    Object obj2 = c2582a.f8859c[i12];
                                                    if (obj2 instanceof C2585D) {
                                                        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        C2585D c2585d = (C2585D) obj2;
                                                        Object[] objArr = c2585d.f8878b;
                                                        long[] jArr4 = c2585d.f8877a;
                                                        int i13 = i9;
                                                        int length2 = jArr4.length - 2;
                                                        i4 = i11;
                                                        c0751v2 = c0751v3;
                                                        jArr2 = jArr3;
                                                        if (length2 >= 0) {
                                                            int i14 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j8 = jArr4[i14];
                                                                    j4 = j6;
                                                                    if ((((~j8) << c2) & j8 & j5) != j5) {
                                                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                                        for (int i16 = 0; i16 < i15; i16++) {
                                                                            if ((j8 & 255) < 128) {
                                                                                int i17 = (i14 << 3) + i16;
                                                                                if (!((C0752v0) objArr[i17]).m1501b()) {
                                                                                    c2585d.m4995k(i17);
                                                                                }
                                                                            }
                                                                            j8 >>= i13;
                                                                        }
                                                                        if (i15 != i13) {
                                                                            break;
                                                                        }
                                                                        if (i14 != length2) {
                                                                            break;
                                                                        }
                                                                        i14++;
                                                                        i13 = 8;
                                                                        j6 = j4;
                                                                    } else if (i14 != length2) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i14++;
                                                                        i13 = 8;
                                                                        j6 = j4;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j4 = j6;
                                                        }
                                                        zM4991g = c2585d.m4991g();
                                                    } else {
                                                        i4 = i11;
                                                        c0751v2 = c0751v3;
                                                        jArr2 = jArr3;
                                                        j4 = j6;
                                                        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zM4991g = !((C0752v0) obj2).m1501b();
                                                    }
                                                    if (zM4991g) {
                                                        c2582a.m4983h(i12);
                                                    }
                                                    i5 = 8;
                                                } else {
                                                    i4 = i11;
                                                    c0751v2 = c0751v3;
                                                    jArr2 = jArr3;
                                                    j4 = j6;
                                                    c2 = c4;
                                                    j5 = j7;
                                                    i5 = i9;
                                                }
                                                j6 = j4 >> i5;
                                                i11 = i4 + 1;
                                                i9 = i5;
                                                c4 = c2;
                                                j7 = j5;
                                                c0751v3 = c0751v2;
                                                jArr3 = jArr2;
                                            }
                                            c0751v = c0751v3;
                                            jArr = jArr3;
                                            if (i10 != i9) {
                                                break;
                                            }
                                        } else {
                                            c0751v = c0751v3;
                                            jArr = jArr3;
                                        }
                                        if (i8 == length) {
                                            break;
                                        }
                                        i8++;
                                        c0751v3 = c0751v;
                                        jArr3 = jArr;
                                        i6 = 0;
                                    }
                                } else {
                                    c0751v = c0751v3;
                                }
                                m1512h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c0751v = c0751v3;
                        }
                        if (c0794a2.f3187e.m1604Y()) {
                            c0751v.m1492d();
                        }
                    } catch (Throwable th4) {
                        try {
                            c0678m0M1312f.m1330e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c0794a2.f3187e.m1604Y()) {
                    c0751v3.m1492d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c0794a2.f3187e.m1604Y()) {
                c0751v3.m1492d();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1510f() {
        synchronized (this.f3060l) {
            try {
                if (this.f3068t.f3187e.m1605Z()) {
                    m1509e(this.f3068t);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f3061m.f8875i.m4991g()) {
                            C2584C c2584c = this.f3061m;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2584c.f8875i.m4991g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2584c.iterator();
                                    while (true) {
                                        C0384e c0384e = (C0384e) it;
                                        if (!c0384e.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                        c0384e.remove();
                                        interfaceC0664F0.mo1256b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        m1505a();
                        throw e2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1511g() {
        synchronized (this.f3060l) {
            try {
                this.f3073y.f3020u = null;
                if (!this.f3061m.f8875i.m4991g()) {
                    C2584C c2584c = this.f3061m;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2584c.f8875i.m4991g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2584c.iterator();
                            while (true) {
                                C0384e c0384e = (C0384e) it;
                                if (!c0384e.hasNext()) {
                                    break;
                                }
                                InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                c0384e.remove();
                                interfaceC0664F0.mo1256b();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f3061m.f8875i.m4991g()) {
                            C2584C c2584c2 = this.f3061m;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2584c2.f8875i.m4991g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c2584c2.iterator();
                                    while (true) {
                                        C0384e c0384e2 = (C0384e) it2;
                                        if (!c0384e2.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0664F0 interfaceC0664F1 = (InterfaceC0664F0) c0384e2.next();
                                        c0384e2.remove();
                                        interfaceC0664F1.mo1256b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e2) {
                        m1505a();
                        throw e2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae A[LOOP:2: B:16:0x0063->B:30:0x00ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00bd A[EDGE_INSN: B:83:0x00bd->B:32:0x00bd BREAK  A[LOOP:2: B:16:0x0063->B:30:0x00ae], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m1512h() {
        char c2;
        long j4;
        long j5;
        long j6;
        long[] jArr;
        long[] jArr2;
        int i4;
        long j7;
        char c4;
        long j8;
        long j9;
        int i5;
        boolean zM4991g;
        int i6;
        long j10;
        C2582A c2582a = (C2582A) this.f3066r.f43j;
        long[] jArr3 = c2582a.f8857a;
        int length = jArr3.length - 2;
        char c5 = 7;
        long j11 = -9187201950435737472L;
        int i7 = 8;
        if (length >= 0) {
            int i8 = 0;
            long j12 = 128;
            while (true) {
                long j13 = jArr3[i8];
                j5 = 255;
                if ((((~j13) << c5) & j13 & j11) != j11) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j13 & 255) < j12) {
                            c4 = c5;
                            int i11 = (i8 << 3) + i10;
                            j8 = j11;
                            Object obj = c2582a.f8858b[i11];
                            Object obj2 = c2582a.f8859c[i11];
                            boolean z4 = obj2 instanceof C2585D;
                            C0020c c0020c = this.f3063o;
                            if (z4) {
                                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                C2585D c2585d = (C2585D) obj2;
                                Object[] objArr = c2585d.f8878b;
                                long[] jArr4 = c2585d.f8877a;
                                j9 = j12;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j7 = j13;
                                    int i12 = i7;
                                    int i13 = 0;
                                    while (true) {
                                        long j14 = jArr4[i13];
                                        jArr2 = jArr3;
                                        i4 = length;
                                        if ((((~j14) << c4) & j14 & j8) == j8) {
                                            if (i13 != length2) {
                                                break;
                                                break;
                                            }
                                            i13++;
                                            jArr3 = jArr2;
                                            length = i4;
                                            i12 = 8;
                                        } else {
                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                            int i15 = 0;
                                            while (i15 < i14) {
                                                if ((j14 & 255) < j9) {
                                                    i6 = i15;
                                                    int i16 = (i13 << 3) + i6;
                                                    j10 = j14;
                                                    if (!((C2582A) c0020c.f43j).m4977b((C0669I) objArr[i16])) {
                                                        c2585d.m4995k(i16);
                                                    }
                                                } else {
                                                    i6 = i15;
                                                    j10 = j14;
                                                }
                                                j14 = j10 >> i12;
                                                i15 = i6 + 1;
                                            }
                                            if (i14 != i12) {
                                                break;
                                            }
                                            if (i13 != length2) {
                                                break;
                                            }
                                            i13++;
                                            jArr3 = jArr2;
                                            length = i4;
                                            i12 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i4 = length;
                                    j7 = j13;
                                }
                                zM4991g = c2585d.m4991g();
                            } else {
                                jArr2 = jArr3;
                                i4 = length;
                                j7 = j13;
                                j9 = j12;
                                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zM4991g = !((C2582A) c0020c.f43j).m4977b((C0669I) obj2);
                            }
                            if (zM4991g) {
                                c2582a.m4983h(i11);
                            }
                            i5 = 8;
                        } else {
                            jArr2 = jArr3;
                            i4 = length;
                            j7 = j13;
                            c4 = c5;
                            j8 = j11;
                            j9 = j12;
                            i5 = i7;
                        }
                        j13 = j7 >> i5;
                        i10++;
                        i7 = i5;
                        c5 = c4;
                        j11 = j8;
                        j12 = j9;
                        jArr3 = jArr2;
                        length = i4;
                    }
                    jArr = jArr3;
                    int i17 = length;
                    c2 = c5;
                    j4 = j11;
                    j6 = j12;
                    if (i9 != i7) {
                        break;
                    } else {
                        length = i17;
                    }
                } else {
                    jArr = jArr3;
                    c2 = c5;
                    j4 = j11;
                    j6 = j12;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                c5 = c2;
                j11 = j4;
                j12 = j6;
                jArr3 = jArr;
                i7 = 8;
            }
        } else {
            c2 = 7;
            j4 = -9187201950435737472L;
            j5 = 255;
            j6 = 128;
        }
        C2585D c2585d2 = this.f3065q;
        if (!c2585d2.m4992h()) {
            return;
        }
        Object[] objArr2 = c2585d2.f8878b;
        long[] jArr5 = c2585d2.f8877a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j15 = jArr5[i18];
            if ((((~j15) << c2) & j15 & j4) != j4) {
                int i19 = 8 - ((~(i18 - length3)) >>> 31);
                for (int i20 = 0; i20 < i19; i20++) {
                    if ((j15 & j5) < j6) {
                        int i21 = (i18 << 3) + i20;
                        if (!(((C0752v0) objArr2[i21]).f3056g != null)) {
                            c2585d2.m4995k(i21);
                        }
                    }
                    j15 >>= 8;
                }
                if (i19 != 8) {
                    return;
                }
            }
            if (i18 == length3) {
                return;
            } else {
                i18++;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1513i(C1192b c1192b) throws Exception {
        try {
            synchronized (this.f3060l) {
                m1517m();
                C0020c c0020c = this.f3070v;
                this.f3070v = new C0020c(9);
                try {
                    this.f3072x.getClass();
                    this.f3057i.getClass();
                    C0741q c0741q = this.f3073y;
                    if (!c0741q.f3004e.f3187e.m1604Y()) {
                        C0713d.m1401u("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c0741q.m1474p(c0020c, c1192b);
                } catch (Exception e2) {
                    this.f3070v = c0020c;
                    throw e2;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f3061m.f8875i.m4991g()) {
                    C2584C c2584c = this.f3061m;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2584c.f8875i.m4991g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2584c.iterator();
                            while (true) {
                                C0384e c0384e = (C0384e) it;
                                if (!c0384e.hasNext()) {
                                    break;
                                }
                                InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                c0384e.remove();
                                interfaceC0664F0.mo1256b();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e4) {
                m1505a();
                throw e4;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1514j(C1192b c1192b) {
        if (this.f3074z) {
            C0713d.m1378P("The composition is disposed");
            throw null;
        }
        this.f3057i.mo1268a(this, c1192b);
    }

    /* JADX INFO: renamed from: k */
    public final void m1515k() {
        synchronized (this.f3060l) {
            try {
                boolean z4 = this.f3062n.f2813j > 0;
                if (z4 || !this.f3061m.f8875i.m4991g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C0751v c0751v = new C0751v(this.f3061m);
                        if (z4) {
                            C0678M0 c0678m0M1312f = this.f3062n.m1312f();
                            try {
                                C0713d.m1405y(c0678m0M1312f, c0751v);
                                c0678m0M1312f.m1330e(true);
                                this.f3058j.m4830l();
                                c0751v.m1493e();
                            } catch (Throwable th) {
                                c0678m0M1312f.m1330e(false);
                                throw th;
                            }
                        }
                        c0751v.m1492d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((C2582A) this.f3063o.f43j).m4976a();
                ((C2582A) this.f3066r.f43j).m4976a();
                ((C2582A) this.f3070v.f43j).m4976a();
                this.f3067s.f3187e.m1602W();
                this.f3068t.f3187e.m1602W();
                C0741q c0741q = this.f3073y;
                c0741q.f2987D.f3026i.clear();
                c0741q.f3017r.clear();
                c0741q.f3004e.f3187e.m1602W();
                c0741q.f3020u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1516l() {
        synchronized (this.f3060l) {
            try {
                C0741q c0741q = this.f3073y;
                if (c0741q.f2988E) {
                    C0713d.m1378P("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f3074z) {
                    this.f3074z = true;
                    C1192b c1192b = AbstractC0727j.f2954b;
                    C0794a c0794a = c0741q.f2994K;
                    if (c0794a != null) {
                        m1509e(c0794a);
                    }
                    boolean z4 = this.f3062n.f2813j > 0;
                    if (z4 || !this.f3061m.f8875i.m4991g()) {
                        C0751v c0751v = new C0751v(this.f3061m);
                        if (z4) {
                            C0678M0 c0678m0M1312f = this.f3062n.m1312f();
                            try {
                                C0713d.m1373K(c0678m0M1312f, c0751v);
                                c0678m0M1312f.m1330e(true);
                                this.f3058j.m4820a();
                                this.f3058j.m4830l();
                                c0751v.m1493e();
                            } catch (Throwable th) {
                                c0678m0M1312f.m1330e(false);
                                throw th;
                            }
                        }
                        c0751v.m1492d();
                    }
                    C0741q c0741q2 = this.f3073y;
                    c0741q2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c0741q2.f3001b.mo1423n(c0741q2);
                        c0741q2.f2987D.f3026i.clear();
                        c0741q2.f3017r.clear();
                        c0741q2.f3004e.f3187e.m1602W();
                        c0741q2.f3020u = null;
                        c0741q2.f3000a.m4820a();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f3057i.mo1277o(this);
    }

    /* JADX INFO: renamed from: m */
    public final void m1517m() {
        Object obj = C0713d.f2932g;
        AtomicReference atomicReference = this.f3059k;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0713d.m1402v("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                m1507c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0713d.m1402v("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                m1507c(set, true);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1518n() {
        AtomicReference atomicReference = this.f3059k;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC3284h.m5894a(andSet, C0713d.f2932g)) {
            return;
        }
        if (andSet instanceof Set) {
            m1507c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m1507c(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0713d.m1402v("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0713d.m1402v("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final void m1519o(ArrayList arrayList) throws Exception {
        C2584C c2584c = this.f3061m;
        if (arrayList.size() > 0) {
            ((AbstractC0711c0) ((C2239f) arrayList.get(0)).f7683i).getClass();
            throw null;
        }
        C0713d.m1374L(true);
        try {
            C0741q c0741q = this.f3073y;
            c0741q.getClass();
            try {
                c0741q.m1430B(arrayList);
                c0741q.m1468j();
            } catch (Throwable th) {
                c0741q.m1454a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!c2584c.f8875i.m4991g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c2584c.f8875i.m4991g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c2584c.iterator();
                            while (true) {
                                C0384e c0384e = (C0384e) it;
                                if (!c0384e.hasNext()) {
                                    break;
                                }
                                InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                c0384e.remove();
                                interfaceC0664F0.mo1256b();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e2) {
                m1505a();
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7 A[Catch: all -> 0x0081, LOOP:0: B:51:0x00af->B:63:0x00e7, LOOP_END, TryCatch #0 {all -> 0x0081, blocks: (B:27:0x0051, B:29:0x0058, B:36:0x0067, B:38:0x0074, B:41:0x0084, B:43:0x0088, B:44:0x0094, B:46:0x00a0, B:48:0x00a4, B:51:0x00af, B:53:0x00bf, B:55:0x00cb, B:57:0x00d4, B:60:0x00de, B:63:0x00e7, B:64:0x00eb, B:67:0x00f0), top: B:77:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f0 A[Catch: all -> 0x0081, EDGE_INSN: B:67:0x00f0->B:68:0x00f5 BREAK  A[LOOP:0: B:51:0x00af->B:63:0x00e7], TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:27:0x0051, B:29:0x0058, B:36:0x0067, B:38:0x0074, B:41:0x0084, B:43:0x0088, B:44:0x0094, B:46:0x00a0, B:48:0x00a4, B:51:0x00af, B:53:0x00bf, B:55:0x00cb, B:57:0x00d4, B:60:0x00de, B:63:0x00e7, B:64:0x00eb, B:67:0x00f0), top: B:77:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public final int m1520p(C0752v0 c0752v0, Object obj) {
        int iM1375M;
        int i4 = c0752v0.f3050a;
        if ((i4 & 2) != 0) {
            c0752v0.f3050a = i4 | 4;
        }
        C0710c c0710c = c0752v0.f3052c;
        if (c0710c != null && c0710c.m1362a()) {
            C0674K0 c0674k0 = this.f3062n;
            c0674k0.getClass();
            if (!(c0710c.m1362a() && (iM1375M = C0713d.m1375M(c0674k0.f2819p, c0710c.f2924a, c0674k0.f2813j)) >= 0 && AbstractC3284h.m5894a(c0674k0.f2819p.get(iM1375M), c0710c))) {
                synchronized (this.f3060l) {
                }
                return 1;
            }
            if (c0752v0.f3053d != null) {
                synchronized (this.f3060l) {
                    try {
                        C0741q c0741q = this.f3073y;
                        if (c0741q.f2988E && c0741q.m1451X(c0752v0, obj)) {
                            return 4;
                        }
                        this.f3072x.getClass();
                        this.f3057i.getClass();
                        if (obj == null) {
                            ((C2582A) this.f3070v.f43j).m4984i(c0752v0, C0702Z.f2913m);
                        } else if (obj instanceof C0669I) {
                            Object objM4980e = ((C2582A) this.f3070v.f43j).m4980e(c0752v0);
                            if (objM4980e == null) {
                                this.f3070v.m20h(c0752v0, obj);
                                break;
                            }
                            if (objM4980e instanceof C2585D) {
                                C2585D c2585d = (C2585D) objM4980e;
                                Object[] objArr = c2585d.f8878b;
                                long[] jArr = c2585d.f8877a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    this.f3070v.m20h(c0752v0, obj);
                                    break;
                                }
                                int i5 = 0;
                                loop0: while (true) {
                                    long j4 = jArr[i5];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((255 & j4) < 128 && objArr[(i5 << 3) + i7] == C0702Z.f2913m) {
                                                break loop0;
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i6 == 8) {
                                            if (i5 == length) {
                                                i5++;
                                            }
                                        }
                                        this.f3070v.m20h(c0752v0, obj);
                                        break;
                                    }
                                    if (i5 == length) {
                                        this.f3070v.m20h(c0752v0, obj);
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                if (objM4980e != C0702Z.f2913m) {
                                    this.f3070v.m20h(c0752v0, obj);
                                    break;
                                }
                            }
                        } else {
                            ((C2582A) this.f3070v.f43j).m4984i(c0752v0, C0702Z.f2913m);
                        }
                        this.f3057i.mo1274i(this);
                        return this.f3073y.f2988E ? 3 : 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public final void m1521q() {
        C0753w c0753w;
        synchronized (this.f3060l) {
            try {
                for (Object obj : this.f3062n.f2814k) {
                    C0752v0 c0752v0 = obj instanceof C0752v0 ? (C0752v0) obj : null;
                    if (c0752v0 != null && (c0753w = c0752v0.f3051b) != null) {
                        c0753w.m1520p(c0752v0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m1522r(Object obj) {
        Object objM4980e = ((C2582A) this.f3063o.f43j).m4980e(obj);
        if (objM4980e == null) {
            return;
        }
        boolean z4 = objM4980e instanceof C2585D;
        C0020c c0020c = this.f3069u;
        if (!z4) {
            C0752v0 c0752v0 = (C0752v0) objM4980e;
            if (c0752v0.m1502c(obj) == 4) {
                c0020c.m20h(obj, c0752v0);
                return;
            }
            return;
        }
        C2585D c2585d = (C2585D) objM4980e;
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
                        C0752v0 c0752v1 = (C0752v0) objArr[(i4 << 3) + i6];
                        if (c0752v1.m1502c(obj) == 4) {
                            c0020c.m20h(obj, c0752v1);
                        }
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

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    public final boolean m1523s(Set set) {
        boolean z4 = set instanceof C0904f;
        C0020c c0020c = this.f3066r;
        C0020c c0020c2 = this.f3063o;
        if (z4) {
            C2585D c2585d = ((C0904f) set).f3530i;
            Object[] objArr = c2585d.f8878b;
            long[] jArr = c2585d.f8877a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                loop0: while (true) {
                    long j4 = jArr[i4];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j4) < 128) {
                                Object obj = objArr[(i4 << 3) + i6];
                                if (((C2582A) c0020c2.f43j).m4977b(obj) || ((C2582A) c0020c.f43j).m4977b(obj)) {
                                    break loop0;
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
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((C2582A) c0020c2.f43j).m4977b(obj2) || ((C2582A) c0020c.f43j).m4977b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1524t() {
        boolean zM1433E;
        synchronized (this.f3060l) {
            try {
                m1517m();
                try {
                    C0020c c0020c = this.f3070v;
                    this.f3070v = new C0020c(9);
                    try {
                        this.f3072x.getClass();
                        this.f3057i.getClass();
                        zM1433E = this.f3073y.m1433E(c0020c);
                        if (!zM1433E) {
                            m1518n();
                        }
                    } catch (Exception e2) {
                        this.f3070v = c0020c;
                        throw e2;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f3061m.f8875i.m4991g()) {
                            C2584C c2584c = this.f3061m;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c2584c.f8875i.m4991g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c2584c.iterator();
                                    while (true) {
                                        C0384e c0384e = (C0384e) it;
                                        if (!c0384e.hasNext()) {
                                            break;
                                        }
                                        InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) c0384e.next();
                                        c0384e.remove();
                                        interfaceC0664F0.mo1256b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e4) {
                        m1505a();
                        throw e4;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zM1433E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m1525u(C0904f c0904f) {
        Object obj;
        boolean z4;
        Object obj2;
        do {
            obj = this.f3059k.get();
            z4 = true;
            if (obj == null ? true : obj.equals(C0713d.f2932g)) {
                obj2 = c0904f;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, c0904f};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f3059k).toString());
                }
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj;
                AbstractC3284h.m5898e(setArr, "<this>");
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = c0904f;
                obj2 = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f3059k;
            while (!atomicReference.compareAndSet(obj, obj2)) {
                if (atomicReference.get() != obj) {
                    z4 = false;
                    break;
                }
            }
        } while (!z4);
        if (obj == null) {
            synchronized (this.f3060l) {
                m1518n();
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m1526v(Object obj) {
        C0752v0 c0752v0M1483y;
        boolean z4;
        boolean z5;
        int i4;
        C0741q c0741q = this.f3073y;
        if (c0741q.f3025z <= 0 && (c0752v0M1483y = c0741q.m1483y()) != null) {
            boolean z6 = true;
            int i5 = c0752v0M1483y.f3050a | 1;
            c0752v0M1483y.f3050a = i5;
            if ((i5 & 32) == 0) {
                C2615x c2615x = c0752v0M1483y.f3055f;
                if (c2615x == null) {
                    c2615x = new C2615x();
                    c0752v0M1483y.f3055f = c2615x;
                }
                int i6 = c0752v0M1483y.f3054e;
                int iM5066b = c2615x.m5066b(obj);
                if (iM5066b < 0) {
                    iM5066b = ~iM5066b;
                    i4 = -1;
                } else {
                    i4 = c2615x.f8968c[iM5066b];
                }
                c2615x.f8967b[iM5066b] = obj;
                c2615x.f8968c[iM5066b] = i6;
                if (i4 == c0752v0M1483y.f3054e) {
                    return;
                }
            }
            if (obj instanceof AbstractC1308z) {
                ((AbstractC1308z) obj).m2352f(1);
            }
            this.f3063o.m20h(obj, c0752v0M1483y);
            if (obj instanceof C0669I) {
                C0669I c0669i = (C0669I) obj;
                C0665G c0665gM1293h = c0669i.m1293h();
                C0020c c0020c = this.f3066r;
                c0020c.m28r(obj);
                C2615x c2615x2 = c0665gM1293h.f2780e;
                Object[] objArr = c2615x2.f8967b;
                long[] jArr = c2615x2.f8966a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j4 = jArr[i7];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((j4 & 255) < 128) {
                                    InterfaceC1307y interfaceC1307y = (InterfaceC1307y) objArr[(i7 << 3) + i10];
                                    if (interfaceC1307y instanceof AbstractC1308z) {
                                        z5 = true;
                                        ((AbstractC1308z) interfaceC1307y).m2352f(1);
                                    } else {
                                        z5 = true;
                                    }
                                    c0020c.m20h(interfaceC1307y, obj);
                                } else {
                                    z5 = z6;
                                }
                                j4 >>= i8;
                                i10++;
                                z6 = z5;
                                i8 = i8;
                            }
                            z4 = z6;
                            if (i9 != i8) {
                                break;
                            }
                        } else {
                            z4 = z6;
                        }
                        if (i7 == length) {
                            break;
                        }
                        i7++;
                        z6 = z4;
                    }
                }
                Object obj2 = c0665gM1293h.f2781f;
                C2582A c2582a = c0752v0M1483y.f3056g;
                if (c2582a == null) {
                    c2582a = new C2582A();
                    c0752v0M1483y.f3056g = c2582a;
                }
                c2582a.m4984i(c0669i, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public final void m1527w(Object obj) {
        synchronized (this.f3060l) {
            try {
                m1522r(obj);
                Object objM4980e = ((C2582A) this.f3066r.f43j).m4980e(obj);
                if (objM4980e != null) {
                    if (objM4980e instanceof C2585D) {
                        C2585D c2585d = (C2585D) objM4980e;
                        Object[] objArr = c2585d.f8878b;
                        long[] jArr = c2585d.f8877a;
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
                                            m1522r((C0669I) objArr[(i4 << 3) + i6]);
                                        }
                                        j4 >>= 8;
                                    }
                                    if (i5 != 8) {
                                        break;
                                    } else if (i4 != length) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                    } else {
                        m1522r((C0669I) objM4980e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
