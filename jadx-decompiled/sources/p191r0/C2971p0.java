package p191r0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import p011C0.C0058e;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.InterfaceC1546E;

/* JADX INFO: renamed from: r0.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2971p0 implements InterfaceC2945c0 {

    /* JADX INFO: renamed from: g */
    public static boolean f10171g = true;

    /* JADX INFO: renamed from: a */
    public final RenderNode f10172a;

    /* JADX INFO: renamed from: b */
    public int f10173b;

    /* JADX INFO: renamed from: c */
    public int f10174c;

    /* JADX INFO: renamed from: d */
    public int f10175d;

    /* JADX INFO: renamed from: e */
    public int f10176e;

    /* JADX INFO: renamed from: f */
    public boolean f10177f;

    public C2971p0(C2974r c2974r) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", c2974r);
        this.f10172a = renderNodeCreate;
        if (f10171g) {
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
                C2981u0 c2981u0 = C2981u0.f10272a;
                c2981u0.m5687c(renderNodeCreate, c2981u0.m5685a(renderNodeCreate));
                c2981u0.m5688d(renderNodeCreate, c2981u0.m5686b(renderNodeCreate));
            }
            C2979t0.f10271a.m5683a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f10171g = false;
        }
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: A */
    public final void mo5601A(float f) {
        this.f10172a.setPivotY(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: B */
    public final int mo5602B() {
        return this.f10175d;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: C */
    public final boolean mo5603C() {
        return this.f10172a.getClipToOutline();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: D */
    public final void mo5604D(int i4) {
        this.f10174c += i4;
        this.f10176e += i4;
        this.f10172a.offsetTopAndBottom(i4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: E */
    public final void mo5605E(boolean z4) {
        this.f10172a.setClipToOutline(z4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: F */
    public final void mo5606F(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            C2981u0.f10272a.m5688d(this.f10172a, i4);
        }
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: G */
    public final boolean mo5607G() {
        return this.f10172a.setHasOverlappingRendering(true);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: H */
    public final void mo5608H(Matrix matrix) {
        this.f10172a.getMatrix(matrix);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: I */
    public final void mo5609I(C1572p c1572p, InterfaceC1546E interfaceC1546E, C0058e c0058e) {
        Canvas canvasStart = this.f10172a.start(getWidth(), getHeight());
        C1560d c1560d = c1572p.f5396a;
        Canvas canvas = c1560d.f5377a;
        c1560d.f5377a = canvasStart;
        if (interfaceC1546E != null) {
            c1560d.mo2940l();
            c1560d.mo2935f(interfaceC1546E);
        }
        c0058e.mo64h(c1560d);
        if (interfaceC1546E != null) {
            c1560d.mo2939k();
        }
        c1572p.f5396a.f5377a = canvas;
        this.f10172a.end(canvasStart);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: J */
    public final float mo5610J() {
        return this.f10172a.getElevation();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: a */
    public final float mo5611a() {
        return this.f10172a.getAlpha();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: b */
    public final void mo5612b(float f) {
        this.f10172a.setAlpha(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: c */
    public final void mo5613c() {
        this.f10172a.setTranslationY(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: d */
    public final void mo5614d() {
        this.f10172a.setRotationY(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: e */
    public final void mo5615e(float f) {
        this.f10172a.setScaleX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: f */
    public final void mo5616f() {
        C2979t0.f10271a.m5683a(this.f10172a);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: g */
    public final void mo5617g() {
        this.f10172a.setTranslationX(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    public final int getHeight() {
        return this.f10176e - this.f10174c;
    }

    @Override // p191r0.InterfaceC2945c0
    public final int getWidth() {
        return this.f10175d - this.f10173b;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: h */
    public final void mo5618h() {
        this.f10172a.setRotation(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: i */
    public final void mo5619i(float f) {
        this.f10172a.setScaleY(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: j */
    public final void mo5620j(float f) {
        this.f10172a.setCameraDistance(-f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: k */
    public final boolean mo5621k() {
        return this.f10172a.isValid();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: l */
    public final void mo5622l(Outline outline) {
        this.f10172a.setOutline(outline);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: m */
    public final void mo5623m(float f) {
        this.f10172a.setRotationX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: n */
    public final void mo5624n(int i4) {
        this.f10173b += i4;
        this.f10175d += i4;
        this.f10172a.offsetLeftAndRight(i4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: o */
    public final int mo5625o() {
        return this.f10176e;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: p */
    public final boolean mo5626p() {
        return this.f10177f;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: q */
    public final void mo5627q() {
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: r */
    public final void mo5628r(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f10172a);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: s */
    public final int mo5629s() {
        return this.f10174c;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: t */
    public final int mo5630t() {
        return this.f10173b;
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: u */
    public final void mo5631u(float f) {
        this.f10172a.setPivotX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: v */
    public final void mo5632v(boolean z4) {
        this.f10177f = z4;
        this.f10172a.setClipToBounds(z4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: w */
    public final boolean mo5633w(int i4, int i5, int i6, int i7) {
        this.f10173b = i4;
        this.f10174c = i5;
        this.f10175d = i6;
        this.f10176e = i7;
        return this.f10172a.setLeftTopRightBottom(i4, i5, i6, i7);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: x */
    public final void mo5634x() {
        this.f10172a.setElevation(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: y */
    public final void mo5635y() {
        this.f10172a.setLayerType(0);
        this.f10172a.setHasOverlappingRendering(true);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: z */
    public final void mo5636z(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            C2981u0.f10272a.m5687c(this.f10172a, i4);
        }
    }
}
