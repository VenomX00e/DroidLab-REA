package p089T1;

import java.util.Collections;
import java.util.HashMap;
import p008B2.C0033a;
import p008B2.InterfaceC0036d;
import p099W1.C1436a;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: T1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1377a implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1377a f4939a = new C1377a();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4940b;

    /* JADX INFO: renamed from: c */
    public static final C3452c f4941c;

    /* JADX INFO: renamed from: d */
    public static final C3452c f4942d;

    /* JADX INFO: renamed from: e */
    public static final C3452c f4943e;

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f4940b = new C3452c("window", Collections.unmodifiableMap(new HashMap(map)));
        C0033a c0033a2 = new C0033a(2);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC0036d.class, c0033a2);
        f4941c = new C3452c("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        C0033a c0033a3 = new C0033a(3);
        HashMap map3 = new HashMap();
        map3.put(InterfaceC0036d.class, c0033a3);
        f4942d = new C3452c("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        C0033a c0033a4 = new C0033a(4);
        HashMap map4 = new HashMap();
        map4.put(InterfaceC0036d.class, c0033a4);
        f4943e = new C3452c("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        C1436a c1436a = (C1436a) obj;
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        interfaceC3454e.mo31b(f4940b, c1436a.f5058a);
        interfaceC3454e.mo31b(f4941c, c1436a.f5059b);
        interfaceC3454e.mo31b(f4942d, c1436a.f5060c);
        interfaceC3454e.mo31b(f4943e, c1436a.f5061d);
    }
}
