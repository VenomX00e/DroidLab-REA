package p085S1;

import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: S1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1331f implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1331f f4818a = new C1331f();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4819b = C3452c.m6005a("requestTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C3452c f4820c = C3452c.m6005a("requestUptimeMs");

    /* JADX INFO: renamed from: d */
    public static final C3452c f4821d = C3452c.m6005a("clientInfo");

    /* JADX INFO: renamed from: e */
    public static final C3452c f4822e = C3452c.m6005a("logSource");

    /* JADX INFO: renamed from: f */
    public static final C3452c f4823f = C3452c.m6005a("logSourceName");

    /* JADX INFO: renamed from: g */
    public static final C3452c f4824g = C3452c.m6005a("logEvent");

    /* JADX INFO: renamed from: h */
    public static final C3452c f4825h = C3452c.m6005a("qosTier");

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        C1337l c1337l = (C1337l) ((AbstractC1344s) obj);
        interfaceC3454e.mo30a(f4819b, c1337l.f4850a);
        interfaceC3454e.mo30a(f4820c, c1337l.f4851b);
        interfaceC3454e.mo31b(f4821d, c1337l.f4852c);
        interfaceC3454e.mo31b(f4822e, c1337l.f4853d);
        interfaceC3454e.mo31b(f4823f, c1337l.f4854e);
        interfaceC3454e.mo31b(f4824g, c1337l.f4855f);
        interfaceC3454e.mo31b(f4825h, EnumC1348w.f4865i);
    }
}
