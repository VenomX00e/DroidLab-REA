package p191r0;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.InterfaceC1783w;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import p018D2.ViewOnAttachStateChangeListenerC0368x;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0578a;
import p029F3.AbstractC0624y;
import p029F3.C0589f0;
import p029F3.C0601l0;
import p029F3.EnumC0622w;
import p034G3.AbstractC0652e;
import p034G3.C0651d;
import p035H.AbstractC0747t;
import p035H.C0654A0;
import p035H.C0662E0;
import p035H.C0694V;
import p035H.C0702Z;
import p035H.C0736n0;
import p035H.C0741q;
import p035H.EnumC0754w0;
import p035H.InterfaceC0705a0;
import p053K3.C0983c;
import p055L1.ViewOnAttachStateChangeListenerC1024j;
import p061M3.C1090e;
import p071P.C1192b;
import p074P2.C1240i;
import p087T.C1353a;
import p087T.InterfaceC1366n;
import p111a.AbstractC1541a;
import p152i3.C2243j;
import p156j3.AbstractC2350m;
import p171m3.C2543d;
import p171m3.C2548i;
import p171m3.InterfaceC2547h;
import p186q0.C2740E;
import p186q0.InterfaceC2772f0;
import p216w3.C3295s;

/* JADX INFO: renamed from: r0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2940a extends ViewGroup {

    /* JADX INFO: renamed from: i */
    public WeakReference f10058i;

    /* JADX INFO: renamed from: j */
    public IBinder f10059j;

    /* JADX INFO: renamed from: k */
    public C2933V0 f10060k;

    /* JADX INFO: renamed from: l */
    public AbstractC0747t f10061l;

    /* JADX INFO: renamed from: m */
    public C2740E f10062m;

    /* JADX INFO: renamed from: n */
    public boolean f10063n;

    /* JADX INFO: renamed from: o */
    public boolean f10064o;

    /* JADX INFO: renamed from: p */
    public boolean f10065p;

    public AbstractC2940a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC0368x viewOnAttachStateChangeListenerC0368x = new ViewOnAttachStateChangeListenerC0368x(4, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0368x);
        C1240i c1240i = new C1240i(9);
        AbstractC1541a.m2804J(this).f7383a.add(c1240i);
        this.f10062m = new C2740E(this, viewOnAttachStateChangeListenerC0368x, c1240i, 2);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC0747t abstractC0747t) {
        if (this.f10061l != abstractC0747t) {
            this.f10061l = abstractC0747t;
            if (abstractC0747t != null) {
                this.f10058i = null;
            }
            C2933V0 c2933v0 = this.f10060k;
            if (c2933v0 != null) {
                c2933v0.m5584e();
                this.f10060k = null;
                if (isAttachedToWindow()) {
                    m5589c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f10059j != iBinder) {
            this.f10059j = iBinder;
            this.f10058i = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1939a(C0741q c0741q, int i4);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m5588b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        m5588b();
        return super.addViewInLayout(view, i4, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m5588b() {
        if (this.f10064o) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* JADX INFO: renamed from: c */
    public final void m5589c() {
        if (this.f10060k == null) {
            try {
                this.f10064o = true;
                this.f10060k = AbstractC2937X0.m5587a(this, m5590f(), new C1192b(-656146368, true, new C0654A0(9, this)));
            } finally {
                this.f10064o = false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo1940d(boolean z4, int i4, int i5, int i6, int i7) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i6 - i4) - getPaddingRight(), (i7 - i5) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo1941e(int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i4, i5);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i4)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i5)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0747t m5590f() {
        C0662E0 c0662e0;
        InterfaceC2547h interfaceC2547h;
        C0736n0 c0736n0;
        AbstractC0747t abstractC0747tM5583b = this.f10061l;
        if (abstractC0747tM5583b == null) {
            abstractC0747tM5583b = AbstractC2925R0.m5583b(this);
            if (abstractC0747tM5583b == null) {
                for (ViewParent parent = getParent(); abstractC0747tM5583b == null && (parent instanceof View); parent = parent.getParent()) {
                    abstractC0747tM5583b = AbstractC2925R0.m5583b((View) parent);
                }
            }
            if (abstractC0747tM5583b != null) {
                AbstractC0747t abstractC0747t = (!(abstractC0747tM5583b instanceof C0662E0) || ((EnumC0754w0) ((C0662E0) abstractC0747tM5583b).f2771r.getValue()).compareTo(EnumC0754w0.f3076j) > 0) ? abstractC0747tM5583b : null;
                if (abstractC0747t != null) {
                    this.f10058i = new WeakReference(abstractC0747t);
                }
            } else {
                abstractC0747tM5583b = null;
            }
            if (abstractC0747tM5583b == null) {
                WeakReference weakReference = this.f10058i;
                if (weakReference == null || (abstractC0747tM5583b = (AbstractC0747t) weakReference.get()) == null || ((abstractC0747tM5583b instanceof C0662E0) && ((EnumC0754w0) ((C0662E0) abstractC0747tM5583b).f2771r.getValue()).compareTo(EnumC0754w0.f3076j) <= 0)) {
                    abstractC0747tM5583b = null;
                }
                if (abstractC0747tM5583b == null) {
                    if (!isAttachedToWindow()) {
                        AbstractC2350m.m4566D("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC0747t abstractC0747tM5583b2 = AbstractC2925R0.m5583b(view);
                    if (abstractC0747tM5583b2 == null) {
                        ((C2910J0) AbstractC2914L0.f9988a.get()).getClass();
                        InterfaceC2547h interfaceC2547h2 = C2548i.f8781i;
                        C2243j c2243j = C2923Q.f10013u;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            interfaceC2547h = (InterfaceC2547h) C2923Q.f10013u.getValue();
                        } else {
                            interfaceC2547h = (InterfaceC2547h) C2923Q.f10014v.get();
                            if (interfaceC2547h == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        InterfaceC2547h interfaceC2547hMo1162o = interfaceC2547h.mo1162o(interfaceC2547h2);
                        InterfaceC0705a0 interfaceC0705a0 = (InterfaceC0705a0) interfaceC2547hMo1162o.mo1163s(C0702Z.f2910j);
                        if (interfaceC0705a0 != null) {
                            c0736n0 = new C0736n0(interfaceC0705a0);
                            C0694V c0694v = (C0694V) c0736n0.f2968k;
                            synchronized (c0694v.f2884a) {
                                c0694v.f2887d = false;
                            }
                        } else {
                            c0736n0 = null;
                        }
                        C3295s c3295s = new C3295s();
                        InterfaceC2547h c2965m0 = (InterfaceC1366n) interfaceC2547hMo1162o.mo1163s(C1353a.f4891w);
                        if (c2965m0 == null) {
                            c2965m0 = new C2965m0();
                            c3295s.f11164i = c2965m0;
                        }
                        if (c0736n0 != null) {
                            interfaceC2547h2 = c0736n0;
                        }
                        InterfaceC2547h interfaceC2547hMo1162o2 = interfaceC2547hMo1162o.mo1162o(interfaceC2547h2).mo1162o(c2965m0);
                        c0662e0 = new C0662E0(interfaceC2547hMo1162o2);
                        synchronized (c0662e0.f2755b) {
                            c0662e0.f2770q = true;
                        }
                        C0983c c0983cM1199b = AbstractC0624y.m1199b(interfaceC2547hMo1162o2);
                        InterfaceC1783w interfaceC1783wM3580e = AbstractC1750N.m3580e(view);
                        AbstractC1776p lifecycle = interfaceC1783wM3580e != null ? interfaceC1783wM3580e.getLifecycle() : null;
                        if (lifecycle == null) {
                            AbstractC2350m.m4567E("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1024j(view, c0662e0));
                        lifecycle.mo3597a(new C2922P0(c0983cM1199b, c0736n0, c0662e0, c3295s, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c0662e0);
                        Handler handler = view.getHandler();
                        int i4 = AbstractC0652e.f2717a;
                        InterfaceC2547h interfaceC2547h3 = new C0651d(handler, "windowRecomposer cleanup", false).f2716n;
                        C2912K0 c2912k0 = new C2912K0(c0662e0, view, null);
                        EnumC0622w enumC0622w = EnumC0622w.f2598l;
                        if ((2 & 1) != 0) {
                            interfaceC2547h3 = C2548i.f8781i;
                        }
                        if ((2 & 2) != 0) {
                            enumC0622w = EnumC0622w.f2595i;
                        }
                        InterfaceC2547h interfaceC2547hM1206i = AbstractC0624y.m1206i(C2548i.f8781i, interfaceC2547h3, true);
                        C1090e c1090e = AbstractC0557E.f2515a;
                        if (interfaceC2547hM1206i != c1090e && interfaceC2547hM1206i.mo1163s(C2543d.f8780i) == null) {
                            interfaceC2547hM1206i = interfaceC2547hM1206i.mo1162o(c1090e);
                        }
                        AbstractC0578a c0589f0 = enumC0622w == EnumC0622w.f2596j ? new C0589f0(interfaceC2547hM1206i, c2912k0) : new C0601l0(interfaceC2547hM1206i, true);
                        c0589f0.m1126g0(enumC0622w, c0589f0, c2912k0);
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0368x(5, c0589f0));
                    } else {
                        if (!(abstractC0747tM5583b2 instanceof C0662E0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c0662e0 = (C0662E0) abstractC0747tM5583b2;
                    }
                    C0662E0 c0662e1 = ((EnumC0754w0) c0662e0.f2771r.getValue()).compareTo(EnumC0754w0.f3076j) > 0 ? c0662e0 : null;
                    if (c0662e1 != null) {
                        this.f10058i = new WeakReference(c0662e1);
                    }
                    return c0662e0;
                }
            }
        }
        return abstractC0747tM5583b;
    }

    public final boolean getHasComposition() {
        return this.f10060k != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f10063n;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f10065p || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m5589c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        mo1940d(z4, i4, i5, i6, i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        m5589c();
        mo1941e(i4, i5);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i4);
    }

    public final void setParentCompositionContext(AbstractC0747t abstractC0747t) {
        setParentContext(abstractC0747t);
    }

    public final void setShowLayoutBounds(boolean z4) {
        this.f10063n = z4;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C2974r) ((InterfaceC2772f0) childAt)).setShowLayoutBounds(z4);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z4) {
        super.setTransitionGroup(z4);
        this.f10065p = true;
    }

    public final void setViewCompositionStrategy(InterfaceC2892A0 interfaceC2892A0) {
        C2740E c2740e = this.f10062m;
        if (c2740e != null) {
            c2740e.mo135a();
        }
        ((AbstractC2905H) interfaceC2892A0).getClass();
        ViewOnAttachStateChangeListenerC0368x viewOnAttachStateChangeListenerC0368x = new ViewOnAttachStateChangeListenerC0368x(4, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0368x);
        C1240i c1240i = new C1240i(9);
        AbstractC1541a.m2804J(this).f7383a.add(c1240i);
        this.f10062m = new C2740E(this, viewOnAttachStateChangeListenerC0368x, c1240i, 2);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        m5588b();
        super.addView(view, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z4) {
        m5588b();
        return super.addViewInLayout(view, i4, layoutParams, z4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        m5588b();
        super.addView(view, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m5588b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        m5588b();
        super.addView(view, i4, layoutParams);
    }
}
