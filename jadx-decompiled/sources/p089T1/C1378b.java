package p089T1;

import java.util.Collections;
import java.util.HashMap;
import p008B2.C0033a;
import p008B2.InterfaceC0036d;
import p099W1.C1437b;
import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: T1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1378b implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1378b f4944a = new C1378b();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4945b;

    static {
        C0033a c0033a = new C0033a(1);
        HashMap map = new HashMap();
        map.put(InterfaceC0036d.class, c0033a);
        f4945b = new C3452c("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        ((InterfaceC3454e) obj2).mo31b(f4945b, ((C1437b) obj).f5062a);
    }
}
