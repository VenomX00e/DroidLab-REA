package p058M0;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.C1760Y;
import androidx.lifecycle.InterfaceC1759X;
import com.lightsourcelabs.droidlab.R;
import java.util.UUID;
import p002A1.C0017c;
import p008B2.C0039g;
import p010C.C0051g;
import p013C2.C0090P;
import p018D2.C0232T;
import p019D3.AbstractC0387h;
import p035H.AbstractC0689S0;
import p035H.C0654A0;
import p035H.C0669I;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.C0737o;
import p035H.C0741q;
import p035H.C0752v0;
import p045J0.C0912h;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p071P.C1192b;
import p079R.C1304v;
import p107Z.C1506c;
import p167m.C2528a;
import p177o0.InterfaceC2644j;
import p183p2.AbstractC2686a;
import p191r0.AbstractC2940a;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1071v extends AbstractC2940a {

    /* JADX INFO: renamed from: A */
    public final C0732l0 f3969A;

    /* JADX INFO: renamed from: B */
    public C0912h f3970B;

    /* JADX INFO: renamed from: C */
    public final C0669I f3971C;

    /* JADX INFO: renamed from: D */
    public final Rect f3972D;

    /* JADX INFO: renamed from: E */
    public final C1304v f3973E;

    /* JADX INFO: renamed from: F */
    public Object f3974F;

    /* JADX INFO: renamed from: G */
    public final C0732l0 f3975G;

    /* JADX INFO: renamed from: H */
    public boolean f3976H;

    /* JADX INFO: renamed from: I */
    public final int[] f3977I;

    /* JADX INFO: renamed from: q */
    public InterfaceC3202a f3978q;

    /* JADX INFO: renamed from: r */
    public C1075z f3979r;

    /* JADX INFO: renamed from: s */
    public String f3980s;

    /* JADX INFO: renamed from: t */
    public final View f3981t;

    /* JADX INFO: renamed from: u */
    public final C1073x f3982u;

    /* JADX INFO: renamed from: v */
    public final WindowManager f3983v;

    /* JADX INFO: renamed from: w */
    public final WindowManager.LayoutParams f3984w;

    /* JADX INFO: renamed from: x */
    public InterfaceC1074y f3985x;

    /* JADX INFO: renamed from: y */
    public EnumC0914j f3986y;

    /* JADX INFO: renamed from: z */
    public final C0732l0 f3987z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071v(InterfaceC3202a interfaceC3202a, C1075z c1075z, String str, View view, InterfaceC0906b interfaceC0906b, InterfaceC1074y interfaceC1074y, UUID uuid) {
        super(view.getContext());
        C1073x c1072w = Build.VERSION.SDK_INT >= 29 ? new C1072w() : new C1073x();
        this.f3978q = interfaceC3202a;
        this.f3979r = c1075z;
        this.f3980s = str;
        this.f3981t = view;
        this.f3982u = c1072w;
        Object systemService = view.getContext().getSystemService("window");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f3983v = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C1075z c1075z2 = this.f3979r;
        boolean zM1934c = AbstractC1065p.m1934c(view);
        c1075z2.getClass();
        int i4 = c1075z2.f3988a;
        if (zM1934c) {
            i4 |= 8192;
        } else if (!zM1934c) {
            i4 &= -8193;
        }
        layoutParams.flags = i4;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f3984w = layoutParams;
        this.f3985x = interfaceC1074y;
        this.f3986y = EnumC0914j.f3546i;
        C0702Z c0702z = C0702Z.f2914n;
        this.f3987z = C0713d.m1369G(null, c0702z);
        this.f3969A = C0713d.m1369G(null, c0702z);
        C0051g c0051g = new C0051g(9, this);
        C0039g c0039g = AbstractC0689S0.f2868a;
        this.f3971C = new C0669I(c0051g, null);
        this.f3972D = new Rect();
        this.f3973E = new C1304v(new C1059j(this, 2));
        setId(android.R.id.content);
        AbstractC1750N.m3582g(this, AbstractC1750N.m3580e(view));
        setTag(R.id.view_tree_view_model_store_owner, (InterfaceC1759X) AbstractC0387h.m898b0(AbstractC0387h.m900d0(AbstractC0387h.m899c0(view, C1760Y.f6108m), C1760Y.f6109n)));
        setTag(R.id.view_tree_saved_state_registry_owner, C2528a.m4943l(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC0906b.mo1711r((float) 8));
        setOutlineProvider(new C0232T(1));
        this.f3975G = C0713d.m1369G(AbstractC1069t.f3964a, c0702z);
        this.f3977I = new int[2];
    }

    private final InterfaceC3206e getContent() {
        return (InterfaceC3206e) this.f3975G.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2644j getParentLayoutCoordinates() {
        return (InterfaceC2644j) this.f3969A.getValue();
    }

    private final void setContent(InterfaceC3206e interfaceC3206e) {
        this.f3975G.setValue(interfaceC3206e);
    }

    private final void setParentLayoutCoordinates(InterfaceC2644j interfaceC2644j) {
        this.f3969A.setValue(interfaceC2644j);
    }

    @Override // p191r0.AbstractC2940a
    /* JADX INFO: renamed from: a */
    public final void mo1939a(C0741q c0741q, int i4) {
        c0741q.m1447T(-857613600);
        if ((((c0741q.m1467i(this) ? 4 : 2) | i4) & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            getContent().mo63f(c0741q, 0);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0654A0(i4, 3, this);
        }
    }

    @Override // p191r0.AbstractC2940a
    /* JADX INFO: renamed from: d */
    public final void mo1940d(boolean z4, int i4, int i5, int i6, int i7) {
        super.mo1940d(z4, i4, i5, i6, i7);
        this.f3979r.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f3984w;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.f3982u.getClass();
        this.f3983v.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4) {
            this.f3979r.getClass();
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                InterfaceC3202a interfaceC3202a = this.f3978q;
                if (interfaceC3202a != null) {
                    interfaceC3202a.mo135a();
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p191r0.AbstractC2940a
    /* JADX INFO: renamed from: e */
    public final void mo1941e(int i4, int i5) {
        this.f3979r.getClass();
        super.mo1941e(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f3971C.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f3984w;
    }

    public final EnumC0914j getParentLayoutDirection() {
        return this.f3986y;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C0913i m6126getPopupContentSizebOM6tXw() {
        return (C0913i) this.f3987z.getValue();
    }

    public final InterfaceC1074y getPositionProvider() {
        return this.f3985x;
    }

    @Override // p191r0.AbstractC2940a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f3976H;
    }

    public AbstractC2940a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f3980s;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m1942h(C0737o c0737o, C1192b c1192b) {
        setParentCompositionContext(c0737o);
        setContent(c1192b);
        this.f3976H = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m1943i(InterfaceC3202a interfaceC3202a, C1075z c1075z, String str, EnumC0914j enumC0914j) {
        int i4;
        this.f3978q = interfaceC3202a;
        this.f3980s = str;
        if (!AbstractC3284h.m5894a(this.f3979r, c1075z)) {
            c1075z.getClass();
            this.f3979r = c1075z;
            boolean zM1934c = AbstractC1065p.m1934c(this.f3981t);
            int i5 = c1075z.f3988a;
            if (zM1934c) {
                i5 |= 8192;
            } else if (!zM1934c) {
                i5 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.f3984w;
            layoutParams.flags = i5;
            this.f3982u.getClass();
            this.f3983v.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = enumC0914j.ordinal();
        if (iOrdinal != 0) {
            i4 = 1;
            if (iOrdinal != 1) {
                throw new C0017c();
            }
        } else {
            i4 = 0;
        }
        super.setLayoutDirection(i4);
    }

    /* JADX INFO: renamed from: j */
    public final void m1944j() {
        InterfaceC2644j parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.mo5104C()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jMo5105G = parentLayoutCoordinates.mo5105G();
            long jMo5106e = parentLayoutCoordinates.mo5106e(0L);
            long jM5192d = AbstractC2686a.m5192d(Math.round(C1506c.m2722d(jMo5106e)), Math.round(C1506c.m2723e(jMo5106e)));
            int i4 = (int) (jM5192d >> 32);
            int i5 = (int) (jM5192d & 4294967295L);
            C0912h c0912h = new C0912h(i4, i5, ((int) (jMo5105G >> 32)) + i4, ((int) (jMo5105G & 4294967295L)) + i5);
            if (c0912h.equals(this.f3970B)) {
                return;
            }
            this.f3970B = c0912h;
            m1946l();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1945k(InterfaceC2644j interfaceC2644j) {
        setParentLayoutCoordinates(interfaceC2644j);
        m1944j();
    }

    /* JADX INFO: renamed from: l */
    public final void m1946l() {
        C0913i c0913iM6126getPopupContentSizebOM6tXw;
        C0912h c0912h = this.f3970B;
        if (c0912h == null || (c0913iM6126getPopupContentSizebOM6tXw = m6126getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j4 = c0913iM6126getPopupContentSizebOM6tXw.f3545a;
        C1073x c1073x = this.f3982u;
        c1073x.getClass();
        View view = this.f3981t;
        Rect rect = this.f3972D;
        view.getWindowVisibleDisplayFrame(rect);
        long jM6040e = AbstractC3457a.m6040e(rect.right - rect.left, rect.bottom - rect.top);
        C3294r c3294r = new C3294r();
        c3294r.f11163i = 0L;
        this.f3973E.m2342c(this, C1057h.f3939o, new C1070u(c3294r, this, c0912h, jM6040e, j4));
        long j5 = c3294r.f11163i;
        WindowManager.LayoutParams layoutParams = this.f3984w;
        layoutParams.x = (int) (j5 >> 32);
        layoutParams.y = (int) (j5 & 4294967295L);
        this.f3979r.getClass();
        c1073x.mo1947a(this, (int) (jM6040e >> 32), (int) (jM6040e & 4294967295L));
        this.f3983v.updateViewLayout(this, layoutParams);
    }

    @Override // p191r0.AbstractC2940a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3973E.m2343d();
        this.f3979r.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f3974F == null) {
            this.f3974F = AbstractC1067r.m1935a(this.f3978q);
        }
        AbstractC1067r.m1936b(this, this.f3974F);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1304v c1304v = this.f3973E;
        C0090P c0090p = c1304v.f4738g;
        if (c0090p != null) {
            c0090p.m174c();
        }
        c1304v.m2341b();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC1067r.m1937c(this, this.f3974F);
        }
        this.f3974F = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.f3979r.getClass();
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            InterfaceC3202a interfaceC3202a = this.f3978q;
            if (interfaceC3202a != null) {
                interfaceC3202a.mo135a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            InterfaceC3202a interfaceC3202a2 = this.f3978q;
            if (interfaceC3202a2 != null) {
                interfaceC3202a2.mo135a();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
    }

    public final void setParentLayoutDirection(EnumC0914j enumC0914j) {
        this.f3986y = enumC0914j;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m6127setPopupContentSizefhxjrPA(C0913i c0913i) {
        this.f3987z.setValue(c0913i);
    }

    public final void setPositionProvider(InterfaceC1074y interfaceC1074y) {
        this.f3985x = interfaceC1074y;
    }

    public final void setTestTag(String str) {
        this.f3980s = str;
    }
}
