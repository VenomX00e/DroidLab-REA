package p191r0;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p116ui.focus.C1660a;
import androidx.compose.p116ui.input.key.AbstractC1662a;
import androidx.compose.p116ui.input.rotary.AbstractC1664a;
import androidx.compose.p116ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.AbstractC1750N;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.InterfaceC1765e;
import androidx.lifecycle.InterfaceC1783w;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p002A1.C0017c;
import p008B2.C0039g;
import p011C0.InterfaceC0056c;
import p011C0.InterfaceC0057d;
import p013C2.C0090P;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0136w;
import p016D0.C0149c;
import p016D0.C0151e;
import p018D2.C0232T;
import p029F3.C0577Z;
import p029F3.C0623x;
import p035H.AbstractC0689S0;
import p035H.C0669I;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.C0751v;
import p035H.C0758y0;
import p044J.C0902d;
import p045J0.C0905a;
import p045J0.C0908d;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p079R.AbstractC1298p;
import p079R.C1285c;
import p079R.C1303u;
import p079R.C1304v;
import p080R0.AbstractC1312d;
import p087T.AbstractC1363k;
import p087T.InterfaceC1364l;
import p090T2.C1395b;
import p091U.C1398a;
import p091U.C1400c;
import p091U.C1401d;
import p091U.C1402e;
import p091U.C1403f;
import p091U.InterfaceC1399b;
import p094V.C1417a;
import p094V.ViewOnAttachStateChangeListenerC1419c;
import p097W.InterfaceC1424a;
import p103Y.AbstractC1461c;
import p103Y.C1459a;
import p103Y.C1462d;
import p103Y.C1464f;
import p103Y.C1475q;
import p103Y.C1476r;
import p103Y.InterfaceC1465g;
import p105Y1.C1485d;
import p107Z.C1506c;
import p107Z.C1507d;
import p110Z2.C1522a;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1549H;
import p112a0.C1560d;
import p112a0.C1572p;
import p112a0.InterfaceC1579w;
import p113a1.AbstractC1583A;
import p113a1.AbstractC1584B;
import p139g0.InterfaceC2127a;
import p144h0.C2136a;
import p144h0.C2138c;
import p144h0.InterfaceC2137b;
import p152i3.C2246m;
import p152i3.InterfaceC2234a;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p158k0.C2384c;
import p158k0.C2387f;
import p158k0.C2396o;
import p158k0.C2397p;
import p158k0.C2398q;
import p158k0.C2403v;
import p158k0.InterfaceC2391j;
import p158k0.InterfaceC2392k;
import p167m.C2528a;
import p168m0.C2530a;
import p171m3.InterfaceC2547h;
import p176o.C2585D;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2626I;
import p177o0.C2627J;
import p177o0.C2655u;
import p177o0.InterfaceC2658x;
import p181p0.C2676c;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2737B;
import p186q0.C2738C;
import p186q0.C2742G;
import p186q0.C2744I;
import p186q0.C2749N;
import p186q0.C2750O;
import p186q0.C2776h0;
import p186q0.C2788n0;
import p186q0.C2789o;
import p186q0.C2793q;
import p186q0.InterfaceC2770e0;
import p186q0.InterfaceC2772f0;
import p186q0.InterfaceC2782k0;
import p186q0.InterfaceC2784l0;
import p190r.AbstractC2864i;
import p208v0.C3197l;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p213w0.C3243d;
import p213w0.C3252m;
import p213w0.C3253n;
import p213w0.C3255p;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: r0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2974r extends ViewGroup implements InterfaceC2772f0, InterfaceC2784l0, InterfaceC1765e {

    /* JADX INFO: renamed from: F0 */
    public static Class f10181F0;

    /* JADX INFO: renamed from: G0 */
    public static Method f10182G0;

    /* JADX INFO: renamed from: A */
    public ArrayList f10183A;

    /* JADX INFO: renamed from: A0 */
    public final C2972q f10184A0;

    /* JADX INFO: renamed from: B */
    public boolean f10185B;

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC2932V f10186B0;

    /* JADX INFO: renamed from: C */
    public final C2384c f10187C;

    /* JADX INFO: renamed from: C0 */
    public boolean f10188C0;

    /* JADX INFO: renamed from: D */
    public final C1395b f10189D;

    /* JADX INFO: renamed from: D0 */
    public final C3197l f10190D0;

    /* JADX INFO: renamed from: E */
    public InterfaceC3204c f10191E;

    /* JADX INFO: renamed from: E0 */
    public final C2961k0 f10192E0;

    /* JADX INFO: renamed from: F */
    public final C1398a f10193F;

    /* JADX INFO: renamed from: G */
    public boolean f10194G;

    /* JADX INFO: renamed from: H */
    public final C2954h f10195H;

    /* JADX INFO: renamed from: I */
    public final C2776h0 f10196I;

    /* JADX INFO: renamed from: J */
    public boolean f10197J;

    /* JADX INFO: renamed from: K */
    public C2930U f10198K;

    /* JADX INFO: renamed from: L */
    public C2953g0 f10199L;

    /* JADX INFO: renamed from: M */
    public C0905a f10200M;

    /* JADX INFO: renamed from: N */
    public boolean f10201N;

    /* JADX INFO: renamed from: O */
    public final C2750O f10202O;

    /* JADX INFO: renamed from: P */
    public final C2928T f10203P;

    /* JADX INFO: renamed from: Q */
    public long f10204Q;

    /* JADX INFO: renamed from: R */
    public final int[] f10205R;

    /* JADX INFO: renamed from: S */
    public final float[] f10206S;

    /* JADX INFO: renamed from: T */
    public final float[] f10207T;

    /* JADX INFO: renamed from: U */
    public long f10208U;

    /* JADX INFO: renamed from: V */
    public boolean f10209V;

    /* JADX INFO: renamed from: W */
    public long f10210W;

    /* JADX INFO: renamed from: a0 */
    public boolean f10211a0;

    /* JADX INFO: renamed from: b0 */
    public final C0732l0 f10212b0;

    /* JADX INFO: renamed from: c0 */
    public final C0669I f10213c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC3204c f10214d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewTreeObserverOnGlobalLayoutListenerC2956i f10215e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewTreeObserverOnScrollChangedListenerC2958j f10216f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewTreeObserverOnTouchModeChangeListenerC2960k f10217g0;

    /* JADX INFO: renamed from: h0 */
    public final C0149c f10218h0;

    /* JADX INFO: renamed from: i */
    public long f10219i;

    /* JADX INFO: renamed from: i0 */
    public final C0151e f10220i0;

    /* JADX INFO: renamed from: j */
    public final boolean f10221j;

    /* JADX INFO: renamed from: j0 */
    public final AtomicReference f10222j0;

    /* JADX INFO: renamed from: k */
    public final C2738C f10223k;

    /* JADX INFO: renamed from: k0 */
    public final C2961k0 f10224k0;

    /* JADX INFO: renamed from: l */
    public final C0732l0 f10225l;

    /* JADX INFO: renamed from: l0 */
    public final C2961k0 f10226l0;

    /* JADX INFO: renamed from: m */
    public final C1660a f10227m;

    /* JADX INFO: renamed from: m0 */
    public final C0732l0 f10228m0;

    /* JADX INFO: renamed from: n */
    public InterfaceC2547h f10229n;

    /* JADX INFO: renamed from: n0 */
    public int f10230n0;

    /* JADX INFO: renamed from: o */
    public final ViewOnDragListenerC2951f0 f10231o;

    /* JADX INFO: renamed from: o0 */
    public final C0732l0 f10232o0;

    /* JADX INFO: renamed from: p */
    public final C2908I0 f10233p;

    /* JADX INFO: renamed from: p0 */
    public final C1485d f10234p0;

    /* JADX INFO: renamed from: q */
    public final C1572p f10235q;

    /* JADX INFO: renamed from: q0 */
    public final C2138c f10236q0;

    /* JADX INFO: renamed from: r */
    public final C2736A f10237r;

    /* JADX INFO: renamed from: r0 */
    public final C2676c f10238r0;

    /* JADX INFO: renamed from: s */
    public final C2974r f10239s;

    /* JADX INFO: renamed from: s0 */
    public final C2961k0 f10240s0;

    /* JADX INFO: renamed from: t */
    public final C3253n f10241t;

    /* JADX INFO: renamed from: t0 */
    public MotionEvent f10242t0;

    /* JADX INFO: renamed from: u */
    public final C2893B f10243u;

    /* JADX INFO: renamed from: u0 */
    public long f10244u0;

    /* JADX INFO: renamed from: v */
    public ViewOnAttachStateChangeListenerC1419c f10245v;

    /* JADX INFO: renamed from: v0 */
    public final C1522a f10246v0;

    /* JADX INFO: renamed from: w */
    public final C2952g f10247w;

    /* JADX INFO: renamed from: w0 */
    public final C0902d f10248w0;

    /* JADX INFO: renamed from: x */
    public final C0039g f10249x;

    /* JADX INFO: renamed from: x0 */
    public final RunnableC0136w f10250x0;

    /* JADX INFO: renamed from: y */
    public final C1403f f10251y;

    /* JADX INFO: renamed from: y0 */
    public final RunnableC0104c f10252y0;

    /* JADX INFO: renamed from: z */
    public final ArrayList f10253z;

    /* JADX INFO: renamed from: z0 */
    public boolean f10254z0;

    /* JADX WARN: Type inference failed for: r3v15, types: [r0.i] */
    /* JADX WARN: Type inference failed for: r3v16, types: [r0.j] */
    /* JADX WARN: Type inference failed for: r3v17, types: [r0.k] */
    public C2974r(Context context, InterfaceC2547h interfaceC2547h) {
        EnumC0914j enumC0914j;
        super(context);
        this.f10219i = 9205357640488583168L;
        this.f10221j = true;
        this.f10223k = new C2738C();
        C0908d c0908dM2374b = AbstractC1312d.m2374b(context);
        C0702Z c0702z = C0702Z.f2912l;
        this.f10225l = C0713d.m1369G(c0908dM2374b, c0702z);
        C3243d c3243d = new C3243d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c3243d);
        int i4 = 0;
        int i5 = 0;
        this.f10227m = new C1660a(new C0577Z(1, this, C2974r.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", i5, i4, 1), new C2966n(2, this, C2974r.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 0), new C1462d(0, this, C2974r.class, "onClearFocusForOwner", "onClearFocusForOwner()V", i5, i4, 3), new C2968o(this, C2974r.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        ViewOnDragListenerC2951f0 viewOnDragListenerC2951f0 = new ViewOnDragListenerC2951f0();
        this.f10229n = interfaceC2547h;
        this.f10231o = viewOnDragListenerC2951f0;
        this.f10233p = new C2908I0();
        int i6 = 0;
        InterfaceC1364l interfaceC1364lM3299a = AbstractC1662a.m3299a(new C2970p(this, i6));
        InterfaceC1364l interfaceC1364lM3301a = AbstractC1664a.m3301a();
        this.f10235q = new C1572p();
        C2736A c2736a = new C2736A(3);
        InterfaceC2658x interfaceC2658x = c2736a.f9334w;
        C2627J c2627j = C2627J.f8995a;
        if (!AbstractC3284h.m5894a(interfaceC2658x, c2627j)) {
            c2736a.f9334w = c2627j;
            c2736a.m5266z();
        }
        c2736a.m5240S(getDensity());
        c2736a.m5242U(emptySemanticsElement.mo2415d(interfaceC1364lM3301a).mo2415d(interfaceC1364lM3299a).mo2415d(((C1660a) getFocusOwner()).f5818g).mo2415d(viewOnDragListenerC2951f0.f10106c));
        this.f10237r = c2736a;
        this.f10239s = this;
        this.f10241t = new C3253n(getRoot(), c3243d);
        C2893B c2893b = new C2893B(this);
        this.f10243u = c2893b;
        this.f10245v = new ViewOnAttachStateChangeListenerC1419c(this, new C1462d(0, this, AbstractC2905H.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0, 2));
        C2952g c2952g = new C2952g();
        Object systemService = context.getSystemService("accessibility");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f10247w = c2952g;
        this.f10249x = new C0039g(this);
        this.f10251y = new C1403f();
        this.f10253z = new ArrayList();
        this.f10187C = new C2384c();
        C2736A root = getRoot();
        C1395b c1395b = new C1395b();
        c1395b.f4991b = root;
        c1395b.f4992c = new C0039g((C2793q) root.f9309C.f3043c);
        c1395b.f4993d = new C2396o(0);
        c1395b.f4994e = new C2789o();
        this.f10189D = c1395b;
        this.f10191E = C2964m.f10149k;
        this.f10193F = new C1398a(this, getAutofillTree());
        this.f10195H = new C2954h(context);
        this.f10196I = new C2776h0(new C2970p(this, 1));
        this.f10202O = new C2750O(getRoot());
        this.f10203P = new C2928T(ViewConfiguration.get(context));
        this.f10204Q = AbstractC2686a.m5192d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f10205R = new int[]{0, 0};
        float[] fArrM2967h = AbstractC1570n.m2967h();
        this.f10206S = AbstractC1570n.m2967h();
        this.f10207T = AbstractC1570n.m2967h();
        this.f10208U = -1L;
        this.f10210W = 9187343241974906880L;
        this.f10211a0 = true;
        C0702Z c0702z2 = C0702Z.f2914n;
        this.f10212b0 = C0713d.m1369G(null, c0702z2);
        C2972q c2972q = new C2972q(this, 1);
        C0039g c0039g = AbstractC0689S0.f2868a;
        this.f10213c0 = new C0669I(c2972q, null);
        this.f10215e0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: r0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f10113i.m5666H();
            }
        };
        this.f10216f0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: r0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f10116a.m5666H();
            }
        };
        this.f10217g0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: r0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z4) {
                this.f10136i.f10236q0.f7396a.setValue(new C2136a(z4 ? 1 : 2));
            }
        };
        this.f10218h0 = new C0149c(getView(), this);
        C0151e c0151e = new C0151e();
        new AtomicReference(null);
        this.f10220i0 = c0151e;
        this.f10222j0 = new AtomicReference(null);
        getTextInputService();
        this.f10224k0 = new C2961k0();
        this.f10226l0 = new C2961k0();
        this.f10228m0 = C0713d.m1369G(AbstractC3457a.m6063t(context), c0702z);
        Configuration configuration = context.getResources().getConfiguration();
        int i7 = Build.VERSION.SDK_INT;
        this.f10230n0 = i7 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        EnumC0914j enumC0914j2 = EnumC0914j.f3546i;
        if (layoutDirection != 0) {
            enumC0914j = layoutDirection != 1 ? null : EnumC0914j.f3547j;
        } else {
            enumC0914j = enumC0914j2;
        }
        this.f10232o0 = C0713d.m1369G(enumC0914j != null ? enumC0914j : enumC0914j2, c0702z2);
        this.f10234p0 = new C1485d(27);
        this.f10236q0 = new C2138c(isInTouchMode() ? 1 : 2);
        this.f10238r0 = new C2676c(this);
        this.f10240s0 = new C2961k0();
        this.f10246v0 = new C1522a(25);
        this.f10248w0 = new C0902d(new InterfaceC3202a[16]);
        this.f10250x0 = new RunnableC0136w(16, this);
        this.f10252y0 = new RunnableC0104c(26, this);
        this.f10184A0 = new C2972q(this, i6);
        this.f10186B0 = i7 < 29 ? new C1522a(fArrM2967h) : new C2934W();
        addOnAttachStateChangeListener(this.f10245v);
        setWillNotDraw(false);
        setFocusable(true);
        C2903G.f9944a.m5561a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC1583A.m2996a(this, c2893b);
        setOnDragListener(viewOnDragListenerC2951f0);
        getRoot().m5245e(this);
        if (i7 >= 29) {
            C2897D.f9920a.m5555a(this);
        }
        this.f10190D0 = i7 >= 31 ? new C3197l() : null;
        C2961k0 c2961k0 = new C2961k0();
        InterfaceC2391j.f8305a.getClass();
        this.f10192E0 = c2961k0;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m5653g(C2974r c2974r, C1459a c1459a, C1507d c1507d) {
        Integer numM2563H;
        if (c2974r.isFocused() || c2974r.hasFocus()) {
            return true;
        }
        return super.requestFocus((c1459a == null || (numM2563H = AbstractC1461c.m2563H(c1459a.f5112a)) == null) ? 130 : numM2563H.intValue(), c1507d != null ? AbstractC1570n.m2976q(c1507d) : null);
    }

    @InterfaceC2234a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2962l get_viewTreeOwners() {
        return (C2962l) this.f10212b0.getValue();
    }

    /* JADX INFO: renamed from: h */
    public static void m5654h(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt instanceof C2974r) {
                ((C2974r) childAt).m5676v();
            } else if (childAt instanceof ViewGroup) {
                m5654h((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m5655i(int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Integer.MAX_VALUE);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j4 = size;
        return j4 | (j4 << 32);
    }

    /* JADX INFO: renamed from: j */
    public static View m5656j(View view, int i4) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (AbstractC3284h.m5894a(declaredMethod.invoke(view, null), Integer.valueOf(i4))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View viewM5656j = m5656j(viewGroup.getChildAt(i5), i4);
                    if (viewM5656j != null) {
                        return viewM5656j;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static void m5657m(C2736A c2736a) {
        c2736a.m5265y();
        C0902d c0902dM5261u = c2736a.m5261u();
        int i4 = c0902dM5261u.f3519k;
        if (i4 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            int i5 = 0;
            do {
                m5657m((C2736A) objArr[i5]);
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX INFO: renamed from: o */
    public static boolean m5658o(MotionEvent motionEvent) {
        boolean z4;
        float x4 = motionEvent.getX();
        if (Float.isInfinite(x4) || Float.isNaN(x4)) {
            z4 = true;
        } else {
            float y4 = motionEvent.getY();
            if (Float.isInfinite(y4) || Float.isNaN(y4)) {
                z4 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z4 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
        }
        if (!z4) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i4 = 1; i4 < pointerCount; i4++) {
                float x5 = motionEvent.getX(i4);
                if (Float.isInfinite(x5) || Float.isNaN(x5)) {
                    z4 = true;
                } else {
                    float y5 = motionEvent.getY(i4);
                    if (Float.isInfinite(y5) || Float.isNaN(y5) || (Build.VERSION.SDK_INT >= 29 && !C2967n0.f10155a.m5645a(motionEvent, i4))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    break;
                }
            }
        }
        return z4;
    }

    private void setDensity(InterfaceC0906b interfaceC0906b) {
        this.f10225l.setValue(interfaceC0906b);
    }

    private void setFontFamilyResolver(InterfaceC0057d interfaceC0057d) {
        this.f10228m0.setValue(interfaceC0057d);
    }

    private void setLayoutDirection(EnumC0914j enumC0914j) {
        this.f10232o0.setValue(enumC0914j);
    }

    private final void set_viewTreeOwners(C2962l c2962l) {
        this.f10212b0.setValue(c2962l);
    }

    /* JADX INFO: renamed from: A */
    public final void m5659A() {
        C2893B c2893b = this.f10243u;
        c2893b.f9917y = true;
        if (c2893b.m5547s() && !c2893b.f9892J) {
            c2893b.f9892J = true;
            c2893b.f9904l.post(c2893b.f9893K);
        }
        ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c = this.f10245v;
        viewOnAttachStateChangeListenerC1419c.f5036p = true;
        if (!viewOnAttachStateChangeListenerC1419c.m2516g() || viewOnAttachStateChangeListenerC1419c.f5044x) {
            return;
        }
        viewOnAttachStateChangeListenerC1419c.f5044x = true;
        viewOnAttachStateChangeListenerC1419c.f5039s.post(viewOnAttachStateChangeListenerC1419c.f5045y);
    }

    /* JADX INFO: renamed from: B */
    public final void m5660B() {
        if (this.f10209V) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f10208U) {
            this.f10208U = jCurrentAnimationTimeMillis;
            InterfaceC2932V interfaceC2932V = this.f10186B0;
            float[] fArr = this.f10206S;
            interfaceC2932V.mo2757i(this, fArr);
            AbstractC2905H.m5570l(fArr, this.f10207T);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f10205R;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f4 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f10210W = AbstractC2686a.m5193e(f - iArr[0], f4 - iArr[1]);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m5661C(InterfaceC2770e0 interfaceC2770e0) {
        C1522a c1522a;
        C0902d c0902d;
        Reference referencePoll;
        if (this.f10199L != null) {
            C0232T c0232t = C2898D0.f9923x;
        }
        do {
            c1522a = this.f10246v0;
            ReferenceQueue referenceQueue = (ReferenceQueue) c1522a.f5313k;
            c0902d = (C0902d) c1522a.f5312j;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                c0902d.m1686n(referencePoll);
            }
        } while (referencePoll != null);
        c0902d.m1675c(new WeakReference(interfaceC2770e0, (ReferenceQueue) c1522a.f5313k));
    }

    /* JADX INFO: renamed from: D */
    public final void m5662D(C2736A c2736a) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c2736a != null) {
            while (c2736a != null && c2736a.f9310D.f9417r.f9392s == 1) {
                if (!this.f10201N) {
                    C2736A c2736aM5257q = c2736a.m5257q();
                    if (c2736aM5257q == null) {
                        break;
                    }
                    long j4 = ((C2793q) c2736aM5257q.f9309C.f3043c).f8988l;
                    if (C0905a.m1695f(j4) && C0905a.m1694e(j4)) {
                        break;
                    }
                }
                c2736a = c2736a.m5257q();
            }
            if (c2736a == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: E */
    public final long m5663E(long j4) {
        m5660B();
        return AbstractC1570n.m2969j(this.f10207T, AbstractC2686a.m5193e(C1506c.m2722d(j4) - C1506c.m2722d(this.f10210W), C1506c.m2723e(j4) - C1506c.m2723e(this.f10210W)));
    }

    /* JADX INFO: renamed from: F */
    public final int m5664F(MotionEvent motionEvent) {
        Object obj;
        if (this.f10188C0) {
            this.f10188C0 = false;
            int metaState = motionEvent.getMetaState();
            this.f10233p.getClass();
            C2908I0.f9976b.setValue(new C2398q(metaState));
        }
        C2384c c2384c = this.f10187C;
        C1522a c1522aM4698a = c2384c.m4698a(motionEvent, this);
        C1395b c1395b = this.f10189D;
        if (c1522aM4698a == null) {
            c1395b.m2465d();
            return 0;
        }
        List list = (List) c1522aM4698a.f5312j;
        int size = list.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i4 = size - 1;
            obj = list.get(size);
            if (((C2397p) obj).f8329e) {
                break;
            }
            if (i4 < 0) {
                obj = null;
                break;
            }
            size = i4;
        }
        C2397p c2397p = (C2397p) obj;
        if (c2397p != null) {
            this.f10219i = c2397p.f8328d;
        }
        int iM2464c = c1395b.m2464c(c1522aM4698a, this, m5670p(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iM2464c & 1) != 0) {
            return iM2464c;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c2384c.f8284c.delete(pointerId);
        c2384c.f8283b.delete(pointerId);
        return iM2464c;
    }

    /* JADX INFO: renamed from: G */
    public final void m5665G(MotionEvent motionEvent, int i4, long j4, boolean z4) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i4 != 9 && i4 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            pointerPropertiesArr[i5] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i6 = 0; i6 < pointerCount; i6++) {
            pointerCoordsArr[i6] = new MotionEvent.PointerCoords();
        }
        int i7 = 0;
        while (i7 < pointerCount) {
            int i8 = ((actionIndex < 0 || i7 < actionIndex) ? 0 : 1) + i7;
            motionEvent.getPointerProperties(i8, pointerPropertiesArr[i7]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i7];
            motionEvent.getPointerCoords(i8, pointerCoords);
            long jM5672r = m5672r(AbstractC2686a.m5193e(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C1506c.m2722d(jM5672r);
            pointerCoords.y = C1506c.m2723e(jM5672r);
            i7++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j4 : motionEvent.getDownTime(), j4, i4, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z4 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C1522a c1522aM4698a = this.f10187C.m4698a(motionEventObtain, this);
        AbstractC3284h.m5895b(c1522aM4698a);
        this.f10189D.m2464c(c1522aM4698a, this, true);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: H */
    public final void m5666H() {
        int[] iArr = this.f10205R;
        getLocationOnScreen(iArr);
        long j4 = this.f10204Q;
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        boolean z4 = false;
        int i6 = iArr[0];
        if (i4 != i6 || i5 != iArr[1]) {
            this.f10204Q = AbstractC2686a.m5192d(i6, iArr[1]);
            if (i4 != Integer.MAX_VALUE && i5 != Integer.MAX_VALUE) {
                getRoot().f9310D.f9417r.m5317e0();
                z4 = true;
            }
        }
        this.f10202O.m5348a(z4);
    }

    @Override // androidx.lifecycle.InterfaceC1765e
    /* JADX INFO: renamed from: a */
    public final void mo3594a(InterfaceC1783w interfaceC1783w) {
        setShowLayoutBounds(C2961k0.m5641a());
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C1398a c1398a = this.f10193F;
        if (c1398a != null) {
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                C1401d c1401d = C1401d.f5008a;
                if (c1401d.m2478d(autofillValue)) {
                    C1403f c1403f = c1398a.f5005b;
                    c1401d.m2483i(autofillValue).toString();
                    if (c1403f.f5010a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (c1401d.m2476b(autofillValue)) {
                        throw new C0623x("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (c1401d.m2477c(autofillValue)) {
                        throw new C0623x("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (c1401d.m2479e(autofillValue)) {
                        throw new C0623x("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i4) {
        return this.f10243u.m5538h(false, i4, this.f10219i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i4) {
        return this.f10243u.m5538h(true, i4, this.f10219i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z4;
        if (!isAttachedToWindow()) {
            m5657m(getRoot());
        }
        m5673s(true);
        synchronized (AbstractC1298p.f4705b) {
            C2585D c2585d = ((C1285c) AbstractC1298p.f4712i.get()).f4666h;
            z4 = c2585d != null && c2585d.m4992h();
        }
        if (z4) {
            AbstractC1298p.m2302a();
        }
        this.f10185B = true;
        C1572p c1572p = this.f10235q;
        C1560d c1560d = c1572p.f5396a;
        Canvas canvas2 = c1560d.f5377a;
        c1560d.f5377a = canvas;
        getRoot().m5250j(c1560d, null);
        c1572p.f5396a.f5377a = canvas2;
        if (!this.f10253z.isEmpty()) {
            int size = this.f10253z.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((InterfaceC2770e0) this.f10253z.get(i4)).mo5416f();
            }
        }
        if (C2898D0.f9922B) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f10253z.clear();
        this.f10185B = false;
        ArrayList arrayList = this.f10183A;
        if (arrayList != null) {
            this.f10253z.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C2530a c2530a;
        int size;
        C0751v c0751v;
        AbstractC1363k abstractC1363kM5282f;
        C0751v c0751v2;
        if (this.f10254z0) {
            RunnableC0104c runnableC0104c = this.f10252y0;
            removeCallbacks(runnableC0104c);
            if (motionEvent.getActionMasked() == 8) {
                this.f10254z0 = false;
            } else {
                runnableC0104c.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (m5658o(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (m5668l(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        AbstractC1584B.m2998b(viewConfiguration);
        getContext();
        AbstractC1584B.m2997a(viewConfiguration);
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        C1660a c1660a = (C1660a) getFocusOwner();
        if (c1660a.f5816e.m2592a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        C1475q c1475qM2572g = AbstractC1461c.m2572g(c1660a.f5815d);
        if (c1475qM2572g != null) {
            AbstractC1363k abstractC1363k = c1475qM2572g.f4902i;
            if (!abstractC1363k.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475qM2572g);
            loop0: while (true) {
                if (c2736aM5296t == null) {
                    abstractC1363kM5282f = null;
                    break;
                }
                if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 16384) != 0) {
                    while (abstractC1363k != null) {
                        if ((abstractC1363k.f4904k & 16384) != 0) {
                            C0902d c0902d = null;
                            abstractC1363kM5282f = abstractC1363k;
                            while (abstractC1363kM5282f != null) {
                                if (abstractC1363kM5282f instanceof C2530a) {
                                    break loop0;
                                }
                                if ((abstractC1363kM5282f.f4904k & 16384) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                    int i4 = 0;
                                    for (AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
                                        if ((abstractC1363k2.f4904k & 16384) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                abstractC1363kM5282f = abstractC1363k2;
                                            } else {
                                                if (c0902d == null) {
                                                    c0902d = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f != null) {
                                                    c0902d.m1675c(abstractC1363kM5282f);
                                                    abstractC1363kM5282f = null;
                                                }
                                                c0902d.m1675c(abstractC1363k2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                        abstractC1363k = abstractC1363k.f4906m;
                    }
                }
                c2736aM5296t = c2736aM5296t.m5257q();
                abstractC1363k = (c2736aM5296t == null || (c0751v2 = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v2.f3045e;
            }
            c2530a = (C2530a) abstractC1363kM5282f;
        } else {
            c2530a = null;
        }
        if (c2530a != null) {
            C2530a c2530a2 = c2530a;
            AbstractC1363k abstractC1363k3 = c2530a2.f4902i;
            if (!abstractC1363k3.f4914u) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1363k abstractC1363k4 = abstractC1363k3.f4906m;
            C2736A c2736aM5296t2 = AbstractC2739D.m5296t(c2530a);
            ArrayList arrayList = null;
            while (c2736aM5296t2 != null) {
                if ((((AbstractC1363k) c2736aM5296t2.f9309C.f3046f).f4905l & 16384) != 0) {
                    while (abstractC1363k4 != null) {
                        if ((abstractC1363k4.f4904k & 16384) != 0) {
                            AbstractC1363k abstractC1363kM5282f2 = abstractC1363k4;
                            C0902d c0902d2 = null;
                            while (abstractC1363kM5282f2 != null) {
                                if (abstractC1363kM5282f2 instanceof C2530a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC1363kM5282f2);
                                } else if ((abstractC1363kM5282f2.f4904k & 16384) != 0 && (abstractC1363kM5282f2 instanceof AbstractC2779j)) {
                                    int i5 = 0;
                                    for (AbstractC1363k abstractC1363k5 = ((AbstractC2779j) abstractC1363kM5282f2).f9542w; abstractC1363k5 != null; abstractC1363k5 = abstractC1363k5.f4907n) {
                                        if ((abstractC1363k5.f4904k & 16384) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                abstractC1363kM5282f2 = abstractC1363k5;
                                            } else {
                                                if (c0902d2 == null) {
                                                    c0902d2 = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (abstractC1363kM5282f2 != null) {
                                                    c0902d2.m1675c(abstractC1363kM5282f2);
                                                    abstractC1363kM5282f2 = null;
                                                }
                                                c0902d2.m1675c(abstractC1363k5);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                abstractC1363kM5282f2 = AbstractC2739D.m5282f(c0902d2);
                            }
                        }
                        abstractC1363k4 = abstractC1363k4.f4906m;
                    }
                }
                c2736aM5296t2 = c2736aM5296t2.m5257q();
                abstractC1363k4 = (c2736aM5296t2 == null || (c0751v = c2736aM5296t2.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i6 = size - 1;
                    ((C2530a) arrayList.get(size)).getClass();
                    if (i6 < 0) {
                        break;
                    }
                    size = i6;
                }
            }
            AbstractC1363k abstractC1363kM5282f3 = c2530a2.f4902i;
            C0902d c0902d3 = null;
            while (abstractC1363kM5282f3 != null) {
                if (abstractC1363kM5282f3 instanceof C2530a) {
                } else if ((abstractC1363kM5282f3.f4904k & 16384) != 0 && (abstractC1363kM5282f3 instanceof AbstractC2779j)) {
                    int i7 = 0;
                    for (AbstractC1363k abstractC1363k6 = ((AbstractC2779j) abstractC1363kM5282f3).f9542w; abstractC1363k6 != null; abstractC1363k6 = abstractC1363k6.f4907n) {
                        if ((abstractC1363k6.f4904k & 16384) != 0) {
                            i7++;
                            if (i7 == 1) {
                                abstractC1363kM5282f3 = abstractC1363k6;
                            } else {
                                if (c0902d3 == null) {
                                    c0902d3 = new C0902d(new AbstractC1363k[16]);
                                }
                                if (abstractC1363kM5282f3 != null) {
                                    c0902d3.m1675c(abstractC1363kM5282f3);
                                    abstractC1363kM5282f3 = null;
                                }
                                c0902d3.m1675c(abstractC1363k6);
                            }
                        }
                    }
                    if (i7 == 1) {
                    }
                }
                abstractC1363kM5282f3 = AbstractC2739D.m5282f(c0902d3);
            }
            AbstractC1363k abstractC1363kM5282f4 = c2530a2.f4902i;
            C0902d c0902d4 = null;
            while (abstractC1363kM5282f4 != null) {
                if (abstractC1363kM5282f4 instanceof C2530a) {
                } else if ((abstractC1363kM5282f4.f4904k & 16384) != 0 && (abstractC1363kM5282f4 instanceof AbstractC2779j)) {
                    int i8 = 0;
                    for (AbstractC1363k abstractC1363k7 = ((AbstractC2779j) abstractC1363kM5282f4).f9542w; abstractC1363k7 != null; abstractC1363k7 = abstractC1363k7.f4907n) {
                        if ((abstractC1363k7.f4904k & 16384) != 0) {
                            i8++;
                            if (i8 == 1) {
                                abstractC1363kM5282f4 = abstractC1363k7;
                            } else {
                                if (c0902d4 == null) {
                                    c0902d4 = new C0902d(new AbstractC1363k[16]);
                                }
                                if (abstractC1363kM5282f4 != null) {
                                    c0902d4.m1675c(abstractC1363kM5282f4);
                                    abstractC1363kM5282f4 = null;
                                }
                                c0902d4.m1675c(abstractC1363k7);
                            }
                        }
                    }
                    if (i8 == 1) {
                    }
                }
                abstractC1363kM5282f4 = AbstractC2739D.m5282f(c0902d4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    C2964m c2964m = ((C2530a) arrayList.get(i9)).f8746v;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iM5550y;
        C0751v c0751v;
        boolean z4;
        boolean z5 = this.f10254z0;
        RunnableC0104c runnableC0104c = this.f10252y0;
        if (z5) {
            removeCallbacks(runnableC0104c);
            runnableC0104c.run();
        }
        if (!m5658o(motionEvent) && isAttachedToWindow()) {
            C2893B c2893b = this.f10243u;
            C2974r c2974r = c2893b.f9896d;
            AccessibilityManager accessibilityManager = c2893b.f9899g;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x4 = motionEvent.getX();
                    float y4 = motionEvent.getY();
                    c2974r.m5673s(true);
                    C2789o c2789o = new C2789o();
                    C2736A root = c2974r.getRoot();
                    long jM5193e = AbstractC2686a.m5193e(x4, y4);
                    C0751v c0751v2 = root.f9309C;
                    AbstractC2760Z abstractC2760Z = (AbstractC2760Z) c0751v2.f3044d;
                    C1549H c1549h = AbstractC2760Z.f9476L;
                    ((AbstractC2760Z) c0751v2.f3044d).m5373K0(AbstractC2760Z.f9479O, abstractC2760Z.m5366D0(jM5193e), c2789o, true, true);
                    AbstractC1363k abstractC1363k = (AbstractC1363k) AbstractC2349l.m4553Y(c2789o);
                    C2736A c2736aM5296t = abstractC1363k != null ? AbstractC2739D.m5296t(abstractC1363k) : null;
                    if (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null || !c0751v.m1494f(8)) {
                        iM5550y = Integer.MIN_VALUE;
                    } else {
                        C3252m c3252mM4934c = C2528a.m4934c(c2736aM5296t, false);
                        AbstractC2760Z abstractC2760ZM5840c = c3252mM4934c.m5840c();
                        if (abstractC2760ZM5840c != null ? abstractC2760ZM5840c.m5376N0() : false) {
                            z4 = false;
                        } else {
                            if (c3252mM4934c.f11039d.f11031i.containsKey(C3255p.f11074m)) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                        }
                        if (!z4) {
                            iM5550y = Integer.MIN_VALUE;
                        } else {
                            if (c2974r.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c2736aM5296t) != null) {
                                throw new ClassCastException();
                            }
                            iM5550y = c2893b.m5550y(c2736aM5296t.f9321j);
                        }
                    }
                    c2974r.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i4 = c2893b.f9897e;
                    if (i4 != iM5550y) {
                        c2893b.f9897e = iM5550y;
                        C2893B.m5518C(c2893b, iM5550y, 128, null, 12);
                        C2893B.m5518C(c2893b, i4, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i5 = c2893b.f9897e;
                    if (i5 == Integer.MIN_VALUE) {
                        c2974r.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i5 != Integer.MIN_VALUE) {
                        c2893b.f9897e = Integer.MIN_VALUE;
                        C2893B.m5518C(c2893b, Integer.MIN_VALUE, 128, null, 12);
                        C2893B.m5518C(c2893b, i5, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && m5670p(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.f10242t0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f10242t0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.f10254z0 = true;
                        postDelayed(runnableC0104c, 8L);
                        return false;
                    }
                } else if ((m5668l(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (m5671q(motionEvent)) {
                if ((m5668l(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((C1660a) getFocusOwner()).m3295b(keyEvent, new C0758y0(this, 9, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f10233p.getClass();
        C2908I0.f9976b.setValue(new C2398q(metaState));
        return ((C1660a) getFocusOwner()).m3295b(keyEvent, C1464f.f5121k) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0751v c0751v;
        if (isFocused()) {
            C1660a c1660a = (C1660a) getFocusOwner();
            if (c1660a.f5816e.m2592a()) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.");
            }
            C1475q c1475qM2572g = AbstractC1461c.m2572g(c1660a.f5815d);
            if (c1475qM2572g != null) {
                AbstractC1363k abstractC1363k = c1475qM2572g.f4902i;
                if (!abstractC1363k.f4914u) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                C2736A c2736aM5296t = AbstractC2739D.m5296t(c1475qM2572g);
                while (c2736aM5296t != null) {
                    if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 131072) != 0) {
                        while (abstractC1363k != null) {
                            if ((abstractC1363k.f4904k & 131072) != 0) {
                                AbstractC1363k abstractC1363kM5282f = abstractC1363k;
                                C0902d c0902d = null;
                                while (abstractC1363kM5282f != null) {
                                    if ((abstractC1363kM5282f.f4904k & 131072) != 0 && (abstractC1363kM5282f instanceof AbstractC2779j)) {
                                        int i4 = 0;
                                        for (AbstractC1363k abstractC1363k2 = ((AbstractC2779j) abstractC1363kM5282f).f9542w; abstractC1363k2 != null; abstractC1363k2 = abstractC1363k2.f4907n) {
                                            if ((abstractC1363k2.f4904k & 131072) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    abstractC1363kM5282f = abstractC1363k2;
                                                } else {
                                                    if (c0902d == null) {
                                                        c0902d = new C0902d(new AbstractC1363k[16]);
                                                    }
                                                    if (abstractC1363kM5282f != null) {
                                                        c0902d.m1675c(abstractC1363kM5282f);
                                                        abstractC1363kM5282f = null;
                                                    }
                                                    c0902d.m1675c(abstractC1363k2);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    abstractC1363kM5282f = AbstractC2739D.m5282f(c0902d);
                                }
                            }
                            abstractC1363k = abstractC1363k.f4906m;
                        }
                    }
                    c2736aM5296t = c2736aM5296t.m5257q();
                    abstractC1363k = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C2895C.f9919a.m5553a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f10254z0) {
            RunnableC0104c runnableC0104c = this.f10252y0;
            removeCallbacks(runnableC0104c);
            MotionEvent motionEvent2 = this.f10242t0;
            AbstractC3284h.m5895b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f10254z0 = false;
            } else {
                runnableC0104c.run();
            }
        }
        if (!m5658o(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m5671q(motionEvent))) {
            int iM5668l = m5668l(motionEvent);
            if ((iM5668l & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iM5668l & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i4) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return m5656j(this, i4);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i4));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i4) {
        if (view != null) {
            C1507d c1507dM2569d = AbstractC1461c.m2569d(view);
            C1459a c1459aM2564I = AbstractC1461c.m2564I(i4);
            if (AbstractC3284h.m5894a(((C1660a) getFocusOwner()).m3296c(c1459aM2564I != null ? c1459aM2564I.f5112a : 6, c1507dM2569d, C2964m.f10150l), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i4);
    }

    public final C2930U getAndroidViewsHandler$ui_release() {
        if (this.f10198K == null) {
            C2930U c2930u = new C2930U(getContext());
            this.f10198K = c2930u;
            addView(c2930u, -1);
            requestLayout();
        }
        C2930U c2930u2 = this.f10198K;
        AbstractC3284h.m5895b(c2930u2);
        return c2930u2;
    }

    public InterfaceC1399b getAutofill() {
        return this.f10193F;
    }

    public C1403f getAutofillTree() {
        return this.f10251y;
    }

    public final InterfaceC3204c getConfigurationChangeObserver() {
        return this.f10191E;
    }

    public final ViewOnAttachStateChangeListenerC1419c getContentCaptureManager$ui_release() {
        return this.f10245v;
    }

    public InterfaceC2547h getCoroutineContext() {
        return this.f10229n;
    }

    public InterfaceC0906b getDensity() {
        return (InterfaceC0906b) this.f10225l.getValue();
    }

    public InterfaceC1424a getDragAndDropManager() {
        return this.f10231o;
    }

    public InterfaceC1465g getFocusOwner() {
        return this.f10227m;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C2246m c2246m;
        C1507d c1507dM5677w = m5677w();
        if (c1507dM5677w != null) {
            rect.left = Math.round(c1507dM5677w.f5256a);
            rect.top = Math.round(c1507dM5677w.f5257b);
            rect.right = Math.round(c1507dM5677w.f5258c);
            rect.bottom = Math.round(c1507dM5677w.f5259d);
            c2246m = C2246m.f7694a;
        } else {
            c2246m = null;
        }
        if (c2246m == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC0057d getFontFamilyResolver() {
        return (InterfaceC0057d) this.f10228m0.getValue();
    }

    public InterfaceC0056c getFontLoader() {
        return this.f10226l0;
    }

    public InterfaceC1579w getGraphicsContext() {
        return this.f10249x;
    }

    public InterfaceC2127a getHapticFeedBack() {
        return this.f10234p0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f10202O.f9442b.m2750E();
    }

    public InterfaceC2137b getInputModeManager() {
        return this.f10236q0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f10208U;
    }

    @Override // android.view.View, android.view.ViewParent
    public EnumC0914j getLayoutDirection() {
        return (EnumC0914j) this.f10232o0.getValue();
    }

    public long getMeasureIteration() {
        C2750O c2750o = this.f10202O;
        if (c2750o.f9443c) {
            return c2750o.f9447g;
        }
        AbstractC2350m.m4565C("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C2676c getModifierLocalManager() {
        return this.f10238r0;
    }

    public AbstractC2623F getPlacementScope() {
        int i4 = AbstractC2626I.f8994b;
        return new C2655u(1, this);
    }

    public InterfaceC2392k getPointerIconService() {
        return this.f10192E0;
    }

    public C2736A getRoot() {
        return this.f10237r;
    }

    public InterfaceC2784l0 getRootForTest() {
        return this.f10239s;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        C3197l c3197l;
        if (Build.VERSION.SDK_INT < 31 || (c3197l = this.f10190D0) == null) {
            return false;
        }
        return ((Boolean) c3197l.f10907a.getValue()).booleanValue();
    }

    public C3253n getSemanticsOwner() {
        return this.f10241t;
    }

    public C2738C getSharedDrawScope() {
        return this.f10223k;
    }

    public boolean getShowLayoutBounds() {
        return this.f10197J;
    }

    public C2776h0 getSnapshotObserver() {
        return this.f10196I;
    }

    public InterfaceC2989y0 getSoftwareKeyboardController() {
        return this.f10224k0;
    }

    public C0151e getTextInputService() {
        return this.f10220i0;
    }

    public InterfaceC2991z0 getTextToolbar() {
        return this.f10240s0;
    }

    public View getView() {
        return this;
    }

    public InterfaceC2894B0 getViewConfiguration() {
        return this.f10203P;
    }

    public final C2962l getViewTreeOwners() {
        return (C2962l) this.f10213c0.getValue();
    }

    public InterfaceC2906H0 getWindowInfo() {
        return this.f10233p;
    }

    /* JADX INFO: renamed from: k */
    public final void m5667k(C2736A c2736a, boolean z4) {
        this.f10202O.m5351f(c2736a, z4);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX INFO: renamed from: l */
    public final int m5668l(MotionEvent motionEvent) {
        int actionMasked;
        C2974r c2974r;
        float[] fArr = this.f10206S;
        removeCallbacks(this.f10250x0);
        try {
            this.f10208U = AnimationUtils.currentAnimationTimeMillis();
            this.f10186B0.mo2757i(this, fArr);
            AbstractC2905H.m5570l(fArr, this.f10207T);
            long jM2969j = AbstractC1570n.m2969j(fArr, AbstractC2686a.m5193e(motionEvent.getX(), motionEvent.getY()));
            this.f10210W = AbstractC2686a.m5193e(motionEvent.getRawX() - C1506c.m2722d(jM2969j), motionEvent.getRawY() - C1506c.m2723e(jM2969j));
            boolean z4 = true;
            this.f10209V = true;
            m5673s(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f10242t0;
                boolean z5 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                C1395b c1395b = this.f10189D;
                if (motionEvent2 != null) {
                    try {
                        if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                            if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                                c1395b.m2465d();
                            } else if (motionEvent2.getActionMasked() != 10 && z5) {
                                m5665G(motionEvent2, 10, motionEvent2.getEventTime(), true);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                boolean z6 = motionEvent.getToolType(0) == 3;
                if (z5 || !z6 || actionMasked2 == 3 || actionMasked2 == 9 || !m5670p(motionEvent)) {
                    c2974r = this;
                } else {
                    c2974r = this;
                    c2974r.m5665G(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = c2974r.f10242t0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = c2974r.f10242t0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C2384c c2384c = c2974r.f10187C;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c2384c.f8284c.delete(pointerId);
                            c2384c.f8283b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = c2974r.f10242t0;
                        float x4 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = c2974r.f10242t0;
                        boolean z7 = (x4 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = c2974r.f10242t0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z4 = false;
                        }
                        if (z7 || z4) {
                            if (pointerId >= 0) {
                                c2384c.f8284c.delete(pointerId);
                                c2384c.f8283b.delete(pointerId);
                            }
                            ((C2387f) ((C0039g) c1395b.f4992c).f99k).f8297a.m1680h();
                        }
                    }
                }
                c2974r.f10242t0 = MotionEvent.obtainNoHistory(motionEvent);
                int iM5664F = m5664F(motionEvent);
                Trace.endSection();
                c2974r.f10209V = false;
                return iM5664F;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.f10209V = false;
            throw th3;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5669n(C2736A c2736a) {
        int i4 = 0;
        this.f10202O.m5359o(c2736a, false);
        C0902d c0902dM5261u = c2736a.m5261u();
        int i5 = c0902dM5261u.f3519k;
        if (i5 > 0) {
            Object[] objArr = c0902dM5261u.f3517i;
            do {
                m5669n((C2736A) objArr[i4]);
                i4++;
            } while (i4 < i5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC1776p lifecycle;
        InterfaceC1783w interfaceC1783w;
        super.onAttachedToWindow();
        this.f10233p.f9977a.setValue(Boolean.valueOf(hasWindowFocus()));
        m5669n(getRoot());
        m5657m(getRoot());
        getSnapshotObserver().f9533a.m2343d();
        C1398a c1398a = this.f10193F;
        if (c1398a != null) {
            C1402e.f5009a.m2484a(c1398a);
        }
        InterfaceC1783w interfaceC1783wM3580e = AbstractC1750N.m3580e(this);
        InterfaceC3494f interfaceC3494fM4943l = C2528a.m4943l(this);
        C2962l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC1783wM3580e != null && interfaceC3494fM4943l != null && (interfaceC1783wM3580e != (interfaceC1783w = viewTreeOwners.f10139a) || interfaceC3494fM4943l != interfaceC1783w))) {
            if (interfaceC1783wM3580e == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (interfaceC3494fM4943l == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f10139a.getLifecycle()) != null) {
                lifecycle.mo3598b(this);
            }
            interfaceC1783wM3580e.getLifecycle().mo3597a(this);
            C2962l c2962l = new C2962l(interfaceC1783wM3580e, interfaceC3494fM4943l);
            set_viewTreeOwners(c2962l);
            InterfaceC3204c interfaceC3204c = this.f10214d0;
            if (interfaceC3204c != null) {
                interfaceC3204c.mo64h(c2962l);
            }
            this.f10214d0 = null;
        }
        this.f10236q0.f7396a.setValue(new C2136a(isInTouchMode() ? 1 : 2));
        C2962l viewTreeOwners2 = getViewTreeOwners();
        AbstractC1776p lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f10139a.getLifecycle() : null;
        if (lifecycle2 == null) {
            AbstractC2350m.m4567E("No lifecycle owner exists");
            throw null;
        }
        lifecycle2.mo3597a(this);
        lifecycle2.mo3597a(this.f10245v);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f10215e0);
        getViewTreeObserver().addOnScrollChangedListener(this.f10216f0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f10217g0);
        if (Build.VERSION.SDK_INT >= 31) {
            C2901F.f9942a.m5558b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f10222j0.get() != null) {
            throw new ClassCastException();
        }
        this.f10218h0.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(AbstractC1312d.m2374b(getContext()));
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f10230n0) {
            this.f10230n0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(AbstractC3457a.m6063t(getContext()));
        }
        this.f10191E.mo64h(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f10222j0.get() != null) {
            throw new ClassCastException();
        }
        this.f10218h0.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c = this.f10245v;
        viewOnAttachStateChangeListenerC1419c.getClass();
        C1417a.f5023a.m2510b(viewOnAttachStateChangeListenerC1419c, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1304v c1304v = getSnapshotObserver().f9533a;
        C0090P c0090p = c1304v.f4738g;
        if (c0090p != null) {
            c0090p.m174c();
        }
        c1304v.m2341b();
        C2962l viewTreeOwners = getViewTreeOwners();
        AbstractC1776p lifecycle = viewTreeOwners != null ? viewTreeOwners.f10139a.getLifecycle() : null;
        if (lifecycle == null) {
            AbstractC2350m.m4567E("No lifecycle owner exists");
            throw null;
        }
        lifecycle.mo3598b(this.f10245v);
        lifecycle.mo3598b(this);
        C1398a c1398a = this.f10193F;
        if (c1398a != null) {
            C1402e.f5009a.m2485b(c1398a);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f10215e0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f10216f0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f10217g0);
        if (Build.VERSION.SDK_INT >= 31) {
            C2901F.f9942a.m5557a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z4, int i4, Rect rect) {
        super.onFocusChanged(z4, i4, rect);
        if (z4 || hasFocus()) {
            return;
        }
        C1660a c1660a = (C1660a) getFocusOwner();
        C1475q c1475q = c1660a.f5815d;
        C1476r c1476r = c1660a.f5817f;
        if (c1476r.f5151a) {
            AbstractC1461c.m2570e(c1475q, true);
            return;
        }
        try {
            c1476r.f5151a = true;
            AbstractC1461c.m2570e(c1475q, true);
        } finally {
            C1476r.m2606b(c1476r);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        this.f10202O.m5353i(this.f10184A0);
        this.f10200M = null;
        m5666H();
        if (this.f10198K != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i6 - i4, i7 - i5);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        C2750O c2750o = this.f10202O;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m5669n(getRoot());
            }
            long jM5655i = m5655i(i4);
            int i6 = (int) (jM5655i >>> 32);
            int i7 = (int) (jM5655i & 4294967295L);
            long jM5655i2 = m5655i(i5);
            int i8 = (int) (4294967295L & jM5655i2);
            int iMin = Math.min((int) (jM5655i2 >>> 32), 262142);
            int iMin2 = Integer.MAX_VALUE;
            int iMin3 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
            int iM2835o = AbstractC1541a.m2835o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i7 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iM2835o, i7);
            }
            long jM2822d = AbstractC1541a.m2822d(Math.min(iM2835o, i6), iMin2, iMin, iMin3);
            C0905a c0905a = this.f10200M;
            if (c0905a == null) {
                this.f10200M = new C0905a(jM2822d);
                this.f10201N = false;
            } else if (!C0905a.m1691b(c0905a.f3531a, jM2822d)) {
                this.f10201N = true;
            }
            c2750o.m5360p(jM2822d);
            c2750o.m5355k();
            setMeasuredDimension(getRoot().f9310D.f9417r.f8985i, getRoot().f9310D.f9417r.f8986j);
            if (this.f10198K != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f9310D.f9417r.f8985i, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f9310D.f9417r.f8986j, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i4) {
        C1398a c1398a;
        if (viewStructure == null || (c1398a = this.f10193F) == null) {
            return;
        }
        C1403f c1403f = c1398a.f5005b;
        int size = c1403f.f5010a.size();
        C1400c c1400c = C1400c.f5007a;
        int iM2471a = c1400c.m2471a(viewStructure, size);
        for (Map.Entry entry : c1403f.f5010a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureM2472b = c1400c.m2472b(viewStructure, iM2471a);
            if (viewStructureM2472b != null) {
                C1401d c1401d = C1401d.f5008a;
                AutofillId autofillIdM2475a = c1401d.m2475a(viewStructure);
                AbstractC3284h.m5895b(autofillIdM2475a);
                c1401d.m2481g(viewStructureM2472b, autofillIdM2475a, iIntValue);
                c1400c.m2474d(viewStructureM2472b, iIntValue, c1398a.f5004a.getContext().getPackageName(), null, null);
                c1401d.m2482h(viewStructureM2472b, 1);
                throw null;
            }
            iM2471a++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        EnumC0914j enumC0914j;
        if (this.f10221j) {
            EnumC0914j enumC0914j2 = EnumC0914j.f3546i;
            if (i4 != 0) {
                enumC0914j = i4 != 1 ? null : EnumC0914j.f3547j;
            } else {
                enumC0914j = enumC0914j2;
            }
            if (enumC0914j != null) {
                enumC0914j2 = enumC0914j;
            }
            setLayoutDirection(enumC0914j2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C3197l c3197l;
        if (Build.VERSION.SDK_INT < 31 || (c3197l = this.f10190D0) == null) {
            return;
        }
        c3197l.m5812a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c = this.f10245v;
        viewOnAttachStateChangeListenerC1419c.getClass();
        C1417a.f5023a.m2511c(viewOnAttachStateChangeListenerC1419c, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        boolean zM5641a;
        this.f10233p.f9977a.setValue(Boolean.valueOf(z4));
        this.f10188C0 = true;
        super.onWindowFocusChanged(z4);
        if (!z4 || getShowLayoutBounds() == (zM5641a = C2961k0.m5641a())) {
            return;
        }
        setShowLayoutBounds(zM5641a);
        m5657m(getRoot());
    }

    /* JADX INFO: renamed from: p */
    public final boolean m5670p(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        return 0.0f <= x4 && x4 <= ((float) getWidth()) && 0.0f <= y4 && y4 <= ((float) getHeight());
    }

    /* JADX INFO: renamed from: q */
    public final boolean m5671q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f10242t0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public final long m5672r(long j4) {
        m5660B();
        long jM2969j = AbstractC1570n.m2969j(this.f10206S, j4);
        return AbstractC2686a.m5193e(C1506c.m2722d(this.f10210W) + C1506c.m2722d(jM2969j), C1506c.m2723e(this.f10210W) + C1506c.m2723e(jM2969j));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((C1660a) getFocusOwner()).f5815d.m2602E0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i4, rect);
        }
        if (iOrdinal != 3) {
            throw new C0017c();
        }
        C1459a c1459aM2564I = AbstractC1461c.m2564I(i4);
        int i5 = c1459aM2564I != null ? c1459aM2564I.f5112a : 7;
        Boolean boolM3296c = ((C1660a) getFocusOwner()).m3296c(i5, rect != null ? new C1507d(rect.left, rect.top, rect.right, rect.bottom) : null, new C2964m(i5));
        if (boolM3296c != null) {
            return boolM3296c.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final void m5673s(boolean z4) {
        C2972q c2972q;
        C2750O c2750o = this.f10202O;
        if (c2750o.f9442b.m2750E() || ((C0902d) c2750o.f9445e.f5312j).m1685m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z4) {
                try {
                    c2972q = this.f10184A0;
                } finally {
                    Trace.endSection();
                }
            } else {
                c2972q = null;
            }
            if (c2750o.m5353i(c2972q)) {
                requestLayout();
            }
            c2750o.m5348a(false);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j4) {
        this.f10243u.f9900h = j4;
    }

    public final void setConfigurationChangeObserver(InterfaceC3204c interfaceC3204c) {
        this.f10191E = interfaceC3204c;
    }

    public final void setContentCaptureManager$ui_release(ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c) {
        this.f10245v = viewOnAttachStateChangeListenerC1419c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [T.k] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [T.k] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(InterfaceC2547h interfaceC2547h) {
        int i4;
        int i5;
        this.f10229n = interfaceC2547h;
        AbstractC1363k abstractC1363k = (AbstractC1363k) getRoot().f9309C.f3046f;
        if (abstractC1363k instanceof C2403v) {
            ((C2403v) abstractC1363k).m4726E0();
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4902i;
        if (!abstractC1363k2.f4914u) {
            AbstractC2350m.m4566D("visitSubtree called on an unattached node");
            throw null;
        }
        AbstractC1363k abstractC1363k3 = abstractC1363k2.f4907n;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(abstractC1363k);
        int[] iArrCopyOf = new int[16];
        C0902d[] c0902dArr = new C0902d[16];
        int i6 = 0;
        while (c2736aM5296t != null) {
            if (abstractC1363k3 == null) {
                abstractC1363k3 = (AbstractC1363k) c2736aM5296t.f9309C.f3046f;
            }
            if ((abstractC1363k3.f4905l & 16) != 0) {
                while (abstractC1363k3 != null) {
                    if ((abstractC1363k3.f4904k & 16) != 0) {
                        ?? M5282f = abstractC1363k3;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2782k0) {
                                InterfaceC2782k0 interfaceC2782k0 = (InterfaceC2782k0) M5282f;
                                if (interfaceC2782k0 instanceof C2403v) {
                                    ((C2403v) interfaceC2782k0).m4726E0();
                                }
                            } else if ((M5282f.f4904k & 16) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k4 = ((AbstractC2779j) M5282f).f9542w;
                                int i7 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k4 != null) {
                                    if ((abstractC1363k4.f4904k & 16) != 0) {
                                        i7++;
                                        c0902d = c0902d;
                                        if (i7 == 1) {
                                            M5282f = abstractC1363k4;
                                        } else {
                                            if (c0902d == 0) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (M5282f != 0) {
                                                c0902d.m1675c(M5282f);
                                                M5282f = 0;
                                            }
                                            c0902d.m1675c(abstractC1363k4);
                                        }
                                    }
                                    abstractC1363k4 = abstractC1363k4.f4907n;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                }
                                if (i7 == 1) {
                                }
                            }
                            M5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    abstractC1363k3 = abstractC1363k3.f4907n;
                }
            }
            C0902d c0902dM5261u = c2736aM5296t.m5261u();
            if (!c0902dM5261u.m1684l()) {
                if (i6 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(c0902dArr, c0902dArr.length * 2);
                    AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
                    c0902dArr = (C0902d[]) objArrCopyOf;
                }
                iArrCopyOf[i6] = c0902dM5261u.f3519k - 1;
                c0902dArr[i6] = c0902dM5261u;
                i6++;
            }
            if (i6 <= 0 || (i5 = iArrCopyOf[(i4 = i6 - 1)]) < 0) {
                c2736aM5296t = null;
            } else {
                if (i6 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                C0902d c0902d2 = c0902dArr[i4];
                AbstractC3284h.m5895b(c0902d2);
                if (i5 > 0) {
                    iArrCopyOf[i4] = iArrCopyOf[i4] - 1;
                } else if (i5 == 0) {
                    c0902dArr[i4] = null;
                    i6--;
                }
                c2736aM5296t = (C2736A) c0902d2.f3517i[i5];
            }
            abstractC1363k3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j4) {
        this.f10208U = j4;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC3204c interfaceC3204c) {
        C2962l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC3204c.mo64h(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f10214d0 = interfaceC3204c;
    }

    public void setShowLayoutBounds(boolean z4) {
        this.f10197J = z4;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m5674t(C2736A c2736a, long j4) {
        C2750O c2750o = this.f10202O;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c2750o.m5354j(c2736a, j4);
            if (!c2750o.f9442b.m2750E()) {
                c2750o.m5348a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m5675u(InterfaceC2770e0 interfaceC2770e0, boolean z4) {
        ArrayList arrayList = this.f10253z;
        if (!z4) {
            if (this.f10185B) {
                return;
            }
            arrayList.remove(interfaceC2770e0);
            ArrayList arrayList2 = this.f10183A;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC2770e0);
                return;
            }
            return;
        }
        if (!this.f10185B) {
            arrayList.add(interfaceC2770e0);
            return;
        }
        ArrayList arrayList3 = this.f10183A;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f10183A = arrayList3;
        }
        arrayList3.add(interfaceC2770e0);
    }

    /* JADX INFO: renamed from: v */
    public final void m5676v() {
        if (this.f10194G) {
            C1304v c1304v = getSnapshotObserver().f9533a;
            synchronized (c1304v.f4737f) {
                try {
                    C0902d c0902d = c1304v.f4737f;
                    int i4 = c0902d.f3519k;
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        C1303u c1303u = (C1303u) c0902d.f3517i[i6];
                        c1303u.m2339e();
                        if (c1303u.f4725f.f8861e == 0) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr = c0902d.f3517i;
                            objArr[i6 - i5] = objArr[i6];
                        }
                    }
                    int i7 = i4 - i5;
                    AbstractC2348k.m4537s0(c0902d.f3517i, i7, i4);
                    c0902d.f3519k = i7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f10194G = false;
        }
        C2930U c2930u = this.f10198K;
        if (c2930u != null) {
            m5654h(c2930u);
        }
        while (this.f10248w0.m1685m()) {
            int i8 = this.f10248w0.f3519k;
            for (int i9 = 0; i9 < i8; i9++) {
                Object[] objArr2 = this.f10248w0.f3517i;
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) objArr2[i9];
                objArr2[i9] = null;
                if (interfaceC3202a != null) {
                    interfaceC3202a.mo135a();
                }
            }
            this.f10248w0.m1688p(0, i8);
        }
    }

    /* JADX INFO: renamed from: w */
    public final C1507d m5677w() {
        if (isFocused()) {
            C1475q c1475qM2572g = AbstractC1461c.m2572g(((C1660a) getFocusOwner()).f5815d);
            if (c1475qM2572g != null) {
                return AbstractC1461c.m2575j(c1475qM2572g);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return AbstractC1461c.m2569d(viewFindFocus);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final void m5678x(C2736A c2736a) {
        C2893B c2893b = this.f10243u;
        c2893b.f9917y = true;
        if (c2893b.m5547s()) {
            c2893b.m5549u(c2736a);
        }
        ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c = this.f10245v;
        viewOnAttachStateChangeListenerC1419c.f5036p = true;
        if (viewOnAttachStateChangeListenerC1419c.m2516g() && viewOnAttachStateChangeListenerC1419c.f5037q.add(c2736a)) {
            viewOnAttachStateChangeListenerC1419c.f5038r.mo1552q(C2246m.f7694a);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m5679y(C2736A c2736a, boolean z4, boolean z5, boolean z6) {
        C2736A c2736aM5257q;
        C2736A c2736aM5257q2;
        C2742G c2742g;
        C2737B c2737b;
        C2750O c2750o = this.f10202O;
        if (!z4) {
            if (c2750o.m5359o(c2736a, z5) && z6) {
                m5662D(c2736a);
                return;
            }
            return;
        }
        C1522a c1522a = c2750o.f9442b;
        C2736A c2736a2 = c2736a.f9322k;
        C2744I c2744i = c2736a.f9310D;
        if (c2736a2 == null) {
            AbstractC2350m.m4566D("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        int iM5506d = AbstractC2864i.m5506d(c2744i.f9402c);
        if (iM5506d != 0) {
            if (iM5506d == 1) {
                return;
            }
            if (iM5506d != 2 && iM5506d != 3) {
                if (iM5506d != 4) {
                    throw new C0017c();
                }
                if (!c2744i.f9406g || z5) {
                    c2744i.f9406g = true;
                    c2744i.f9403d = true;
                    if (c2736a.f9317K) {
                        return;
                    }
                    if ((AbstractC3284h.m5894a(c2736a.m5229E(), Boolean.TRUE) || (c2744i.f9406g && (c2736a.m5256p() == 1 || !((c2742g = c2744i.f9418s) == null || (c2737b = c2742g.f9371x) == null || !c2737b.m5271e())))) && ((c2736aM5257q = c2736a.m5257q()) == null || !c2736aM5257q.f9310D.f9406g)) {
                        c1522a.m2767y(c2736a, true);
                    } else if ((c2736a.m5228D() || (c2744i.f9403d && C2750O.m5347h(c2736a))) && ((c2736aM5257q2 = c2736a.m5257q()) == null || !c2736aM5257q2.f9310D.f9403d)) {
                        c1522a.m2767y(c2736a, false);
                    }
                    if (c2750o.f9444d || !z6) {
                        return;
                    }
                    m5662D(c2736a);
                    return;
                }
                return;
            }
        }
        c2750o.f9448h.m1675c(new C2749N(c2736a, true, z5));
    }

    /* JADX INFO: renamed from: z */
    public final void m5680z(C2736A c2736a, boolean z4, boolean z5) {
        C2744I c2744i = c2736a.f9310D;
        C2750O c2750o = this.f10202O;
        if (!z4) {
            c2750o.getClass();
            int iM5506d = AbstractC2864i.m5506d(c2744i.f9402c);
            if (iM5506d == 0 || iM5506d == 1 || iM5506d == 2 || iM5506d == 3) {
                return;
            }
            if (iM5506d != 4) {
                throw new C0017c();
            }
            if (!z5 && c2736a.m5228D() == c2744i.f9417r.f9399z && (c2744i.f9403d || c2744i.f9404e)) {
                return;
            }
            c2744i.f9404e = true;
            c2744i.f9405f = true;
            if (!c2736a.f9317K && c2744i.f9417r.f9399z) {
                C2736A c2736aM5257q = c2736a.m5257q();
                if ((c2736aM5257q == null || !c2736aM5257q.f9310D.f9404e) && (c2736aM5257q == null || !c2736aM5257q.f9310D.f9403d)) {
                    c2750o.f9442b.m2767y(c2736a, false);
                }
                if (c2750o.f9444d) {
                    return;
                }
                m5662D(null);
                return;
            }
            return;
        }
        C1522a c1522a = c2750o.f9442b;
        int iM5506d2 = AbstractC2864i.m5506d(c2744i.f9402c);
        if (iM5506d2 != 0) {
            if (iM5506d2 == 1) {
                return;
            }
            if (iM5506d2 != 2) {
                if (iM5506d2 == 3) {
                    return;
                }
                if (iM5506d2 != 4) {
                    throw new C0017c();
                }
            }
        }
        if ((c2744i.f9406g || c2744i.f9407h) && !z5) {
            return;
        }
        c2744i.f9407h = true;
        c2744i.f9408i = true;
        c2744i.f9404e = true;
        c2744i.f9405f = true;
        if (c2736a.f9317K) {
            return;
        }
        C2736A c2736aM5257q2 = c2736a.m5257q();
        if (AbstractC3284h.m5894a(c2736a.m5229E(), Boolean.TRUE) && ((c2736aM5257q2 == null || !c2736aM5257q2.f9310D.f9406g) && (c2736aM5257q2 == null || !c2736aM5257q2.f9310D.f9407h))) {
            c1522a.m2767y(c2736a, true);
        } else if (c2736a.m5228D() && ((c2736aM5257q2 == null || !c2736aM5257q2.f9310D.f9404e) && (c2736aM5257q2 == null || !c2736aM5257q2.f9310D.f9403d))) {
            c1522a.m2767y(c2736a, false);
        }
        if (c2750o.f9444d) {
            return;
        }
        m5662D(null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        AbstractC3284h.m5895b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i4, layoutParams, true);
    }

    public C2952g getAccessibilityManager() {
        return this.f10247w;
    }

    public C2954h getClipboardManager() {
        return this.f10195H;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i4;
        layoutParamsGenerateDefaultLayoutParams.height = i5;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i4, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
