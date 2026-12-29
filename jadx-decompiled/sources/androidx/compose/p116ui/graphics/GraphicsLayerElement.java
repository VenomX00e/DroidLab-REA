package androidx.compose.p116ui.graphics;

import p011C0.C0058e;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p112a0.C1553L;
import p112a0.C1555N;
import p112a0.C1574r;
import p112a0.InterfaceC1552K;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p186q0.AbstractC2760Z;
import p195s.AbstractC3030Y;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final float f5821a;

    /* JADX INFO: renamed from: b */
    public final float f5822b;

    /* JADX INFO: renamed from: c */
    public final float f5823c;

    /* JADX INFO: renamed from: d */
    public final long f5824d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1552K f5825e;

    /* JADX INFO: renamed from: f */
    public final boolean f5826f;

    /* JADX INFO: renamed from: g */
    public final long f5827g;

    /* JADX INFO: renamed from: h */
    public final long f5828h;

    public GraphicsLayerElement(float f, float f4, float f5, long j4, InterfaceC1552K interfaceC1552K, boolean z4, long j5, long j6) {
        this.f5821a = f;
        this.f5822b = f4;
        this.f5823c = f5;
        this.f5824d = j4;
        this.f5825e = interfaceC1552K;
        this.f5826f = z4;
        this.f5827g = j5;
        this.f5828h = j6;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C1553L c1553l = new C1553L();
        c1553l.f5366v = this.f5821a;
        c1553l.f5367w = this.f5822b;
        c1553l.f5368x = this.f5823c;
        c1553l.f5369y = 8.0f;
        c1553l.f5370z = this.f5824d;
        c1553l.f5361A = this.f5825e;
        c1553l.f5362B = this.f5826f;
        c1553l.f5363C = this.f5827g;
        c1553l.f5364D = this.f5828h;
        c1553l.f5365E = new C0058e(10, c1553l);
        return c1553l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f5821a, graphicsLayerElement.f5821a) == 0 && Float.compare(this.f5822b, graphicsLayerElement.f5822b) == 0 && Float.compare(this.f5823c, graphicsLayerElement.f5823c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(8.0f, 8.0f) == 0 && C1555N.m2865a(this.f5824d, graphicsLayerElement.f5824d) && AbstractC3284h.m5894a(this.f5825e, graphicsLayerElement.f5825e) && this.f5826f == graphicsLayerElement.f5826f && C1574r.m2987c(this.f5827g, graphicsLayerElement.f5827g) && C1574r.m2987c(this.f5828h, graphicsLayerElement.f5828h);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C1553L c1553l = (C1553L) abstractC1363k;
        c1553l.f5366v = this.f5821a;
        c1553l.f5367w = this.f5822b;
        c1553l.f5368x = this.f5823c;
        c1553l.f5369y = 8.0f;
        c1553l.f5370z = this.f5824d;
        c1553l.f5361A = this.f5825e;
        c1553l.f5362B = this.f5826f;
        c1553l.f5363C = this.f5827g;
        c1553l.f5364D = this.f5828h;
        AbstractC2760Z abstractC2760Z = AbstractC2739D.m5294r(c1553l, 2).f9492t;
        if (abstractC2760Z != null) {
            abstractC2760Z.m5388Z0(c1553l.f5365E, true);
        }
    }

    public final int hashCode() {
        int iM2658h = AbstractC1489d.m2658h(8.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(0.0f, AbstractC1489d.m2658h(this.f5823c, AbstractC1489d.m2658h(this.f5822b, Float.hashCode(this.f5821a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i4 = C1555N.f5373c;
        int iM2662l = AbstractC1489d.m2662l((this.f5825e.hashCode() + AbstractC1489d.m2663m(this.f5824d, iM2658h, 31)) * 31, 961, this.f5826f);
        int i5 = C1574r.f5404h;
        return Integer.hashCode(0) + AbstractC1489d.m2663m(this.f5828h, AbstractC1489d.m2663m(this.f5827g, iM2662l, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f5821a);
        sb.append(", scaleY=");
        sb.append(this.f5822b);
        sb.append(", alpha=");
        sb.append(this.f5823c);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=0.0, rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        sb.append((Object) C1555N.m2868d(this.f5824d));
        sb.append(", shape=");
        sb.append(this.f5825e);
        sb.append(", clip=");
        sb.append(this.f5826f);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC3030Y.m5731b(this.f5827g, sb, ", spotShadowColor=");
        sb.append((Object) C1574r.m2993i(this.f5828h));
        sb.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb.toString();
    }
}
