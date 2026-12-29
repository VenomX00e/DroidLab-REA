package p152i3;

import java.io.Serializable;

/* JADX INFO: renamed from: i3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2244k implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Float f7690i;

    /* JADX INFO: renamed from: j */
    public final Float f7691j;

    /* JADX INFO: renamed from: k */
    public final Float f7692k;

    public C2244k(Float f, Float f4, Float f5) {
        this.f7690i = f;
        this.f7691j = f4;
        this.f7692k = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2244k)) {
            return false;
        }
        C2244k c2244k = (C2244k) obj;
        return this.f7690i.equals(c2244k.f7690i) && this.f7691j.equals(c2244k.f7691j) && this.f7692k.equals(c2244k.f7692k);
    }

    public final int hashCode() {
        return this.f7692k.hashCode() + ((this.f7691j.hashCode() + (this.f7690i.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "(" + this.f7690i + ", " + this.f7691j + ", " + this.f7692k + ')';
    }
}
