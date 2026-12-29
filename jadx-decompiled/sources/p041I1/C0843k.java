package p041I1;

import java.util.List;
import p156j3.AbstractC2349l;

/* JADX INFO: renamed from: I1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0843k {

    /* JADX INFO: renamed from: a */
    public final Object f3284a;

    public C0843k(List list) {
        this.f3284a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0843k.class.equals(obj.getClass())) {
            return false;
        }
        return this.f3284a.equals(((C0843k) obj).f3284a);
    }

    public final int hashCode() {
        return this.f3284a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final String toString() {
        return AbstractC2349l.m4551W(this.f3284a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
