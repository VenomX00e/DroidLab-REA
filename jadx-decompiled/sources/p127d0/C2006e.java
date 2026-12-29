package p127d0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;
import p008B2.C0039g;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p107Z.C1506c;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1570n;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.C1574r;
import p112a0.InterfaceC1571o;
import p123c0.C1847a;
import p123c0.C1848b;
import p183p2.AbstractC2686a;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2006e implements InterfaceC2005d {

    /* JADX INFO: renamed from: u */
    public static final AtomicBoolean f6935u = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b */
    public final C1572p f6936b;

    /* JADX INFO: renamed from: c */
    public final C1848b f6937c;

    /* JADX INFO: renamed from: d */
    public final RenderNode f6938d;

    /* JADX INFO: renamed from: e */
    public long f6939e;

    /* JADX INFO: renamed from: f */
    public Matrix f6940f;

    /* JADX INFO: renamed from: g */
    public boolean f6941g;

    /* JADX INFO: renamed from: h */
    public int f6942h;

    /* JADX INFO: renamed from: i */
    public final int f6943i;

    /* JADX INFO: renamed from: j */
    public float f6944j;

    /* JADX INFO: renamed from: k */
    public boolean f6945k;

    /* JADX INFO: renamed from: l */
    public float f6946l;

    /* JADX INFO: renamed from: m */
    public float f6947m;

    /* JADX INFO: renamed from: n */
    public long f6948n;

    /* JADX INFO: renamed from: o */
    public long f6949o;

    /* JADX INFO: renamed from: p */
    public float f6950p;

    /* JADX INFO: renamed from: q */
    public float f6951q;

    /* JADX INFO: renamed from: r */
    public boolean f6952r;

    /* JADX INFO: renamed from: s */
    public boolean f6953s;

    /* JADX INFO: renamed from: t */
    public boolean f6954t;

    public C2006e(C2974r c2974r, C1572p c1572p, C1848b c1848b) {
        this.f6936b = c1572p;
        this.f6937c = c1848b;
        RenderNode renderNodeCreate = RenderNode.create("Compose", c2974r);
        this.f6938d = renderNodeCreate;
        this.f6939e = 0L;
        if (f6935u.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                C2013l c2013l = C2013l.f6996a;
                c2013l.m4256c(renderNodeCreate, c2013l.m4254a(renderNodeCreate));
                c2013l.m4257d(renderNodeCreate, c2013l.m4255b(renderNodeCreate));
            }
            C2012k.f6995a.m4253a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        m4219M(0);
        this.f6942h = 0;
        this.f6943i = 3;
        this.f6944j = 1.0f;
        this.f6946l = 1.0f;
        this.f6947m = 1.0f;
        long j4 = C1574r.f5398b;
        this.f6948n = j4;
        this.f6949o = j4;
        this.f6951q = 8.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: A */
    public final void mo4181A(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6949o = j4;
            C2013l.f6996a.m4257d(this.f6938d, AbstractC1570n.m2977r(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: B */
    public final Matrix mo4182B() {
        Matrix matrix = this.f6940f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f6940f = matrix;
        }
        this.f6938d.getMatrix(matrix);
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
        RenderNode renderNode = this.f6938d;
        long j4 = this.f6939e;
        Canvas canvasStart = renderNode.start((int) (j4 >> 32), (int) (j4 & 4294967295L));
        try {
            C1560d c1560d = this.f6936b.f5396a;
            Canvas canvas = c1560d.f5377a;
            c1560d.f5377a = canvasStart;
            C1848b c1848b = this.f6937c;
            C0039g c0039g = c1848b.f6422j;
            long jM6027V = AbstractC3457a.m6027V(this.f6939e);
            C1847a c1847a = ((C1848b) c0039g.f100l).f6421i;
            InterfaceC0906b interfaceC0906b2 = c1847a.f6417a;
            EnumC0914j enumC0914j2 = c1847a.f6418b;
            InterfaceC1571o interfaceC1571oM87E = c0039g.m87E();
            long jM88F = c0039g.m88F();
            C2003b c2003b2 = (C2003b) c0039g.f99k;
            c0039g.m99R(interfaceC0906b);
            c0039g.m100S(enumC0914j);
            c0039g.m98Q(c1560d);
            c0039g.m101T(jM6027V);
            c0039g.f99k = c2003b;
            c1560d.mo2940l();
            try {
                interfaceC3204c.mo64h(c1848b);
                c1560d.mo2939k();
                c0039g.m99R(interfaceC0906b2);
                c0039g.m100S(enumC0914j2);
                c0039g.m98Q(interfaceC1571oM87E);
                c0039g.m101T(jM88F);
                c0039g.f99k = c2003b2;
                c1560d.f5377a = canvas;
                this.f6938d.end(canvasStart);
            } catch (Throwable th) {
                c1560d.mo2939k();
                C0039g c0039g2 = c1848b.f6422j;
                c0039g2.m99R(interfaceC0906b2);
                c0039g2.m100S(enumC0914j2);
                c0039g2.m98Q(interfaceC1571oM87E);
                c0039g2.m101T(jM88F);
                c0039g2.f99k = c2003b2;
                throw th;
            }
        } catch (Throwable th2) {
            this.f6938d.end(canvasStart);
            throw th2;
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
        DisplayListCanvas displayListCanvasM2948a = AbstractC1561e.m2948a(interfaceC1571o);
        AbstractC3284h.m5896c(displayListCanvasM2948a, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasM2948a.drawRenderNode(this.f6938d);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: G */
    public final float mo4187G() {
        return this.f6947m;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: H */
    public final float mo4188H() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: I */
    public final int mo4189I() {
        return this.f6943i;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: J */
    public final void mo4190J(long j4) {
        if (AbstractC2686a.m5177G(j4)) {
            this.f6945k = true;
            this.f6938d.setPivotX(((int) (this.f6939e >> 32)) / 2.0f);
            this.f6938d.setPivotY(((int) (this.f6939e & 4294967295L)) / 2.0f);
        } else {
            this.f6945k = false;
            this.f6938d.setPivotX(C1506c.m2722d(j4));
            this.f6938d.setPivotY(C1506c.m2723e(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: K */
    public final long mo4191K() {
        return this.f6948n;
    }

    /* JADX INFO: renamed from: L */
    public final void m4218L() {
        boolean z4 = this.f6952r;
        boolean z5 = false;
        boolean z6 = z4 && !this.f6941g;
        if (z4 && this.f6941g) {
            z5 = true;
        }
        if (z6 != this.f6953s) {
            this.f6953s = z6;
            this.f6938d.setClipToBounds(z6);
        }
        if (z5 != this.f6954t) {
            this.f6954t = z5;
            this.f6938d.setClipToOutline(z5);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m4219M(int i4) {
        RenderNode renderNode = this.f6938d;
        if (i4 == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (i4 == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: a */
    public final float mo4192a() {
        return this.f6944j;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: b */
    public final void mo4193b(float f) {
        this.f6944j = f;
        this.f6938d.setAlpha(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: c */
    public final void mo4194c() {
        this.f6938d.setTranslationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: d */
    public final void mo4195d() {
        this.f6938d.setRotationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: e */
    public final void mo4196e(float f) {
        this.f6946l = f;
        this.f6938d.setScaleX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: f */
    public final void mo4197f() {
        C2012k.f6995a.m4253a(this.f6938d);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: g */
    public final void mo4198g() {
        this.f6938d.setTranslationX(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: h */
    public final void mo4199h() {
        this.f6938d.setRotation(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: i */
    public final void mo4200i(float f) {
        this.f6947m = f;
        this.f6938d.setScaleY(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: j */
    public final void mo4201j(float f) {
        this.f6951q = f;
        this.f6938d.setCameraDistance(-f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: k */
    public final boolean mo4202k() {
        return this.f6938d.isValid();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: l */
    public final void mo4203l(Outline outline) {
        this.f6938d.setOutline(outline);
        this.f6941g = outline != null;
        m4218L();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: m */
    public final void mo4204m(float f) {
        this.f6950p = f;
        this.f6938d.setRotationX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: n */
    public final boolean mo4205n() {
        return this.f6952r;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: o */
    public final float mo4206o() {
        return this.f6946l;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: p */
    public final float mo4207p() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: q */
    public final long mo4208q() {
        return this.f6949o;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: r */
    public final void mo4209r(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6948n = j4;
            C2013l.f6996a.m4256c(this.f6938d, AbstractC1570n.m2977r(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: s */
    public final float mo4210s() {
        return this.f6951q;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: t */
    public final void mo4211t() {
        this.f6938d.setElevation(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: u */
    public final void mo4212u(long j4, int i4, int i5) {
        int i6 = (int) (j4 >> 32);
        int i7 = (int) (4294967295L & j4);
        this.f6938d.setLeftTopRightBottom(i4, i5, i4 + i6, i5 + i7);
        if (C0913i.m1718a(this.f6939e, j4)) {
            return;
        }
        if (this.f6945k) {
            this.f6938d.setPivotX(i6 / 2.0f);
            this.f6938d.setPivotY(i7 / 2.0f);
        }
        this.f6939e = j4;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: v */
    public final float mo4213v() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: w */
    public final void mo4214w(boolean z4) {
        this.f6952r = z4;
        m4218L();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: x */
    public final int mo4215x() {
        return this.f6942h;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: y */
    public final float mo4216y() {
        return this.f6950p;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: z */
    public final void mo4217z(int i4) {
        this.f6942h = i4;
        if (i4 != 1 && this.f6943i == 3) {
            m4219M(i4);
        } else {
            m4219M(1);
        }
    }
}
