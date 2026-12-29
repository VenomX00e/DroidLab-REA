package p085S1;

/* JADX INFO: renamed from: S1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1335j extends AbstractC1342q {

    /* JADX INFO: renamed from: a */
    public final C1333h f4842a;

    public C1335j(C1333h c1333h) {
        this.f4842a = c1333h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1342q)) {
            return false;
        }
        AbstractC1342q abstractC1342q = (AbstractC1342q) obj;
        ((C1335j) abstractC1342q).getClass();
        Object obj2 = EnumC1341p.f4859i;
        if (obj2.equals(obj2)) {
            return this.f4842a.equals(((C1335j) abstractC1342q).f4842a);
        }
        return false;
    }

    public final int hashCode() {
        return ((EnumC1341p.f4859i.hashCode() ^ 1000003) * 1000003) ^ this.f4842a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + EnumC1341p.f4859i + ", androidClientInfo=" + this.f4842a + "}";
    }
}
