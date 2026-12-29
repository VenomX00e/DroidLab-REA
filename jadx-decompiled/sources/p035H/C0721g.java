package p035H;

import android.content.Context;
import android.view.Choreographer;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.C1785y;
import androidx.lifecycle.EnumC1775o;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p011C0.C0058e;
import p019D3.AbstractC0388i;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.C0606o;
import p038H3.C0770c;
import p038H3.C0776i;
import p043I3.C0870Q;
import p045J0.C0911g;
import p045J0.C0913i;
import p045J0.C0918n;
import p045J0.EnumC0914j;
import p053K3.C0983c;
import p058M0.C1056g;
import p058M0.C1071v;
import p058M0.InterfaceC1074y;
import p071P.C1192b;
import p107Z.C1506c;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1553L;
import p112a0.C1565i;
import p112a0.C1569m;
import p123c0.InterfaceC1850d;
import p150i1.C2184X;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p158k0.C2387f;
import p158k0.C2394m;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p163l0.C2514a;
import p163l0.C2515b;
import p163l0.C2516c;
import p176o.C2582A;
import p176o.C2585D;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.AbstractC2626I;
import p177o0.C2625H;
import p183p2.AbstractC2686a;
import p185q.C2706S;
import p185q.C2723n;
import p185q.C2724o;
import p185q.C2731v;
import p186q0.AbstractC2739D;
import p186q0.C2738C;
import p190r.AbstractC2854d;
import p190r.C2827E;
import p190r.C2831I;
import p190r.C2833K;
import p190r.C2847Z;
import p190r.C2857e0;
import p190r.C2859f0;
import p190r.C2861g0;
import p190r.InterfaceC2849a0;
import p190r.InterfaceC2890z;
import p191r0.AbstractC2943b0;
import p191r0.C2923Q;
import p191r0.C2931U0;
import p191r0.C2933V0;
import p191r0.C2962l;
import p191r0.ComponentCallbacks2C2911K;
import p191r0.ComponentCallbacks2C2913L;
import p191r0.InterfaceC2894B0;
import p195s.InterfaceC3035b0;
import p199t.C3070B0;
import p199t.C3107g0;
import p199t.C3108h;
import p199t.C3115k0;
import p199t.C3121n0;
import p199t.C3126q;
import p199t.C3130s;
import p207v.C3182g;
import p207v.InterfaceC3181f;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p217x.C3303E;
import p222y.C3366k;

/* JADX INFO: renamed from: H.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0721g extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2938j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2939k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2940l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0721g(Object obj, int i4, Object obj2) {
        super(1);
        this.f2938j = i4;
        this.f2939k = obj;
        this.f2940l = obj2;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) throws IllegalAccessException, InvocationTargetException {
        C2246m c2246m;
        InterfaceC2890z interfaceC2890z;
        C2625H c2625h;
        switch (this.f2938j) {
            case 0:
                C0723h c0723h = (C0723h) this.f2939k;
                Object obj2 = c0723h.f2943j;
                C0719f c0719f = (C0719f) this.f2940l;
                synchronized (obj2) {
                    c0723h.f2945l.remove(c0719f);
                    if (c0723h.f2945l.isEmpty()) {
                        c0723h.f2947n.set(0);
                    }
                    break;
                }
                return C2246m.f7694a;
            case 1:
                C0694V c0694v = (C0694V) this.f2939k;
                Object obj3 = c0694v.f2884a;
                C0590g c0590g = (C0590g) this.f2940l;
                synchronized (obj3) {
                    c0694v.f2885b.remove(c0590g);
                }
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Throwable th = (Throwable) obj;
                C0662E0 c0662e0 = (C0662E0) this.f2939k;
                Object obj4 = c0662e0.f2755b;
                Throwable th2 = (Throwable) this.f2940l;
                synchronized (obj4) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th != null) {
                        try {
                            if (th instanceof CancellationException) {
                                th = null;
                            }
                            if (th != null) {
                                AbstractC0388i.m942n(th2, th);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    c0662e0.f2757d = th2;
                    C0870Q c0870q = c0662e0.f2771r;
                    EnumC0754w0 enumC0754w0 = EnumC0754w0.f3075i;
                    c0870q.getClass();
                    c0870q.m1671g(null, enumC0754w0);
                }
                return C2246m.f7694a;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C0753w) this.f2939k).m1527w(obj);
                C2585D c2585d = (C2585D) this.f2940l;
                if (c2585d != null) {
                    c2585d.m4985a(obj);
                }
                return C2246m.f7694a;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C1071v c1071v = (C1071v) this.f2939k;
                c1071v.setPositionProvider((InterfaceC1074y) this.f2940l);
                c1071v.m1946l();
                return new C1056g();
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC2623F.m5080h((AbstractC2623F) obj, (AbstractC2624G) this.f2939k, 0, 0, ((C1569m) this.f2940l).f5391v, 4);
                return C2246m.f7694a;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC2623F.m5080h((AbstractC2623F) obj, (AbstractC2624G) this.f2939k, 0, 0, ((C1553L) this.f2940l).f5365E, 4);
                return C2246m.f7694a;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C2246m c2246m2 = C2246m.f7694a;
                Throwable th4 = (Throwable) obj;
                ((C0058e) this.f2939k).mo64h(th4);
                C0770c c0770c = (C0770c) ((C0417j) this.f2940l).f2045k;
                c0770c.m1541f(th4, false);
                do {
                    Object objMo1551p = c0770c.mo1551p();
                    if (objMo1551p instanceof C0776i) {
                        objMo1551p = null;
                    }
                    if (objMo1551p != null) {
                        ((C2184X) objMo1551p).f7547b.m1150R(new C0606o(th4 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th4, false));
                        c2246m = c2246m2;
                    } else {
                        c2246m = null;
                    }
                } while (c2246m != null);
                return c2246m2;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
                AbstractC2624G abstractC2624G = (AbstractC2624G) this.f2939k;
                float fM1410g = ((C2731v) this.f2940l).f9288c.m1410g();
                abstractC2623F.getClass();
                long jM5192d = AbstractC2686a.m5192d(0, 0);
                AbstractC2623F.m5075a(abstractC2623F, abstractC2624G);
                abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), fM1410g, null);
                return C2246m.f7694a;
            case 9:
                InterfaceC2849a0 interfaceC2849a0 = (InterfaceC2849a0) obj;
                C2582A c2582a = ((C2724o) this.f2939k).f9264c;
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) c2582a.m4980e(interfaceC2849a0.mo5220b());
                long j4 = interfaceC0706a1 != null ? ((C0913i) interfaceC0706a1.getValue()).f3545a : 0L;
                InterfaceC0706a1 interfaceC0706a2 = (InterfaceC0706a1) c2582a.m4980e(interfaceC2849a0.mo5221c());
                long j5 = interfaceC0706a2 != null ? ((C0913i) interfaceC0706a2.getValue()).f3545a : 0L;
                C2706S c2706s = (C2706S) ((C2723n) this.f2940l).f9260b.getValue();
                return (c2706s == null || (interfaceC2890z = (InterfaceC2890z) c2706s.f9206a.mo63f(new C0913i(j4), new C0913i(j5))) == null) ? AbstractC2854d.m5486m(7, null) : interfaceC2890z;
            case 10:
                C2831I c2831i = (C2831I) this.f2939k;
                C2827E c2827e = (C2827E) this.f2940l;
                c2831i.f9654a.m1675c(c2827e);
                c2831i.f9655b.setValue(Boolean.TRUE);
                return new C2833K(c2831i, 0, c2827e);
            case 11:
                AbstractC0624y.m1215r((C0983c) this.f2939k, null, new C2857e0((C2861g0) this.f2940l, null), 1);
                return new C2859f0();
            case 12:
                C2861g0 c2861g0 = (C2861g0) this.f2939k;
                C2861g0 c2861g1 = (C2861g0) this.f2940l;
                c2861g0.f9790j.add(c2861g1);
                return new C2833K(c2861g0, 1, c2861g1);
            case 13:
                return new C2833K((C2861g0) this.f2939k, 2, (C2847Z) this.f2940l);
            case 14:
                Context context = (Context) this.f2939k;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C2911K componentCallbacks2C2911K = (ComponentCallbacks2C2911K) this.f2940l;
                applicationContext.registerComponentCallbacks(componentCallbacks2C2911K);
                return new C2833K(context, 3, componentCallbacks2C2911K);
            case 15:
                Context context2 = (Context) this.f2939k;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C2913L componentCallbacks2C2913L = (ComponentCallbacks2C2913L) this.f2940l;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C2913L);
                return new C2833K(context2, 4, componentCallbacks2C2913L);
            case 16:
                C2923Q c2923q = (C2923Q) this.f2939k;
                ChoreographerFrameCallbackC0661E choreographerFrameCallbackC0661E = (ChoreographerFrameCallbackC0661E) this.f2940l;
                synchronized (c2923q.f10017m) {
                    c2923q.f10019o.remove(choreographerFrameCallbackC0661E);
                }
                return C2246m.f7694a;
            case 17:
                ((Choreographer) ((C0736n0) this.f2939k).f2967j).removeFrameCallback((ChoreographerFrameCallbackC0661E) this.f2940l);
                return C2246m.f7694a;
            case 18:
                C2962l c2962l = (C2962l) obj;
                InterfaceC3206e interfaceC3206e = (InterfaceC3206e) this.f2940l;
                C2933V0 c2933v0 = (C2933V0) this.f2939k;
                if (!c2933v0.f10046k) {
                    AbstractC1776p lifecycle = c2962l.f10139a.getLifecycle();
                    c2933v0.f10048m = interfaceC3206e;
                    if (c2933v0.f10047l == null) {
                        c2933v0.f10047l = lifecycle;
                        lifecycle.mo3597a(c2933v0);
                    } else if (((C1785y) lifecycle).f6139d.compareTo(EnumC1775o.f6125k) >= 0) {
                        c2933v0.f10045j.m1514j(new C1192b(-2000640158, true, new C2931U0(c2933v0, interfaceC3206e, 1)));
                    }
                }
                return C2246m.f7694a;
            case 19:
                C2738C c2738c = (C2738C) obj;
                c2738c.m5275b();
                InterfaceC1850d.m3762l0(c2738c, ((C1542A) this.f2939k).f5333a, (AbstractC1570n) this.f2940l, null, 60);
                return C2246m.f7694a;
            case 20:
                C2738C c2738c2 = (C2738C) obj;
                c2738c2.m5275b();
                InterfaceC1850d.m3762l0(c2738c2, (C1565i) this.f2939k, (AbstractC1570n) this.f2940l, null, 60);
                return C2246m.f7694a;
            case 21:
                ((C3182g) this.f2939k).m5809b((InterfaceC3181f) this.f2940l);
                return C2246m.f7694a;
            case 22:
                ((C2387f) this.f2939k).f8297a.m1686n((C3108h) this.f2940l);
                return C2246m.f7694a;
            case 23:
                C2516c c2516c = (C2516c) this.f2939k;
                C2515b c2515b = c2516c.f8728b;
                C2515b c2515b2 = c2516c.f8727a;
                AbstractC2517d.m4917j(c2516c, (C2394m) obj);
                C3107g0 c3107g0 = (C3107g0) this.f2940l;
                float fMo5552a = ((InterfaceC2894B0) AbstractC2739D.m5285i(c3107g0, AbstractC2943b0.f10086q)).mo5552a();
                long jM2834n = AbstractC1541a.m2834n(fMo5552a, fMo5552a);
                if (C0918n.m1728b(jM2834n) <= 0.0f || C0918n.m1729c(jM2834n) <= 0.0f) {
                    AbstractC2350m.m4566D("maximumVelocity should be a positive value. You specified=" + ((Object) C0918n.m1732f(jM2834n)));
                    throw null;
                }
                long jM2834n2 = AbstractC1541a.m2834n(c2515b2.m4905b(C0918n.m1728b(jM2834n)), c2515b.m4905b(C0918n.m1729c(jM2834n)));
                C2514a[] c2514aArr = (C2514a[]) c2515b2.f8723c;
                AbstractC2348k.m4537s0(c2514aArr, 0, c2514aArr.length);
                c2515b2.f8722b = 0;
                C2514a[] c2514aArr2 = (C2514a[]) c2515b.f8723c;
                AbstractC2348k.m4537s0(c2514aArr2, 0, c2514aArr2.length);
                c2515b.f8722b = 0;
                c2516c.f8729c = 0L;
                C0770c c0770c2 = c3107g0.f10639B;
                if (c0770c2 != null) {
                    c0770c2.mo1552q(new C3130s(AbstractC1541a.m2834n(Float.isNaN(C0918n.m1728b(jM2834n2)) ? 0.0f : C0918n.m1728b(jM2834n2), Float.isNaN(C0918n.m1729c(jM2834n2)) ? 0.0f : C0918n.m1729c(jM2834n2))));
                }
                return C2246m.f7694a;
            case 24:
                C3115k0 c3115k0 = (C3115k0) this.f2939k;
                C3121n0 c3121n0 = (C3121n0) this.f2940l;
                long j6 = ((C3126q) obj).f10732a;
                c3121n0.getClass();
                long jM2719a = C1506c.m2719a(j6, 1);
                C3121n0 c3121n1 = c3115k0.f10693a;
                c3121n1.f10721f = 1;
                InterfaceC3035b0 interfaceC3035b0 = c3121n1.f10717b;
                if (interfaceC3035b0 == null || !(c3121n1.f10716a.m5937f() || c3121n1.f10716a.m5936e())) {
                    C3121n0.m5764a(c3121n1, c3121n1.f10722g, jM2719a, 1);
                } else {
                    interfaceC3035b0.mo5727b(jM2719a, c3121n1.f10721f, c3121n1.f10724i);
                }
                return C2246m.f7694a;
            case 25:
                ((Number) obj).longValue();
                C3070B0 c3070b0 = (C3070B0) this.f2939k;
                float f = c3070b0.f10535e;
                c3070b0.f10535e = 0.0f;
                ((InterfaceC3204c) this.f2940l).mo64h(Float.valueOf(f));
                return C2246m.f7694a;
            case 26:
                C3303E c3303e = (C3303E) this.f2939k;
                LinkedHashSet linkedHashSet = c3303e.f11180c;
                Object obj5 = this.f2940l;
                linkedHashSet.remove(obj5);
                return new C2833K(c3303e, 5, obj5);
            default:
                AbstractC2623F abstractC2623F2 = (AbstractC2623F) obj;
                ArrayList arrayList = (ArrayList) this.f2939k;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    C3366k c3366k = (C3366k) arrayList.get(i4);
                    C2625H c2625h2 = C2625H.f8990k;
                    List list = c3366k.f11368b;
                    boolean z4 = c3366k.f11375i;
                    if (c3366k.f11379m == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first");
                    }
                    int size2 = list.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        AbstractC2624G abstractC2624G2 = (AbstractC2624G) list.get(i5);
                        int[] iArr = c3366k.f11377k;
                        int i6 = i5 * 2;
                        long jM5192d2 = AbstractC2686a.m5192d(iArr[i6], iArr[i6 + 1]);
                        if (c3366k.f11374h) {
                            jM5192d2 = AbstractC2686a.m5192d(z4 ? (int) (jM5192d2 >> 32) : (c3366k.f11379m - ((int) (jM5192d2 >> 32))) - (z4 ? abstractC2624G2.f8986j : abstractC2624G2.f8985i), z4 ? (c3366k.f11379m - ((int) (jM5192d2 & 4294967295L))) - (z4 ? abstractC2624G2.f8986j : abstractC2624G2.f8985i) : (int) (jM5192d2 & 4294967295L));
                        } else {
                            c2625h2 = c2625h2;
                        }
                        ArrayList arrayList2 = arrayList;
                        long j7 = jM5192d2;
                        int i7 = size;
                        long jM1716c = C0911g.m1716c(j7, c3366k.f11369c);
                        if (z4) {
                            int i8 = AbstractC2626I.f8994b;
                            abstractC2623F2.getClass();
                            AbstractC2623F.m5075a(abstractC2623F2, abstractC2624G2);
                            c2625h = c2625h2;
                            abstractC2624G2.mo5085T(C0911g.m1716c(jM1716c, abstractC2624G2.f8989m), 0.0f, c2625h);
                        } else {
                            c2625h = c2625h2;
                            int i9 = AbstractC2626I.f8994b;
                            if (abstractC2623F2.mo5081b() == EnumC0914j.f3546i || abstractC2623F2.mo5082c() == 0) {
                                i4 = i4;
                                c3366k = c3366k;
                                AbstractC2623F.m5075a(abstractC2623F2, abstractC2624G2);
                                abstractC2624G2.mo5085T(C0911g.m1716c(jM1716c, abstractC2624G2.f8989m), 0.0f, c2625h);
                            } else {
                                long jM5192d3 = AbstractC2686a.m5192d((abstractC2623F2.mo5082c() - abstractC2624G2.f8985i) - ((int) (jM1716c >> 32)), (int) (jM1716c & 4294967295L));
                                AbstractC2623F.m5075a(abstractC2623F2, abstractC2624G2);
                                abstractC2624G2.mo5085T(C0911g.m1716c(jM5192d3, abstractC2624G2.f8989m), 0.0f, c2625h);
                            }
                            i5++;
                            c3366k = c3366k;
                            arrayList = arrayList2;
                            i4 = i4;
                            size = i7;
                            c2625h2 = c2625h;
                        }
                        i5++;
                        c3366k = c3366k;
                        arrayList = arrayList2;
                        i4 = i4;
                        size = i7;
                        c2625h2 = c2625h;
                    }
                    i4++;
                }
                ((InterfaceC0717e0) this.f2940l).getValue();
                return C2246m.f7694a;
        }
    }
}
