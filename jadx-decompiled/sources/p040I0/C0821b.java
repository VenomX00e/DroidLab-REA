package p040I0;

import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0821b implements InterfaceC0829j {

    /* JADX INFO: renamed from: a */
    public final AbstractC1550I f3230a;

    /* JADX INFO: renamed from: b */
    public final float f3231b;

    public C0821b(AbstractC1550I abstractC1550I, float f) {
        this.f3230a = abstractC1550I;
        this.f3231b = f;
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: a */
    public final float mo1614a() {
        return this.f3231b;
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: b */
    public final long mo1615b() {
        int i4 = C1574r.f5404h;
        return C1574r.f5403g;
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: c */
    public final AbstractC1570n mo1616c() {
        return this.f3230a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0821b)) {
            return false;
        }
        C0821b c0821b = (C0821b) obj;
        return AbstractC3284h.m5894a(this.f3230a, c0821b.f3230a) && Float.compare(this.f3231b, c0821b.f3231b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3231b) + (this.f3230a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.f3230a + ", alpha=" + this.f3231b + ')';
    }
}
