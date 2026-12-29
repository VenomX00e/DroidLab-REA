package p103Y;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.p116ui.focus.C1660a;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p176o.C2585D;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p191r0.C2974r;
import p200t0.AbstractC3151f;
import p200t0.AbstractC3152g;
import p200t0.C3149d;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3282f;

/* JADX INFO: renamed from: Y.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1462d extends AbstractC3282f implements InterfaceC3202a {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f5114q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1462d(int i4, Object obj, Class cls, String str, String str2, int i5, int i6, int i7) {
        super(i4, obj, cls, str, str2, i5, i6);
        this.f5114q = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C2585D c2585d;
        long j4;
        char c2;
        C2585D c2585d2;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long j5;
        long[] jArr2;
        C2585D c2585d3;
        C2585D c2585d4;
        long[] jArr3;
        long j6;
        Object[] objArr3;
        long[] jArr4;
        C2585D c2585d5;
        Object[] objArr4;
        long[] jArr5;
        int i4;
        char c4;
        C0902d c0902d;
        Object[] objArr5;
        long[] jArr6;
        int i5;
        ContentCaptureSession contentCaptureSessionM5789a;
        switch (this.f5114q) {
            case 0:
                C1463e c1463e = (C1463e) this.f11147j;
                C2585D c2585d6 = c1463e.f5118d;
                C2585D c2585d7 = c1463e.f5120f;
                C2585D c2585d8 = c1463e.f5117c;
                C2585D c2585d9 = c1463e.f5119e;
                Object[] objArr6 = c2585d9.f8878b;
                long[] jArr7 = c2585d9.f8877a;
                int length = jArr7.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    char c5 = 7;
                    j4 = 255;
                    while (true) {
                        long j7 = jArr7[i6];
                        if ((((~j7) << c5) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j7 & 255) < 128) {
                                    c4 = c5;
                                    AbstractC1363k abstractC1363k = (AbstractC1363k) ((InterfaceC1470l) objArr6[(i6 << 3) + i8]);
                                    AbstractC1363k abstractC1363kM5282f = abstractC1363k.f4902i;
                                    c2585d5 = c2585d9;
                                    if (abstractC1363kM5282f.f4914u) {
                                        C0902d c0902d2 = null;
                                        while (abstractC1363kM5282f != null) {
                                            C0902d c0902d3 = c0902d2;
                                            if (abstractC1363kM5282f instanceof C1475q) {
                                                c2585d8.m4985a((C1475q) abstractC1363kM5282f);
                                            } else {
                                                if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                                    AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w;
                                                    objArr5 = objArr6;
                                                    int i9 = 0;
                                                    while (abstractC1363k2 != null) {
                                                        long[] jArr8 = jArr7;
                                                        if ((abstractC1363k2.f4904k & 1024) == 0) {
                                                            i8 = i8;
                                                        } else {
                                                            i9++;
                                                            if (i9 == 1) {
                                                                abstractC1363kM5282f = abstractC1363k2;
                                                                i8 = i8;
                                                            } else {
                                                                C0902d c0902d4 = c0902d3 == null ? new C0902d(new AbstractC1363k[16]) : c0902d3;
                                                                if (abstractC1363kM5282f != null) {
                                                                    c0902d4.m1675c(abstractC1363kM5282f);
                                                                    abstractC1363kM5282f = null;
                                                                }
                                                                c0902d4.m1675c(abstractC1363k2);
                                                                c0902d3 = c0902d4;
                                                                i9 = i9;
                                                            }
                                                        }
                                                        abstractC1363k2 = abstractC1363k2.f4907n;
                                                        jArr7 = jArr8;
                                                        i8 = i8;
                                                    }
                                                    jArr6 = jArr7;
                                                    i5 = i8;
                                                    if (i9 == 1) {
                                                        c0902d2 = c0902d3;
                                                    }
                                                    objArr6 = objArr5;
                                                    jArr7 = jArr6;
                                                    i8 = i5;
                                                }
                                                c0902d2 = c0902d3;
                                                abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                                                objArr6 = objArr5;
                                                jArr7 = jArr6;
                                                i8 = i5;
                                            }
                                            objArr5 = objArr6;
                                            jArr6 = jArr7;
                                            i5 = i8;
                                            c0902d2 = c0902d3;
                                            abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d2);
                                            objArr6 = objArr5;
                                            jArr7 = jArr6;
                                            i8 = i5;
                                        }
                                        objArr4 = objArr6;
                                        jArr5 = jArr7;
                                        i4 = i8;
                                        AbstractC1363k abstractC1363k3 = abstractC1363k.f4902i;
                                        if (!abstractC1363k3.f4914u) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C0902d c0902d5 = new C0902d(new AbstractC1363k[16]);
                                        AbstractC1363k abstractC1363k4 = abstractC1363k3.f4907n;
                                        if (abstractC1363k4 == null) {
                                            AbstractC2739D.m5278b(c0902d5, abstractC1363k3);
                                        } else {
                                            c0902d5.m1675c(abstractC1363k4);
                                        }
                                        while (c0902d5.m1685m()) {
                                            AbstractC1363k abstractC1363kM5282f2 = (AbstractC1363k) c0902d5.m1687o(c0902d5.f3519k - 1);
                                            if ((abstractC1363kM5282f2.f4905l & 1024) == 0) {
                                                AbstractC2739D.m5278b(c0902d5, abstractC1363kM5282f2);
                                            } else {
                                                while (abstractC1363kM5282f2 != null) {
                                                    if ((abstractC1363kM5282f2.f4904k & 1024) != 0) {
                                                        C0902d c0902d6 = null;
                                                        while (abstractC1363kM5282f2 != null) {
                                                            if (abstractC1363kM5282f2 instanceof C1475q) {
                                                                c2585d8.m4985a((C1475q) abstractC1363kM5282f2);
                                                            } else {
                                                                if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                                                    AbstractC1363k abstractC1363k5 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w;
                                                                    int i10 = 0;
                                                                    while (abstractC1363k5 != null) {
                                                                        if ((abstractC1363k5.f4904k & 1024) != 0) {
                                                                            i10++;
                                                                            if (i10 == 1) {
                                                                                c0902d5 = c0902d5;
                                                                                abstractC1363kM5282f2 = abstractC1363k5;
                                                                            } else {
                                                                                if (c0902d6 == null) {
                                                                                    c0902d6 = new C0902d(new AbstractC1363k[16]);
                                                                                }
                                                                                if (abstractC1363kM5282f2 != null) {
                                                                                    c0902d6.m1675c(abstractC1363kM5282f2);
                                                                                    abstractC1363kM5282f2 = null;
                                                                                }
                                                                                c0902d6.m1675c(abstractC1363k5);
                                                                            }
                                                                        } else {
                                                                            c0902d5 = c0902d5;
                                                                        }
                                                                        abstractC1363k5 = abstractC1363k5.f4907n;
                                                                        c0902d5 = c0902d5;
                                                                    }
                                                                    c0902d = c0902d5;
                                                                    if (i10 == 1) {
                                                                    }
                                                                    c0902d5 = c0902d;
                                                                }
                                                                abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d6);
                                                                c0902d5 = c0902d;
                                                            }
                                                            c0902d = c0902d5;
                                                            abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d6);
                                                            c0902d5 = c0902d;
                                                        }
                                                    }
                                                    abstractC1363kM5282f2 = abstractC1363kM5282f2.f4907n;
                                                }
                                            }
                                        }
                                    } else {
                                        objArr4 = objArr6;
                                        jArr5 = jArr7;
                                        i4 = i8;
                                    }
                                } else {
                                    c2585d5 = c2585d9;
                                    objArr4 = objArr6;
                                    jArr5 = jArr7;
                                    i4 = i8;
                                    c4 = c5;
                                }
                                j7 >>= 8;
                                i8 = i4 + 1;
                                c2585d9 = c2585d5;
                                c5 = c4;
                                objArr6 = objArr4;
                                jArr7 = jArr5;
                                break;
                            }
                            c2585d = c2585d9;
                            objArr3 = objArr6;
                            jArr4 = jArr7;
                            c2 = c5;
                            if (i7 == 8) {
                            }
                        } else {
                            c2585d = c2585d9;
                            objArr3 = objArr6;
                            jArr4 = jArr7;
                            c2 = c5;
                        }
                        if (i6 != length) {
                            i6++;
                            c2585d9 = c2585d;
                            c5 = c2;
                            objArr6 = objArr3;
                            jArr7 = jArr4;
                        }
                    }
                } else {
                    c2585d = c2585d9;
                    j4 = 255;
                    c2 = 7;
                }
                c2585d.m4986b();
                Object[] objArr7 = c2585d6.f8878b;
                long[] jArr9 = c2585d6.f8877a;
                int length2 = jArr9.length - 2;
                if (length2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j8 = jArr9[i11];
                        if ((((~j8) << c2) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j8 & j4) < 128) {
                                    InterfaceC1460b interfaceC1460b = (InterfaceC1460b) objArr7[(i11 << 3) + i13];
                                    AbstractC1363k abstractC1363k6 = (AbstractC1363k) interfaceC1460b;
                                    AbstractC1363k abstractC1363kM5282f3 = abstractC1363k6.f4902i;
                                    objArr2 = objArr7;
                                    boolean z4 = abstractC1363kM5282f3.f4914u;
                                    EnumC1474p enumC1474p = EnumC1474p.f5146k;
                                    if (z4) {
                                        C1475q c1475q = null;
                                        C0902d c0902d7 = null;
                                        boolean z5 = false;
                                        boolean z6 = true;
                                        while (abstractC1363kM5282f3 != null) {
                                            EnumC1474p enumC1474p2 = enumC1474p;
                                            if (abstractC1363kM5282f3 instanceof C1475q) {
                                                C1475q c1475q2 = (C1475q) abstractC1363kM5282f3;
                                                if (c1475q != null) {
                                                    z5 = true;
                                                }
                                                if (c2585d8.m4987c(c1475q2)) {
                                                    c2585d7.m4985a(c1475q2);
                                                    z6 = false;
                                                }
                                                c2585d4 = c2585d6;
                                                jArr3 = jArr9;
                                                j6 = j8;
                                                c1475q = c1475q2;
                                            } else if ((abstractC1363kM5282f3.f4904k & 1024) == 0 || !(abstractC1363kM5282f3 instanceof AbstractC2779j)) {
                                                c2585d4 = c2585d6;
                                                jArr3 = jArr9;
                                                j6 = j8;
                                            } else {
                                                AbstractC1363k abstractC1363k7 = ((AbstractC2779j) abstractC1363kM5282f3).f9542w;
                                                c2585d4 = c2585d6;
                                                int i14 = 0;
                                                while (abstractC1363k7 != null) {
                                                    long[] jArr10 = jArr9;
                                                    if ((abstractC1363k7.f4904k & 1024) == 0) {
                                                        j8 = j8;
                                                    } else {
                                                        i14++;
                                                        if (i14 == 1) {
                                                            abstractC1363kM5282f3 = abstractC1363k7;
                                                            j8 = j8;
                                                        } else {
                                                            C0902d c0902d8 = c0902d7 == null ? new C0902d(new AbstractC1363k[16]) : c0902d7;
                                                            if (abstractC1363kM5282f3 != null) {
                                                                c0902d8.m1675c(abstractC1363kM5282f3);
                                                                abstractC1363kM5282f3 = null;
                                                            }
                                                            c0902d8.m1675c(abstractC1363k7);
                                                            c0902d7 = c0902d8;
                                                            i14 = i14;
                                                        }
                                                    }
                                                    abstractC1363k7 = abstractC1363k7.f4907n;
                                                    jArr9 = jArr10;
                                                    j8 = j8;
                                                }
                                                jArr3 = jArr9;
                                                j6 = j8;
                                                if (i14 == 1) {
                                                }
                                                enumC1474p = enumC1474p2;
                                                c2585d6 = c2585d4;
                                                jArr9 = jArr3;
                                                j8 = j6;
                                            }
                                            abstractC1363kM5282f3 = AbstractC2739D.m5282f(c0902d7);
                                            enumC1474p = enumC1474p2;
                                            c2585d6 = c2585d4;
                                            jArr9 = jArr3;
                                            j8 = j6;
                                        }
                                        EnumC1474p enumC1474p3 = enumC1474p;
                                        c2585d3 = c2585d6;
                                        jArr2 = jArr9;
                                        j5 = j8;
                                        AbstractC1363k abstractC1363k8 = abstractC1363k6.f4902i;
                                        if (!abstractC1363k8.f4914u) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C0902d c0902d9 = new C0902d(new AbstractC1363k[16]);
                                        AbstractC1363k abstractC1363k9 = abstractC1363k8.f4907n;
                                        if (abstractC1363k9 == null) {
                                            AbstractC2739D.m5278b(c0902d9, abstractC1363k8);
                                        } else {
                                            c0902d9.m1675c(abstractC1363k9);
                                        }
                                        while (c0902d9.m1685m()) {
                                            AbstractC1363k abstractC1363kM5282f4 = (AbstractC1363k) c0902d9.m1687o(c0902d9.f3519k - 1);
                                            if ((abstractC1363kM5282f4.f4905l & 1024) == 0) {
                                                AbstractC2739D.m5278b(c0902d9, abstractC1363kM5282f4);
                                            } else {
                                                while (true) {
                                                    if (abstractC1363kM5282f4 != null) {
                                                        if ((abstractC1363kM5282f4.f4904k & 1024) != 0) {
                                                            C0902d c0902d10 = null;
                                                            while (abstractC1363kM5282f4 != null) {
                                                                if (abstractC1363kM5282f4 instanceof C1475q) {
                                                                    C1475q c1475q3 = (C1475q) abstractC1363kM5282f4;
                                                                    if (c1475q != null) {
                                                                        z5 = true;
                                                                    }
                                                                    if (c2585d8.m4987c(c1475q3)) {
                                                                        c2585d7.m4985a(c1475q3);
                                                                        z6 = false;
                                                                    }
                                                                    c1475q = c1475q3;
                                                                } else if ((abstractC1363kM5282f4.f4904k & 1024) != 0 && (abstractC1363kM5282f4 instanceof AbstractC2779j)) {
                                                                    int i15 = 0;
                                                                    for (AbstractC1363k abstractC1363k10 = ((AbstractC2779j) abstractC1363kM5282f4).f9542w; abstractC1363k10 != null; abstractC1363k10 = abstractC1363k10.f4907n) {
                                                                        if ((abstractC1363k10.f4904k & 1024) != 0) {
                                                                            i15++;
                                                                            if (i15 == 1) {
                                                                                abstractC1363kM5282f4 = abstractC1363k10;
                                                                            } else {
                                                                                if (c0902d10 == null) {
                                                                                    c0902d10 = new C0902d(new AbstractC1363k[16]);
                                                                                }
                                                                                if (abstractC1363kM5282f4 != null) {
                                                                                    c0902d10.m1675c(abstractC1363kM5282f4);
                                                                                    abstractC1363kM5282f4 = null;
                                                                                }
                                                                                c0902d10.m1675c(abstractC1363k10);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (i15 != 1) {
                                                                        abstractC1363kM5282f4 = AbstractC2739D.m5282f(c0902d10);
                                                                    }
                                                                }
                                                                abstractC1363kM5282f4 = AbstractC2739D.m5282f(c0902d10);
                                                            }
                                                        }
                                                        abstractC1363kM5282f4 = abstractC1363kM5282f4.f4907n;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (z6) {
                                            interfaceC1460b.mo2555i0(z5 ? AbstractC1461c.m2580o(interfaceC1460b) : c1475q != null ? c1475q.m2602E0() : enumC1474p3);
                                        }
                                    } else {
                                        interfaceC1460b.mo2555i0(enumC1474p);
                                    }
                                    i13++;
                                    j8 = j5 >> 8;
                                    objArr7 = objArr2;
                                    c2585d6 = c2585d3;
                                    jArr9 = jArr2;
                                } else {
                                    objArr2 = objArr7;
                                }
                                c2585d3 = c2585d6;
                                jArr2 = jArr9;
                                j5 = j8;
                                i13++;
                                j8 = j5 >> 8;
                                objArr7 = objArr2;
                                c2585d6 = c2585d3;
                                jArr9 = jArr2;
                            }
                            objArr = objArr7;
                            c2585d2 = c2585d6;
                            jArr = jArr9;
                            if (i12 == 8) {
                            }
                        } else {
                            objArr = objArr7;
                            c2585d2 = c2585d6;
                            jArr = jArr9;
                        }
                        if (i11 != length2) {
                            i11++;
                            objArr7 = objArr;
                            c2585d6 = c2585d2;
                            jArr9 = jArr;
                        }
                    }
                } else {
                    c2585d2 = c2585d6;
                }
                c2585d2.m4986b();
                Object[] objArr8 = c2585d8.f8878b;
                long[] jArr11 = c2585d8.f8877a;
                int length3 = jArr11.length - 2;
                if (length3 >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j9 = jArr11[i16];
                        if ((((~j9) << c2) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8 - ((~(i16 - length3)) >>> 31);
                            for (int i18 = 0; i18 < i17; i18++) {
                                if ((j9 & j4) < 128) {
                                    C1475q c1475q4 = (C1475q) objArr8[(i16 << 3) + i18];
                                    if (c1475q4.f4914u) {
                                        EnumC1474p enumC1474pM2602E0 = c1475q4.m2602E0();
                                        c1475q4.m2603H0();
                                        if (enumC1474pM2602E0 != c1475q4.m2602E0() || c2585d7.m4987c(c1475q4)) {
                                            AbstractC1461c.m2556A(c1475q4);
                                        }
                                    }
                                }
                                j9 >>= 8;
                            }
                            if (i17 == 8) {
                            }
                        }
                        if (i16 != length3) {
                            i16++;
                        }
                    }
                }
                c2585d8.m4986b();
                c2585d7.m4986b();
                c1463e.f5116b.mo135a();
                if (!c2585d.m4991g()) {
                    AbstractC2350m.m4566D("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c2585d2.m4991g()) {
                    AbstractC2350m.m4566D("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c2585d8.m4991g()) {
                    return C2246m.f7694a;
                }
                AbstractC2350m.m4566D("Unprocessed FocusTarget nodes");
                throw null;
            case 1:
                C1660a c1660a = (C1660a) this.f11147j;
                if (c1660a.f5815d.m2602E0() == EnumC1474p.f5146k) {
                    c1660a.f5813b.mo135a();
                }
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                View view = (View) this.f11147j;
                int i19 = Build.VERSION.SDK_INT;
                if (i19 >= 30) {
                    AbstractC3152g.m5790a(view, 1);
                }
                if (i19 < 29 || (contentCaptureSessionM5789a = AbstractC3151f.m5789a(view)) == null) {
                    return null;
                }
                return new C3149d(contentCaptureSessionM5789a, view);
            default:
                C2974r c2974r = (C2974r) this.f11147j;
                if (c2974r.isFocused() || c2974r.hasFocus()) {
                    c2974r.clearFocus();
                }
                return C2246m.f7694a;
        }
    }
}
