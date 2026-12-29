package p195s;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p008B2.C0039g;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p101X.InterfaceC1449e;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1509f;
import p112a0.AbstractC1561e;
import p112a0.C1560d;
import p112a0.InterfaceC1571o;
import p123c0.C1847a;
import p123c0.C1848b;
import p127d0.C2003b;
import p162l.AbstractC2510w;
import p183p2.AbstractC2686a;
import p186q0.C2738C;
import p191r0.AbstractC2905H;
import p212w.C3237x;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.B */
/* JADX INFO: loaded from: classes.dex */
public final class C3008B extends AbstractC2905H implements InterfaceC1449e {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f10333c = 1;

    /* JADX INFO: renamed from: d */
    public final C3046m f10334d;

    /* JADX INFO: renamed from: e */
    public final C3010D f10335e;

    /* JADX INFO: renamed from: f */
    public Object f10336f;

    public C3008B(C3046m c3046m, C3010D c3010d) {
        this.f10334d = c3046m;
        this.f10335e = c3010d;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m5702u(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m5703v(float f, long j4, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(C1506c.m2722d(j4), C1506c.m2723e(j4));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // p101X.InterfaceC1449e
    /* JADX INFO: renamed from: b */
    public final void mo2549b(C2738C c2738c) {
        boolean zM5703v;
        float f;
        boolean zM5702u;
        float f4;
        switch (this.f10333c) {
            case 0:
                C3237x c3237x = ((C3031Z) this.f10336f).f10397b;
                C1848b c1848b = c2738c.f9346i;
                long jMo3767c = c1848b.mo3767c();
                C3046m c3046m = this.f10334d;
                c3046m.m5740l(jMo3767c);
                if (C1509f.m2740e(c1848b.mo3767c())) {
                    c2738c.m5275b();
                    return;
                }
                c2738c.m5275b();
                c3046m.f10441k.getValue();
                Canvas canvasM2948a = AbstractC1561e.m2948a(c1848b.f6422j.m87E());
                C3010D c3010d = this.f10335e;
                boolean zM5715f = C3010D.m5715f(c3010d.f10342f);
                EnumC0914j enumC0914j = EnumC0914j.f3546i;
                if (zM5715f) {
                    zM5703v = m5703v(270.0f, AbstractC2686a.m5193e(-C1509f.m2737b(c1848b.mo3767c()), c2738c.mo1711r(c2738c.getLayoutDirection() == enumC0914j ? c3237x.f10988a : c3237x.f10990c)), c3010d.m5719c(), canvasM2948a);
                } else {
                    zM5703v = false;
                }
                if (C3010D.m5715f(c3010d.f10340d)) {
                    zM5703v = m5703v(0.0f, AbstractC2686a.m5193e(0.0f, c2738c.mo1711r(c3237x.f10989b)), c3010d.m5721e(), canvasM2948a) || zM5703v;
                }
                if (C3010D.m5715f(c3010d.f10343g)) {
                    zM5703v = m5703v(90.0f, AbstractC2686a.m5193e(0.0f, c2738c.mo1711r(c2738c.getLayoutDirection() == enumC0914j ? c3237x.f10990c : c3237x.f10988a) + (-((float) AbstractC3457a.m6021P(C1509f.m2739d(c1848b.mo3767c()))))), c3010d.m5720d(), canvasM2948a) || zM5703v;
                }
                if (C3010D.m5715f(c3010d.f10341e)) {
                    zM5703v = m5703v(180.0f, AbstractC2686a.m5193e(-C1509f.m2739d(c1848b.mo3767c()), (-C1509f.m2737b(c1848b.mo3767c())) + c2738c.mo1711r(c3237x.f10991d)), c3010d.m5718b(), canvasM2948a) || zM5703v;
                }
                if (zM5703v) {
                    c3046m.m5735g();
                    return;
                }
                return;
            default:
                C1848b c1848b2 = c2738c.f9346i;
                long jMo3767c2 = c1848b2.mo3767c();
                C3046m c3046m2 = this.f10334d;
                c3046m2.m5740l(jMo3767c2);
                if (C1509f.m2740e(c1848b2.mo3767c())) {
                    c2738c.m5275b();
                    return;
                }
                c3046m2.f10441k.getValue();
                float fMo1711r = c2738c.mo1711r(AbstractC3057x.f10501a);
                Canvas canvasM2948a2 = AbstractC1561e.m2948a(c1848b2.f6422j.m87E());
                C3010D c3010d2 = this.f10335e;
                boolean z4 = C3010D.m5715f(c3010d2.f10340d) || C3010D.m5716g(c3010d2.f10344h) || C3010D.m5715f(c3010d2.f10341e) || C3010D.m5716g(c3010d2.f10345i);
                boolean z5 = C3010D.m5715f(c3010d2.f10342f) || C3010D.m5716g(c3010d2.f10346j) || C3010D.m5715f(c3010d2.f10343g) || C3010D.m5716g(c3010d2.f10347k);
                if (z4 && z5) {
                    m5704w().setPosition(0, 0, canvasM2948a2.getWidth(), canvasM2948a2.getHeight());
                } else if (z4) {
                    m5704w().setPosition(0, 0, (AbstractC3457a.m6021P(fMo1711r) * 2) + canvasM2948a2.getWidth(), canvasM2948a2.getHeight());
                } else {
                    if (!z5) {
                        c2738c.m5275b();
                        return;
                    }
                    m5704w().setPosition(0, 0, canvasM2948a2.getWidth(), (AbstractC3457a.m6021P(fMo1711r) * 2) + canvasM2948a2.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = m5704w().beginRecording();
                if (C3010D.m5716g(c3010d2.f10346j)) {
                    EdgeEffect edgeEffectM5717a = c3010d2.f10346j;
                    if (edgeEffectM5717a == null) {
                        edgeEffectM5717a = c3010d2.m5717a();
                        c3010d2.f10346j = edgeEffectM5717a;
                    }
                    m5702u(90.0f, edgeEffectM5717a, recordingCanvasBeginRecording);
                    edgeEffectM5717a.finish();
                }
                boolean zM5715f2 = C3010D.m5715f(c3010d2.f10342f);
                C3047n c3047n = C3047n.f10447a;
                if (zM5715f2) {
                    EdgeEffect edgeEffectM5719c = c3010d2.m5719c();
                    zM5702u = m5702u(270.0f, edgeEffectM5719c, recordingCanvasBeginRecording);
                    if (C3010D.m5716g(c3010d2.f10342f)) {
                        float fM2723e = C1506c.m2723e(c3046m2.m5734f());
                        EdgeEffect edgeEffectM5717a2 = c3010d2.f10346j;
                        if (edgeEffectM5717a2 == null) {
                            edgeEffectM5717a2 = c3010d2.m5717a();
                            c3010d2.f10346j = edgeEffectM5717a2;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fM5742b = i4 >= 31 ? c3047n.m5742b(edgeEffectM5719c) : 0.0f;
                        f = fMo1711r;
                        float f5 = 1 - fM2723e;
                        if (i4 >= 31) {
                            c3047n.m5743c(edgeEffectM5717a2, fM5742b, f5);
                        } else {
                            edgeEffectM5717a2.onPull(fM5742b, f5);
                        }
                    } else {
                        f = fMo1711r;
                    }
                } else {
                    f = fMo1711r;
                    zM5702u = false;
                }
                if (C3010D.m5716g(c3010d2.f10344h)) {
                    EdgeEffect edgeEffectM5717a3 = c3010d2.f10344h;
                    if (edgeEffectM5717a3 == null) {
                        edgeEffectM5717a3 = c3010d2.m5717a();
                        c3010d2.f10344h = edgeEffectM5717a3;
                    }
                    m5702u(180.0f, edgeEffectM5717a3, recordingCanvasBeginRecording);
                    edgeEffectM5717a3.finish();
                }
                if (C3010D.m5715f(c3010d2.f10340d)) {
                    EdgeEffect edgeEffectM5721e = c3010d2.m5721e();
                    boolean z6 = m5702u(0.0f, edgeEffectM5721e, recordingCanvasBeginRecording) || zM5702u;
                    if (C3010D.m5716g(c3010d2.f10340d)) {
                        float fM2722d = C1506c.m2722d(c3046m2.m5734f());
                        EdgeEffect edgeEffectM5717a4 = c3010d2.f10344h;
                        if (edgeEffectM5717a4 == null) {
                            edgeEffectM5717a4 = c3010d2.m5717a();
                            c3010d2.f10344h = edgeEffectM5717a4;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float fM5742b2 = i5 >= 31 ? c3047n.m5742b(edgeEffectM5721e) : 0.0f;
                        if (i5 >= 31) {
                            c3047n.m5743c(edgeEffectM5717a4, fM5742b2, fM2722d);
                        } else {
                            edgeEffectM5717a4.onPull(fM5742b2, fM2722d);
                        }
                    }
                    zM5702u = z6;
                }
                if (C3010D.m5716g(c3010d2.f10347k)) {
                    EdgeEffect edgeEffectM5717a5 = c3010d2.f10347k;
                    if (edgeEffectM5717a5 == null) {
                        edgeEffectM5717a5 = c3010d2.m5717a();
                        c3010d2.f10347k = edgeEffectM5717a5;
                    }
                    m5702u(270.0f, edgeEffectM5717a5, recordingCanvasBeginRecording);
                    edgeEffectM5717a5.finish();
                }
                if (C3010D.m5715f(c3010d2.f10343g)) {
                    EdgeEffect edgeEffectM5720d = c3010d2.m5720d();
                    boolean z7 = m5702u(90.0f, edgeEffectM5720d, recordingCanvasBeginRecording) || zM5702u;
                    if (C3010D.m5716g(c3010d2.f10343g)) {
                        float fM2723e2 = C1506c.m2723e(c3046m2.m5734f());
                        EdgeEffect edgeEffectM5717a6 = c3010d2.f10347k;
                        if (edgeEffectM5717a6 == null) {
                            edgeEffectM5717a6 = c3010d2.m5717a();
                            c3010d2.f10347k = edgeEffectM5717a6;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        float fM5742b3 = i6 >= 31 ? c3047n.m5742b(edgeEffectM5720d) : 0.0f;
                        if (i6 >= 31) {
                            c3047n.m5743c(edgeEffectM5717a6, fM5742b3, fM2723e2);
                        } else {
                            edgeEffectM5717a6.onPull(fM5742b3, fM2723e2);
                        }
                    }
                    zM5702u = z7;
                }
                if (C3010D.m5716g(c3010d2.f10345i)) {
                    EdgeEffect edgeEffectM5717a7 = c3010d2.f10345i;
                    if (edgeEffectM5717a7 == null) {
                        edgeEffectM5717a7 = c3010d2.m5717a();
                        c3010d2.f10345i = edgeEffectM5717a7;
                    }
                    f4 = 0.0f;
                    m5702u(0.0f, edgeEffectM5717a7, recordingCanvasBeginRecording);
                    edgeEffectM5717a7.finish();
                } else {
                    f4 = 0.0f;
                }
                if (C3010D.m5715f(c3010d2.f10341e)) {
                    EdgeEffect edgeEffectM5718b = c3010d2.m5718b();
                    boolean z8 = m5702u(180.0f, edgeEffectM5718b, recordingCanvasBeginRecording) || zM5702u;
                    if (C3010D.m5716g(c3010d2.f10341e)) {
                        float fM2722d2 = C1506c.m2722d(c3046m2.m5734f());
                        EdgeEffect edgeEffectM5717a8 = c3010d2.f10345i;
                        if (edgeEffectM5717a8 == null) {
                            edgeEffectM5717a8 = c3010d2.m5717a();
                            c3010d2.f10345i = edgeEffectM5717a8;
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        float fM5742b4 = i7 >= 31 ? c3047n.m5742b(edgeEffectM5718b) : f4;
                        float f6 = 1 - fM2722d2;
                        if (i7 >= 31) {
                            c3047n.m5743c(edgeEffectM5717a8, fM5742b4, f6);
                        } else {
                            edgeEffectM5717a8.onPull(fM5742b4, f6);
                        }
                    }
                    zM5702u = z8;
                }
                if (zM5702u) {
                    c3046m2.m5735g();
                }
                float f7 = z5 ? f4 : f;
                if (!z4) {
                    f4 = f;
                }
                EnumC0914j layoutDirection = c2738c.getLayoutDirection();
                C1560d c1560d = new C1560d();
                c1560d.f5377a = recordingCanvasBeginRecording;
                long jMo3767c3 = c1848b2.mo3767c();
                C0039g c0039g = c1848b2.f6422j;
                C1847a c1847a = ((C1848b) c0039g.f100l).f6421i;
                InterfaceC0906b interfaceC0906b = c1847a.f6417a;
                EnumC0914j enumC0914j2 = c1847a.f6418b;
                InterfaceC1571o interfaceC1571oM87E = c0039g.m87E();
                long jM88F = c1848b2.f6422j.m88F();
                C0039g c0039g2 = c1848b2.f6422j;
                C2003b c2003b = (C2003b) c0039g2.f99k;
                c0039g2.m99R(c2738c);
                c0039g2.m100S(layoutDirection);
                c0039g2.m98Q(c1560d);
                c0039g2.m101T(jMo3767c3);
                c0039g2.f99k = null;
                c1560d.mo2940l();
                try {
                    ((C1496k) c1848b2.f6422j.f98j).m2690D(f7, f4);
                    try {
                        c2738c.m5275b();
                        float f8 = -f7;
                        float f9 = -f4;
                        ((C1496k) c1848b2.f6422j.f98j).m2690D(f8, f9);
                        c1560d.mo2939k();
                        C0039g c0039g3 = c1848b2.f6422j;
                        c0039g3.m99R(interfaceC0906b);
                        c0039g3.m100S(enumC0914j2);
                        c0039g3.m98Q(interfaceC1571oM87E);
                        c0039g3.m101T(jM88F);
                        c0039g3.f99k = c2003b;
                        m5704w().endRecording();
                        int iSave = canvasM2948a2.save();
                        canvasM2948a2.translate(f8, f9);
                        canvasM2948a2.drawRenderNode(m5704w());
                        canvasM2948a2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((C1496k) c1848b2.f6422j.f98j).m2690D(-f7, -f4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c1560d.mo2939k();
                    C0039g c0039g4 = c1848b2.f6422j;
                    c0039g4.m99R(interfaceC0906b);
                    c0039g4.m100S(enumC0914j2);
                    c0039g4.m98Q(interfaceC1571oM87E);
                    c0039g4.m101T(jM88F);
                    c0039g4.f99k = c2003b;
                    throw th2;
                }
        }
    }

    /* JADX INFO: renamed from: w */
    public RenderNode m5704w() {
        RenderNode renderNode = (RenderNode) this.f10336f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeM4889u = AbstractC2510w.m4889u();
        this.f10336f = renderNodeM4889u;
        return renderNodeM4889u;
    }

    public C3008B(C3046m c3046m, C3010D c3010d, C3031Z c3031z) {
        this.f10334d = c3046m;
        this.f10335e = c3010d;
        this.f10336f = c3031z;
    }
}
