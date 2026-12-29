package p185q;

import p045J0.C0913i;
import p190r.C2852c;

/* JADX INFO: renamed from: q.N */
/* JADX INFO: loaded from: classes.dex */
public final class C2702N {

    /* JADX INFO: renamed from: a */
    public final C2852c f9190a;

    /* JADX INFO: renamed from: b */
    public long f9191b;

    public C2702N(C2852c c2852c, long j4) {
        this.f9190a = c2852c;
        this.f9191b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2702N)) {
            return false;
        }
        C2702N c2702n = (C2702N) obj;
        return this.f9190a.equals(c2702n.f9190a) && C0913i.m1718a(this.f9191b, c2702n.f9191b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9191b) + (this.f9190a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f9190a + ", startSize=" + ((Object) C0913i.m1719b(this.f9191b)) + ')';
    }
}
