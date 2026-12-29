package p127d0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import p008B2.C0039g;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p107Z.C1506c;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1570n;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p113a1.AbstractC1598P;
import p123c0.C1848b;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: d0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2008g implements InterfaceC2005d {

    /* JADX INFO: renamed from: b */
    public final C1572p f6955b;

    /* JADX INFO: renamed from: c */
    public final C1848b f6956c;

    /* JADX INFO: renamed from: d */
    public final RenderNode f6957d;

    /* JADX INFO: renamed from: e */
    public long f6958e;

    /* JADX INFO: renamed from: f */
    public Matrix f6959f;

    /* JADX INFO: renamed from: g */
    public boolean f6960g;

    /* JADX INFO: renamed from: h */
    public float f6961h;

    /* JADX INFO: renamed from: i */
    public final int f6962i;

    /* JADX INFO: renamed from: j */
    public float f6963j;

    /* JADX INFO: renamed from: k */
    public float f6964k;

    /* JADX INFO: renamed from: l */
    public long f6965l;

    /* JADX INFO: renamed from: m */
    public long f6966m;

    /* JADX INFO: renamed from: n */
    public float f6967n;

    /* JADX INFO: renamed from: o */
    public float f6968o;

    /* JADX INFO: renamed from: p */
    public boolean f6969p;

    /* JADX INFO: renamed from: q */
    public boolean f6970q;

    /* JADX INFO: renamed from: r */
    public boolean f6971r;

    /* JADX INFO: renamed from: s */
    public int f6972s;

    public C2008g() {
        C1572p c1572p = new C1572p();
        C1848b c1848b = new C1848b();
        this.f6955b = c1572p;
        this.f6956c = c1848b;
        RenderNode renderNodeM3040b = AbstractC1598P.m3040b();
        this.f6957d = renderNodeM3040b;
        this.f6958e = 0L;
        renderNodeM3040b.setClipToBounds(false);
        m4250M(renderNodeM3040b, 0);
        this.f6961h = 1.0f;
        this.f6962i = 3;
        this.f6963j = 1.0f;
        this.f6964k = 1.0f;
        long j4 = C1574r.f5398b;
        this.f6965l = j4;
        this.f6966m = j4;
        this.f6968o = 8.0f;
        this.f6972s = 0;
    }

    /* JADX INFO: renamed from: M */
    public static void m4250M(RenderNode renderNode, int i4) {
        if (i4 == 1) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (i4 == 2) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: A */
    public final void mo4181A(long j4) {
        this.f6966m = j4;
        this.f6957d.setSpotShadowColor(AbstractC1570n.m2977r(j4));
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: B */
    public final Matrix mo4182B() {
        Matrix matrix = this.f6959f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f6959f = matrix;
        }
        this.f6957d.getMatrix(matrix);
        return matrix;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: C */
    public final float mo4183C() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: D */
    public final void mo4184D(InterfaceC0906b interfaceC0906b, EnumC0914j enumC0914j, C2003b c2003b, InterfaceC3204c interfaceC3204c) {
        C1848b c1848b = this.f6956c;
        RecordingCanvas recordingCanvasBeginRecording = this.f6957d.beginRecording();
        try {
            C1572p c1572p = this.f6955b;
            C1560d c1560d = c1572p.f5396a;
            Canvas canvas = c1560d.f5377a;
            c1560d.f5377a = recordingCanvasBeginRecording;
            C0039g c0039g = c1848b.f6422j;
            c0039g.m99R(interfaceC0906b);
            c0039g.m100S(enumC0914j);
            c0039g.f99k = c2003b;
            c0039g.m101T(this.f6958e);
            c0039g.m98Q(c1560d);
            interfaceC3204c.mo64h(c1848b);
            c1572p.f5396a.f5377a = canvas;
        } finally {
            this.f6957d.endRecording();
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: E */
    public final float mo4185E() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: F */
    public final void mo4186F(InterfaceC1571o interfaceC1571o) {
        AbstractC1561e.m2948a(interfaceC1571o).drawRenderNode(this.f6957d);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: G */
    public final float mo4187G() {
        return this.f6964k;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: H */
    public final float mo4188H() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: I */
    public final int mo4189I() {
        return this.f6962i;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: J */
    public final void mo4190J(long j4) {
        if (AbstractC2686a.m5177G(j4)) {
            this.f6957d.resetPivot();
        } else {
            this.f6957d.setPivotX(C1506c.m2722d(j4));
            this.f6957d.setPivotY(C1506c.m2723e(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: K */
    public final long mo4191K() {
        return this.f6965l;
    }

    /* JADX INFO: renamed from: L */
    public final void m4251L() {
        boolean z4 = this.f6969p;
        boolean z5 = false;
        boolean z6 = z4 && !this.f6960g;
        if (z4 && this.f6960g) {
            z5 = true;
        }
        if (z6 != this.f6970q) {
            this.f6970q = z6;
            this.f6957d.setClipToBounds(z6);
        }
        if (z5 != this.f6971r) {
            this.f6971r = z5;
            this.f6957d.setClipToOutline(z5);
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: a */
    public final float mo4192a() {
        return this.f6961h;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: b */
    public final void mo4193b(float f) {
        this.f6961h = f;
        this.f6957d.setAlpha(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: c */
    public final void mo4194c() {
        this.f6957d.setTranslationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: d */
    public final void mo4195d() {
        this.f6957d.setRotationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: e */
    public final void mo4196e(float f) {
        this.f6963j = f;
        this.f6957d.setScaleX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: f */
    public final void mo4197f() {
        this.f6957d.discardDisplayList();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: g */
    public final void mo4198g() {
        this.f6957d.setTranslationX(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: h */
    public final void mo4199h() {
        this.f6957d.setRotationZ(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: i */
    public final void mo4200i(float f) {
        this.f6964k = f;
        this.f6957d.setScaleY(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: j */
    public final void mo4201j(float f) {
        this.f6968o = f;
        this.f6957d.setCameraDistance(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: k */
    public final boolean mo4202k() {
        return this.f6957d.hasDisplayList();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: l */
    public final void mo4203l(Outline outline) {
        this.f6957d.setOutline(outline);
        this.f6960g = outline != null;
        m4251L();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: m */
    public final void mo4204m(float f) {
        this.f6967n = f;
        this.f6957d.setRotationX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: n */
    public final boolean mo4205n() {
        return this.f6969p;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: o */
    public final float mo4206o() {
        return this.f6963j;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: p */
    public final float mo4207p() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: q */
    public final long mo4208q() {
        return this.f6966m;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: r */
    public final void mo4209r(long j4) {
        this.f6965l = j4;
        this.f6957d.setAmbientShadowColor(AbstractC1570n.m2977r(j4));
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: s */
    public final float mo4210s() {
        return this.f6968o;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: t */
    public final void mo4211t() {
        this.f6957d.setElevation(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: u */
    public final void mo4212u(long j4, int i4, int i5) {
        this.f6957d.setPosition(i4, i5, ((int) (j4 >> 32)) + i4, ((int) (4294967295L & j4)) + i5);
        this.f6958e = AbstractC3457a.m6027V(j4);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: v */
    public final float mo4213v() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: w */
    public final void mo4214w(boolean z4) {
        this.f6969p = z4;
        m4251L();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: x */
    public final int mo4215x() {
        return this.f6972s;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: y */
    public final float mo4216y() {
        return this.f6967n;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: z */
    public final void mo4217z(int i4) {
        this.f6972s = i4;
        if (i4 != 1 && this.f6962i == 3) {
            m4250M(this.f6957d, i4);
        } else {
            m4250M(this.f6957d, 1);
        }
    }
}
