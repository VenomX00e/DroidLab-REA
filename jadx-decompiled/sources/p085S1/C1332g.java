package p085S1;

import p225y2.C3452c;
import p225y2.InterfaceC3453d;
import p225y2.InterfaceC3454e;

/* JADX INFO: renamed from: S1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1332g implements InterfaceC3453d {

    /* JADX INFO: renamed from: a */
    public static final C1332g f4826a = new C1332g();

    /* JADX INFO: renamed from: b */
    public static final C3452c f4827b = C3452c.m6005a("networkType");

    /* JADX INFO: renamed from: c */
    public static final C3452c f4828c = C3452c.m6005a("mobileSubtype");

    @Override // p225y2.InterfaceC3450a
    /* JADX INFO: renamed from: a */
    public final void mo11a(Object obj, Object obj2) {
        InterfaceC3454e interfaceC3454e = (InterfaceC3454e) obj2;
        C1339n c1339n = (C1339n) ((AbstractC1347v) obj);
        interfaceC3454e.mo31b(f4827b, c1339n.f4857a);
        interfaceC3454e.mo31b(f4828c, c1339n.f4858b);
    }
}
