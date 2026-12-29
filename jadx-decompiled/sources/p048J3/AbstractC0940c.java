package p048J3;

import p034G3.C0651d;
import p038H3.EnumC0768a;
import p043I3.InterfaceC0879g;
import p053K3.AbstractC0981a;
import p053K3.C1000t;
import p156j3.AbstractC2350m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: J3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0940c {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2542c[] f3659a = new InterfaceC2542c[0];

    /* JADX INFO: renamed from: b */
    public static final C1000t f3660b = new C1000t(0, "NULL");

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC0879g m1759a(InterfaceC0954q interfaceC0954q, C0651d c0651d, int i4, EnumC0768a enumC0768a, int i5) {
        InterfaceC2547h interfaceC2547h = c0651d;
        if ((i5 & 1) != 0) {
            interfaceC2547h = C2548i.f8781i;
        }
        if ((i5 & 2) != 0) {
            i4 = -3;
        }
        if ((i5 & 4) != 0) {
            enumC0768a = EnumC0768a.f3119i;
        }
        return interfaceC0954q.mo1642j(interfaceC2547h, i4, enumC0768a);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m1760b(InterfaceC2547h interfaceC2547h, Object obj, Object obj2, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        Object objMo63f;
        Object objM1791l = AbstractC0981a.m1791l(interfaceC2547h, obj2);
        try {
            C0961x c0961x = new C0961x(interfaceC2542c, interfaceC2547h);
            if (interfaceC3206e == null) {
                objMo63f = AbstractC2350m.m4570H(interfaceC3206e, obj, c0961x);
            } else {
                AbstractC3298v.m5910d(2, interfaceC3206e);
                objMo63f = interfaceC3206e.mo63f(obj, c0961x);
            }
            AbstractC0981a.m1786g(interfaceC2547h, objM1791l);
            if (objMo63f == EnumC2577a.f8847i) {
                AbstractC3284h.m5898e(interfaceC2542c, "frame");
            }
            return objMo63f;
        } catch (Throwable th) {
            AbstractC0981a.m1786g(interfaceC2547h, objM1791l);
            throw th;
        }
    }
}
