package p177o0;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p035H.AbstractC0747t;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0741q;
import p035H.C0753w;
import p035H.InterfaceC0729k;
import p044J.C0899a;
import p044J.C0902d;
import p058M0.C1062m;
import p071P.C1192b;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1302t;
import p079R.C1285c;
import p106Y2.AbstractC1489d;
import p162l.C2488j0;
import p176o.C2582A;
import p176o.C2585D;
import p186q0.C2736A;
import p186q0.C2742G;
import p186q0.C2744I;
import p191r0.AbstractC2937X0;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2654t implements InterfaceC0729k {

    /* JADX INFO: renamed from: i */
    public final C2736A f9045i;

    /* JADX INFO: renamed from: j */
    public AbstractC0747t f9046j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2634Q f9047k;

    /* JADX INFO: renamed from: l */
    public int f9048l;

    /* JADX INFO: renamed from: m */
    public int f9049m;

    /* JADX INFO: renamed from: n */
    public final HashMap f9050n = new HashMap();

    /* JADX INFO: renamed from: o */
    public final HashMap f9051o = new HashMap();

    /* JADX INFO: renamed from: p */
    public final C2649o f9052p = new C2649o(this);

    /* JADX INFO: renamed from: q */
    public final C2647m f9053q = new C2647m(this);

    /* JADX INFO: renamed from: r */
    public final HashMap f9054r = new HashMap();

    /* JADX INFO: renamed from: s */
    public final C2633P f9055s = new C2633P();

    /* JADX INFO: renamed from: t */
    public final LinkedHashMap f9056t = new LinkedHashMap();

    /* JADX INFO: renamed from: u */
    public final C0902d f9057u = new C0902d(new Object[16]);

    /* JADX INFO: renamed from: v */
    public int f9058v;

    /* JADX INFO: renamed from: w */
    public int f9059w;

    public C2654t(C2736A c2736a, InterfaceC2634Q interfaceC2634Q) {
        this.f9045i = c2736a;
        this.f9047k = interfaceC2634Q;
    }

    /* JADX INFO: renamed from: i */
    public static C0753w m5115i(C0753w c0753w, C2736A c2736a, boolean z4, AbstractC0747t abstractC0747t, C1192b c1192b) {
        if (c0753w == null || c0753w.f3074z) {
            ViewGroup.LayoutParams layoutParams = AbstractC2937X0.f10052a;
            c0753w = new C0753w(abstractC0747t, new C2488j0(c2736a));
        }
        if (!z4) {
            c0753w.m1514j(c1192b);
            return c0753w;
        }
        C0741q c0741q = c0753w.f3073y;
        c0741q.f3024y = 100;
        c0741q.f3023x = true;
        c0753w.m1514j(c1192b);
        if (c0741q.f2988E || c0741q.f3024y != 100) {
            C0713d.m1377O("Cannot disable reuse from root if it was caused by other groups");
            throw null;
        }
        c0741q.f3024y = -1;
        c0741q.f3023x = false;
        return c0753w;
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: a */
    public final void mo1415a() {
        m5118f(false);
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: b */
    public final void mo1416b() {
        C2736A c2736a = this.f9045i;
        c2736a.f9330s = true;
        HashMap map = this.f9050n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C0753w c0753w = ((C2646l) it.next()).f9020c;
            if (c0753w != null) {
                c0753w.m1516l();
            }
        }
        c2736a.m5234J();
        c2736a.f9330s = false;
        map.clear();
        this.f9051o.clear();
        this.f9059w = 0;
        this.f9058v = 0;
        this.f9054r.clear();
        m5117e();
    }

    @Override // p035H.InterfaceC0729k
    /* JADX INFO: renamed from: c */
    public final void mo1417c() {
        m5118f(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m5116d(int i4) {
        boolean z4;
        boolean z5 = false;
        this.f9058v = 0;
        int i5 = (((C0899a) this.f9045i.m5255o()).f3511i.f3519k - this.f9059w) - 1;
        if (i4 <= i5) {
            this.f9055s.clear();
            if (i4 <= i5) {
                int i6 = i4;
                while (true) {
                    Object obj = this.f9050n.get((C2736A) ((C0899a) this.f9045i.m5255o()).get(i6));
                    AbstractC3284h.m5895b(obj);
                    this.f9055s.f9005i.add(((C2646l) obj).f9018a);
                    if (i6 == i5) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f9047k.mo2763u(this.f9055s);
            AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
            InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
            AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
            z4 = false;
            while (i5 >= i4) {
                try {
                    C2736A c2736a = (C2736A) ((C0899a) this.f9045i.m5255o()).get(i5);
                    Object obj2 = this.f9050n.get(c2736a);
                    AbstractC3284h.m5895b(obj2);
                    C2646l c2646l = (C2646l) obj2;
                    Object obj3 = c2646l.f9018a;
                    if (this.f9055s.f9005i.contains(obj3)) {
                        this.f9058v++;
                        if (((Boolean) c2646l.f9023f.getValue()).booleanValue()) {
                            C2744I c2744i = c2736a.f9310D;
                            c2744i.f9417r.f9392s = 3;
                            C2742G c2742g = c2744i.f9418s;
                            if (c2742g != null) {
                                c2742g.f9364q = 3;
                            }
                            c2646l.f9023f.setValue(Boolean.FALSE);
                            z4 = true;
                        }
                    } else {
                        C2736A c2736a2 = this.f9045i;
                        c2736a2.f9330s = true;
                        this.f9050n.remove(c2736a);
                        C0753w c0753w = c2646l.f9020c;
                        if (c0753w != null) {
                            c0753w.m1516l();
                        }
                        this.f9045i.m5235K(i5, 1);
                        c2736a2.f9330s = false;
                    }
                    this.f9051o.remove(obj3);
                    i5--;
                } catch (Throwable th) {
                    AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                    throw th;
                }
            }
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
        } else {
            z4 = false;
        }
        if (z4) {
            synchronized (AbstractC1298p.f4705b) {
                C2585D c2585d = ((C1285c) AbstractC1298p.f4712i.get()).f4666h;
                if (c2585d != null && c2585d.m4992h()) {
                    z5 = true;
                }
            }
            if (z5) {
                AbstractC1298p.m2302a();
            }
        }
        m5117e();
    }

    /* JADX INFO: renamed from: e */
    public final void m5117e() {
        int i4 = ((C0899a) this.f9045i.m5255o()).f3511i.f3519k;
        HashMap map = this.f9050n;
        if (map.size() != i4) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i4 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i4 - this.f9058v) - this.f9059w < 0) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Incorrect state. Total children ", ". Reusable children ");
            sbM2668r.append(this.f9058v);
            sbM2668r.append(". Precomposed children ");
            sbM2668r.append(this.f9059w);
            throw new IllegalArgumentException(sbM2668r.toString().toString());
        }
        HashMap map2 = this.f9054r;
        if (map2.size() == this.f9059w) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f9059w + ". Map size " + map2.size()).toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m5118f(boolean z4) {
        this.f9059w = 0;
        this.f9054r.clear();
        C2736A c2736a = this.f9045i;
        int i4 = ((C0899a) c2736a.m5255o()).f3511i.f3519k;
        if (this.f9058v != i4) {
            this.f9058v = i4;
            AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
            InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
            AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
            for (int i5 = 0; i5 < i4; i5++) {
                try {
                    C2736A c2736a2 = (C2736A) ((C0899a) c2736a.m5255o()).get(i5);
                    C2646l c2646l = (C2646l) this.f9050n.get(c2736a2);
                    if (c2646l != null && ((Boolean) c2646l.f9023f.getValue()).booleanValue()) {
                        C2744I c2744i = c2736a2.f9310D;
                        c2744i.f9417r.f9392s = 3;
                        C2742G c2742g = c2744i.f9418s;
                        if (c2742g != null) {
                            c2742g.f9364q = 3;
                        }
                        if (z4) {
                            C0753w c0753w = c2646l.f9020c;
                            if (c0753w != null) {
                                c0753w.m1515k();
                            }
                            c2646l.f9023f = C0713d.m1369G(Boolean.FALSE, C0702Z.f2914n);
                        } else {
                            c2646l.f9023f.setValue(Boolean.FALSE);
                        }
                        c2646l.f9018a = AbstractC2639e.f9011b;
                    }
                } catch (Throwable th) {
                    AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                    throw th;
                }
            }
            AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
            this.f9051o.clear();
        }
        m5117e();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC2629L m5119g(Object obj, InterfaceC3206e interfaceC3206e) throws NoSuchMethodException, ClassNotFoundException {
        C2736A c2736a = this.f9045i;
        if (!c2736a.m5227C()) {
            return new C2652r();
        }
        m5117e();
        if (!this.f9051o.containsKey(obj)) {
            this.f9056t.remove(obj);
            HashMap map = this.f9054r;
            Object objM5121j = map.get(obj);
            if (objM5121j == null) {
                objM5121j = m5121j(obj);
                if (objM5121j != null) {
                    int iM1683k = ((C0899a) c2736a.m5255o()).f3511i.m1683k(objM5121j);
                    int i4 = ((C0899a) c2736a.m5255o()).f3511i.f3519k;
                    c2736a.f9330s = true;
                    c2736a.m5231G(iM1683k, i4, 1);
                    c2736a.f9330s = false;
                    this.f9059w++;
                } else {
                    int i5 = ((C0899a) c2736a.m5255o()).f3511i.f3519k;
                    C2736A c2736a2 = new C2736A(2);
                    c2736a.f9330s = true;
                    c2736a.m5263w(i5, c2736a2);
                    c2736a.f9330s = false;
                    this.f9059w++;
                    objM5121j = c2736a2;
                }
                map.put(obj, objM5121j);
            }
            m5120h((C2736A) objM5121j, obj, interfaceC3206e);
        }
        return new C2653s(this, obj);
    }

    /* JADX INFO: renamed from: h */
    public final void m5120h(C2736A c2736a, Object obj, InterfaceC3206e interfaceC3206e) {
        boolean z4;
        HashMap map = this.f9050n;
        Object obj2 = map.get(c2736a);
        Object obj3 = obj2;
        if (obj2 == null) {
            C1192b c1192b = AbstractC2641g.f9013a;
            C2646l c2646l = new C2646l();
            c2646l.f9018a = obj;
            c2646l.f9019b = c1192b;
            c2646l.f9020c = null;
            c2646l.f9023f = C0713d.m1369G(Boolean.TRUE, C0702Z.f2914n);
            map.put(c2736a, c2646l);
            obj3 = c2646l;
        }
        C2646l c2646l2 = (C2646l) obj3;
        C0753w c0753w = c2646l2.f9020c;
        if (c0753w != null) {
            synchronized (c0753w.f3060l) {
                z4 = ((C2582A) c0753w.f3070v.f43j).f8861e > 0;
            }
        } else {
            z4 = true;
        }
        if (c2646l2.f9019b != interfaceC3206e || z4 || c2646l2.f9021d) {
            c2646l2.f9019b = interfaceC3206e;
            AbstractC1290h abstractC1290hM2330c = AbstractC1302t.m2330c();
            InterfaceC3204c interfaceC3204cMo2270f = abstractC1290hM2330c != null ? abstractC1290hM2330c.mo2270f() : null;
            AbstractC1290h abstractC1290hM2331d = AbstractC1302t.m2331d(abstractC1290hM2330c);
            try {
                C2736A c2736a2 = this.f9045i;
                c2736a2.f9330s = true;
                InterfaceC3206e interfaceC3206e2 = c2646l2.f9019b;
                C0753w c0753w2 = c2646l2.f9020c;
                AbstractC0747t abstractC0747t = this.f9046j;
                if (abstractC0747t == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                c2646l2.f9020c = m5115i(c0753w2, c2736a, c2646l2.f9022e, abstractC0747t, new C1192b(-1750409193, true, new C1062m(c2646l2, 1, interfaceC3206e2)));
                c2646l2.f9022e = false;
                c2736a2.f9330s = false;
                AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                c2646l2.f9021d = false;
            } catch (Throwable th) {
                AbstractC1302t.m2333f(abstractC1290hM2330c, abstractC1290hM2331d, interfaceC3204cMo2270f);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C2736A m5121j(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        HashMap map;
        int i4;
        if (this.f9058v == 0) {
            return null;
        }
        C2736A c2736a = this.f9045i;
        int i5 = ((C0899a) c2736a.m5255o()).f3511i.f3519k - this.f9059w;
        int i6 = i5 - this.f9058v;
        int i7 = i5 - 1;
        int i8 = i7;
        while (true) {
            map = this.f9050n;
            if (i8 < i6) {
                i4 = -1;
                break;
            }
            Object obj2 = map.get((C2736A) ((C0899a) c2736a.m5255o()).get(i8));
            AbstractC3284h.m5895b(obj2);
            if (((C2646l) obj2).f9018a.equals(obj)) {
                i4 = i8;
                break;
            }
            i8--;
        }
        if (i4 == -1) {
            while (true) {
                if (i7 < i6) {
                    i8 = i7;
                    break;
                }
                Object obj3 = map.get((C2736A) ((C0899a) c2736a.m5255o()).get(i7));
                AbstractC3284h.m5895b(obj3);
                C2646l c2646l = (C2646l) obj3;
                Object obj4 = c2646l.f9018a;
                if (obj4 == AbstractC2639e.f9011b || this.f9047k.mo2762t(obj, obj4)) {
                    c2646l.f9018a = obj;
                    i8 = i7;
                    i4 = i8;
                    break;
                }
                i7--;
            }
        }
        if (i4 == -1) {
            return null;
        }
        if (i8 != i6) {
            c2736a.f9330s = true;
            c2736a.m5231G(i8, i6, 1);
            c2736a.f9330s = false;
        }
        this.f9058v--;
        C2736A c2736a2 = (C2736A) ((C0899a) c2736a.m5255o()).get(i6);
        Object obj5 = map.get(c2736a2);
        AbstractC3284h.m5895b(obj5);
        C2646l c2646l2 = (C2646l) obj5;
        c2646l2.f9023f = C0713d.m1369G(Boolean.TRUE, C0702Z.f2914n);
        c2646l2.f9022e = true;
        c2646l2.f9021d = true;
        return c2736a2;
    }
}
