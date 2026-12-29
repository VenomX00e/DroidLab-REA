package p112a0;

import p080R0.AbstractC1312d;
import p107Z.C1507d;
import p107Z.C1508e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1544C extends AbstractC1545D {

    /* JADX INFO: renamed from: a */
    public final C1508e f5335a;

    /* JADX INFO: renamed from: b */
    public final C1565i f5336b;

    public C1544C(C1508e c1508e) {
        C1565i c1565iM2964d;
        this.f5335a = c1508e;
        if (AbstractC1312d.m2392y(c1508e)) {
            c1565iM2964d = null;
        } else {
            c1565iM2964d = AbstractC1570n.m2964d();
            InterfaceC1546E.m2856b(c1565iM2964d, c1508e);
        }
        this.f5336b = c1565iM2964d;
    }

    @Override // p112a0.AbstractC1545D
    /* JADX INFO: renamed from: a */
    public final C1507d mo2854a() {
        C1508e c1508e = this.f5335a;
        return new C1507d(c1508e.f5260a, c1508e.f5261b, c1508e.f5262c, c1508e.f5263d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1544C) {
            return AbstractC3284h.m5894a(this.f5335a, ((C1544C) obj).f5335a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5335a.hashCode();
    }
}
