package p213w0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p107Z.C1507d;
import p156j3.AbstractC2349l;
import p156j3.C2357t;
import p167m.C2528a;
import p177o0.AbstractC2639e;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p186q0.InterfaceC2777i;
import p195s.C3021O;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3252m {

    /* JADX INFO: renamed from: a */
    public final AbstractC1363k f11036a;

    /* JADX INFO: renamed from: b */
    public final boolean f11037b;

    /* JADX INFO: renamed from: c */
    public final C2736A f11038c;

    /* JADX INFO: renamed from: d */
    public final C3248i f11039d;

    /* JADX INFO: renamed from: e */
    public boolean f11040e;

    /* JADX INFO: renamed from: f */
    public C3252m f11041f;

    /* JADX INFO: renamed from: g */
    public final int f11042g;

    public C3252m(AbstractC1363k abstractC1363k, boolean z4, C2736A c2736a, C3248i c3248i) {
        this.f11036a = abstractC1363k;
        this.f11037b = z4;
        this.f11038c = c2736a;
        this.f11039d = c3248i;
        this.f11042g = c2736a.f9321j;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ List m5837h(C3252m c3252m, int i4) {
        return c3252m.m5844g((i4 & 1) != 0 ? !c3252m.f11037b : false, (i4 & 2) == 0);
    }

    /* JADX INFO: renamed from: a */
    public final C3252m m5838a(C3245f c3245f, InterfaceC3204c interfaceC3204c) {
        C3248i c3248i = new C3248i();
        c3248i.f11032j = false;
        c3248i.f11033k = false;
        interfaceC3204c.mo64h(c3248i);
        C3252m c3252m = new C3252m(new C3251l(interfaceC3204c), false, new C2736A(this.f11042g + (c3245f != null ? 1000000000 : 2000000000), true), c3248i);
        c3252m.f11040e = true;
        c3252m.f11041f = this;
        return c3252m;
    }

    /* JADX INFO: renamed from: b */
    public final void m5839b(C2736A c2736a, ArrayList arrayList) {
        C0902d c0902dM5260t = c2736a.m5260t();
        int i4 = c0902dM5260t.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5260t.f3517i;
            int i5 = 0;
            do {
                C2736A c2736a2 = (C2736A) objArr[i5];
                if (c2736a2.m5227C() && !c2736a2.f9317K) {
                    if (c2736a2.f9309C.m1494f(8)) {
                        arrayList.add(C2528a.m4934c(c2736a2, this.f11037b));
                    } else {
                        m5839b(c2736a2, arrayList);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2760Z m5840c() {
        if (this.f11040e) {
            C3252m c3252mM5846j = m5846j();
            if (c3252mM5846j != null) {
                return c3252mM5846j.m5840c();
            }
            return null;
        }
        InterfaceC2777i interfaceC2777iM4947p = C2528a.m4947p(this.f11038c);
        if (interfaceC2777iM4947p == null) {
            interfaceC2777iM4947p = this.f11036a;
        }
        return AbstractC2739D.m5294r(interfaceC2777iM4947p, 8);
    }

    /* JADX INFO: renamed from: d */
    public final void m5841d(ArrayList arrayList) {
        List listM5851o = m5851o(false);
        int size = listM5851o.size();
        for (int i4 = 0; i4 < size; i4++) {
            C3252m c3252m = (C3252m) listM5851o.get(i4);
            if (c3252m.m5848l()) {
                arrayList.add(c3252m);
            } else if (!c3252m.f11039d.f11033k) {
                c3252m.m5841d(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final C1507d m5842e() {
        AbstractC2760Z abstractC2760ZM5840c = m5840c();
        if (abstractC2760ZM5840c != null) {
            if (!abstractC2760ZM5840c.mo5369G0().f4914u) {
                abstractC2760ZM5840c = null;
            }
            if (abstractC2760ZM5840c != null) {
                return AbstractC2639e.m5101f(abstractC2760ZM5840c).mo5108j(abstractC2760ZM5840c, true);
            }
        }
        return C1507d.f5255e;
    }

    /* JADX INFO: renamed from: f */
    public final C1507d m5843f() {
        AbstractC2760Z abstractC2760ZM5840c = m5840c();
        if (abstractC2760ZM5840c != null) {
            if (!abstractC2760ZM5840c.mo5369G0().f4914u) {
                abstractC2760ZM5840c = null;
            }
            if (abstractC2760ZM5840c != null) {
                return AbstractC2639e.m5100e(abstractC2760ZM5840c);
            }
        }
        return C1507d.f5255e;
    }

    /* JADX INFO: renamed from: g */
    public final List m5844g(boolean z4, boolean z5) {
        if (!z4 && this.f11039d.f11033k) {
            return C2357t.f8136i;
        }
        if (!m5848l()) {
            return m5851o(z5);
        }
        ArrayList arrayList = new ArrayList();
        m5841d(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final C3248i m5845i() {
        boolean zM5848l = m5848l();
        C3248i c3248i = this.f11039d;
        if (!zM5848l) {
            return c3248i;
        }
        C3248i c3248i2 = new C3248i();
        c3248i2.f11032j = c3248i.f11032j;
        c3248i2.f11033k = c3248i.f11033k;
        c3248i2.f11031i.putAll(c3248i.f11031i);
        m5850n(c3248i2);
        return c3248i2;
    }

    /* JADX INFO: renamed from: j */
    public final C3252m m5846j() {
        C2736A c2736aM5257q;
        C3252m c3252m = this.f11041f;
        if (c3252m != null) {
            return c3252m;
        }
        C2736A c2736a = this.f11038c;
        boolean z4 = this.f11037b;
        if (!z4) {
            c2736aM5257q = null;
            break;
        }
        c2736aM5257q = c2736a.m5257q();
        while (true) {
            if (c2736aM5257q == null) {
                c2736aM5257q = null;
                break;
            }
            C3248i c3248iM5254n = c2736aM5257q.m5254n();
            if (c3248iM5254n != null && c3248iM5254n.f11032j) {
                break;
            }
            c2736aM5257q = c2736aM5257q.m5257q();
        }
        if (c2736aM5257q == null) {
            for (C2736A c2736aM5257q2 = c2736a.m5257q(); c2736aM5257q2 != null; c2736aM5257q2 = c2736aM5257q2.m5257q()) {
                if (c2736aM5257q2.f9309C.m1494f(8)) {
                    c2736aM5257q = c2736aM5257q2;
                }
            }
            c2736aM5257q = null;
        }
        if (c2736aM5257q == null) {
            return null;
        }
        return C2528a.m4934c(c2736aM5257q, z4);
    }

    /* JADX INFO: renamed from: k */
    public final C3248i m5847k() {
        return this.f11039d;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5848l() {
        return this.f11037b && this.f11039d.f11032j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    public final boolean m5849m() {
        if (this.f11040e || !m5837h(this, 4).isEmpty()) {
            return false;
        }
        C2736A c2736aM5257q = this.f11038c.m5257q();
        while (c2736aM5257q != null) {
            C3248i c3248iM5254n = c2736aM5257q.m5254n();
            if (c3248iM5254n != null && c3248iM5254n.f11032j) {
                if (c2736aM5257q == null) {
                    return true;
                }
                return false;
            }
            c2736aM5257q = c2736aM5257q.m5257q();
        }
        c2736aM5257q = null;
        if (c2736aM5257q == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final void m5850n(C3248i c3248i) {
        if (this.f11039d.f11033k) {
            return;
        }
        List listM5851o = m5851o(false);
        int size = listM5851o.size();
        for (int i4 = 0; i4 < size; i4++) {
            C3252m c3252m = (C3252m) listM5851o.get(i4);
            if (!c3252m.m5848l()) {
                C3248i c3248i2 = c3252m.f11039d;
                LinkedHashMap linkedHashMap = c3248i.f11031i;
                for (Map.Entry entry : c3248i2.f11031i.entrySet()) {
                    C3259t c3259t = (C3259t) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(c3259t);
                    AbstractC3284h.m5896c(c3259t, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objMo63f = c3259t.f11093b.mo63f(obj, value);
                    if (objMo63f != null) {
                        linkedHashMap.put(c3259t, objMo63f);
                    }
                }
                c3252m.m5850n(c3248i);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final List m5851o(boolean z4) {
        if (this.f11040e) {
            return C2357t.f8136i;
        }
        ArrayList arrayList = new ArrayList();
        m5839b(this.f11038c, arrayList);
        if (z4) {
            C3248i c3248i = this.f11039d;
            LinkedHashMap linkedHashMap = c3248i.f11031i;
            Object obj = linkedHashMap.get(C3255p.f11079r);
            if (obj == null) {
                obj = null;
            }
            C3245f c3245f = (C3245f) obj;
            if (c3245f != null && c3248i.f11032j && !arrayList.isEmpty()) {
                arrayList.add(m5838a(c3245f, new C3250k(1)));
            }
            C3259t c3259t = C3255p.f11062a;
            if (linkedHashMap.containsKey(c3259t) && !arrayList.isEmpty() && c3248i.f11032j) {
                Object obj2 = linkedHashMap.get(c3259t);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) AbstractC2349l.m4548T(list) : null;
                if (str != null) {
                    arrayList.add(0, m5838a(null, new C3021O(1, str)));
                }
            }
        }
        return arrayList;
    }
}
