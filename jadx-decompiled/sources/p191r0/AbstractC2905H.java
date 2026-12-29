package p191r0;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p002A1.C0017c;
import p035H.C0702Z;
import p045J0.EnumC0914j;
import p079R.InterfaceC1299q;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p107Z.AbstractC1504a;
import p107Z.C1505b;
import p107Z.C1507d;
import p107Z.C1508e;
import p107Z.C1509f;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1570n;
import p112a0.C1542A;
import p112a0.C1543B;
import p112a0.C1544C;
import p112a0.C1565i;
import p112a0.InterfaceC1546E;
import p152i3.InterfaceC2236c;
import p167m.C2528a;
import p176o.AbstractC2601j;
import p176o.C2610s;
import p177o0.AbstractC2639e;
import p177o0.InterfaceC2644j;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3248i;
import p213w0.C3252m;
import p213w0.C3253n;
import p213w0.C3255p;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p223y0.C3408x;

/* JADX INFO: renamed from: r0.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2905H implements InterfaceC2892A0 {

    /* JADX INFO: renamed from: a */
    public static final Class[] f9946a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: b */
    public static final C1507d f9947b = new C1507d(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: e */
    public static final boolean m5563e(C3252m c3252m) {
        return !c3252m.m5845i().f11031i.containsKey(C3255p.f11070i);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m5564f(C3252m c3252m) {
        return c3252m.f11038c.f9336y == EnumC0914j.f3547j;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m5565g(Object obj) {
        if (obj instanceof InterfaceC1299q) {
            InterfaceC1299q interfaceC1299q = (InterfaceC1299q) obj;
            if (interfaceC1299q.mo1408a() == C0702Z.f2911k || interfaceC1299q.mo1408a() == C0702Z.f2914n || interfaceC1299q.mo1408a() == C0702Z.f2912l) {
                Object value = interfaceC1299q.getValue();
                if (value == null) {
                    return true;
                }
                return m5565g(value);
            }
        } else {
            if ((obj instanceof InterfaceC2236c) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i4 = 0; i4 < 7; i4++) {
                if (f9946a[i4].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final float m5566h(float[] fArr, int i4, float[] fArr2, int i5) {
        int i6 = i4 * 4;
        return (fArr[i6 + 3] * fArr2[12 + i5]) + (fArr[i6 + 2] * fArr2[8 + i5]) + (fArr[i6 + 1] * fArr2[4 + i5]) + (fArr[i6] * fArr2[i5]);
    }

    /* JADX INFO: renamed from: i */
    public static final C2610s m5567i(C3253n c3253n) {
        C3252m c3252mM5852a = c3253n.m5852a();
        C2610s c2610s = AbstractC2601j.f8912a;
        C2610s c2610s2 = new C2610s();
        C2736A c2736a = c3252mM5852a.f11038c;
        if (c2736a.m5228D() && c2736a.m5227C()) {
            C1507d c1507dM5842e = c3252mM5852a.m5842e();
            m5568j(new Region(Math.round(c1507dM5842e.f5256a), Math.round(c1507dM5842e.f5257b), Math.round(c1507dM5842e.f5258c), Math.round(c1507dM5842e.f5259d)), c3252mM5852a, c2610s2, c3252mM5852a, new Region());
        }
        return c2610s2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[EDGE_INSN: B:43:0x00d3->B:46:0x00e9 BREAK  A[LOOP:1: B:40:0x00c8->B:44:0x00d6]] */
    /* JADX INFO: renamed from: j */
    public static final void m5568j(Region region, C3252m c3252m, C2610s c2610s, C3252m c3252m2, Region region2) {
        C1507d c1507d;
        C2736A c2736a;
        Object objM4947p;
        int i4 = c3252m.f11042g;
        C2736A c2736a2 = c3252m2.f11038c;
        int i5 = c3252m2.f11042g;
        boolean z4 = (c2736a2.m5228D() && c2736a2.m5227C()) ? false : true;
        if (!region.isEmpty() || i5 == i4) {
            if (!z4 || c3252m2.f11040e) {
                Object obj = c3252m2.f11036a;
                C3248i c3248i = c3252m2.f11039d;
                if (c3248i.f11032j && (objM4947p = C2528a.m4947p(c2736a2)) != null) {
                    obj = objM4947p;
                }
                AbstractC1363k abstractC1363k = ((AbstractC1363k) obj).f4902i;
                Object obj2 = c3248i.f11031i.get(AbstractC3247h.f11006b);
                if (obj2 == null) {
                    obj2 = null;
                }
                boolean z5 = obj2 != null;
                if (!abstractC1363k.f4902i.f4914u) {
                    c1507d = C1507d.f5255e;
                    break;
                }
                if (z5) {
                    AbstractC2760Z abstractC2760ZM5294r = AbstractC2739D.m5294r(abstractC1363k, 8);
                    if (!abstractC2760ZM5294r.mo5369G0().f4914u) {
                        c1507d = C1507d.f5255e;
                        break;
                    }
                    InterfaceC2644j interfaceC2644jM5101f = AbstractC2639e.m5101f(abstractC2760ZM5294r);
                    C1505b c1505b = abstractC2760ZM5294r.f9485F;
                    if (c1505b == null) {
                        c1505b = new C1505b();
                        c1505b.f5250a = 0.0f;
                        c1505b.f5251b = 0.0f;
                        c1505b.f5252c = 0.0f;
                        c1505b.f5253d = 0.0f;
                        abstractC2760ZM5294r.f9485F = c1505b;
                    }
                    long jM5392w0 = abstractC2760ZM5294r.m5392w0(abstractC2760ZM5294r.m5368F0());
                    c1505b.f5250a = -C1509f.m2739d(jM5392w0);
                    c1505b.f5251b = -C1509f.m2737b(jM5392w0);
                    c1505b.f5252c = C1509f.m2739d(jM5392w0) + abstractC2760ZM5294r.m5083P();
                    c1505b.f5253d = C1509f.m2737b(jM5392w0) + ((int) (abstractC2760ZM5294r.f8987k & 4294967295L));
                    while (true) {
                        if (abstractC2760ZM5294r == interfaceC2644jM5101f) {
                            c1507d = new C1507d(c1505b.f5250a, c1505b.f5251b, c1505b.f5252c, c1505b.f5253d);
                            break;
                        }
                        abstractC2760ZM5294r.m5384V0(c1505b, false, true);
                        if (c1505b.m2718b()) {
                            c1507d = C1507d.f5255e;
                            break;
                        } else {
                            abstractC2760ZM5294r = abstractC2760ZM5294r.f9493u;
                            AbstractC3284h.m5895b(abstractC2760ZM5294r);
                        }
                    }
                } else {
                    AbstractC2760Z abstractC2760ZM5294r2 = AbstractC2739D.m5294r(abstractC1363k, 8);
                    c1507d = AbstractC2639e.m5101f(abstractC2760ZM5294r2).mo5108j(abstractC2760ZM5294r2, true);
                }
                int iRound = Math.round(c1507d.f5256a);
                int iRound2 = Math.round(c1507d.f5257b);
                int iRound3 = Math.round(c1507d.f5258c);
                int iRound4 = Math.round(c1507d.f5259d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i5 == i4) {
                    i5 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c3252m2.f11040e) {
                        C3252m c3252mM5846j = c3252m2.m5846j();
                        C1507d c1507dM5842e = (c3252mM5846j == null || (c2736a = c3252mM5846j.f11038c) == null || !c2736a.m5228D()) ? f9947b : c3252mM5846j.m5842e();
                        c2610s.m5047h(i5, new C2987x0(c3252m2, new Rect(Math.round(c1507dM5842e.f5256a), Math.round(c1507dM5842e.f5257b), Math.round(c1507dM5842e.f5258c), Math.round(c1507dM5842e.f5259d))));
                        return;
                    } else {
                        if (i5 == -1) {
                            c2610s.m5047h(i5, new C2987x0(c3252m2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c2610s.m5047h(i5, new C2987x0(c3252m2, region2.getBounds()));
                List listM5837h = C3252m.m5837h(c3252m2, 4);
                for (int size = listM5837h.size() - 1; -1 < size; size--) {
                    m5568j(region, c3252m, c2610s, (C3252m) listM5837h.get(size), region2);
                }
                if (m5571m(c3252m2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final C3408x m5569k(C3248i c3248i) {
        InterfaceC3204c interfaceC3204c;
        ArrayList arrayList = new ArrayList();
        Object obj = c3248i.f11031i.get(AbstractC3247h.f11005a);
        if (obj == null) {
            obj = null;
        }
        C3240a c3240a = (C3240a) obj;
        if (c3240a == null || (interfaceC3204c = (InterfaceC3204c) c3240a.f10995b) == null || !((Boolean) interfaceC3204c.mo64h(arrayList)).booleanValue()) {
            return null;
        }
        return (C3408x) arrayList.get(0);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m5570l(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        float f11 = fArr[8];
        float f12 = fArr[9];
        float f13 = fArr[10];
        float f14 = fArr[11];
        float f15 = fArr[12];
        float f16 = fArr[13];
        float f17 = fArr[14];
        float f18 = fArr[15];
        float f19 = (f * f8) - (f4 * f7);
        float f20 = (f * f9) - (f5 * f7);
        float f21 = (f * f10) - (f6 * f7);
        float f22 = (f4 * f9) - (f5 * f8);
        float f23 = (f4 * f10) - (f6 * f8);
        float f24 = (f5 * f10) - (f6 * f9);
        float f25 = (f11 * f16) - (f12 * f15);
        float f26 = (f11 * f17) - (f13 * f15);
        float f27 = (f11 * f18) - (f14 * f15);
        float f28 = (f12 * f17) - (f13 * f16);
        float f29 = (f12 * f18) - (f14 * f16);
        float f30 = (f13 * f18) - (f14 * f17);
        float f31 = (f24 * f25) + (((f22 * f27) + ((f21 * f28) + ((f19 * f30) - (f20 * f29)))) - (f23 * f26));
        if (f31 == 0.0f) {
            return false;
        }
        float f32 = 1.0f / f31;
        fArr2[0] = AbstractC1489d.m2674x(f10, f28, (f8 * f30) - (f9 * f29), f32);
        fArr2[1] = AbstractC1489d.m2657g(f6, f28, (f5 * f29) + ((-f4) * f30), f32);
        fArr2[2] = AbstractC1489d.m2674x(f18, f22, (f16 * f24) - (f17 * f23), f32);
        fArr2[3] = AbstractC1489d.m2657g(f14, f22, (f13 * f23) + ((-f12) * f24), f32);
        float f33 = -f7;
        fArr2[4] = AbstractC1489d.m2657g(f10, f26, (f9 * f27) + (f33 * f30), f32);
        fArr2[5] = AbstractC1489d.m2674x(f6, f26, (f30 * f) - (f5 * f27), f32);
        float f34 = -f15;
        fArr2[6] = AbstractC1489d.m2657g(f18, f20, (f17 * f21) + (f34 * f24), f32);
        fArr2[7] = AbstractC1489d.m2674x(f14, f20, (f11 * f24) - (f13 * f21), f32);
        fArr2[8] = AbstractC1489d.m2674x(f10, f25, (f7 * f29) - (f8 * f27), f32);
        fArr2[9] = AbstractC1489d.m2657g(f6, f25, (f27 * f4) + ((-f) * f29), f32);
        fArr2[10] = AbstractC1489d.m2674x(f18, f19, (f15 * f23) - (f16 * f21), f32);
        fArr2[11] = AbstractC1489d.m2657g(f14, f19, (f12 * f21) + ((-f11) * f23), f32);
        fArr2[12] = AbstractC1489d.m2657g(f9, f25, (f8 * f26) + (f33 * f28), f32);
        fArr2[13] = AbstractC1489d.m2674x(f5, f25, (f * f28) - (f4 * f26), f32);
        fArr2[14] = AbstractC1489d.m2657g(f17, f19, (f16 * f20) + (f34 * f22), f32);
        fArr2[15] = AbstractC1489d.m2674x(f13, f19, (f11 * f22) - (f12 * f20), f32);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m5571m(C3252m c3252m) {
        C3248i c3248i = c3252m.f11039d;
        if (c3248i.f11032j) {
            return true;
        }
        Set setKeySet = c3248i.f11031i.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((C3259t) it.next()).f11094c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m5572n(AbstractC1545D abstractC1545D, float f, float f4) {
        if (abstractC1545D instanceof C1543B) {
            C1507d c1507d = ((C1543B) abstractC1545D).f5334a;
            return c1507d.f5256a <= f && f < c1507d.f5258c && c1507d.f5257b <= f4 && f4 < c1507d.f5259d;
        }
        if (!(abstractC1545D instanceof C1544C)) {
            if (abstractC1545D instanceof C1542A) {
                return m5573o(((C1542A) abstractC1545D).f5333a, f, f4);
            }
            throw new C0017c();
        }
        C1508e c1508e = ((C1544C) abstractC1545D).f5335a;
        float f5 = c1508e.f5260a;
        long j4 = c1508e.f5265f;
        long j5 = c1508e.f5267h;
        long j6 = c1508e.f5266g;
        float f6 = c1508e.f5263d;
        float f7 = c1508e.f5261b;
        float f8 = c1508e.f5262c;
        long j7 = c1508e.f5264e;
        if (f < f5 || f >= f8 || f4 < f7 || f4 >= f6) {
            return false;
        }
        if (AbstractC1504a.m2714b(j4) + AbstractC1504a.m2714b(j7) <= c1508e.m2735b()) {
            if (AbstractC1504a.m2714b(j6) + AbstractC1504a.m2714b(j5) <= c1508e.m2735b()) {
                if (AbstractC1504a.m2715c(j5) + AbstractC1504a.m2715c(j7) <= c1508e.m2734a()) {
                    if (AbstractC1504a.m2715c(j6) + AbstractC1504a.m2715c(j4) <= c1508e.m2734a()) {
                        float fM2714b = AbstractC1504a.m2714b(j7) + f5;
                        float fM2715c = AbstractC1504a.m2715c(j7) + f7;
                        float fM2714b2 = f8 - AbstractC1504a.m2714b(j4);
                        float fM2715c2 = AbstractC1504a.m2715c(j4) + f7;
                        float fM2714b3 = f8 - AbstractC1504a.m2714b(j6);
                        float fM2715c3 = f6 - AbstractC1504a.m2715c(j6);
                        float fM2715c4 = f6 - AbstractC1504a.m2715c(j5);
                        float fM2714b4 = AbstractC1504a.m2714b(j5) + f5;
                        if (f < fM2714b && f4 < fM2715c) {
                            return m5574p(f, f4, fM2714b, fM2715c, c1508e.f5264e);
                        }
                        if (f < fM2714b4 && f4 > fM2715c4) {
                            return m5574p(f, f4, fM2714b4, fM2715c4, c1508e.f5267h);
                        }
                        if (f > fM2714b2 && f4 < fM2715c2) {
                            return m5574p(f, f4, fM2714b2, fM2715c2, c1508e.f5265f);
                        }
                        if (f <= fM2714b3 || f4 <= fM2715c3) {
                            return true;
                        }
                        return m5574p(f, f4, fM2714b3, fM2715c3, c1508e.f5266g);
                    }
                }
            }
        }
        C1565i c1565iM2964d = AbstractC1570n.m2964d();
        InterfaceC1546E.m2856b(c1565iM2964d, c1508e);
        return m5573o(c1565iM2964d, f, f4);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m5573o(InterfaceC1546E interfaceC1546E, float f, float f4) {
        C1507d c1507d = new C1507d(f - 0.005f, f4 - 0.005f, f + 0.005f, f4 + 0.005f);
        C1565i c1565iM2964d = AbstractC1570n.m2964d();
        InterfaceC1546E.m2855a(c1565iM2964d, c1507d);
        C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
        c1565iM2964d2.m2955g(interfaceC1546E, c1565iM2964d, 1);
        boolean zIsEmpty = c1565iM2964d2.f5384a.isEmpty();
        c1565iM2964d2.m2956h();
        c1565iM2964d.m2956h();
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m5574p(float f, float f4, float f5, float f6, long j4) {
        float f7 = f - f5;
        float f8 = f4 - f6;
        float fM2714b = AbstractC1504a.m2714b(j4);
        float fM2715c = AbstractC1504a.m2715c(j4);
        return ((f8 * f8) / (fM2715c * fM2715c)) + ((f7 * f7) / (fM2714b * fM2714b)) <= 1.0f;
    }

    /* JADX INFO: renamed from: q */
    public static final void m5575q(float[] fArr, float[] fArr2) {
        float fM5566h = m5566h(fArr2, 0, fArr, 0);
        float fM5566h2 = m5566h(fArr2, 0, fArr, 1);
        float fM5566h3 = m5566h(fArr2, 0, fArr, 2);
        float fM5566h4 = m5566h(fArr2, 0, fArr, 3);
        float fM5566h5 = m5566h(fArr2, 1, fArr, 0);
        float fM5566h6 = m5566h(fArr2, 1, fArr, 1);
        float fM5566h7 = m5566h(fArr2, 1, fArr, 2);
        float fM5566h8 = m5566h(fArr2, 1, fArr, 3);
        float fM5566h9 = m5566h(fArr2, 2, fArr, 0);
        float fM5566h10 = m5566h(fArr2, 2, fArr, 1);
        float fM5566h11 = m5566h(fArr2, 2, fArr, 2);
        float fM5566h12 = m5566h(fArr2, 2, fArr, 3);
        float fM5566h13 = m5566h(fArr2, 3, fArr, 0);
        float fM5566h14 = m5566h(fArr2, 3, fArr, 1);
        float fM5566h15 = m5566h(fArr2, 3, fArr, 2);
        float fM5566h16 = m5566h(fArr2, 3, fArr, 3);
        fArr[0] = fM5566h;
        fArr[1] = fM5566h2;
        fArr[2] = fM5566h3;
        fArr[3] = fM5566h4;
        fArr[4] = fM5566h5;
        fArr[5] = fM5566h6;
        fArr[6] = fM5566h7;
        fArr[7] = fM5566h8;
        fArr[8] = fM5566h9;
        fArr[9] = fM5566h10;
        fArr[10] = fM5566h11;
        fArr[11] = fM5566h12;
        fArr[12] = fM5566h13;
        fArr[13] = fM5566h14;
        fArr[14] = fM5566h15;
        fArr[15] = fM5566h16;
    }

    /* JADX INFO: renamed from: r */
    public static final void m5576r(C2930U c2930u, int i4) {
        Object next;
        Iterator<T> it = c2930u.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C2736A) ((Map.Entry) next).getKey()).f9321j != i4);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && entry.getValue() != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: s */
    public static final String m5577s(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* JADX INFO: renamed from: t */
    public static void m5578t(View view) {
        try {
            if (!C2898D0.f9921A) {
                C2898D0.f9921A = true;
                if (Build.VERSION.SDK_INT < 28) {
                    C2898D0.f9924y = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    C2898D0.f9925z = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    C2898D0.f9924y = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    C2898D0.f9925z = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = C2898D0.f9924y;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = C2898D0.f9925z;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = C2898D0.f9925z;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = C2898D0.f9924y;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            C2898D0.f9922B = true;
        }
    }
}
