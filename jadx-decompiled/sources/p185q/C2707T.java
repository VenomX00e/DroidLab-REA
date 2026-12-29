package p185q;

import p190r.C2838P;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.T */
/* JADX INFO: loaded from: classes.dex */
public final class C2707T {

    /* JADX INFO: renamed from: a */
    public final AbstractC3285i f9207a;

    /* JADX INFO: renamed from: b */
    public final C2838P f9208b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2707T(InterfaceC3204c interfaceC3204c, C2838P c2838p) {
        this.f9207a = (AbstractC3285i) interfaceC3204c;
        this.f9208b = c2838p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2707T)) {
            return false;
        }
        C2707T c2707t = (C2707T) obj;
        return this.f9207a.equals(c2707t.f9207a) && this.f9208b.equals(c2707t.f9208b);
    }

    public final int hashCode() {
        return this.f9208b.hashCode() + (this.f9207a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f9207a + ", animationSpec=" + this.f9208b + ')';
    }
}
