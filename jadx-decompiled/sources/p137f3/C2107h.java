package p137f3;

import java.util.List;
import p152i3.C2246m;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2107h extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f7293m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f7294n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2107h(List list, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7294n = list;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2107h c2107h = (C2107h) mo584k((C2519b) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c2107h.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2107h c2107h = new C2107h(this.f7294n, interfaceC2542c);
        c2107h.f7293m = obj;
        return c2107h;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2519b c2519b = (C2519b) this.f7293m;
        AbstractC3457a.m6026U(obj);
        List<String> list = this.f7294n;
        if (list != null) {
            for (String str : list) {
                AbstractC3284h.m5898e(str, "name");
                C2521d c2521d = new C2521d(str);
                c2519b.m4927b();
                c2519b.f8731a.remove(c2521d);
            }
        } else {
            c2519b.m4927b();
            c2519b.f8731a.clear();
        }
        return C2246m.f7694a;
    }
}
