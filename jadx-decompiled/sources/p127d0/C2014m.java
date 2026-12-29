package p127d0;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import p008B2.C0039g;
import p018D2.C0232T;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p111a.AbstractC1541a;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.InterfaceC1571o;
import p123c0.AbstractC1849c;
import p123c0.C1847a;
import p123c0.C1848b;
import p131e0.AbstractC2024a;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: d0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2014m extends View {

    /* JADX INFO: renamed from: s */
    public static final C0232T f6997s = new C0232T(2);

    /* JADX INFO: renamed from: i */
    public final AbstractC2024a f6998i;

    /* JADX INFO: renamed from: j */
    public final C1572p f6999j;

    /* JADX INFO: renamed from: k */
    public final C1848b f7000k;

    /* JADX INFO: renamed from: l */
    public boolean f7001l;

    /* JADX INFO: renamed from: m */
    public Outline f7002m;

    /* JADX INFO: renamed from: n */
    public boolean f7003n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0906b f7004o;

    /* JADX INFO: renamed from: p */
    public EnumC0914j f7005p;

    /* JADX INFO: renamed from: q */
    public InterfaceC3204c f7006q;

    /* JADX INFO: renamed from: r */
    public C2003b f7007r;

    public C2014m(AbstractC2024a abstractC2024a, C1572p c1572p, C1848b c1848b) {
        super(abstractC2024a.getContext());
        this.f6998i = abstractC2024a;
        this.f6999j = c1572p;
        this.f7000k = c1848b;
        setOutlineProvider(f6997s);
        this.f7003n = true;
        this.f7004o = AbstractC1849c.f6425a;
        this.f7005p = EnumC0914j.f3546i;
        InterfaceC2005d.f6934a.getClass();
        this.f7006q = C2002a.f6911l;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C1572p c1572p = this.f6999j;
        C1560d c1560d = c1572p.f5396a;
        Canvas canvas2 = c1560d.f5377a;
        c1560d.f5377a = canvas;
        InterfaceC0906b interfaceC0906b = this.f7004o;
        EnumC0914j enumC0914j = this.f7005p;
        long jM2831k = AbstractC1541a.m2831k(getWidth(), getHeight());
        C2003b c2003b = this.f7007r;
        InterfaceC3204c interfaceC3204c = this.f7006q;
        C1848b c1848b = this.f7000k;
        C0039g c0039g = c1848b.f6422j;
        C1847a c1847a = ((C1848b) c0039g.f100l).f6421i;
        InterfaceC0906b interfaceC0906b2 = c1847a.f6417a;
        EnumC0914j enumC0914j2 = c1847a.f6418b;
        InterfaceC1571o interfaceC1571oM87E = c0039g.m87E();
        C0039g c0039g2 = c1848b.f6422j;
        long jM88F = c0039g2.m88F();
        C2003b c2003b2 = (C2003b) c0039g2.f99k;
        c0039g2.m99R(interfaceC0906b);
        c0039g2.m100S(enumC0914j);
        c0039g2.m98Q(c1560d);
        c0039g2.m101T(jM2831k);
        c0039g2.f99k = c2003b;
        c1560d.mo2940l();
        try {
            interfaceC3204c.mo64h(c1848b);
            c1560d.mo2939k();
            c0039g2.m99R(interfaceC0906b2);
            c0039g2.m100S(enumC0914j2);
            c0039g2.m98Q(interfaceC1571oM87E);
            c0039g2.m101T(jM88F);
            c0039g2.f99k = c2003b2;
            c1572p.f5396a.f5377a = canvas2;
            this.f7001l = false;
        } catch (Throwable th) {
            c1560d.mo2939k();
            c0039g2.m99R(interfaceC0906b2);
            c0039g2.m100S(enumC0914j2);
            c0039g2.m98Q(interfaceC1571oM87E);
            c0039g2.m101T(jM88F);
            c0039g2.f99k = c2003b2;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f7003n;
    }

    public final C1572p getCanvasHolder() {
        return this.f6999j;
    }

    public final View getOwnerView() {
        return this.f6998i;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f7003n;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f7001l) {
            return;
        }
        this.f7001l = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z4) {
        if (this.f7003n != z4) {
            this.f7003n = z4;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z4) {
        this.f7001l = z4;
    }
}
