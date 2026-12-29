package p089T1;

import java.util.Collections;
import java.util.HashMap;
import p008B2.C0033a;
import p008B2.InterfaceC0036d;
import p099W1.C1440e;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: T1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1380d implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1380d f4949a = new C1380d();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4950b;

    /* JADX INFO: renamed from: c */
    public static final C3452c f4951c;

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f4950b = new C3452c("logSource", Collections.unmodifiableMap(new HashMap(map)));
        C0033a c0033a2 = new C0033a(2);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC0036d.class, c0033a2);
        f4951c = new C3452c("logEventDropped", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        C1440e c1440e = (C1440e) obj;
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        interfaceC3454e.mo31b(f4950b, c1440e.f5075a);
        interfaceC3454e.mo31b(f4951c, c1440e.f5076b);
    }
}
