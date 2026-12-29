package p085S1;

/* JADX INFO: renamed from: S1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1339n extends AbstractC1347v {

    /* JADX INFO: renamed from: a */
    public final EnumC1346u f4857a;

    /* JADX INFO: renamed from: b */
    public final EnumC1345t f4858b;

    public C1339n(EnumC1346u enumC1346u, EnumC1345t enumC1345t) {
        this.f4857a = enumC1346u;
        this.f4858b = enumC1345t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1347v) {
            AbstractC1347v abstractC1347v = (AbstractC1347v) obj;
            EnumC1346u enumC1346u = this.f4857a;
            if (enumC1346u != null ? enumC1346u.equals(((C1339n) abstractC1347v).f4857a) : ((C1339n) abstractC1347v).f4857a == null) {
                EnumC1345t enumC1345t = this.f4858b;
                if (enumC1345t != null ? enumC1345t.equals(((C1339n) abstractC1347v).f4858b) : ((C1339n) abstractC1347v).f4858b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC1346u enumC1346u = this.f4857a;
        int iHashCode = ((enumC1346u == null ? 0 : enumC1346u.hashCode()) ^ 1000003) * 1000003;
        EnumC1345t enumC1345t = this.f4858b;
        return (enumC1345t != null ? enumC1345t.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f4857a + ", mobileSubtype=" + this.f4858b + "}";
    }
}
