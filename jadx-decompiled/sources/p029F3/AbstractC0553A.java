package p029F3;

import p034G3.C0651d;
import p053K3.AbstractC0994n;
import p053K3.AbstractC1001u;
import p061M3.C1090e;

/* JADX INFO: renamed from: F3.A */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0553A {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0554B f2512a;

    static {
        String property;
        InterfaceC0554B interfaceC0554B;
        int i4 = AbstractC1001u.f3807a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C1090e c1090e = AbstractC0557E.f2515a;
            C0651d c0651d = AbstractC0994n.f3799a;
            C0651d c0651d2 = c0651d.f2716n;
            interfaceC0554B = c0651d;
            if (c0651d == null) {
                interfaceC0554B = RunnableC0625z.f2610r;
            }
        } else {
            interfaceC0554B = RunnableC0625z.f2610r;
        }
        f2512a = interfaceC0554B;
    }
}
