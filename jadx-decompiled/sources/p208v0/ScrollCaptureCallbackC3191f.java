package p208v0;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import io.flutter.plugin.platform.AbstractC2283o;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Consumer;
import p005B.AbstractC0025a;
import p011C0.C0058e;
import p029F3.AbstractC0624y;
import p029F3.C0593h0;
import p029F3.C0601l0;
import p035H.C0713d;
import p045J0.C0912h;
import p053K3.C0983c;
import p112a0.AbstractC1561e;
import p112a0.AbstractC1570n;
import p112a0.C1560d;
import p152i3.C2246m;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p186q0.AbstractC2760Z;
import p213w0.C3252m;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: v0.f */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollCaptureCallbackC3191f implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a */
    public final C3252m f10892a;

    /* JADX INFO: renamed from: b */
    public final C0912h f10893b;

    /* JADX INFO: renamed from: c */
    public final C3197l f10894c;

    /* JADX INFO: renamed from: d */
    public final C0983c f10895d;

    /* JADX INFO: renamed from: e */
    public final C3195j f10896e;

    public ScrollCaptureCallbackC3191f(C3252m c3252m, C0912h c0912h, C0983c c0983c, C3197l c3197l) {
        this.f10892a = c3252m;
        this.f10893b = c0912h;
        this.f10894c = c3197l;
        this.f10895d = new C0983c(c0983c.f3771i.mo1162o(C3193h.f10898i));
        this.f10896e = new C3195j(c0912h.f3544d - c0912h.f3542b, new C3190e(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5810a(ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f, ScrollCaptureSession scrollCaptureSession, C0912h c0912h, AbstractC2666c abstractC2666c) {
        C3188c c3188c;
        int i4;
        int i5;
        ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f2;
        int i6;
        ScrollCaptureSession scrollCaptureSessionM4439c;
        int i7;
        int iM6059p;
        int iM6059p2;
        int i8;
        int i9;
        AbstractC2760Z abstractC2760ZM5840c;
        Canvas canvasLockHardwareCanvas;
        if (abstractC2666c instanceof C3188c) {
            c3188c = (C3188c) abstractC2666c;
            int i10 = c3188c.f10884s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3188c.f10884s = i10 - Integer.MIN_VALUE;
            } else {
                c3188c = new C3188c(scrollCaptureCallbackC3191f, abstractC2666c);
            }
        } else {
            c3188c = new C3188c(scrollCaptureCallbackC3191f, abstractC2666c);
        }
        Object obj = c3188c.f10882q;
        int i11 = c3188c.f10884s;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i11 == 0) {
            AbstractC3457a.m6026U(obj);
            i4 = c0912h.f3542b;
            i5 = c0912h.f3544d;
            C3195j c3195j = scrollCaptureCallbackC3191f.f10896e;
            c3188c.f10877l = scrollCaptureCallbackC3191f;
            c3188c.f10878m = scrollCaptureSession;
            c3188c.f10879n = c0912h;
            c3188c.f10880o = i4;
            c3188c.f10881p = i5;
            c3188c.f10884s = 1;
            int i12 = c3195j.f10903a;
            if (i4 > i5) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i4, i5, "Expected min=", " ≤ max=").toString());
            }
            int i13 = i5 - i4;
            if (i13 > i12) {
                throw new IllegalArgumentException(AbstractC0025a.m45g(i13, i12, "Expected range (", ") to be ≤ viewportSize=").toString());
            }
            float f = i4;
            float f4 = c3195j.f10905c;
            Object obj2 = C2246m.f7694a;
            if (f < f4 || i5 > i12 + f4) {
                Object objM5811a = c3195j.m5811a((f < f4 ? i4 : i5 - i12) - f4, c3188c);
                if (objM5811a != enumC2577a) {
                    objM5811a = obj2;
                }
                if (objM5811a == enumC2577a) {
                    obj2 = objM5811a;
                }
            }
            if (obj2 != enumC2577a) {
            }
            return enumC2577a;
        }
        if (i11 == 1) {
            int i14 = c3188c.f10881p;
            int i15 = c3188c.f10880o;
            c0912h = c3188c.f10879n;
            ScrollCaptureSession scrollCaptureSessionM4439c2 = AbstractC2283o.m4439c(c3188c.f10878m);
            ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f3 = c3188c.f10877l;
            AbstractC3457a.m6026U(obj);
            i4 = i15;
            scrollCaptureSession = scrollCaptureSessionM4439c2;
            i5 = i14;
            scrollCaptureCallbackC3191f = scrollCaptureCallbackC3191f3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i6 = c3188c.f10881p;
            i7 = c3188c.f10880o;
            c0912h = c3188c.f10879n;
            scrollCaptureSessionM4439c = AbstractC2283o.m4439c(c3188c.f10878m);
            scrollCaptureCallbackC3191f2 = c3188c.f10877l;
            AbstractC3457a.m6026U(obj);
        }
        C3195j c3195j2 = scrollCaptureCallbackC3191f2.f10896e;
        iM6059p = AbstractC3457a.m6059p(i7 - AbstractC3457a.m6021P(c3195j2.f10905c), 0, c3195j2.f10903a);
        C3195j c3195j3 = scrollCaptureCallbackC3191f2.f10896e;
        iM6059p2 = AbstractC3457a.m6059p(i6 - AbstractC3457a.m6021P(c3195j3.f10905c), 0, c3195j3.f10903a);
        i8 = c0912h.f3541a;
        i9 = c0912h.f3543c;
        if (iM6059p == iM6059p2) {
            return C0912h.f3540e;
        }
        abstractC2760ZM5840c = scrollCaptureCallbackC3191f2.f10892a.m5840c();
        if (abstractC2760ZM5840c != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSessionM4439c.getSurface().lockHardwareCanvas();
        try {
            BlendMode unused = BlendMode.CLEAR;
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Canvas canvas = AbstractC1561e.f5380a;
            C1560d c1560d = new C1560d();
            c1560d.f5377a = canvasLockHardwareCanvas;
            c1560d.mo2938j(-i8, -iM6059p);
            abstractC2760ZM5840c.m5394y0(c1560d, null);
            int iM6021P = AbstractC3457a.m6021P(scrollCaptureCallbackC3191f2.f10896e.f10905c);
            return new C0912h(i8, iM6059p + iM6021P, i9, iM6059p2 + iM6021P);
        } finally {
            scrollCaptureSessionM4439c.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        C3189d c3189d = C3189d.f10885k;
        c3188c.f10877l = scrollCaptureCallbackC3191f;
        c3188c.f10878m = scrollCaptureSession;
        c3188c.f10879n = c0912h;
        c3188c.f10880o = i4;
        c3188c.f10881p = i5;
        c3188c.f10884s = 2;
        InterfaceC2547h interfaceC2547h = c3188c.f9069j;
        AbstractC3284h.m5895b(interfaceC2547h);
        if (C0713d.m1364B(interfaceC2547h).mo1285g(c3189d, c3188c) != enumC2577a) {
            scrollCaptureCallbackC3191f2 = scrollCaptureCallbackC3191f;
            i6 = i5;
            scrollCaptureSessionM4439c = scrollCaptureSession;
            i7 = i4;
            C3195j c3195j4 = scrollCaptureCallbackC3191f2.f10896e;
            iM6059p = AbstractC3457a.m6059p(i7 - AbstractC3457a.m6021P(c3195j4.f10905c), 0, c3195j4.f10903a);
            C3195j c3195j5 = scrollCaptureCallbackC3191f2.f10896e;
            iM6059p2 = AbstractC3457a.m6059p(i6 - AbstractC3457a.m6021P(c3195j5.f10905c), 0, c3195j5.f10903a);
            i8 = c0912h.f3541a;
            i9 = c0912h.f3543c;
            if (iM6059p == iM6059p2) {
                return C0912h.f3540e;
            }
            abstractC2760ZM5840c = scrollCaptureCallbackC3191f2.f10892a.m5840c();
            if (abstractC2760ZM5840c != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSessionM4439c.getSurface().lockHardwareCanvas();
            BlendMode unused2 = BlendMode.CLEAR;
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Canvas canvas2 = AbstractC1561e.f5380a;
            C1560d c1560d2 = new C1560d();
            c1560d2.f5377a = canvasLockHardwareCanvas;
            c1560d2.mo2938j(-i8, -iM6059p);
            abstractC2760ZM5840c.m5394y0(c1560d2, null);
            int iM6021P2 = AbstractC3457a.m6021P(scrollCaptureCallbackC3191f2.f10896e.f10905c);
            return new C0912h(i8, iM6059p + iM6021P2, i9, iM6059p2 + iM6021P2);
        }
        return enumC2577a;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC0624y.m1215r(this.f10895d, C0593h0.f2567j, new C3186a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final C0601l0 c0601l0M1215r = AbstractC0624y.m1215r(this.f10895d, null, new C3187b(this, scrollCaptureSession, rect, consumer, null), 3);
        c0601l0M1215r.mo1116m(new C0058e(29, cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: v0.g
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() throws IllegalAccessException, InvocationTargetException {
                c0601l0M1215r.mo1112a(null);
            }
        });
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(AbstractC1570n.m2975p(this.f10893b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f10896e.f10905c = 0.0f;
        this.f10894c.f10907a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
