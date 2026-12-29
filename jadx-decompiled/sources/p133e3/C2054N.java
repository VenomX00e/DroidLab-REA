package p133e3;

import p152i3.C2241h;
import p152i3.C2242i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: e3.N */
/* JADX INFO: loaded from: classes.dex */
public final class C2054N {

    /* JADX INFO: renamed from: a */
    public final Object f7121a;

    /* JADX INFO: renamed from: b */
    public final Object f7122b;

    /* JADX INFO: renamed from: c */
    public final Throwable f7123c;

    public C2054N(Object obj) {
        this.f7121a = obj;
        this.f7122b = obj instanceof C2241h ? null : obj;
        this.f7123c = C2242i.m4403a(obj);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4296a(Object obj, Object obj2) {
        AbstractC3284h.m5898e(obj2, "callback");
        AbstractC3298v.m5910d(1, obj2);
        ((InterfaceC3204c) obj2).mo64h(new C2242i(obj));
    }
}
