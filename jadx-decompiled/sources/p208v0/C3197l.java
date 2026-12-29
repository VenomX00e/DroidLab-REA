package p208v0;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import io.flutter.plugin.platform.AbstractC2283o;
import java.util.Comparator;
import java.util.function.Consumer;
import p029F3.AbstractC0624y;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p044J.C0902d;
import p045J0.C0912h;
import p107Z.C1507d;
import p112a0.AbstractC1570n;
import p156j3.AbstractC2362y;
import p171m3.InterfaceC2547h;
import p177o0.AbstractC2639e;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2760Z;
import p211v3.InterfaceC3204c;
import p213w0.C3253n;

/* JADX INFO: renamed from: v0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3197l {

    /* JADX INFO: renamed from: a */
    public final C0732l0 f10907a = C0713d.m1369G(Boolean.FALSE, C0702Z.f2914n);

    /* JADX INFO: renamed from: a */
    public final void m5812a(View view, C3253n c3253n, InterfaceC2547h interfaceC2547h, Consumer<ScrollCaptureTarget> consumer) {
        C0902d c0902d = new C0902d(new C3198m[16]);
        AbstractC2362y.m4639n(c3253n.m5852a(), 0, new C3196k(c0902d));
        final InterfaceC3204c[] interfaceC3204cArr = {C3189d.f10886l, C3189d.f10887m};
        c0902d.m1689q(new Comparator() { // from class: l3.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (InterfaceC3204c interfaceC3204c : interfaceC3204cArr) {
                    int iM4633d = AbstractC2362y.m4633d((Comparable) interfaceC3204c.mo64h(obj), (Comparable) interfaceC3204c.mo64h(obj2));
                    if (iM4633d != 0) {
                        return iM4633d;
                    }
                }
                return 0;
            }
        });
        C3198m c3198m = (C3198m) (c0902d.m1684l() ? null : c0902d.f3517i[c0902d.f3519k - 1]);
        if (c3198m == null) {
            return;
        }
        C0912h c0912h = c3198m.f10910c;
        ScrollCaptureCallbackC3191f scrollCaptureCallbackC3191f = new ScrollCaptureCallbackC3191f(c3198m.f10908a, c0912h, AbstractC0624y.m1199b(interfaceC2547h), this);
        AbstractC2760Z abstractC2760Z = c3198m.f10911d;
        C1507d c1507dMo5108j = AbstractC2639e.m5101f(abstractC2760Z).mo5108j(abstractC2760Z, true);
        long jM5192d = AbstractC2686a.m5192d(c0912h.f3541a, c0912h.f3542b);
        ScrollCaptureTarget scrollCaptureTargetM4440d = AbstractC2283o.m4440d(view, new Rect(Math.round(c1507dMo5108j.f5256a), Math.round(c1507dMo5108j.f5257b), Math.round(c1507dMo5108j.f5258c), Math.round(c1507dMo5108j.f5259d)), new Point((int) (jM5192d >> 32), (int) (jM5192d & 4294967295L)), scrollCaptureCallbackC3191f);
        scrollCaptureTargetM4440d.setScrollBounds(AbstractC1570n.m2975p(c0912h));
        consumer.accept(scrollCaptureTargetM4440d);
    }
}
