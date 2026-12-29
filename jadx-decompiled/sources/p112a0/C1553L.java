package p112a0;

import p011C0.C0058e;
import p035H.C0721g;
import p087T.AbstractC1363k;
import p156j3.C2358u;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p186q0.AbstractC2747L;
import p186q0.InterfaceC2797t;
import p195s.AbstractC3030Y;

/* JADX INFO: renamed from: a0.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1553L extends AbstractC1363k implements InterfaceC2797t {

    /* JADX INFO: renamed from: A */
    public InterfaceC1552K f5361A;

    /* JADX INFO: renamed from: B */
    public boolean f5362B;

    /* JADX INFO: renamed from: C */
    public long f5363C;

    /* JADX INFO: renamed from: D */
    public long f5364D;

    /* JADX INFO: renamed from: E */
    public C0058e f5365E;

    /* JADX INFO: renamed from: v */
    public float f5366v;

    /* JADX INFO: renamed from: w */
    public float f5367w;

    /* JADX INFO: renamed from: x */
    public float f5368x;

    /* JADX INFO: renamed from: y */
    public float f5369y;

    /* JADX INFO: renamed from: z */
    public long f5370z;

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: r0 */
    public final boolean mo2419r0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f5366v);
        sb.append(", scaleY=");
        sb.append(this.f5367w);
        sb.append(", alpha = ");
        sb.append(this.f5368x);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=0.0, rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb.append(this.f5369y);
        sb.append(", transformOrigin=");
        sb.append((Object) C1555N.m2868d(this.f5370z));
        sb.append(", shape=");
        sb.append(this.f5361A);
        sb.append(", clip=");
        sb.append(this.f5362B);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC3030Y.m5731b(this.f5363C, sb, ", spotShadowColor=");
        sb.append((Object) C1574r.m2993i(this.f5364D));
        sb.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb.toString();
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
        return abstractC2747L.mo5110p0(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j, C2358u.f8137i, new C0721g(abstractC2624GMo5123d, 6, this));
    }
}
