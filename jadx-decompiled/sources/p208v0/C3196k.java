package p208v0;

import java.io.Serializable;
import p044J.C0902d;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3296t;
import p216w3.C3297u;
import p216w3.InterfaceC3281e;

/* JADX INFO: renamed from: v0.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3196k implements InterfaceC3204c, InterfaceC3281e, Serializable {

    /* JADX INFO: renamed from: i */
    public final C0902d f10906i;

    public C3196k(C0902d c0902d) {
        this.f10906i = c0902d;
    }

    @Override // p216w3.InterfaceC3281e
    /* JADX INFO: renamed from: b */
    public final int mo5131b() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3196k)) {
            return false;
        }
        C3196k c3196k = (C3196k) obj;
        c3196k.getClass();
        return this.f10906i.equals(c3196k.f10906i) && C0902d.class.equals(C0902d.class);
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        this.f10906i.m1675c((C3198m) obj);
        return C2246m.f7694a;
    }

    public final int hashCode() {
        return ((((((((((C0902d.class.hashCode() + (this.f10906i.hashCode() * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    public final String toString() {
        AbstractC3296t.f11165a.getClass();
        return C3297u.m5906a(this);
    }
}
