package p127d0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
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
import p123c0.C1848b;
import p131e0.AbstractC2024a;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: d0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2010i implements InterfaceC2005d {

    /* JADX INFO: renamed from: v */
    public static final C2009h f6973v = new C2009h();

    /* JADX INFO: renamed from: b */
    public final AbstractC2024a f6974b;

    /* JADX INFO: renamed from: c */
    public final C1572p f6975c;

    /* JADX INFO: renamed from: d */
    public final C2014m f6976d;

    /* JADX INFO: renamed from: e */
    public final Resources f6977e;

    /* JADX INFO: renamed from: f */
    public final Rect f6978f;

    /* JADX INFO: renamed from: g */
    public int f6979g;

    /* JADX INFO: renamed from: h */
    public int f6980h;

    /* JADX INFO: renamed from: i */
    public long f6981i;

    /* JADX INFO: renamed from: j */
    public boolean f6982j;

    /* JADX INFO: renamed from: k */
    public boolean f6983k;

    /* JADX INFO: renamed from: l */
    public boolean f6984l;

    /* JADX INFO: renamed from: m */
    public final int f6985m;

    /* JADX INFO: renamed from: n */
    public int f6986n;

    /* JADX INFO: renamed from: o */
    public float f6987o;

    /* JADX INFO: renamed from: p */
    public boolean f6988p;

    /* JADX INFO: renamed from: q */
    public float f6989q;

    /* JADX INFO: renamed from: r */
    public float f6990r;

    /* JADX INFO: renamed from: s */
    public long f6991s;

    /* JADX INFO: renamed from: t */
    public long f6992t;

    /* JADX INFO: renamed from: u */
    public float f6993u;

    public C2010i(AbstractC2024a abstractC2024a) {
        C1572p c1572p = new C1572p();
        C1848b c1848b = new C1848b();
        this.f6974b = abstractC2024a;
        this.f6975c = c1572p;
        C2014m c2014m = new C2014m(abstractC2024a, c1572p, c1848b);
        this.f6976d = c2014m;
        this.f6977e = abstractC2024a.getResources();
        this.f6978f = new Rect();
        abstractC2024a.addView(c2014m);
        c2014m.setClipBounds(null);
        this.f6981i = 0L;
        View.generateViewId();
        this.f6985m = 3;
        this.f6986n = 0;
        this.f6987o = 1.0f;
        this.f6989q = 1.0f;
        this.f6990r = 1.0f;
        long j4 = C1574r.f5398b;
        this.f6991s = j4;
        this.f6992t = j4;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: A */
    public final void mo4181A(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6992t = j4;
            C2015n.f7008a.m4260c(this.f6976d, AbstractC1570n.m2977r(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: B */
    public final Matrix mo4182B() {
        return this.f6976d.getMatrix();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: C */
    public final float mo4183C() {
        return 0.0f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: D */
    public final void mo4184D(InterfaceC0906b interfaceC0906b, EnumC0914j enumC0914j, C2003b c2003b, InterfaceC3204c interfaceC3204c) {
        C2014m c2014m = this.f6976d;
        ViewParent parent = c2014m.getParent();
        AbstractC2024a abstractC2024a = this.f6974b;
        if (parent == null) {
            abstractC2024a.addView(c2014m);
        }
        c2014m.f7004o = interfaceC0906b;
        c2014m.f7005p = enumC0914j;
        c2014m.f7006q = interfaceC3204c;
        c2014m.f7007r = c2003b;
        if (c2014m.isAttachedToWindow()) {
            c2014m.setVisibility(4);
            c2014m.setVisibility(0);
            try {
                C1572p c1572p = this.f6975c;
                C2009h c2009h = f6973v;
                C1560d c1560d = c1572p.f5396a;
                Canvas canvas = c1560d.f5377a;
                c1560d.f5377a = c2009h;
                abstractC2024a.m4263a(c1560d, c2014m, c2014m.getDrawingTime());
                c1572p.f5396a.f5377a = canvas;
            } catch (Throwable unused) {
            }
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
        Rect rect;
        boolean z4 = this.f6982j;
        C2014m c2014m = this.f6976d;
        if (z4) {
            if (!mo4205n() || this.f6983k) {
                rect = null;
            } else {
                rect = this.f6978f;
                rect.left = 0;
                rect.top = 0;
                rect.right = c2014m.getWidth();
                rect.bottom = c2014m.getHeight();
            }
            c2014m.setClipBounds(rect);
        }
        if (AbstractC1561e.m2948a(interfaceC1571o).isHardwareAccelerated()) {
            this.f6974b.m4263a(interfaceC1571o, c2014m, c2014m.getDrawingTime());
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: G */
    public final float mo4187G() {
        return this.f6990r;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: H */
    public final float mo4188H() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: I */
    public final int mo4189I() {
        return this.f6985m;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: J */
    public final void mo4190J(long j4) {
        boolean zM5177G = AbstractC2686a.m5177G(j4);
        C2014m c2014m = this.f6976d;
        if (!zM5177G) {
            this.f6988p = false;
            c2014m.setPivotX(C1506c.m2722d(j4));
            c2014m.setPivotY(C1506c.m2723e(j4));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                C2015n.f7008a.m4258a(c2014m);
                return;
            }
            this.f6988p = true;
            c2014m.setPivotX(((int) (this.f6981i >> 32)) / 2.0f);
            c2014m.setPivotY(((int) (this.f6981i & 4294967295L)) / 2.0f);
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: K */
    public final long mo4191K() {
        return this.f6991s;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: a */
    public final float mo4192a() {
        return this.f6987o;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: b */
    public final void mo4193b(float f) {
        this.f6987o = f;
        this.f6976d.setAlpha(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: c */
    public final void mo4194c() {
        this.f6976d.setTranslationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: d */
    public final void mo4195d() {
        this.f6976d.setRotationY(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: e */
    public final void mo4196e(float f) {
        this.f6989q = f;
        this.f6976d.setScaleX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: f */
    public final void mo4197f() {
        this.f6974b.removeViewInLayout(this.f6976d);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: g */
    public final void mo4198g() {
        this.f6976d.setTranslationX(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: h */
    public final void mo4199h() {
        this.f6976d.setRotation(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: i */
    public final void mo4200i(float f) {
        this.f6990r = f;
        this.f6976d.setScaleY(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: j */
    public final void mo4201j(float f) {
        this.f6976d.setCameraDistance(f * this.f6977e.getDisplayMetrics().densityDpi);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: l */
    public final void mo4203l(Outline outline) {
        C2014m c2014m = this.f6976d;
        c2014m.f7002m = outline;
        c2014m.invalidateOutline();
        if (mo4205n() && outline != null) {
            c2014m.setClipToOutline(true);
            if (this.f6984l) {
                this.f6984l = false;
                this.f6982j = true;
            }
        }
        this.f6983k = outline != null;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: m */
    public final void mo4204m(float f) {
        this.f6993u = f;
        this.f6976d.setRotationX(f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: n */
    public final boolean mo4205n() {
        return this.f6984l || this.f6976d.getClipToOutline();
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: o */
    public final float mo4206o() {
        return this.f6989q;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: p */
    public final float mo4207p() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: q */
    public final long mo4208q() {
        return this.f6992t;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: r */
    public final void mo4209r(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6991s = j4;
            C2015n.f7008a.m4259b(this.f6976d, AbstractC1570n.m2977r(j4));
        }
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: s */
    public final float mo4210s() {
        return this.f6976d.getCameraDistance() / this.f6977e.getDisplayMetrics().densityDpi;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: t */
    public final void mo4211t() {
        this.f6976d.setElevation(0.0f);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: u */
    public final void mo4212u(long j4, int i4, int i5) {
        boolean zM1718a = C0913i.m1718a(this.f6981i, j4);
        C2014m c2014m = this.f6976d;
        if (zM1718a) {
            int i6 = this.f6979g;
            if (i6 != i4) {
                c2014m.offsetLeftAndRight(i4 - i6);
            }
            int i7 = this.f6980h;
            if (i7 != i5) {
                c2014m.offsetTopAndBottom(i5 - i7);
            }
        } else {
            if (mo4205n()) {
                this.f6982j = true;
            }
            int i8 = (int) (j4 >> 32);
            int i9 = (int) (4294967295L & j4);
            c2014m.layout(i4, i5, i4 + i8, i5 + i9);
            this.f6981i = j4;
            if (this.f6988p) {
                c2014m.setPivotX(i8 / 2.0f);
                c2014m.setPivotY(i9 / 2.0f);
            }
        }
        this.f6979g = i4;
        this.f6980h = i5;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: v */
    public final float mo4213v() {
        return 0.0f;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: w */
    public final void mo4214w(boolean z4) {
        boolean z5 = false;
        this.f6984l = z4 && !this.f6983k;
        this.f6982j = true;
        if (z4 && this.f6983k) {
            z5 = true;
        }
        this.f6976d.setClipToOutline(z5);
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: x */
    public final int mo4215x() {
        return this.f6986n;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: y */
    public final float mo4216y() {
        return this.f6993u;
    }

    @Override // p127d0.InterfaceC2005d
    /* JADX INFO: renamed from: z */
    public final void mo4217z(int i4) {
        this.f6986n = i4;
        C2014m c2014m = this.f6976d;
        boolean z4 = true;
        if (i4 == 1 || this.f6985m != 3) {
            c2014m.setLayerType(2, null);
            c2014m.setCanUseCompositingLayer$ui_graphics_release(true);
            return;
        }
        if (i4 == 1) {
            c2014m.setLayerType(2, null);
        } else if (i4 == 2) {
            c2014m.setLayerType(0, null);
            z4 = false;
        } else {
            c2014m.setLayerType(0, null);
        }
        c2014m.setCanUseCompositingLayer$ui_graphics_release(z4);
    }
}
