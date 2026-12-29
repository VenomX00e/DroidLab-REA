package p112a0;

import p107Z.C1507d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: a0.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1543B extends AbstractC1545D {

    /* JADX INFO: renamed from: a */
    public final C1507d f5334a;

    public C1543B(C1507d c1507d) {
        this.f5334a = c1507d;
    }

    @Override // p112a0.AbstractC1545D
    /* JADX INFO: renamed from: a */
    public final C1507d mo2854a() {
        return this.f5334a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1543B) {
            return AbstractC3284h.m5894a(this.f5334a, ((C1543B) obj).f5334a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5334a.hashCode();
    }
}
