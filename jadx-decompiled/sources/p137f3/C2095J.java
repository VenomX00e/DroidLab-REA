package p137f3;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B2.C0039g;
import p024E3.AbstractC0444n;
import p029F3.AbstractC0624y;
import p043I3.AbstractC0860G;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p105Y1.C1485d;
import p106Y2.C1496k;
import p110Z2.InterfaceC1528g;
import p150i1.InterfaceC2201h;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p164l1.C2521d;
import p164l1.C2525h;
import p171m3.C2548i;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.AbstractC2672i;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2095J implements InterfaceC1423b, InterfaceC2105f {

    /* JADX INFO: renamed from: i */
    public Context f7267i;

    /* JADX INFO: renamed from: j */
    public C0039g f7268j;

    /* JADX INFO: renamed from: k */
    public final C1485d f7269k = new C1485d(25);

    /* JADX INFO: renamed from: g */
    public static final Object m4310g(C2095J c2095j, String str, String str2, AbstractC2672i abstractC2672i) {
        C2521d c2521d = new C2521d(str);
        Context context = c2095j.f7267i;
        if (context != null) {
            Object objMo4385i = AbstractC2096K.m4312a(context).mo4385i(new C2525h(new C2109j(c2521d, str2, null), null), abstractC2672i);
            return objMo4385i == EnumC2577a.f8847i ? objMo4385i : C2246m.f7694a;
        }
        AbstractC3284h.m5903j("context");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r13 == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
    
        if (r13 == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        return r6;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c9 -> B:35:0x00cc). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4311h(C2095J c2095j, List list, AbstractC2666c abstractC2666c) {
        C2120u c2120u;
        Set setM4562h0;
        Map linkedHashMap;
        Map map;
        Set set;
        int i4;
        Iterator it;
        C2521d c2521d;
        Context context;
        Object objM4314c;
        if (abstractC2666c instanceof C2120u) {
            c2120u = (C2120u) abstractC2666c;
            int i5 = c2120u.f7344s;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c2120u.f7344s = i5 - Integer.MIN_VALUE;
            } else {
                c2120u = new C2120u(c2095j, abstractC2666c);
            }
        } else {
            c2120u = new C2120u(c2095j, abstractC2666c);
        }
        Object objM1666h = c2120u.f7342q;
        int i6 = c2120u.f7344s;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i6 != 0) {
            if (i6 == 1) {
                linkedHashMap = c2120u.f7338m;
                setM4562h0 = c2120u.f7337l;
                AbstractC3457a.m6026U(objM1666h);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c2120u.f7341p;
                c2521d = c2120u.f7340o;
                it = c2120u.f7339n;
                map = c2120u.f7338m;
                set = c2120u.f7337l;
                AbstractC3457a.m6026U(objM1666h);
            }
            if (AbstractC2096K.m4313b(c2521d.f8736a, objM1666h, set) && (objM4314c = AbstractC2096K.m4314c(objM1666h, c2095j.f7269k)) != null) {
                map.put(c2521d.f8736a, objM4314c);
            }
            if (it.hasNext()) {
                return map;
            }
            c2521d = (C2521d) it.next();
            c2120u.f7337l = set;
            c2120u.f7338m = map;
            c2120u.f7339n = it;
            c2120u.f7340o = c2521d;
            c2120u.f7341p = i4;
            c2120u.f7344s = 2;
            context = c2095j.f7267i;
            if (context == null) {
                AbstractC3284h.m5903j("context");
                throw null;
            }
            objM1666h = AbstractC0860G.m1666h(new C2113n(((InterfaceC2201h) AbstractC2096K.m4312a(context).f8324j).mo4387k(), c2521d, 3), c2120u);
        } else {
            AbstractC3457a.m6026U(objM1666h);
            setM4562h0 = list != null ? AbstractC2349l.m4562h0(list) : null;
            linkedHashMap = new LinkedHashMap();
            c2120u.f7337l = setM4562h0;
            c2120u.f7338m = linkedHashMap;
            c2120u.f7344s = 1;
            Context context2 = c2095j.f7267i;
            if (context2 == null) {
                AbstractC3284h.m5903j("context");
                throw null;
            }
            objM1666h = AbstractC0860G.m1666h(new C1496k(20, ((InterfaceC2201h) AbstractC2096K.m4312a(context2).f8324j).mo4387k()), c2120u);
        }
        Set set2 = (Set) objM1666h;
        if (set2 == null) {
            return linkedHashMap;
        }
        map = linkedHashMap;
        set = setM4562h0;
        i4 = 0;
        it = set2.iterator();
        if (it.hasNext()) {
            return map;
        }
        c2521d = (C2521d) it.next();
        c2120u.f7337l = set;
        c2120u.f7338m = map;
        c2120u.f7339n = it;
        c2120u.f7340o = c2521d;
        c2120u.f7341p = i4;
        c2120u.f7344s = 2;
        context = c2095j.f7267i;
        if (context == null) {
            AbstractC3284h.m5903j("context");
            throw null;
        }
        objM1666h = AbstractC0860G.m1666h(new C2113n(((InterfaceC2201h) AbstractC2096K.m4312a(context).f8324j).mo4387k(), c2521d, 3), c2120u);
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: a */
    public final Boolean mo103a(String str, C2106g c2106g) throws Throwable {
        C3295s c3295s = new C3295s();
        AbstractC0624y.m1218u(C2548i.f8781i, new C2114o(str, this, c3295s, null));
        return (Boolean) c3295s.f11164i;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: b */
    public final void mo104b(String str, String str2, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2091F(this, str, str2, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: c */
    public final String mo105c(String str, C2106g c2106g) throws Throwable {
        C3295s c3295s = new C3295s();
        AbstractC0624y.m1218u(C2548i.f8781i, new C2122w(str, this, c3295s, null));
        return (String) c3295s.f11164i;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: d */
    public final void mo106d(String str, double d3, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2090E(str, this, d3, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: e */
    public final Long mo107e(String str, C2106g c2106g) throws Throwable {
        C3295s c3295s = new C3295s();
        AbstractC0624y.m1218u(C2548i.f8781i, new C2118s(str, this, c3295s, null));
        return (Long) c3295s.f11164i;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: f */
    public final C2099N mo108f(String str, C2106g c2106g) throws Throwable {
        String strMo105c = mo105c(str, c2106g);
        if (strMo105c == null) {
            return null;
        }
        if (AbstractC0444n.m1036d0(strMo105c, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false)) {
            return new C2099N(strMo105c, EnumC2097L.f7274l);
        }
        return AbstractC0444n.m1036d0(strMo105c, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) ? new C2099N(null, EnumC2097L.f7273k) : new C2099N(null, EnumC2097L.f7275m);
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: i */
    public final void mo111i(String str, long j4, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2093H(str, this, j4, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: k */
    public final void mo112k(List list, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2108i(this, list, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: l */
    public final List mo113l(List list, C2106g c2106g) {
        return AbstractC2349l.m4560f0(((Map) AbstractC0624y.m1218u(C2548i.f8781i, new C2119t(this, list, null))).keySet());
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: m */
    public final void mo114m(String str, boolean z4, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2087B(str, this, z4, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: n */
    public final Double mo115n(String str, C2106g c2106g) throws Throwable {
        C3295s c3295s = new C3295s();
        AbstractC0624y.m1218u(C2548i.f8781i, new C2116q(str, this, c3295s, null));
        return (Double) c3295s.f11164i;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: o */
    public final void mo116o(String str, String str2, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2094I(this, str, str2, null));
    }

    @Override // p096V2.InterfaceC1423b
    public final void onAttachedToEngine(C1422a c1422a) {
        AbstractC3284h.m5898e(c1422a, "binding");
        InterfaceC1528g interfaceC1528g = c1422a.f5051c;
        AbstractC3284h.m5897d(interfaceC1528g, "getBinaryMessenger(...)");
        Context context = c1422a.f5049a;
        AbstractC3284h.m5897d(context, "getApplicationContext(...)");
        this.f7267i = context;
        try {
            InterfaceC2105f.f7290g.getClass();
            C2104e.m4320b(interfaceC1528g, this, "data_store");
            this.f7268j = new C0039g(interfaceC1528g, context, this.f7269k);
        } catch (Exception e2) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e2);
        }
        new C2100a().onAttachedToEngine(c1422a);
    }

    @Override // p096V2.InterfaceC1423b
    public final void onDetachedFromEngine(C1422a c1422a) {
        AbstractC3284h.m5898e(c1422a, "binding");
        InterfaceC1528g interfaceC1528g = c1422a.f5051c;
        AbstractC3284h.m5897d(interfaceC1528g, "getBinaryMessenger(...)");
        InterfaceC2105f.f7290g.getClass();
        C2104e.m4320b(interfaceC1528g, null, "data_store");
        C0039g c0039g = this.f7268j;
        if (c0039g != null) {
            C2104e.m4320b((InterfaceC1528g) c0039g.f98j, null, "shared_preferences");
        }
        this.f7268j = null;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: p */
    public final Map mo117p(List list, C2106g c2106g) {
        return (Map) AbstractC0624y.m1218u(C2548i.f8781i, new C2110k(this, list, null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: r */
    public final void mo118r(String str, List list, C2106g c2106g) throws Throwable {
        AbstractC0624y.m1218u(C2548i.f8781i, new C2088C(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f7269k.m2647g(list)), null));
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: s */
    public final ArrayList mo119s(String str, C2106g c2106g) throws Throwable {
        List list;
        String strMo105c = mo105c(str, c2106g);
        if (strMo105c == null || AbstractC0444n.m1036d0(strMo105c, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) || !AbstractC0444n.m1036d0(strMo105c, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) || (list = (List) AbstractC2096K.m4314c(strMo105c, this.f7269k)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
