package p077Q1;

import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: Q1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1265b {

    /* JADX INFO: renamed from: a */
    public final String f4597a;

    public C1265b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f4597a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1265b)) {
            return false;
        }
        return this.f4597a.equals(((C1265b) obj).f4597a);
    }

    public final int hashCode() {
        return this.f4597a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC1489d.m2667q(new StringBuilder("Encoding{name=\""), this.f4597a, "\"}");
    }
}
