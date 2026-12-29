package androidx.compose.p116ui.draw;

import p087T.AbstractC1363k;
import p087T.C1356d;
import p101X.C1451g;
import p106Y2.AbstractC1489d;
import p107Z.C1509f;
import p134f0.C2081a;
import p177o0.C2618A;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C2081a f5807a;

    /* JADX INFO: renamed from: b */
    public final C1356d f5808b;

    /* JADX INFO: renamed from: c */
    public final C2618A f5809c;

    public PainterElement(C2081a c2081a, C1356d c1356d, C2618A c2618a) {
        this.f5807a = c2081a;
        this.f5808b = c1356d;
        this.f5809c = c2618a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C1451g c1451g = new C1451g();
        c1451g.f5089v = this.f5807a;
        c1451g.f5090w = true;
        c1451g.f5091x = this.f5808b;
        c1451g.f5092y = this.f5809c;
        c1451g.f5093z = 1.0f;
        return c1451g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return AbstractC3284h.m5894a(this.f5807a, painterElement.f5807a) && AbstractC3284h.m5894a(this.f5808b, painterElement.f5808b) && AbstractC3284h.m5894a(this.f5809c, painterElement.f5809c) && Float.compare(1.0f, 1.0f) == 0;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C1451g c1451g = (C1451g) abstractC1363k;
        boolean z4 = c1451g.f5090w;
        C2081a c2081a = this.f5807a;
        boolean z5 = (z4 && C1509f.m2736a(AbstractC3457a.m6027V(c1451g.f5089v.f7217e), AbstractC3457a.m6027V(c2081a.f7217e))) ? false : true;
        c1451g.f5089v = c2081a;
        c1451g.f5090w = true;
        c1451g.f5091x = this.f5808b;
        c1451g.f5092y = this.f5809c;
        c1451g.f5093z = 1.0f;
        if (z5) {
            AbstractC2739D.m5290n(c1451g);
        }
        AbstractC2739D.m5289m(c1451g);
    }

    public final int hashCode() {
        return AbstractC1489d.m2658h(1.0f, (this.f5809c.hashCode() + ((this.f5808b.hashCode() + AbstractC1489d.m2662l(this.f5807a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f5807a + ", sizeToIntrinsics=true, alignment=" + this.f5808b + ", contentScale=" + this.f5809c + ", alpha=1.0, colorFilter=null)";
    }
}
