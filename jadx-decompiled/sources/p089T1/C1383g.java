package p089T1;

import java.util.Collections;
import java.util.HashMap;
import p008B2.C0033a;
import p008B2.InterfaceC0036d;
import p099W1.C1442g;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: T1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1383g implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1383g f4956a = new C1383g();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4957b;

    /* JADX INFO: renamed from: c */
    public static final C3452c f4958c;

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f4957b = new C3452c("startMs", Collections.unmodifiableMap(new HashMap(map)));
        C0033a c0033a2 = new C0033a(2);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC0036d.class, c0033a2);
        f4958c = new C3452c("endMs", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        C1442g c1442g = (C1442g) obj;
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        interfaceC3454e.mo30a(f4957b, c1442g.f5079a);
        interfaceC3454e.mo30a(f4958c, c1442g.f5080b);
    }
}
