package p191r0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p011C0.C0058e;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.InterfaceC1546E;
import p162l.AbstractC2510w;

/* JADX INFO: renamed from: r0.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2973q0 implements InterfaceC2945c0 {

    /* JADX INFO: renamed from: a */
    public final RenderNode f10180a = AbstractC2510w.m4873e();

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: A */
    public final void mo5601A(float f) {
        this.f10180a.setPivotY(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: B */
    public final int mo5602B() {
        return this.f10180a.getRight();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: C */
    public final boolean mo5603C() {
        return this.f10180a.getClipToOutline();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: D */
    public final void mo5604D(int i4) {
        this.f10180a.offsetTopAndBottom(i4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: E */
    public final void mo5605E(boolean z4) {
        this.f10180a.setClipToOutline(z4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: F */
    public final void mo5606F(int i4) {
        this.f10180a.setSpotShadowColor(i4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: G */
    public final boolean mo5607G() {
        return this.f10180a.setHasOverlappingRendering(true);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: H */
    public final void mo5608H(Matrix matrix) {
        this.f10180a.getMatrix(matrix);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: I */
    public final void mo5609I(C1572p c1572p, InterfaceC1546E interfaceC1546E, C0058e c0058e) {
        RecordingCanvas recordingCanvasBeginRecording = this.f10180a.beginRecording();
        C1560d c1560d = c1572p.f5396a;
        Canvas canvas = c1560d.f5377a;
        c1560d.f5377a = recordingCanvasBeginRecording;
        if (interfaceC1546E != null) {
            c1560d.mo2940l();
            c1560d.mo2935f(interfaceC1546E);
        }
        c0058e.mo64h(c1560d);
        if (interfaceC1546E != null) {
            c1560d.mo2939k();
        }
        c1572p.f5396a.f5377a = canvas;
        this.f10180a.endRecording();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: J */
    public final float mo5610J() {
        return this.f10180a.getElevation();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: a */
    public final float mo5611a() {
        return this.f10180a.getAlpha();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: b */
    public final void mo5612b(float f) {
        this.f10180a.setAlpha(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: c */
    public final void mo5613c() {
        this.f10180a.setTranslationY(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: d */
    public final void mo5614d() {
        this.f10180a.setRotationY(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: e */
    public final void mo5615e(float f) {
        this.f10180a.setScaleX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: f */
    public final void mo5616f() {
        this.f10180a.discardDisplayList();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: g */
    public final void mo5617g() {
        this.f10180a.setTranslationX(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    public final int getHeight() {
        return this.f10180a.getHeight();
    }

    @Override // p191r0.InterfaceC2945c0
    public final int getWidth() {
        return this.f10180a.getWidth();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: h */
    public final void mo5618h() {
        this.f10180a.setRotationZ(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: i */
    public final void mo5619i(float f) {
        this.f10180a.setScaleY(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: j */
    public final void mo5620j(float f) {
        this.f10180a.setCameraDistance(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: k */
    public final boolean mo5621k() {
        return this.f10180a.hasDisplayList();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: l */
    public final void mo5622l(Outline outline) {
        this.f10180a.setOutline(outline);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: m */
    public final void mo5623m(float f) {
        this.f10180a.setRotationX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: n */
    public final void mo5624n(int i4) {
        this.f10180a.offsetLeftAndRight(i4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: o */
    public final int mo5625o() {
        return this.f10180a.getBottom();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: p */
    public final boolean mo5626p() {
        return this.f10180a.getClipToBounds();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: q */
    public final void mo5627q() {
        if (Build.VERSION.SDK_INT >= 31) {
            C2975r0.f10255a.m5681a(this.f10180a, null);
        }
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: r */
    public final void mo5628r(Canvas canvas) {
        canvas.drawRenderNode(this.f10180a);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: s */
    public final int mo5629s() {
        return this.f10180a.getTop();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: t */
    public final int mo5630t() {
        return this.f10180a.getLeft();
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: u */
    public final void mo5631u(float f) {
        this.f10180a.setPivotX(f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: v */
    public final void mo5632v(boolean z4) {
        this.f10180a.setClipToBounds(z4);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: w */
    public final boolean mo5633w(int i4, int i5, int i6, int i7) {
        return this.f10180a.setPosition(i4, i5, i6, i7);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: x */
    public final void mo5634x() {
        this.f10180a.setElevation(0.0f);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: y */
    public final void mo5635y() {
        RenderNode renderNode = this.f10180a;
        renderNode.setUseCompositingLayer(false, null);
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // p191r0.InterfaceC2945c0
    /* JADX INFO: renamed from: z */
    public final void mo5636z(int i4) {
        this.f10180a.setAmbientShadowColor(i4);
    }
}
