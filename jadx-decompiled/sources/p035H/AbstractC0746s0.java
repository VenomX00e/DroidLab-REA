package p035H;

import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0746s0 {

    /* JADX INFO: renamed from: a */
    public final C0698X f3030a;

    public AbstractC0746s0(InterfaceC3202a interfaceC3202a) {
        this.f3030a = new C0698X(interfaceC3202a);
    }

    /* JADX INFO: renamed from: a */
    public abstract C0748t0 mo1258a(Object obj);

    /* JADX INFO: renamed from: b */
    public InterfaceC0715d1 mo1259b() {
        return this.f3030a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0715d1 m1487c(C0748t0 c0748t0, InterfaceC0715d1 interfaceC0715d1) {
        InterfaceC0715d1 interfaceC0715d2;
        Object obj;
        Object obj2 = null;
        if (!(interfaceC0715d1 instanceof C0677M)) {
            if (interfaceC0715d1 instanceof C0712c1) {
                boolean z4 = c0748t0.f3032b;
                Object obj3 = c0748t0.f3035e;
                if ((z4 || obj3 != null) && !c0748t0.f3034d) {
                    if (z4) {
                        obj3 = null;
                    } else if (obj3 == null) {
                        C0713d.m1402v("Unexpected form of a provided value");
                        throw null;
                    }
                    C0712c1 c0712c1 = (C0712c1) interfaceC0715d1;
                    boolean zM5894a = AbstractC3284h.m5894a(obj3, c0712c1.f2925a);
                    interfaceC0715d2 = c0712c1;
                    if (!zM5894a) {
                    }
                }
            } else if (interfaceC0715d1 instanceof C0657C) {
                c0748t0.getClass();
                ((C0657C) interfaceC0715d1).getClass();
            }
            interfaceC0715d2 = null;
        } else if (c0748t0.f3034d) {
            C0677M c0677m = (C0677M) interfaceC0715d1;
            C0732l0 c0732l0 = c0677m.f2825a;
            if (c0748t0.f3032b) {
                obj = null;
            } else {
                obj = c0748t0.f3035e;
                if (obj == null) {
                    C0713d.m1402v("Unexpected form of a provided value");
                    throw null;
                }
            }
            c0732l0.setValue(obj);
            interfaceC0715d2 = c0677m;
        } else {
            interfaceC0715d2 = null;
        }
        if (interfaceC0715d2 != null) {
            return interfaceC0715d2;
        }
        boolean z5 = c0748t0.f3034d;
        Object obj4 = c0748t0.f3035e;
        if (z5) {
            InterfaceC0687R0 interfaceC0687R0 = c0748t0.f3033c;
            if (interfaceC0687R0 == null) {
                interfaceC0687R0 = C0702Z.f2914n;
            }
            return new C0677M(C0713d.m1369G(obj4, interfaceC0687R0));
        }
        if (!c0748t0.f3032b) {
            if (obj4 == null) {
                C0713d.m1402v("Unexpected form of a provided value");
                throw null;
            }
            obj2 = obj4;
        }
        return new C0712c1(obj2);
    }
}
