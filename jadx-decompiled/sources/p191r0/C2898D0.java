package p191r0;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p018D2.C0232T;
import p105Y1.C1485d;
import p107Z.C1505b;
import p107Z.C1506c;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1570n;
import p112a0.C1549H;
import p112a0.C1555N;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.InterfaceC1546E;
import p112a0.InterfaceC1571o;
import p127d0.C2003b;
import p186q0.InterfaceC2770e0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.D0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2898D0 extends View implements InterfaceC2770e0 {

    /* JADX INFO: renamed from: A */
    public static boolean f9921A;

    /* JADX INFO: renamed from: B */
    public static boolean f9922B;

    /* JADX INFO: renamed from: x */
    public static final C0232T f9923x = new C0232T(3);

    /* JADX INFO: renamed from: y */
    public static Method f9924y;

    /* JADX INFO: renamed from: z */
    public static Field f9925z;

    /* JADX INFO: renamed from: i */
    public final C2974r f9926i;

    /* JADX INFO: renamed from: j */
    public final C2953g0 f9927j;

    /* JADX INFO: renamed from: k */
    public InterfaceC3206e f9928k;

    /* JADX INFO: renamed from: l */
    public InterfaceC3202a f9929l;

    /* JADX INFO: renamed from: m */
    public final C2969o0 f9930m;

    /* JADX INFO: renamed from: n */
    public boolean f9931n;

    /* JADX INFO: renamed from: o */
    public Rect f9932o;

    /* JADX INFO: renamed from: p */
    public boolean f9933p;

    /* JADX INFO: renamed from: q */
    public boolean f9934q;

    /* JADX INFO: renamed from: r */
    public final C1572p f9935r;

    /* JADX INFO: renamed from: s */
    public final C2963l0 f9936s;

    /* JADX INFO: renamed from: t */
    public long f9937t;

    /* JADX INFO: renamed from: u */
    public boolean f9938u;

    /* JADX INFO: renamed from: v */
    public final long f9939v;

    /* JADX INFO: renamed from: w */
    public int f9940w;

    public C2898D0(C2974r c2974r, C2953g0 c2953g0, InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        super(c2974r.getContext());
        this.f9926i = c2974r;
        this.f9927j = c2953g0;
        this.f9928k = interfaceC3206e;
        this.f9929l = interfaceC3202a;
        this.f9930m = new C2969o0();
        this.f9935r = new C1572p();
        this.f9936s = new C2963l0(C2938Y.f10055m);
        this.f9937t = C1555N.f5372b;
        this.f9938u = true;
        setWillNotDraw(false);
        c2953g0.addView(this);
        this.f9939v = View.generateViewId();
    }

    private final InterfaceC1546E getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        C2969o0 c2969o0 = this.f9930m;
        if (!c2969o0.f10162g) {
            return null;
        }
        c2969o0.m5649d();
        return c2969o0.f10160e;
    }

    private final void setInvalidated(boolean z4) {
        if (z4 != this.f9933p) {
            this.f9933p = z4;
            this.f9926i.m5675u(this, z4);
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: a */
    public final long mo5411a(long j4, boolean z4) {
        C2963l0 c2963l0 = this.f9936s;
        if (!z4) {
            return AbstractC1570n.m2969j(c2963l0.m5643b(this), j4);
        }
        float[] fArrM5642a = c2963l0.m5642a(this);
        if (fArrM5642a != null) {
            return AbstractC1570n.m2969j(fArrM5642a, j4);
        }
        return 9187343241974906880L;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: b */
    public final void mo5412b(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (i4 == getWidth() && i5 == getHeight()) {
            return;
        }
        setPivotX(C1555N.m2866b(this.f9937t) * i4);
        setPivotY(C1555N.m2867c(this.f9937t) * i5);
        setOutlineProvider(this.f9930m.m5647b() != null ? f9923x : null);
        layout(getLeft(), getTop(), getLeft() + i4, getTop() + i5);
        m5556j();
        this.f9936s.m5644c();
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: c */
    public final void mo5413c(InterfaceC3206e interfaceC3206e, InterfaceC3202a interfaceC3202a) {
        this.f9927j.addView(this);
        this.f9931n = false;
        this.f9934q = false;
        int i4 = C1555N.f5373c;
        this.f9937t = C1555N.f5372b;
        this.f9928k = interfaceC3206e;
        this.f9929l = interfaceC3202a;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: d */
    public final void mo5414d(C1549H c1549h) {
        InterfaceC3202a interfaceC3202a;
        C1485d c1485d = AbstractC1570n.f5392a;
        int i4 = c1549h.f5340i | this.f9940w;
        if ((i4 & 4096) != 0) {
            long j4 = c1549h.f5348q;
            this.f9937t = j4;
            setPivotX(C1555N.m2866b(j4) * getWidth());
            setPivotY(C1555N.m2867c(this.f9937t) * getHeight());
        }
        if ((i4 & 1) != 0) {
            setScaleX(c1549h.f5341j);
        }
        if ((i4 & 2) != 0) {
            setScaleY(c1549h.f5342k);
        }
        if ((i4 & 4) != 0) {
            setAlpha(c1549h.f5343l);
        }
        if ((i4 & 8) != 0) {
            setTranslationX(0.0f);
        }
        if ((i4 & 16) != 0) {
            setTranslationY(0.0f);
        }
        if ((i4 & 32) != 0) {
            setElevation(0.0f);
        }
        if ((i4 & 1024) != 0) {
            setRotation(0.0f);
        }
        if ((i4 & 256) != 0) {
            setRotationX(c1549h.f5346o);
        }
        if ((i4 & 512) != 0) {
            setRotationY(0.0f);
        }
        if ((i4 & 2048) != 0) {
            setCameraDistancePx(c1549h.f5347p);
        }
        boolean z4 = getManualClipPath() != null;
        boolean z5 = c1549h.f5350s;
        boolean z6 = z5 && c1549h.f5349r != c1485d;
        if ((i4 & 24576) != 0) {
            this.f9931n = z5 && c1549h.f5349r == c1485d;
            m5556j();
            setClipToOutline(z6);
        }
        boolean zM5648c = this.f9930m.m5648c(c1549h.f5354w, c1549h.f5343l, z6, c1549h.f5351t);
        C2969o0 c2969o0 = this.f9930m;
        if (c2969o0.f10161f) {
            setOutlineProvider(c2969o0.m5647b() != null ? f9923x : null);
        }
        boolean z7 = getManualClipPath() != null;
        if (z4 != z7 || (z7 && zM5648c)) {
            invalidate();
        }
        if (!this.f9934q && getElevation() > 0.0f && (interfaceC3202a = this.f9929l) != null) {
            interfaceC3202a.mo135a();
        }
        if ((i4 & 7963) != 0) {
            this.f9936s.m5644c();
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int i6 = i4 & 64;
            C2902F0 c2902f0 = C2902F0.f9943a;
            if (i6 != 0) {
                c2902f0.m5559a(this, AbstractC1570n.m2977r(c1549h.f5344m));
            }
            if ((i4 & 128) != 0) {
                c2902f0.m5560b(this, AbstractC1570n.m2977r(c1549h.f5345n));
            }
        }
        if (i5 >= 31 && (131072 & i4) != 0) {
            C2904G0.f9945a.m5562a(this, null);
        }
        if ((32768 & i4) != 0) {
            setLayerType(0, null);
            this.f9938u = true;
        }
        this.f9940w = c1549h.f5340i;
    }

    @Override // p186q0.InterfaceC2770e0
    public final void destroy() {
        setInvalidated(false);
        C2974r c2974r = this.f9926i;
        c2974r.f10194G = true;
        this.f9928k = null;
        this.f9929l = null;
        c2974r.m5661C(this);
        this.f9927j.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z4;
        C1572p c1572p = this.f9935r;
        C1560d c1560d = c1572p.f5396a;
        Canvas canvas2 = c1560d.f5377a;
        c1560d.f5377a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z4 = false;
        } else {
            c1560d.mo2940l();
            this.f9930m.m5646a(c1560d);
            z4 = true;
        }
        InterfaceC3206e interfaceC3206e = this.f9928k;
        if (interfaceC3206e != null) {
            interfaceC3206e.mo63f(c1560d, null);
        }
        if (z4) {
            c1560d.mo2939k();
        }
        c1572p.f5396a.f5377a = canvas2;
        setInvalidated(false);
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: e */
    public final void mo5415e(long j4) {
        int i4 = (int) (j4 >> 32);
        int left = getLeft();
        C2963l0 c2963l0 = this.f9936s;
        if (i4 != left) {
            offsetLeftAndRight(i4 - getLeft());
            c2963l0.m5644c();
        }
        int i5 = (int) (j4 & 4294967295L);
        if (i5 != getTop()) {
            offsetTopAndBottom(i5 - getTop());
            c2963l0.m5644c();
        }
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: f */
    public final void mo5416f() {
        if (!this.f9933p || f9922B) {
            return;
        }
        AbstractC2905H.m5578t(this);
        setInvalidated(false);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: g */
    public final boolean mo5417g(long j4) {
        AbstractC1545D abstractC1545D;
        float fM2722d = C1506c.m2722d(j4);
        float fM2723e = C1506c.m2723e(j4);
        if (this.f9931n) {
            if (0.0f > fM2722d || fM2722d >= getWidth() || 0.0f > fM2723e || fM2723e >= getHeight()) {
                return false;
            }
        } else if (getClipToOutline()) {
            C2969o0 c2969o0 = this.f9930m;
            if (c2969o0.f10168m && (abstractC1545D = c2969o0.f10158c) != null) {
                return AbstractC2905H.m5572n(abstractC1545D, C1506c.m2722d(j4), C1506c.m2723e(j4));
            }
            return true;
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C2953g0 getContainer() {
        return this.f9927j;
    }

    public long getLayerId() {
        return this.f9939v;
    }

    public final C2974r getOwnerView() {
        return this.f9926i;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC2896C0.m5554a(this.f9926i);
        }
        return -1L;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: h */
    public final void mo5418h(C1505b c1505b, boolean z4) {
        C2963l0 c2963l0 = this.f9936s;
        if (!z4) {
            AbstractC1570n.m2970k(c2963l0.m5643b(this), c1505b);
            return;
        }
        float[] fArrM5642a = c2963l0.m5642a(this);
        if (fArrM5642a != null) {
            AbstractC1570n.m2970k(fArrM5642a, c1505b);
            return;
        }
        c1505b.f5250a = 0.0f;
        c1505b.f5251b = 0.0f;
        c1505b.f5252c = 0.0f;
        c1505b.f5253d = 0.0f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f9938u;
    }

    @Override // p186q0.InterfaceC2770e0
    /* JADX INFO: renamed from: i */
    public final void mo5419i(InterfaceC1571o interfaceC1571o, C2003b c2003b) {
        boolean z4 = getElevation() > 0.0f;
        this.f9934q = z4;
        if (z4) {
            interfaceC1571o.mo2946r();
        }
        this.f9927j.m5639a(interfaceC1571o, this, getDrawingTime());
        if (this.f9934q) {
            interfaceC1571o.mo2941m();
        }
    }

    @Override // android.view.View, p186q0.InterfaceC2770e0
    public final void invalidate() {
        if (this.f9933p) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f9926i.invalidate();
    }

    /* JADX INFO: renamed from: j */
    public final void m5556j() {
        Rect rect;
        if (this.f9931n) {
            Rect rect2 = this.f9932o;
            if (rect2 == null) {
                this.f9932o = new Rect(0, 0, getWidth(), getHeight());
            } else {
                AbstractC3284h.m5895b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f9932o;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }
}
