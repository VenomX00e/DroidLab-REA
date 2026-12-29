package p010C;

import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.InterfaceC1759X;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p008B2.C0039g;
import p016D0.C0149c;
import p022E1.C0407a;
import p024E3.AbstractC0437g;
import p027F1.C0465h;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p029F3.InterfaceC0620v;
import p035H.C0662E0;
import p035H.C0690T;
import p035H.C0692U;
import p035H.C0714d0;
import p035H.C0732l0;
import p035H.C0738o0;
import p035H.C0758y0;
import p035H.EnumC0754w0;
import p035H.InterfaceC0717e0;
import p036H0.C0762b;
import p044J.C0899a;
import p044J.C0902d;
import p058M0.C1071v;
import p075Q.C1245b;
import p075Q.InterfaceC1257n;
import p079R.C1303u;
import p079R.C1304v;
import p087T.AbstractC1363k;
import p103Y.AbstractC1461c;
import p103Y.C1466h;
import p103Y.C1475q;
import p107Z.C1509f;
import p112a0.C1549H;
import p150i1.C2177P;
import p152i3.C2246m;
import p154j0.C2315f;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p176o.C2582A;
import p176o.C2585D;
import p177o0.C2631N;
import p177o0.C2646l;
import p177o0.C2654t;
import p177o0.InterfaceC2644j;
import p181p0.C2676c;
import p181p0.C2678e;
import p185q.EnumC2732w;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2737B;
import p186q0.C2742G;
import p186q0.C2743H;
import p186q0.C2744I;
import p186q0.C2763b;
import p190r.AbstractC2854d;
import p190r.C2861g0;
import p195s.C3015I;
import p195s.C3055v;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.AbstractC3298v;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3342c;
import p222y.C3376u;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0051g extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f149j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f150k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0051g(int i4, Object obj) {
        super(0);
        this.f149j = i4;
        this.f150k = obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x041d */
    /* JADX WARN: Code duplicated, block: B:214:0x0400 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0402 A[Catch: all -> 0x0418, LOOP:16: B:204:0x03be->B:215:0x0402, LOOP_END, TryCatch #1 {all -> 0x0418, blocks: (B:198:0x03a3, B:200:0x03a9, B:201:0x03ac, B:204:0x03be, B:206:0x03d3, B:208:0x03df, B:210:0x03e9, B:212:0x03f7, B:217:0x0409, B:215:0x0402), top: B:327:0x03a3, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:383:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [v3.c] */
    /* JADX WARN: Type inference failed for: r6v1, types: [H.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object[]] */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo135a() throws NoSuchMethodException, ClassNotFoundException {
        InterfaceC0588f interfaceC0588fM1279t;
        int i4;
        boolean zM2574i;
        Boolean boolM2557B;
        switch (this.f149j) {
            case 0:
                C0053i c0053i = (C0053i) this.f150k;
                c0053i.f158F = null;
                AbstractC2739D.m5291o(c0053i);
                AbstractC2739D.m5290n(c0053i);
                AbstractC2739D.m5289m(c0053i);
                return Boolean.TRUE;
            case 1:
                Object systemService = ((C0149c) this.f150k).f409a.getContext().getSystemService("input_method");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new BaseInputConnection(((C0149c) this.f150k).f409a, false);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return Float.valueOf(AbstractC3457a.m6058o(((Number) ((InterfaceC3202a) this.f150k).mo135a()).floatValue(), 0.0f, 1.0f));
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0407a c0407a = (C0407a) this.f150k;
                Class<?> clsLoadClass = c0407a.f1969a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                AbstractC3284h.m5897d(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = c0407a.f1969a.loadClass("androidx.window.extensions.WindowExtensions");
                AbstractC3284h.m5897d(clsLoadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                AbstractC3284h.m5897d(declaredMethod, "getWindowExtensionsMethod");
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C0465h c0465h = (C0465h) this.f150k;
                return BigInteger.valueOf(c0465h.f2190i).shiftLeft(32).or(BigInteger.valueOf(c0465h.f2191j)).shiftLeft(32).or(BigInteger.valueOf(c0465h.f2192k));
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList = ((C0738o0) this.f150k).f2976a;
                C2582A c2582a = new C2582A(arrayList.size());
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ?? M4593v = (C0692U) arrayList.get(i5);
                    Object obj = M4593v.f2877b;
                    int i6 = M4593v.f2876a;
                    Object c0690t = obj != null ? new C0690T(Integer.valueOf(i6), M4593v.f2877b) : Integer.valueOf(i6);
                    int iM4979d = c2582a.m4979d(c0690t);
                    boolean z4 = iM4979d < 0;
                    Object obj2 = z4 ? null : c2582a.f8859c[iM4979d];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof InterfaceC3340a) && !(obj2 instanceof InterfaceC3342c))) {
                            M4593v = AbstractC2350m.m4593v(obj2, M4593v);
                        } else {
                            List listM5908b = AbstractC3298v.m5908b(obj2);
                            listM5908b.add(M4593v);
                            M4593v = listM5908b;
                        }
                    }
                    if (z4) {
                        int i7 = ~iM4979d;
                        c2582a.f8858b[i7] = c0690t;
                        c2582a.f8859c[i7] = M4593v;
                    } else {
                        c2582a.f8859c[iM4979d] = M4593v;
                    }
                }
                return new C0714d0(c2582a);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C0662E0 c0662e0 = (C0662E0) this.f150k;
                synchronized (c0662e0.f2755b) {
                    interfaceC0588fM1279t = c0662e0.m1279t();
                    if (((EnumC0754w0) c0662e0.f2771r.getValue()).compareTo(EnumC0754w0.f3076j) <= 0) {
                        Throwable th = c0662e0.f2757d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (interfaceC0588fM1279t != null) {
                    ((C0590g) interfaceC0588fM1279t).resumeWith(C2246m.f7694a);
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C0762b c0762b = (C0762b) this.f150k;
                C0732l0 c0732l0 = c0762b.f3100k;
                if (((C1509f) c0732l0.getValue()).f5268a == 9205357640488583168L || C1509f.m2740e(((C1509f) c0732l0.getValue()).f5268a)) {
                    return null;
                }
                return c0762b.f3098i.mo2857x(((C1509f) c0732l0.getValue()).f5268a);
            case 9:
                C1071v c1071v = (C1071v) this.f150k;
                InterfaceC2644j parentLayoutCoordinates = c1071v.getParentLayoutCoordinates();
                if (parentLayoutCoordinates == null || !parentLayoutCoordinates.mo5104C()) {
                    parentLayoutCoordinates = null;
                }
                return Boolean.valueOf((parentLayoutCoordinates == null || c1071v.m6126getPopupContentSizebOM6tXw() == null) ? false : true);
            case 10:
                C1245b c1245b = (C1245b) this.f150k;
                InterfaceC1257n interfaceC1257n = c1245b.f4560i;
                Object obj3 = c1245b.f4563l;
                if (obj3 != null) {
                    return interfaceC1257n.mo155b(c1245b, obj3);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 11:
                break;
            case 12:
                return AbstractC1750N.m3581f((InterfaceC1759X) this.f150k);
            case 13:
                Object obj4 = C2177P.f7519d;
                File file = (File) this.f150k;
                synchronized (obj4) {
                    C2177P.f7518c.remove(file.getAbsolutePath());
                }
                return C2246m.f7694a;
            case 14:
                return (InterfaceC0620v) ((C0039g) this.f150k).f100l;
            case 15:
                return ((C2315f) this.f150k).m4484C0();
            case 16:
                File file2 = (File) ((C0758y0) this.f150k).mo135a();
                String name = file2.getName();
                AbstractC3284h.m5897d(name, "getName(...)");
                if (AbstractC0437g.m1005B0(name, '.', "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    AbstractC3284h.m5897d(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            case 17:
                C2654t c2654tM5093a = ((C2631N) this.f150k).m5093a();
                C2736A c2736a = c2654tM5093a.f9045i;
                if (c2654tM5093a.f9058v != ((C0899a) c2736a.m5255o()).f3511i.f3519k) {
                    Iterator it = c2654tM5093a.f9050n.entrySet().iterator();
                    while (it.hasNext()) {
                        ((C2646l) ((Map.Entry) it.next()).getValue()).f9021d = true;
                    }
                    if (!c2736a.f9310D.f9403d) {
                        C2736A.m5223P(c2736a, false, 7);
                    }
                }
                return C2246m.f7694a;
            case 18:
                C2676c c2676c = (C2676c) this.f150k;
                C0902d c0902d = c2676c.f9082c;
                C0902d c0902d2 = c2676c.f9081b;
                C0902d c0902d3 = c2676c.f9084e;
                int i8 = 0;
                c2676c.f9085f = false;
                HashSet hashSet = new HashSet();
                C0902d c0902d4 = c2676c.f9083d;
                int i9 = c0902d4.f3519k;
                if (i9 > 0) {
                    Object[] objArr = c0902d4.f3517i;
                    int i10 = 0;
                    do {
                        C2736A c2736a2 = (C2736A) objArr[i10];
                        C2678e c2678e = (C2678e) c0902d3.f3517i[i10];
                        AbstractC1363k abstractC1363k = (AbstractC1363k) c2736a2.f9309C.f3046f;
                        if (abstractC1363k.f4914u) {
                            C2676c.m5135b(abstractC1363k, c2678e);
                        }
                        i10++;
                    } while (i10 < i9);
                }
                c0902d4.m1680h();
                c0902d3.m1680h();
                int i11 = c0902d2.f3519k;
                if (i11 > 0) {
                    Object[] objArr2 = c0902d2.f3517i;
                    do {
                        C2763b c2763b = (C2763b) objArr2[i8];
                        C2678e c2678e2 = (C2678e) c0902d.f3517i[i8];
                        if (c2763b.f4914u) {
                            C2676c.m5135b(c2763b, c2678e2);
                        }
                        i8++;
                    } while (i8 < i11);
                }
                c0902d2.m1680h();
                c0902d.m1680h();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C2763b) it2.next()).m5406E0();
                }
                return C2246m.f7694a;
            case 19:
                C2861g0 c2861g0 = (C2861g0) this.f150k;
                Object objM5492b = c2861g0.m5492b();
                EnumC2732w enumC2732w = EnumC2732w.f9292k;
                return Boolean.valueOf(objM5492b == enumC2732w && c2861g0.f9784d.getValue() == enumC2732w);
            case 20:
                AbstractC3284h.m5896c(((C2763b) this.f150k).f9500v, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                throw new ClassCastException();
            case 21:
                C2744I c2744i = ((C2736A) this.f150k).f9310D;
                c2744i.f9417r.f9376C = true;
                C2742G c2742g = c2744i.f9418s;
                if (c2742g != null) {
                    c2742g.f9373z = true;
                }
                return C2246m.f7694a;
            case 22:
                C2743H c2743h = (C2743H) this.f150k;
                C2744I c2744i2 = c2743h.f9386M;
                C2736A c2736a3 = c2744i2.f9400a;
                c2744i2.f9410k = 0;
                C0902d c0902dM5261u = c2744i2.f9400a.m5261u();
                int i12 = c0902dM5261u.f3519k;
                if (i12 > 0) {
                    Object[] objArr3 = c0902dM5261u.f3517i;
                    int i13 = 0;
                    do {
                        C2743H c2743h2 = ((C2736A) objArr3[i13]).f9310D.f9417r;
                        c2743h2.f9388o = c2743h2.f9389p;
                        c2743h2.f9389p = Integer.MAX_VALUE;
                        c2743h2.f9399z = false;
                        if (c2743h2.f9392s == 2) {
                            c2743h2.f9392s = 3;
                        }
                        i13++;
                    } while (i13 < i12);
                }
                C0902d c0902dM5261u2 = c2736a3.m5261u();
                int i14 = c0902dM5261u2.f3519k;
                if (i14 > 0) {
                    Object[] objArr4 = c0902dM5261u2.f3517i;
                    int i15 = 0;
                    do {
                        ((C2736A) objArr4[i15]).f9310D.f9417r.f9374A.getClass();
                        i15++;
                    } while (i15 < i14);
                }
                c2743h.mo5309i().mo5337j0().mo5113c();
                C0902d c0902dM5261u3 = c2736a3.m5261u();
                int i16 = c0902dM5261u3.f3519k;
                if (i16 > 0) {
                    Object[] objArr5 = c0902dM5261u3.f3517i;
                    int i17 = 0;
                    do {
                        C2736A c2736a4 = (C2736A) objArr5[i17];
                        if (c2736a4.f9310D.f9417r.f9388o != c2736a4.m5258r()) {
                            c2736a3.m5233I();
                            c2736a3.m5264x();
                            if (c2736a4.m5258r() == Integer.MAX_VALUE) {
                                c2736a4.f9310D.f9417r.m5316c0();
                            }
                        }
                        i17++;
                    } while (i17 < i16);
                }
                C0902d c0902dM5261u4 = c2736a3.m5261u();
                int i18 = c0902dM5261u4.f3519k;
                if (i18 > 0) {
                    Object[] objArr6 = c0902dM5261u4.f3517i;
                    int i19 = 0;
                    do {
                        C2737B c2737b = ((C2736A) objArr6[i19]).f9310D.f9417r.f9374A;
                        c2737b.getClass();
                        c2737b.f9340c = false;
                        i19++;
                    } while (i19 < i18);
                }
                return C2246m.f7694a;
            case 23:
                C2744I c2744i3 = (C2744I) this.f150k;
                c2744i3.m5321a().mo5123d(c2744i3.f9419t);
                return C2246m.f7694a;
            case 24:
                ?? r4 = (InterfaceC3204c) this.f150k;
                C1549H c1549h = AbstractC2760Z.f9476L;
                r4.mo64h(c1549h);
                c1549h.f5354w = c1549h.f5349r.mo1d(c1549h.f5351t, c1549h.f5353v, c1549h.f5352u);
                return C2246m.f7694a;
            case 25:
                return Float.valueOf(AbstractC2854d.m5483j(((InterfaceC0620v) this.f150k).mo1127h()));
            case 26:
                ((C3055v) this.f150k).f10485A.mo135a();
                return Boolean.TRUE;
            case 27:
                C3015I c3015i = (C3015I) this.f150k;
                C1466h c1466h = C1466h.f5127n;
                AbstractC1363k abstractC1363kM5282f = c3015i.f4902i;
                C0902d c0902d5 = null;
                while (true) {
                    zM2574i = false;
                    int i20 = 0;
                    zM2574i = false;
                    zM2574i = false;
                    if (abstractC1363kM5282f == null) {
                        AbstractC1363k abstractC1363k2 = c3015i.f4902i;
                        if (!abstractC1363k2.f4914u) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C0902d c0902d6 = new C0902d(new AbstractC1363k[16]);
                        AbstractC1363k abstractC1363k3 = abstractC1363k2.f4907n;
                        if (abstractC1363k3 == null) {
                            AbstractC2739D.m5278b(c0902d6, abstractC1363k2);
                        } else {
                            c0902d6.m1675c(abstractC1363k3);
                        }
                        while (c0902d6.m1685m()) {
                            AbstractC1363k abstractC1363kM5282f2 = (AbstractC1363k) c0902d6.m1687o(c0902d6.f3519k - 1);
                            if ((abstractC1363kM5282f2.f4905l & 1024) == 0) {
                                AbstractC2739D.m5278b(c0902d6, abstractC1363kM5282f2);
                            } else {
                                while (true) {
                                    if (abstractC1363kM5282f2 == null) {
                                        continue;
                                    } else if ((abstractC1363kM5282f2.f4904k & 1024) != 0) {
                                        C0902d c0902d7 = null;
                                        while (true) {
                                            if (abstractC1363kM5282f2 == null) {
                                                continue;
                                            } else if (abstractC1363kM5282f2 instanceof C1475q) {
                                                C1475q c1475q = (C1475q) abstractC1363kM5282f2;
                                                if (c1475q.m2600C0().f5129a) {
                                                    boolM2557B = AbstractC1461c.m2557B(c1475q);
                                                    if (boolM2557B != null) {
                                                    }
                                                } else {
                                                    zM2574i = AbstractC1461c.m2574i(c1475q, 7, c1466h);
                                                }
                                            } else {
                                                if ((abstractC1363kM5282f2.f4904k & 1024) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                                    int i21 = 0;
                                                    for (AbstractC1363k abstractC1363k4 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k4 != null; abstractC1363k4 = abstractC1363k4.f4907n) {
                                                        if ((abstractC1363k4.f4904k & 1024) != 0) {
                                                            i21++;
                                                            if (i21 == 1) {
                                                                abstractC1363kM5282f2 = abstractC1363k4;
                                                            } else {
                                                                if (c0902d7 == null) {
                                                                    c0902d7 = new C0902d(new AbstractC1363k[16]);
                                                                }
                                                                if (abstractC1363kM5282f2 != null) {
                                                                    c0902d7.m1675c(abstractC1363kM5282f2);
                                                                    abstractC1363kM5282f2 = null;
                                                                }
                                                                c0902d7.m1675c(abstractC1363k4);
                                                            }
                                                        }
                                                    }
                                                    if (i21 == 1) {
                                                    }
                                                }
                                                abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d7);
                                            }
                                        }
                                    } else {
                                        abstractC1363kM5282f2 = abstractC1363kM5282f2.f4907n;
                                    }
                                }
                            }
                        }
                    } else if (abstractC1363kM5282f instanceof C1475q) {
                        C1475q c1475q2 = (C1475q) abstractC1363kM5282f;
                        if (c1475q2.m2600C0().f5129a) {
                            boolM2557B = AbstractC1461c.m2557B(c1475q2);
                            if (boolM2557B != null) {
                            }
                        } else {
                            zM2574i = AbstractC1461c.m2574i(c1475q2, 7, c1466h);
                        }
                    } else {
                        if ((abstractC1363kM5282f.f4904k & 1024) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                            for (AbstractC1363k abstractC1363k5 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k5 != null; abstractC1363k5 = abstractC1363k5.f4907n) {
                                if ((abstractC1363k5.f4904k & 1024) != 0) {
                                    i20++;
                                    if (i20 == 1) {
                                        abstractC1363kM5282f = abstractC1363k5;
                                    } else {
                                        if (c0902d5 == null) {
                                            c0902d5 = new C0902d(new AbstractC1363k[16]);
                                        }
                                        if (abstractC1363kM5282f != null) {
                                            c0902d5.m1675c(abstractC1363kM5282f);
                                            abstractC1363kM5282f = null;
                                        }
                                        c0902d5.m1675c(abstractC1363k5);
                                    }
                                }
                            }
                            if (i20 == 1) {
                            }
                        }
                        abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d5);
                    }
                    return Boolean.valueOf(zM2574i);
                }
                zM2574i = boolM2557B.booleanValue();
                return Boolean.valueOf(zM2574i);
            default:
                return (C3376u) ((InterfaceC3202a) ((InterfaceC0717e0) this.f150k).getValue()).mo135a();
        }
        do {
            C1304v c1304v = (C1304v) this.f150k;
            synchronized (c1304v.f4737f) {
                if (!c1304v.f4734c) {
                    c1304v.f4734c = true;
                    try {
                        C0902d c0902d8 = c1304v.f4737f;
                        int i22 = c0902d8.f3519k;
                        if (i22 > 0) {
                            Object[] objArr7 = c0902d8.f3517i;
                            int i23 = 0;
                            while (true) {
                                C1303u c1303u = (C1303u) objArr7[i23];
                                C2585D c2585d = c1303u.f4726g;
                                InterfaceC3204c interfaceC3204c = c1303u.f4720a;
                                Object[] objArr8 = c2585d.f8878b;
                                long[] jArr = c2585d.f8877a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i24 = 0;
                                    while (true) {
                                        long j4 = jArr[i24];
                                        i4 = i22;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i25 = 8;
                                            int i26 = 8 - ((~(i24 - length)) >>> 31);
                                            int i27 = 0;
                                            while (i27 < i26) {
                                                if ((j4 & 255) < 128) {
                                                    interfaceC3204c.mo64h(objArr8[(i24 << 3) + i27]);
                                                }
                                                j4 >>= i25;
                                                i27++;
                                                i25 = i25;
                                            }
                                            if (i26 == i25) {
                                                if (i24 != length) {
                                                    i24++;
                                                    i22 = i4;
                                                }
                                            }
                                        } else if (i24 != length) {
                                            i24++;
                                            i22 = i4;
                                        }
                                    }
                                } else {
                                    i4 = i22;
                                }
                                c2585d.m4986b();
                                i23++;
                                int i28 = i4;
                                if (i23 < i28) {
                                    i22 = i28;
                                }
                            }
                        }
                        c1304v.f4734c = false;
                    } catch (Throwable th2) {
                        c1304v.f4734c = false;
                        throw th2;
                    }
                }
            }
        } while (C1304v.m2340a((C1304v) this.f150k));
        return C2246m.f7694a;
    }
}
