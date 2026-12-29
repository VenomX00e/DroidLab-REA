package p023E2;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
import p052K2.C0980f;
import p162l.C2488j0;
import p169m1.C2533b;
import p169m1.C2534c;
import p169m1.C2535d;
import p169m1.ChoreographerFrameCallbackC2532a;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: E2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0429v {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3204c f2114a;

    /* JADX INFO: renamed from: b */
    public final C0980f f2115b;

    /* JADX INFO: renamed from: c */
    public final C2534c f2116c;

    public C0429v(float f, float f4, float f5, InterfaceC3204c interfaceC3204c) {
        this.f2114a = interfaceC3204c;
        C0980f c0980f = new C0980f(1, false);
        c0980f.f3761b = f;
        this.f2115b = c0980f;
        C2534c c2534c = new C2534c(c0980f);
        C2535d c2535d = new C2535d(f);
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c2535d.f8764a = Math.sqrt(f4);
        c2535d.f8766c = false;
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        c2535d.f8765b = f5;
        c2535d.f8766c = false;
        c2534c.f8762i = c2535d;
        C0428u c0428u = new C0428u(this);
        if (c2534c.f8757d) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = c2534c.f8761h;
        if (!arrayList.contains(c0428u)) {
            arrayList.add(c0428u);
        }
        c2534c.f8759f = 0.002f;
        this.f2116c = c2534c;
    }

    /* JADX INFO: renamed from: a */
    public final void m1000a(float f, float f4) {
        C2534c c2534c = this.f2116c;
        if (f4 != 0.0f) {
            c2534c.f8754a = f4;
        }
        if (c2534c.f8757d) {
            c2534c.f8763j = f;
            return;
        }
        if (c2534c.f8762i == null) {
            c2534c.f8762i = new C2535d(f);
        }
        C2535d c2535d = c2534c.f8762i;
        double d3 = f;
        c2535d.f8772i = d3;
        double d4 = (float) d3;
        if (d4 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d4 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(c2534c.f8759f * 0.75f);
        c2535d.f8767d = dAbs;
        c2535d.f8768e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z4 = c2534c.f8757d;
        if (z4 || z4) {
            return;
        }
        c2534c.f8757d = true;
        float f5 = ((C0980f) c2534c.f8756c.f8324j).f3761b;
        c2534c.f8755b = f5;
        if (f5 > Float.MAX_VALUE || f5 < -3.4028235E38f) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = C2533b.f8748f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C2533b());
        }
        C2533b c2533b = (C2533b) threadLocal.get();
        ArrayList arrayList = c2533b.f8750b;
        if (arrayList.size() == 0) {
            if (c2533b.f8752d == null) {
                c2533b.f8752d = new C2488j0(c2533b.f8751c);
            }
            C2488j0 c2488j0 = c2533b.f8752d;
            ((Choreographer) c2488j0.f8628c).postFrameCallback((ChoreographerFrameCallbackC2532a) c2488j0.f8629d);
        }
        if (arrayList.contains(c2534c)) {
            return;
        }
        arrayList.add(c2534c);
    }
}
