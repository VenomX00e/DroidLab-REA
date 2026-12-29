package p035H;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0720f0 {

    /* JADX INFO: renamed from: a */
    public final String f2937a;

    public C0720f0(String str) {
        this.f2937a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0720f0) && AbstractC3284h.m5894a(this.f2937a, ((C0720f0) obj).f2937a);
    }

    public final int hashCode() {
        return this.f2937a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f2937a + ')';
    }
}
