package p089T1;

import java.util.Collections;
import java.util.HashMap;
import p008B2.C0033a;
import p008B2.InterfaceC0036d;
import p099W1.C1439d;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: T1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1379c implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1379c f4946a = new C1379c();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4947b;

    /* JADX INFO: renamed from: c */
    public static final C3452c f4948c;

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f4947b = new C3452c("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        C0033a c0033a2 = new C0033a(3);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC0036d.class, c0033a2);
        f4948c = new C3452c("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        C1439d c1439d = (C1439d) obj;
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        interfaceC3454e.mo30a(f4947b, c1439d.f5072a);
        interfaceC3454e.mo31b(f4948c, c1439d.f5073b);
    }
}
