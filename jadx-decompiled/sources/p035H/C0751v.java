package p035H;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p087T.AbstractC1363k;
import p087T.InterfaceC1362j;
import p156j3.AbstractC2350m;
import p176o.C2585D;
import p176o.C2609r;
import p176o.C2615x;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p186q0.AbstractC2755U;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2762a0;
import p186q0.C2736A;
import p186q0.C2754T;
import p186q0.C2763b;
import p186q0.C2788n0;
import p186q0.C2793q;
import p186q0.C2799v;
import p186q0.InterfaceC2770e0;
import p186q0.InterfaceC2797t;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0751v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3041a;

    /* JADX INFO: renamed from: b */
    public final Object f3042b;

    /* JADX INFO: renamed from: c */
    public final Object f3043c;

    /* JADX INFO: renamed from: d */
    public Object f3044d;

    /* JADX INFO: renamed from: e */
    public final Object f3045e;

    /* JADX INFO: renamed from: f */
    public Object f3046f;

    /* JADX INFO: renamed from: g */
    public Object f3047g;

    /* JADX INFO: renamed from: h */
    public Object f3048h;

    /* JADX INFO: renamed from: i */
    public Object f3049i;

    public C0751v(C2736A c2736a) {
        this.f3041a = 1;
        this.f3042b = c2736a;
        C2793q c2793q = new C2793q(c2736a);
        this.f3043c = c2793q;
        this.f3044d = c2793q;
        C2788n0 c2788n0 = c2793q.f9562P;
        this.f3045e = c2788n0;
        this.f3046f = c2788n0;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1488a(C0751v c0751v, AbstractC1363k abstractC1363k, AbstractC2760Z abstractC2760Z) {
        for (AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4906m) {
            if (abstractC1363k2 == AbstractC2755U.f9456a) {
                C2736A c2736aM5257q = ((C2736A) c0751v.f3042b).m5257q();
                abstractC2760Z.f9493u = c2736aM5257q != null ? (C2793q) c2736aM5257q.f9309C.f3043c : null;
                c0751v.f3044d = abstractC2760Z;
                return;
            } else {
                if ((abstractC1363k2.f4904k & 2) != 0) {
                    return;
                }
                abstractC1363k2.mo2417B0(abstractC2760Z);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1363k m1489b(InterfaceC1362j interfaceC1362j, AbstractC1363k abstractC1363k) {
        AbstractC1363k abstractC1363kMo3268e;
        if (interfaceC1362j instanceof AbstractC2751P) {
            abstractC1363kMo3268e = ((AbstractC2751P) interfaceC1362j).mo3268e();
            abstractC1363kMo3268e.f4904k = AbstractC2762a0.m5402g(abstractC1363kMo3268e);
        } else {
            C2763b c2763b = new C2763b();
            c2763b.f4904k = AbstractC2762a0.m5400e(interfaceC1362j);
            c2763b.f9500v = interfaceC1362j;
            c2763b.f9502x = new HashSet();
            abstractC1363kMo3268e = c2763b;
        }
        if (abstractC1363kMo3268e.f4914u) {
            AbstractC2350m.m4566D("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        abstractC1363kMo3268e.f4910q = true;
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        if (abstractC1363k2 != null) {
            abstractC1363k2.f4906m = abstractC1363kMo3268e;
            abstractC1363kMo3268e.f4907n = abstractC1363k2;
        }
        abstractC1363k.f4907n = abstractC1363kMo3268e;
        abstractC1363kMo3268e.f4906m = abstractC1363k;
        return abstractC1363kMo3268e;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1363k m1490c(AbstractC1363k abstractC1363k) {
        boolean z4 = abstractC1363k.f4914u;
        if (z4) {
            C2615x c2615x = AbstractC2762a0.f9499a;
            if (!z4) {
                AbstractC2350m.m4566D("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            AbstractC2762a0.m5397b(abstractC1363k, -1, 2);
            abstractC1363k.mo2427z0();
            abstractC1363k.mo2421t0();
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4907n;
        AbstractC1363k abstractC1363k3 = abstractC1363k.f4906m;
        if (abstractC1363k2 != null) {
            abstractC1363k2.f4906m = abstractC1363k3;
            abstractC1363k.f4907n = null;
        }
        if (abstractC1363k3 != null) {
            abstractC1363k3.f4907n = abstractC1363k2;
            abstractC1363k.f4906m = null;
        }
        AbstractC3284h.m5895b(abstractC1363k3);
        return abstractC1363k3;
    }

    /* JADX INFO: renamed from: l */
    public static void m1491l(InterfaceC1362j interfaceC1362j, InterfaceC1362j interfaceC1362j2, AbstractC1363k abstractC1363k) {
        if ((interfaceC1362j instanceof AbstractC2751P) && (interfaceC1362j2 instanceof AbstractC2751P)) {
            C2754T c2754t = AbstractC2755U.f9456a;
            AbstractC3284h.m5896c(abstractC1363k, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC2751P) interfaceC1362j2).mo3269f(abstractC1363k);
            if (abstractC1363k.f4914u) {
                AbstractC2762a0.m5399d(abstractC1363k);
                return;
            } else {
                abstractC1363k.f4911r = true;
                return;
            }
        }
        if (!(abstractC1363k instanceof C2763b)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C2763b c2763b = (C2763b) abstractC1363k;
        if (c2763b.f4914u) {
            c2763b.m5405D0();
        }
        c2763b.f9500v = interfaceC1362j2;
        c2763b.f4904k = AbstractC2762a0.m5400e(interfaceC1362j2);
        if (c2763b.f4914u) {
            c2763b.m5404C0(false);
        }
        if (abstractC1363k.f4914u) {
            AbstractC2762a0.m5399d(abstractC1363k);
        } else {
            abstractC1363k.f4911r = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m1492d() {
        Set set = (Set) this.f3042b;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) it.next();
                it.remove();
                interfaceC0664F0.mo1256b();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m1493e() {
        ArrayList arrayList = (ArrayList) this.f3043c;
        Set set = (Set) this.f3042b;
        m1495g(Integer.MIN_VALUE);
        ArrayList arrayList2 = (ArrayList) this.f3044d;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C2585D c2585d = (C2585D) this.f3047g;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList2.get(size);
                    if (obj instanceof InterfaceC0664F0) {
                        set.remove(obj);
                        ((InterfaceC0664F0) obj).mo1257c();
                    }
                    if (obj instanceof InterfaceC0729k) {
                        if (c2585d == null || !c2585d.m4987c(obj)) {
                            ((InterfaceC0729k) obj).mo1417c();
                        } else {
                            ((InterfaceC0729k) obj).mo1416b();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                InterfaceC0664F0 interfaceC0664F0 = (InterfaceC0664F0) arrayList.get(i4);
                set.remove(interfaceC0664F0);
                interfaceC0664F0.mo1255a();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m1494f(int i4) {
        return (i4 & ((AbstractC1363k) this.f3046f).f4905l) != 0;
    }

    /* JADX INFO: renamed from: g */
    public void m1495g(int i4) {
        C2609r c2609r = (C2609r) this.f3049i;
        ArrayList arrayList = (ArrayList) this.f3046f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i5 = 0;
        ArrayList arrayListM4593v = null;
        int i6 = 0;
        C2609r c2609r2 = null;
        C2609r c2609r3 = null;
        while (i6 < c2609r.f8937b) {
            if (i4 <= c2609r.m5037b(i6)) {
                Object objRemove = arrayList.remove(i6);
                int iM5038c = c2609r.m5038c(i6);
                int iM5038c2 = ((C2609r) this.f3048h).m5038c(i6);
                if (arrayListM4593v == null) {
                    arrayListM4593v = AbstractC2350m.m4593v(objRemove);
                    c2609r3 = new C2609r();
                    c2609r3.m5036a(iM5038c);
                    c2609r2 = new C2609r();
                    c2609r2.m5036a(iM5038c2);
                } else {
                    AbstractC3284h.m5896c(c2609r2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    AbstractC3284h.m5896c(c2609r3, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayListM4593v.add(objRemove);
                    c2609r3.m5036a(iM5038c);
                    c2609r2.m5036a(iM5038c2);
                }
            } else {
                i6++;
            }
        }
        if (arrayListM4593v != null) {
            AbstractC3284h.m5896c(c2609r2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            AbstractC3284h.m5896c(c2609r3, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayListM4593v.size() - 1;
            while (i5 < size) {
                int i7 = i5 + 1;
                int size2 = arrayListM4593v.size();
                for (int i8 = i7; i8 < size2; i8++) {
                    int iM5037b = c2609r3.m5037b(i5);
                    int iM5037b2 = c2609r3.m5037b(i8);
                    if (iM5037b < iM5037b2 || (iM5037b2 == iM5037b && c2609r2.m5037b(i5) < c2609r2.m5037b(i8))) {
                        Object obj = arrayListM4593v.get(i5);
                        arrayListM4593v.set(i5, arrayListM4593v.get(i8));
                        arrayListM4593v.set(i8, obj);
                        int iM5037b3 = c2609r2.m5037b(i5);
                        c2609r2.m5039d(i5, c2609r2.m5037b(i8));
                        c2609r2.m5039d(i8, iM5037b3);
                        int iM5037b4 = c2609r3.m5037b(i5);
                        c2609r3.m5039d(i5, c2609r3.m5037b(i8));
                        c2609r3.m5039d(i8, iM5037b4);
                    }
                }
                i5 = i7;
            }
            ((ArrayList) this.f3044d).addAll(arrayListM4593v);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m1496h(Object obj, int i4, int i5, int i6) {
        m1495g(i4);
        if (i6 < 0 || i6 >= i4) {
            ((ArrayList) this.f3044d).add(obj);
            return;
        }
        ((ArrayList) this.f3046f).add(obj);
        ((C2609r) this.f3048h).m5036a(i5);
        ((C2609r) this.f3049i).m5036a(i6);
    }

    /* JADX INFO: renamed from: i */
    public void m1497i() {
        for (AbstractC1363k abstractC1363k = (AbstractC1363k) this.f3046f; abstractC1363k != null; abstractC1363k = abstractC1363k.f4907n) {
            abstractC1363k.mo2426y0();
            if (abstractC1363k.f4910q) {
                AbstractC2762a0.m5396a(abstractC1363k);
            }
            if (abstractC1363k.f4911r) {
                AbstractC2762a0.m5399d(abstractC1363k);
            }
            abstractC1363k.f4910q = false;
            abstractC1363k.f4911r = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0137 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x018d
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: j */
    public void m1498j(int r32, p044J.C0902d r33, p044J.C0902d r34, p087T.AbstractC1363k r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035H.C0751v.m1498j(int, J.d, J.d, T.k, boolean):void");
    }

    /* JADX INFO: renamed from: k */
    public void m1499k() {
        C2799v c2799v;
        InterfaceC2770e0 interfaceC2770e0;
        C2736A c2736a = (C2736A) this.f3042b;
        AbstractC2760Z abstractC2760Z = (C2793q) this.f3043c;
        for (AbstractC1363k abstractC1363k = ((C2788n0) this.f3045e).f4906m; abstractC1363k != null; abstractC1363k = abstractC1363k.f4906m) {
            InterfaceC2797t interfaceC2797tM5283g = AbstractC2739D.m5283g(abstractC1363k);
            if (interfaceC2797tM5283g != null) {
                AbstractC2760Z abstractC2760Z2 = abstractC1363k.f4909p;
                if (abstractC2760Z2 != null) {
                    c2799v = (C2799v) abstractC2760Z2;
                    InterfaceC2797t interfaceC2797t = c2799v.f9571P;
                    c2799v.m5429b1(interfaceC2797tM5283g);
                    if (interfaceC2797t != abstractC1363k && (interfaceC2770e0 = c2799v.f9490K) != null) {
                        interfaceC2770e0.invalidate();
                    }
                } else {
                    c2799v = new C2799v(c2736a, interfaceC2797tM5283g);
                    abstractC1363k.mo2417B0(c2799v);
                }
                abstractC2760Z.f9493u = c2799v;
                c2799v.f9492t = abstractC2760Z;
                abstractC2760Z = c2799v;
            } else {
                abstractC1363k.mo2417B0(abstractC2760Z);
            }
        }
        C2736A c2736aM5257q = c2736a.m5257q();
        abstractC2760Z.f9493u = c2736aM5257q != null ? (C2793q) c2736aM5257q.f9309C.f3043c : null;
        this.f3044d = abstractC2760Z;
    }

    public String toString() {
        switch (this.f3041a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                AbstractC1363k abstractC1363k = (AbstractC1363k) this.f3046f;
                C2788n0 c2788n0 = (C2788n0) this.f3045e;
                if (abstractC1363k == c2788n0) {
                    sb.append("]");
                } else {
                    while (abstractC1363k != null && abstractC1363k != c2788n0) {
                        sb.append(String.valueOf(abstractC1363k));
                        if (abstractC1363k.f4907n == c2788n0) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            abstractC1363k = abstractC1363k.f4907n;
                        }
                    }
                }
                String string = sb.toString();
                AbstractC3284h.m5897d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C0751v(Set set) {
        this.f3041a = 0;
        this.f3042b = set;
        this.f3043c = new ArrayList();
        this.f3044d = new ArrayList();
        this.f3045e = new ArrayList();
        this.f3046f = new ArrayList();
        this.f3048h = new C2609r();
        this.f3049i = new C2609r();
    }
}
