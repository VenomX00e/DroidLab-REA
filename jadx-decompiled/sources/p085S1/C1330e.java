package p085S1;

import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: S1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1330e implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1330e f4810a = new C1330e();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4811b = C3452c.m6005a("eventTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C3452c f4812c = C3452c.m6005a("eventCode");

    /* JADX INFO: renamed from: d */
    public static final C3452c f4813d = C3452c.m6005a("eventUptimeMs");

    /* JADX INFO: renamed from: e */
    public static final C3452c f4814e = C3452c.m6005a("sourceExtension");

    /* JADX INFO: renamed from: f */
    public static final C3452c f4815f = C3452c.m6005a("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: g */
    public static final C3452c f4816g = C3452c.m6005a("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: h */
    public static final C3452c f4817h = C3452c.m6005a("networkConnectionInfo");

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        C1336k c1336k = (C1336k) ((AbstractC1343r) obj);
        interfaceC3454e.mo30a(f4811b, c1336k.f4843a);
        interfaceC3454e.mo31b(f4812c, c1336k.f4844b);
        interfaceC3454e.mo30a(f4813d, c1336k.f4845c);
        interfaceC3454e.mo31b(f4814e, c1336k.f4846d);
        interfaceC3454e.mo31b(f4815f, c1336k.f4847e);
        interfaceC3454e.mo30a(f4816g, c1336k.f4848f);
        interfaceC3454e.mo31b(f4817h, c1336k.f4849g);
    }
}
