package p035H;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.C0020c;
import p010C.C0051g;
import p011C0.C0058e;
import p029F3.C0576Y;
import p029F3.C0590g;
import p029F3.C0614s;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0588f;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p044J.C0902d;
import p044J.C0904f;
import p062N.C1100b;
import p071P.C1192b;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.C1286d;
import p079R.C1291i;
import p152i3.C2239f;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2355r;
import p156j3.C2357t;
import p171m3.InterfaceC2547h;
import p176o.C2585D;

/* JADX INFO: renamed from: H.E0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0662E0 extends AbstractC0747t {

    /* JADX INFO: renamed from: v */
    public static final C0870Q f2752v = AbstractC0860G.m1659a(C1100b.f4090l);

    /* JADX INFO: renamed from: w */
    public static final AtomicReference f2753w = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    public final C0723h f2754a;

    /* JADX INFO: renamed from: b */
    public final Object f2755b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0574W f2756c;

    /* JADX INFO: renamed from: d */
    public Throwable f2757d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f2758e;

    /* JADX INFO: renamed from: f */
    public Object f2759f;

    /* JADX INFO: renamed from: g */
    public C2585D f2760g;

    /* JADX INFO: renamed from: h */
    public final C0902d f2761h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f2762i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f2763j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f2764k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f2765l;

    /* JADX INFO: renamed from: m */
    public ArrayList f2766m;

    /* JADX INFO: renamed from: n */
    public LinkedHashSet f2767n;

    /* JADX INFO: renamed from: o */
    public C0590g f2768o;

    /* JADX INFO: renamed from: p */
    public C0020c f2769p;

    /* JADX INFO: renamed from: q */
    public boolean f2770q;

    /* JADX INFO: renamed from: r */
    public final C0870Q f2771r;

    /* JADX INFO: renamed from: s */
    public final C0576Y f2772s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2547h f2773t;

    /* JADX INFO: renamed from: u */
    public final C0702Z f2774u;

    public C0662E0(InterfaceC2547h interfaceC2547h) {
        C0723h c0723h = new C0723h(new C0051g(7, this));
        this.f2754a = c0723h;
        this.f2755b = new Object();
        this.f2758e = new ArrayList();
        this.f2760g = new C2585D();
        this.f2761h = new C0902d(new C0753w[16]);
        this.f2762i = new ArrayList();
        this.f2763j = new ArrayList();
        this.f2764k = new LinkedHashMap();
        this.f2765l = new LinkedHashMap();
        this.f2771r = AbstractC0860G.m1659a(EnumC0754w0.f3077k);
        C0576Y c0576y = new C0576Y((InterfaceC0574W) interfaceC2547h.mo1163s(C0614s.f2590j));
        c0576y.mo1116m(new C0058e(3, this));
        this.f2772s = c0576y;
        this.f2773t = interfaceC2547h.mo1162o(c0723h).mo1162o(c0576y);
        this.f2774u = new C0702Z(8);
    }

    /* JADX INFO: renamed from: p */
    public static final C0753w m1263p(C0662E0 c0662e0, C0753w c0753w, C2585D c2585d) {
        LinkedHashSet linkedHashSet;
        C1286d c1286dMo2265B;
        if (!c0753w.f3073y.f2988E && !c0753w.f3074z && ((linkedHashSet = c0662e0.f2767n) == null || !linkedHashSet.contains(c0753w))) {
            C0058e c0058e = new C0058e(4, c0753w);
            C0721g c0721g = new C0721g(c0753w, 3, c2585d);
            AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
            C1286d c1286d = abstractC1290hM2312k instanceof C1286d ? (C1286d) abstractC1290hM2312k : null;
            if (c1286d == null || (c1286dMo2265B = c1286d.mo2265B(c0058e, c0721g)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC1290h abstractC1290hM2293j = c1286dMo2265B.m2293j();
                if (c2585d != null) {
                    try {
                        if (c2585d.m4992h()) {
                            C0758y0 c0758y0 = new C0758y0(c2585d, 0, c0753w);
                            C0741q c0741q = c0753w.f3073y;
                            if (c0741q.f2988E) {
                                C0713d.m1401u("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            c0741q.f2988E = true;
                            try {
                                c0758y0.mo135a();
                                c0741q.f2988E = false;
                            } catch (Throwable th) {
                                c0741q.f2988E = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        AbstractC1290h.m2291p(abstractC1290hM2293j);
                        throw th2;
                    }
                }
                boolean zM1524t = c0753w.m1524t();
                AbstractC1290h.m2291p(abstractC1290hM2293j);
                m1265r(c1286dMo2265B);
                if (zM1524t) {
                    return c0753w;
                }
            } catch (Throwable th3) {
                m1265r(c1286dMo2265B);
                throw th3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m1264q(C0662E0 c0662e0) {
        List listM1282w;
        synchronized (c0662e0.f2755b) {
            boolean z4 = true;
            if (c0662e0.f2760g.m4991g()) {
                if (!c0662e0.f2761h.m1685m() && !c0662e0.m1280u()) {
                    z4 = false;
                }
                return z4;
            }
            C0904f c0904f = new C0904f(c0662e0.f2760g);
            c0662e0.f2760g = new C2585D();
            synchronized (c0662e0.f2755b) {
                listM1282w = c0662e0.m1282w();
            }
            try {
                int size = listM1282w.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((C0753w) listM1282w.get(i4)).m1525u(c0904f);
                    if (((EnumC0754w0) c0662e0.f2771r.getValue()).compareTo(EnumC0754w0.f3076j) <= 0) {
                        break;
                    }
                }
                synchronized (c0662e0.f2755b) {
                    c0662e0.f2760g = new C2585D();
                }
                synchronized (c0662e0.f2755b) {
                    if (c0662e0.m1279t() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (!c0662e0.f2761h.m1685m() && !c0662e0.m1280u()) {
                        z4 = false;
                    }
                }
                return z4;
            } catch (Throwable th) {
                synchronized (c0662e0.f2755b) {
                    C2585D c2585d = c0662e0.f2760g;
                    c2585d.getClass();
                    for (Object obj : c0904f) {
                        c2585d.f8878b[c2585d.m4988d(obj)] = obj;
                    }
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m1265r(C1286d c1286d) {
        try {
            if (c1286d.mo2282v() instanceof C1291i) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c1286d.mo2267c();
        } catch (Throwable th) {
            c1286d.mo2267c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m1266x(ArrayList arrayList, C0662E0 c0662e0, C0753w c0753w) {
        arrayList.clear();
        synchronized (c0662e0.f2755b) {
            Iterator it = c0662e0.f2763j.iterator();
            if (it.hasNext()) {
                ((AbstractC0711c0) it.next()).getClass();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m1267A(C0753w c0753w) {
        ArrayList arrayList = this.f2766m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f2766m = arrayList;
        }
        if (!arrayList.contains(c0753w)) {
            arrayList.add(c0753w);
        }
        this.f2758e.remove(c0753w);
        this.f2759f = null;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: a */
    public final void mo1268a(C0753w c0753w, C1192b c1192b) throws Exception {
        C1286d c1286dMo2265B;
        boolean z4 = c0753w.f3073y.f2988E;
        try {
            C0058e c0058e = new C0058e(4, c0753w);
            C0721g c0721g = new C0721g(c0753w, 3, null);
            AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
            C1286d c1286d = abstractC1290hM2312k instanceof C1286d ? (C1286d) abstractC1290hM2312k : null;
            if (c1286d == null || (c1286dMo2265B = c1286d.mo2265B(c0058e, c0721g)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC1290h abstractC1290hM2293j = c1286dMo2265B.m2293j();
                try {
                    c0753w.m1513i(c1192b);
                    AbstractC1290h.m2291p(abstractC1290hM2293j);
                    m1265r(c1286dMo2265B);
                    if (!z4) {
                        AbstractC1298p.m2312k().mo2276m();
                    }
                    synchronized (this.f2755b) {
                        if (((EnumC0754w0) this.f2771r.getValue()).compareTo(EnumC0754w0.f3076j) > 0 && !m1282w().contains(c0753w)) {
                            this.f2758e.add(c0753w);
                            this.f2759f = null;
                        }
                    }
                    try {
                        synchronized (this.f2755b) {
                            ArrayList arrayList = this.f2763j;
                            if (arrayList.size() > 0) {
                                ((AbstractC0711c0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            c0753w.m1508d();
                            c0753w.m1510f();
                            if (z4) {
                                return;
                            }
                            AbstractC1298p.m2312k().mo2276m();
                        } catch (Exception e2) {
                            m1284z(e2, null);
                        }
                    } catch (Exception e4) {
                        m1284z(e4, c0753w);
                    }
                } catch (Throwable th) {
                    AbstractC1290h.m2291p(abstractC1290hM2293j);
                    throw th;
                }
            } catch (Throwable th2) {
                m1265r(c1286dMo2265B);
                throw th2;
            }
        } catch (Exception e5) {
            m1284z(e5, c0753w);
        }
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: c */
    public final boolean mo1269c() {
        return ((Boolean) f2753w.get()).booleanValue();
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: d */
    public final boolean mo1270d() {
        return false;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: e */
    public final boolean mo1271e() {
        return false;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: g */
    public final int mo1272g() {
        return 1000;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1273h() {
        return this.f2773t;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: i */
    public final void mo1274i(C0753w c0753w) {
        InterfaceC0588f interfaceC0588fM1279t;
        synchronized (this.f2755b) {
            if (this.f2761h.m1681i(c0753w)) {
                interfaceC0588fM1279t = null;
            } else {
                this.f2761h.m1675c(c0753w);
                interfaceC0588fM1279t = m1279t();
            }
        }
        if (interfaceC0588fM1279t != null) {
            ((C0590g) interfaceC0588fM1279t).resumeWith(C2246m.f7694a);
        }
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: j */
    public final void mo1275j(Set set) {
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: l */
    public final void mo1276l(C0753w c0753w) {
        synchronized (this.f2755b) {
            try {
                LinkedHashSet linkedHashSet = this.f2767n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f2767n = linkedHashSet;
                }
                linkedHashSet.add(c0753w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: o */
    public final void mo1277o(C0753w c0753w) {
        synchronized (this.f2755b) {
            this.f2758e.remove(c0753w);
            this.f2759f = null;
            this.f2761h.m1686n(c0753w);
            this.f2762i.remove(c0753w);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1278s() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.f2755b) {
            if (((EnumC0754w0) this.f2771r.getValue()).compareTo(EnumC0754w0.f3079m) >= 0) {
                C0870Q c0870q = this.f2771r;
                EnumC0754w0 enumC0754w0 = EnumC0754w0.f3076j;
                c0870q.getClass();
                c0870q.m1671g(null, enumC0754w0);
            }
        }
        this.f2772s.mo1112a(null);
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC0588f m1279t() {
        C0870Q c0870q = this.f2771r;
        int iCompareTo = ((EnumC0754w0) c0870q.getValue()).compareTo(EnumC0754w0.f3076j);
        ArrayList arrayList = this.f2763j;
        ArrayList arrayList2 = this.f2762i;
        C0902d c0902d = this.f2761h;
        if (iCompareTo <= 0) {
            this.f2758e.clear();
            this.f2759f = C2357t.f8136i;
            this.f2760g = new C2585D();
            c0902d.m1680h();
            arrayList2.clear();
            arrayList.clear();
            this.f2766m = null;
            C0590g c0590g = this.f2768o;
            if (c0590g != null) {
                c0590g.mo1166l(null);
            }
            this.f2768o = null;
            this.f2769p = null;
            return null;
        }
        C0020c c0020c = this.f2769p;
        EnumC0754w0 enumC0754w0 = EnumC0754w0.f3080n;
        EnumC0754w0 enumC0754w1 = EnumC0754w0.f3077k;
        if (c0020c == null) {
            if (this.f2756c == null) {
                this.f2760g = new C2585D();
                c0902d.m1680h();
                if (m1280u()) {
                    enumC0754w1 = EnumC0754w0.f3078l;
                }
            } else {
                enumC0754w1 = (c0902d.m1685m() || this.f2760g.m4992h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m1280u()) ? enumC0754w0 : EnumC0754w0.f3079m;
            }
        }
        c0870q.getClass();
        c0870q.m1671g(null, enumC0754w1);
        if (enumC0754w1 != enumC0754w0) {
            return null;
        }
        C0590g c0590g2 = this.f2768o;
        this.f2768o = null;
        return c0590g2;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m1280u() {
        return (this.f2770q || this.f2754a.f2947n.get() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m1281v() {
        boolean z4;
        synchronized (this.f2755b) {
            z4 = this.f2760g.m4992h() || this.f2761h.m1685m() || m1280u();
        }
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: w */
    public final List m1282w() {
        Object obj = this.f2759f;
        ?? r4 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f2758e;
            Object arrayList2 = arrayList.isEmpty() ? C2357t.f8136i : new ArrayList(arrayList);
            this.f2759f = arrayList2;
            r4 = arrayList2;
        }
        return r4;
    }

    /* JADX INFO: renamed from: y */
    public final List m1283y(List list, C2585D c2585d) {
        C1286d c1286dMo2265B;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj2 = list.get(i5);
            ((AbstractC0711c0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C0753w c0753w = (C0753w) entry.getKey();
            List list2 = (List) entry.getValue();
            C0713d.m1374L(!c0753w.f3073y.f2988E);
            C0058e c0058e = new C0058e(4, c0753w);
            C0721g c0721g = new C0721g(c0753w, 3, c2585d);
            AbstractC1290h abstractC1290hM2312k = AbstractC1298p.m2312k();
            Object obj3 = null;
            C1286d c1286d = abstractC1290hM2312k instanceof C1286d ? (C1286d) abstractC1290hM2312k : null;
            if (c1286d == null || (c1286dMo2265B = c1286d.mo2265B(c0058e, c0721g)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC1290h abstractC1290hM2293j = c1286dMo2265B.m2293j();
                try {
                    synchronized (this.f2755b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i6 = i4;
                        while (i6 < size2) {
                            AbstractC0711c0 abstractC0711c0 = (AbstractC0711c0) list2.get(i6);
                            LinkedHashMap linkedHashMap = this.f2764k;
                            abstractC0711c0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i4);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new C2239f(abstractC0711c0, obj));
                            i6++;
                            i4 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        if (((C2239f) arrayList.get(i7)).f7684j != null) {
                            int size4 = arrayList.size();
                            for (int i8 = 0; i8 < size4; i8++) {
                                if (((C2239f) arrayList.get(i8)).f7684j == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i9 = 0; i9 < size5; i9++) {
                                        C2239f c2239f = (C2239f) arrayList.get(i9);
                                        if (c2239f.f7684j == null) {
                                        }
                                    }
                                    synchronized (this.f2755b) {
                                        AbstractC2355r.m4600L(arrayList3, this.f2763j);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i10 = 0; i10 < size6; i10++) {
                                        Object obj4 = arrayList.get(i10);
                                        if (((C2239f) obj4).f7684j != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c0753w.m1519o(arrayList);
                    AbstractC1290h.m2291p(abstractC1290hM2293j);
                    m1265r(c1286dMo2265B);
                    i4 = 0;
                } catch (Throwable th) {
                    AbstractC1290h.m2291p(abstractC1290hM2293j);
                    throw th;
                }
            } catch (Throwable th2) {
                m1265r(c1286dMo2265B);
                throw th2;
            }
        }
        return AbstractC2349l.m4560f0(map.keySet());
    }

    /* JADX INFO: renamed from: z */
    public final void m1284z(Exception exc, C0753w c0753w) throws Exception {
        int i4 = 6;
        if (!((Boolean) f2753w.get()).booleanValue() || (exc instanceof C0731l)) {
            synchronized (this.f2755b) {
                C0020c c0020c = this.f2769p;
                if (c0020c != null) {
                    throw ((Exception) c0020c.f43j);
                }
                this.f2769p = new C0020c(i4, exc);
            }
            throw exc;
        }
        synchronized (this.f2755b) {
            try {
                int i5 = AbstractC0707b.f2923b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f2762i.clear();
                this.f2761h.m1680h();
                this.f2760g = new C2585D();
                this.f2763j.clear();
                this.f2764k.clear();
                this.f2765l.clear();
                this.f2769p = new C0020c(i4, exc);
                if (c0753w != null) {
                    m1267A(c0753w);
                }
                m1279t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
