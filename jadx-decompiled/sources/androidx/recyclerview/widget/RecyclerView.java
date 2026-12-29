package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import p013C2.RunnableC0136w;
import p068O1.C1125D;
import p098W0.AbstractC1435h;
import p106Y2.AbstractC1489d;
import p113a1.AbstractC1583A;
import p113a1.AbstractC1584B;
import p113a1.AbstractC1624r;
import p113a1.AbstractC1626t;
import p113a1.C1613g;
import p132e1.AbstractC2028c;
import p155j2.C2316a;
import p158k0.C2396o;
import p162l.C2488j0;
import p163l0.C2515b;
import p199t.C3143y0;
import p216w3.AbstractC3284h;
import p219x1.AbstractC3335a;
import p224y1.AbstractC3413C;
import p224y1.AbstractC3423M;
import p224y1.AbstractC3438o;
import p224y1.AbstractC3441r;
import p224y1.AbstractC3443t;
import p224y1.AbstractC3445v;
import p224y1.AbstractC3446w;
import p224y1.AbstractC3447x;
import p224y1.C3411A;
import p224y1.C3412B;
import p224y1.C3416F;
import p224y1.C3425b;
import p224y1.C3429f;
import p224y1.C3430g;
import p224y1.C3440q;
import p224y1.C3444u;
import p224y1.C3448y;
import p224y1.InterfaceC3439p;
import p224y1.InterfaceC3449z;
import p224y1.InterpolatorC3437n;
import p224y1.RunnableC3414D;
import p224y1.RunnableC3432i;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* JADX INFO: renamed from: p0 */
    public static final int[] f6172p0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: q0 */
    public static final int[] f6173q0 = {R.attr.clipToPadding};

    /* JADX INFO: renamed from: r0 */
    public static final Class[] f6174r0;

    /* JADX INFO: renamed from: s0 */
    public static final InterpolatorC3437n f6175s0;

    /* JADX INFO: renamed from: A */
    public int f6176A;

    /* JADX INFO: renamed from: B */
    public final AccessibilityManager f6177B;

    /* JADX INFO: renamed from: C */
    public boolean f6178C;

    /* JADX INFO: renamed from: D */
    public boolean f6179D;

    /* JADX INFO: renamed from: E */
    public int f6180E;

    /* JADX INFO: renamed from: F */
    public final int f6181F;

    /* JADX INFO: renamed from: G */
    public C3440q f6182G;

    /* JADX INFO: renamed from: H */
    public EdgeEffect f6183H;

    /* JADX INFO: renamed from: I */
    public EdgeEffect f6184I;

    /* JADX INFO: renamed from: J */
    public EdgeEffect f6185J;

    /* JADX INFO: renamed from: K */
    public EdgeEffect f6186K;

    /* JADX INFO: renamed from: L */
    public AbstractC3441r f6187L;

    /* JADX INFO: renamed from: M */
    public int f6188M;

    /* JADX INFO: renamed from: N */
    public int f6189N;

    /* JADX INFO: renamed from: O */
    public VelocityTracker f6190O;

    /* JADX INFO: renamed from: P */
    public int f6191P;

    /* JADX INFO: renamed from: Q */
    public int f6192Q;

    /* JADX INFO: renamed from: R */
    public int f6193R;

    /* JADX INFO: renamed from: S */
    public int f6194S;

    /* JADX INFO: renamed from: T */
    public int f6195T;

    /* JADX INFO: renamed from: U */
    public final int f6196U;

    /* JADX INFO: renamed from: V */
    public final int f6197V;

    /* JADX INFO: renamed from: W */
    public final float f6198W;

    /* JADX INFO: renamed from: a0 */
    public final float f6199a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f6200b0;

    /* JADX INFO: renamed from: c0 */
    public final RunnableC3414D f6201c0;

    /* JADX INFO: renamed from: d0 */
    public RunnableC3432i f6202d0;

    /* JADX INFO: renamed from: e0 */
    public final C3430g f6203e0;

    /* JADX INFO: renamed from: f0 */
    public final C3412B f6204f0;

    /* JADX INFO: renamed from: g0 */
    public ArrayList f6205g0;

    /* JADX INFO: renamed from: h0 */
    public final C2316a f6206h0;

    /* JADX INFO: renamed from: i */
    public final C2515b f6207i;

    /* JADX INFO: renamed from: i0 */
    public C3416F f6208i0;

    /* JADX INFO: renamed from: j */
    public C3411A f6209j;

    /* JADX INFO: renamed from: j0 */
    public C1613g f6210j0;

    /* JADX INFO: renamed from: k */
    public final C2488j0 f6211k;

    /* JADX INFO: renamed from: k0 */
    public final int[] f6212k0;

    /* JADX INFO: renamed from: l */
    public final C2488j0 f6213l;

    /* JADX INFO: renamed from: l0 */
    public final int[] f6214l0;

    /* JADX INFO: renamed from: m */
    public final C2316a f6215m;

    /* JADX INFO: renamed from: m0 */
    public final int[] f6216m0;

    /* JADX INFO: renamed from: n */
    public boolean f6217n;

    /* JADX INFO: renamed from: n0 */
    public final ArrayList f6218n0;

    /* JADX INFO: renamed from: o */
    public final Rect f6219o;

    /* JADX INFO: renamed from: o0 */
    public final RunnableC0136w f6220o0;

    /* JADX INFO: renamed from: p */
    public final Rect f6221p;

    /* JADX INFO: renamed from: q */
    public AbstractC3443t f6222q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f6223r;

    /* JADX INFO: renamed from: s */
    public final ArrayList f6224s;

    /* JADX INFO: renamed from: t */
    public C3429f f6225t;

    /* JADX INFO: renamed from: u */
    public boolean f6226u;

    /* JADX INFO: renamed from: v */
    public boolean f6227v;

    /* JADX INFO: renamed from: w */
    public boolean f6228w;

    /* JADX INFO: renamed from: x */
    public int f6229x;

    /* JADX INFO: renamed from: y */
    public boolean f6230y;

    /* JADX INFO: renamed from: z */
    public boolean f6231z;

    static {
        Class cls = Integer.TYPE;
        f6174r0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f6175s0 = new InterpolatorC3437n();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        Constructor constructor;
        super(context, attributeSet, 0);
        this.f6207i = new C2515b(this);
        this.f6215m = new C2316a();
        this.f6219o = new Rect();
        this.f6221p = new Rect();
        new RectF();
        this.f6223r = new ArrayList();
        this.f6224s = new ArrayList();
        this.f6229x = 0;
        this.f6178C = false;
        this.f6179D = false;
        this.f6180E = 0;
        this.f6181F = 0;
        this.f6182G = new C3440q();
        C3425b c3425b = new C3425b();
        Object[] objArr = null;
        c3425b.f11713a = null;
        c3425b.f11714b = new ArrayList();
        c3425b.f11715c = 250L;
        c3425b.f11716d = 250L;
        c3425b.f11651e = new ArrayList();
        c3425b.f11652f = new ArrayList();
        c3425b.f11653g = new ArrayList();
        c3425b.f11654h = new ArrayList();
        c3425b.f11655i = new ArrayList();
        c3425b.f11656j = new ArrayList();
        c3425b.f11657k = new ArrayList();
        c3425b.f11658l = new ArrayList();
        c3425b.f11659m = new ArrayList();
        c3425b.f11660n = new ArrayList();
        c3425b.f11661o = new ArrayList();
        this.f6187L = c3425b;
        this.f6188M = 0;
        this.f6189N = -1;
        this.f6198W = Float.MIN_VALUE;
        this.f6199a0 = Float.MIN_VALUE;
        boolean z4 = true;
        this.f6200b0 = true;
        this.f6201c0 = new RunnableC3414D(this);
        this.f6203e0 = new C3430g();
        C3412B c3412b = new C3412B();
        c3412b.f11610a = 0;
        c3412b.f11611b = false;
        c3412b.f11612c = false;
        c3412b.f11613d = false;
        c3412b.f11614e = false;
        this.f6204f0 = c3412b;
        C2316a c2316a = new C2316a(20);
        this.f6206h0 = c2316a;
        this.f6212k0 = new int[2];
        this.f6214l0 = new int[2];
        this.f6216m0 = new int[2];
        this.f6218n0 = new ArrayList();
        this.f6220o0 = new RunnableC0136w(18, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6173q0, 0, 0);
            this.f6217n = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f6217n = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6195T = viewConfiguration.getScaledTouchSlop();
        this.f6198W = AbstractC1584B.m2997a(viewConfiguration);
        this.f6199a0 = AbstractC1584B.m2998b(viewConfiguration);
        this.f6196U = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6197V = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f6187L.f11713a = c2316a;
        this.f6211k = new C2488j0(new C2316a(19, this));
        this.f6213l = new C2488j0(new C2396o(21, this), (char) 0);
        Field field = AbstractC1583A.f5416a;
        if (AbstractC1626t.m3166c(this) == 0) {
            AbstractC1626t.m3176m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f6177B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C3416F(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC3335a.f11265a, 0, 0);
            String string = typedArrayObtainStyledAttributes2.getString(7);
            if (typedArrayObtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(5);
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m3648h());
                }
                Resources resources = getContext().getResources();
                new C3429f(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.lightsourcelabs.droidlab.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.lightsourcelabs.droidlab.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.lightsourcelabs.droidlab.R.dimen.fastscroll_margin));
            }
            typedArrayObtainStyledAttributes2.recycle();
            if (string != null) {
                String strTrim = string.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.charAt(0) == '.') {
                        strTrim = context.getPackageName() + strTrim;
                    } else if (!strTrim.contains(".")) {
                        strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                    }
                    String str = strTrim;
                    try {
                        Class<? extends U> clsAsSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(str).asSubclass(AbstractC3443t.class);
                        try {
                            constructor = clsAsSubclass.getConstructor(f6174r0);
                            objArr = new Object[]{context, attributeSet, 0, 0};
                        } catch (NoSuchMethodException e2) {
                            try {
                                constructor = clsAsSubclass.getConstructor(null);
                            } catch (NoSuchMethodException e4) {
                                e4.initCause(e2);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e4);
                            }
                        }
                        constructor.setAccessible(true);
                        setLayoutManager((AbstractC3443t) constructor.newInstance(objArr));
                    } catch (ClassCastException e5) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e5);
                    } catch (ClassNotFoundException e6) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e6);
                    } catch (IllegalAccessException e7) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e7);
                    } catch (InstantiationException e8) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                    } catch (InvocationTargetException e9) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e9);
                    }
                }
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f6172p0, 0, 0);
            z4 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
            typedArrayObtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z4);
    }

    private C1613g getScrollingChildHelper() {
        if (this.f6210j0 == null) {
            this.f6210j0 = new C1613g(this);
        }
        return this.f6210j0;
    }

    /* JADX INFO: renamed from: j */
    public static void m3641j(View view) {
        if (view == null) {
            return;
        }
        ((C3444u) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i4, int i5) {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            abstractC3443t.getClass();
        }
        super.addFocusables(arrayList, i4, i5);
    }

    /* JADX INFO: renamed from: b */
    public final void m3642b(String str) {
        if (this.f6180E > 0) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m3648h());
        }
        if (this.f6181F > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m3648h()));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3643c(int i4, int i5) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f6183H;
        if (edgeEffect == null || edgeEffect.isFinished() || i4 <= 0) {
            zIsFinished = false;
        } else {
            this.f6183H.onRelease();
            zIsFinished = this.f6183H.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6185J;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i4 < 0) {
            this.f6185J.onRelease();
            zIsFinished |= this.f6185J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6184I;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i5 > 0) {
            this.f6184I.onRelease();
            zIsFinished |= this.f6184I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6186K;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i5 < 0) {
            this.f6186K.onRelease();
            zIsFinished |= this.f6186K.isFinished();
        }
        if (zIsFinished) {
            Field field = AbstractC1583A.f5416a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3444u) && this.f6222q.mo3613d((C3444u) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3630b()) {
            return this.f6222q.mo3632f(this.f6204f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3630b()) {
            this.f6222q.mo3633g(this.f6204f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3630b()) {
            return this.f6222q.mo3634h(this.f6204f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3631c()) {
            return this.f6222q.mo3635i(this.f6204f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3631c()) {
            this.f6222q.mo3636j(this.f6204f0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null && abstractC3443t.mo3631c()) {
            return this.f6222q.mo3637k(this.f6204f0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m3644d() {
        if (!this.f6228w || this.f6178C) {
            int i4 = AbstractC1435h.f5056a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
            return;
        }
        C2488j0 c2488j0 = this.f6211k;
        if (((ArrayList) c2488j0.f8628c).size() > 0) {
            c2488j0.getClass();
            if (((ArrayList) c2488j0.f8628c).size() > 0) {
                int i5 = AbstractC1435h.f5056a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f4, boolean z4) {
        return getScrollingChildHelper().m3114a(f, f4, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f4) {
        return getScrollingChildHelper().m3115b(f, f4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m3116c(i4, i5, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return getScrollingChildHelper().m3117d(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z4;
        super.draw(canvas);
        ArrayList arrayList = this.f6223r;
        int size = arrayList.size();
        boolean z5 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            C3429f c3429f = (C3429f) arrayList.get(i4);
            if (c3429f.f11678l != c3429f.f11680n.getWidth() || c3429f.f11679m != c3429f.f11680n.getHeight()) {
                c3429f.f11678l = c3429f.f11680n.getWidth();
                c3429f.f11679m = c3429f.f11680n.getHeight();
                c3429f.m5987e(0);
            } else if (c3429f.f11688v != 0) {
                if (c3429f.f11681o) {
                    int i5 = c3429f.f11678l;
                    int i6 = c3429f.f11670d;
                    int i7 = i5 - i6;
                    int i8 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = c3429f.f11668b;
                    stateListDrawable.setBounds(0, 0, i6, 0);
                    Drawable drawable = c3429f.f11669c;
                    drawable.setBounds(0, 0, c3429f.f11671e, c3429f.f11679m);
                    RecyclerView recyclerView = c3429f.f11680n;
                    Field field = AbstractC1583A.f5416a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i6, i8);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-i6, -i8);
                    } else {
                        canvas.translate(i7, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i8);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i7, -i8);
                    }
                }
                if (c3429f.f11682p) {
                    int i9 = c3429f.f11679m;
                    int i10 = c3429f.f11674h;
                    int i11 = i9 - i10;
                    int i12 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable2 = c3429f.f11672f;
                    stateListDrawable2.setBounds(0, 0, 0, i10);
                    Drawable drawable2 = c3429f.f11673g;
                    drawable2.setBounds(0, 0, c3429f.f11678l, c3429f.f11675i);
                    canvas.translate(0.0f, i11);
                    drawable2.draw(canvas);
                    canvas.translate(i12, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i12, -i11);
                }
            }
            i4++;
        }
        EdgeEffect edgeEffect = this.f6183H;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z4 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f6217n ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f6183H;
            z4 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f6184I;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f6217n) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f6184I;
            z4 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f6185J;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f6217n ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f6185J;
            z4 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f6186K;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6217n) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f6186K;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z5 = true;
            }
            z4 |= z5;
            canvas.restoreToCount(iSave4);
        }
        if ((z4 || this.f6187L == null || arrayList.size() <= 0 || !this.f6187L.mo5982b()) ? z4 : true) {
            Field field2 = AbstractC1583A.f5416a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        return super.drawChild(canvas, view, j4);
    }

    /* JADX INFO: renamed from: e */
    public final void m3645e(int i4, int i5) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = AbstractC1583A.f5416a;
        setMeasuredDimension(AbstractC3443t.m5991e(i4, paddingRight, getMinimumWidth()), AbstractC3443t.m5991e(i5, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3646f(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m3116c(i4, i5, i6, iArr, iArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c2, code lost:
    
        if (r4 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e0, code lost:
    
        if (r7 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
    
        if (r4 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e6, code lost:
    
        if (r7 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ee, code lost:
    
        if ((r7 * r1) < 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f6, code lost:
    
        if ((r7 * r1) > 0) goto L83;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i4) {
        int i5;
        this.f6222q.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i4);
        if (viewFindNextFocus != null && !viewFindNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i4);
            }
            m3654o(viewFindNextFocus, null);
            return view;
        }
        if (viewFindNextFocus != null && viewFindNextFocus != this && m3649i(viewFindNextFocus) != null) {
            if (view != null && m3649i(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f6219o;
                byte b4 = 0;
                rect.set(0, 0, width, height);
                int width2 = viewFindNextFocus.getWidth();
                int height2 = viewFindNextFocus.getHeight();
                Rect rect2 = this.f6221p;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
                RecyclerView recyclerView = this.f6222q.f11720b;
                Field field = AbstractC1583A.f5416a;
                int i6 = recyclerView.getLayoutDirection() == 1 ? -1 : 1;
                int i7 = rect.left;
                int i8 = rect2.left;
                if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                    i5 = 1;
                } else {
                    int i9 = rect.right;
                    int i10 = rect2.right;
                    i5 = ((i9 > i10 || i7 >= i10) && i7 > i8) ? -1 : 0;
                }
                int i11 = rect.top;
                int i12 = rect2.top;
                if ((i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom) {
                    b4 = 1;
                } else {
                    int i13 = rect.bottom;
                    int i14 = rect2.bottom;
                    if ((i13 > i14 || i11 >= i14) && i11 > i12) {
                        b4 = -1;
                    }
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 17) {
                            if (i4 != 33) {
                                if (i4 != 66) {
                                    if (i4 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i4 + m3648h());
                                    }
                                }
                            }
                        }
                    } else if (b4 <= 0) {
                        if (b4 == 0) {
                        }
                    }
                } else if (b4 >= 0) {
                    if (b4 == 0) {
                    }
                }
            }
            return viewFindNextFocus;
        }
        return super.focusSearch(view, i4);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3647g(int[] iArr, int i4) {
        return getScrollingChildHelper().m3117d(0, 0, 0, 0, iArr, i4, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            return abstractC3443t.mo3614l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m3648h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            return abstractC3443t.mo3615m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m3648h());
    }

    public AbstractC3438o getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t == null) {
            return super.getBaseline();
        }
        abstractC3443t.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i4, int i5) {
        return super.getChildDrawingOrder(i4, i5);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6217n;
    }

    public C3416F getCompatAccessibilityDelegate() {
        return this.f6208i0;
    }

    public C3440q getEdgeEffectFactory() {
        return this.f6182G;
    }

    public AbstractC3441r getItemAnimator() {
        return this.f6187L;
    }

    public int getItemDecorationCount() {
        return this.f6223r.size();
    }

    public AbstractC3443t getLayoutManager() {
        return this.f6222q;
    }

    public int getMaxFlingVelocity() {
        return this.f6197V;
    }

    public int getMinFlingVelocity() {
        return this.f6196U;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public AbstractC3445v getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6200b0;
    }

    public C3448y getRecycledViewPool() {
        C2515b c2515b = this.f6207i;
        if (((C3448y) c2515b.f8725e) == null) {
            C3448y c3448y = new C3448y();
            c3448y.f11728a = new SparseArray();
            c3448y.f11729b = 0;
            c2515b.f8725e = c3448y;
        }
        return (C3448y) c2515b.f8725e;
    }

    public int getScrollState() {
        return this.f6188M;
    }

    /* JADX INFO: renamed from: h */
    public final String m3648h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f6222q + ", context:" + getContext();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m3119f(0);
    }

    /* JADX INFO: renamed from: i */
    public final View m3649i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f6226u;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f5468d;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3650k() {
        return getScrollingChildHelper().m3119f(1);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3651l() {
        return !this.f6228w || this.f6178C || ((ArrayList) this.f6211k.f8628c).size() > 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m3652m() {
        int iM4828i = this.f6213l.m4828i();
        for (int i4 = 0; i4 < iM4828i; i4++) {
            ((C3444u) this.f6213l.m4827h(i4).getLayoutParams()).f11727b = true;
        }
        ArrayList arrayList = (ArrayList) this.f6207i.f8724d;
        if (arrayList.size() > 0) {
            throw AbstractC1489d.m2664n(0, arrayList);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3653n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6189N) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.f6189N = motionEvent.getPointerId(i4);
            int x4 = (int) (motionEvent.getX(i4) + 0.5f);
            this.f6193R = x4;
            this.f6191P = x4;
            int y4 = (int) (motionEvent.getY(i4) + 0.5f);
            this.f6194S = y4;
            this.f6192Q = y4;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3654o(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f6219o;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C3444u) {
            C3444u c3444u = (C3444u) layoutParams;
            if (!c3444u.f11727b) {
                Rect rect2 = c3444u.f11726a;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f6222q.m5996G(this, view, this.f6219o, !this.f6228w, view2 == null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        boolean z4 = false;
        this.f6180E = 0;
        this.f6226u = true;
        if (this.f6228w && !isLayoutRequested()) {
            z4 = true;
        }
        this.f6228w = z4;
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            abstractC3443t.f11723e = true;
        }
        ThreadLocal threadLocal = RunnableC3432i.f11698m;
        RunnableC3432i runnableC3432i = (RunnableC3432i) threadLocal.get();
        this.f6202d0 = runnableC3432i;
        if (runnableC3432i == null) {
            RunnableC3432i runnableC3432i2 = new RunnableC3432i();
            runnableC3432i2.f11700i = new ArrayList();
            runnableC3432i2.f11703l = new ArrayList();
            this.f6202d0 = runnableC3432i2;
            Field field = AbstractC1583A.f5416a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            RunnableC3432i runnableC3432i3 = this.f6202d0;
            runnableC3432i3.f11702k = (long) (1.0E9f / refreshRate);
            threadLocal.set(runnableC3432i3);
        }
        this.f6202d0.f11700i.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        AbstractC3441r abstractC3441r = this.f6187L;
        if (abstractC3441r != null) {
            abstractC3441r.mo5981a();
        }
        setScrollState(0);
        RunnableC3414D runnableC3414D = this.f6201c0;
        runnableC3414D.f11621o.removeCallbacks(runnableC3414D);
        runnableC3414D.f11617k.abortAnimation();
        this.f6226u = false;
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            abstractC3443t.f11723e = false;
            abstractC3443t.mo3639z(this);
        }
        this.f6218n0.clear();
        removeCallbacks(this.f6220o0);
        this.f6215m.getClass();
        do {
            C1125D c1125d = AbstractC3423M.f11650a;
            Object[] objArr = (Object[]) c1125d.f4149b;
            int i4 = c1125d.f4148a;
            obj = null;
            if (i4 > 0) {
                int i5 = i4 - 1;
                Object obj2 = objArr[i5];
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i5] = null;
                c1125d.f4148a--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC3432i runnableC3432i = this.f6202d0;
        if (runnableC3432i != null) {
            runnableC3432i.f11700i.remove(this);
            this.f6202d0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f6223r;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C3429f) arrayList.get(i4)).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.f6222q != null && !this.f6230y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.f6222q.mo3631c() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f6222q.mo3630b() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f6222q.mo3631c()) {
                    f = -axisValue2;
                } else if (this.f6222q.mo3630b()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                m3656q((int) (axisValue * this.f6198W), (int) (f * this.f6199a0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        if (!this.f6230y) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 0) {
                this.f6225t = null;
            }
            ArrayList arrayList = this.f6224s;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                C3429f c3429f = (C3429f) arrayList.get(i4);
                if (c3429f.m5986c(motionEvent) && action != 3) {
                    this.f6225t = c3429f;
                    m3655p();
                    setScrollState(0);
                    return true;
                }
            }
            AbstractC3443t abstractC3443t = this.f6222q;
            if (abstractC3443t != null) {
                boolean zMo3630b = abstractC3443t.mo3630b();
                boolean zMo3631c = this.f6222q.mo3631c();
                if (this.f6190O == null) {
                    this.f6190O = VelocityTracker.obtain();
                }
                this.f6190O.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f6231z) {
                        this.f6231z = false;
                    }
                    this.f6189N = motionEvent.getPointerId(0);
                    int x4 = (int) (motionEvent.getX() + 0.5f);
                    this.f6193R = x4;
                    this.f6191P = x4;
                    int y4 = (int) (motionEvent.getY() + 0.5f);
                    this.f6194S = y4;
                    this.f6192Q = y4;
                    if (this.f6188M == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                    int[] iArr = this.f6216m0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i5 = zMo3630b;
                    if (zMo3631c) {
                        i5 = (zMo3630b ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m3120g(i5, 0);
                } else if (actionMasked == 1) {
                    this.f6190O.clear();
                    m3658s(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f6189N);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6189N + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.f6188M != 1) {
                        int i6 = x5 - this.f6191P;
                        int i7 = y5 - this.f6192Q;
                        if (!zMo3630b || Math.abs(i6) <= this.f6195T) {
                            z4 = false;
                        } else {
                            this.f6193R = x5;
                            z4 = true;
                        }
                        if (zMo3631c && Math.abs(i7) > this.f6195T) {
                            this.f6194S = y5;
                            z4 = true;
                        }
                        if (z4) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    m3655p();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f6189N = motionEvent.getPointerId(actionIndex);
                    int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f6193R = x6;
                    this.f6191P = x6;
                    int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f6194S = y6;
                    this.f6192Q = y6;
                } else if (actionMasked == 6) {
                    m3653n(motionEvent);
                }
                if (this.f6188M == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int i8 = AbstractC1435h.f5056a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f6228w = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t == null) {
            m3645e(i4, i5);
            return;
        }
        if (abstractC3443t.mo3638y()) {
            View.MeasureSpec.getMode(i4);
            View.MeasureSpec.getMode(i5);
            this.f6222q.f11720b.m3645e(i4, i5);
        } else {
            if (this.f6227v) {
                this.f6222q.f11720b.m3645e(i4, i5);
                return;
            }
            C3412B c3412b = this.f6204f0;
            if (c3412b.f11614e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            c3412b.getClass();
            this.f6229x++;
            this.f6222q.f11720b.m3645e(i4, i5);
            if (this.f6229x < 1) {
                this.f6229x = 1;
            }
            this.f6229x--;
            c3412b.f11612c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (this.f6180E > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i4, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C3411A)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3411A c3411a = (C3411A) parcelable;
        this.f6209j = c3411a;
        super.onRestoreInstanceState(c3411a.f7399i);
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t == null || (parcelable2 = this.f6209j.f11609k) == null) {
            return;
        }
        abstractC3443t.mo3620B(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C3411A c3411a = new C3411A(super.onSaveInstanceState());
        C3411A c3411a2 = this.f6209j;
        if (c3411a2 != null) {
            c3411a.f11609k = c3411a2.f11609k;
            return c3411a;
        }
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            c3411a.f11609k = abstractC3443t.mo3621C();
            return c3411a;
        }
        c3411a.f11609k = null;
        return c3411a;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        if (i4 == i6 && i5 == i7) {
            return;
        }
        this.f6186K = null;
        this.f6184I = null;
        this.f6185J = null;
        this.f6183H = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0229  */
    /* JADX WARN: Code duplicated, block: B:101:0x022b  */
    /* JADX WARN: Code duplicated, block: B:103:0x022e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0231  */
    /* JADX WARN: Code duplicated, block: B:107:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x023b  */
    /* JADX WARN: Code duplicated, block: B:109:0x023d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0241  */
    /* JADX WARN: Code duplicated, block: B:115:0x0248  */
    /* JADX WARN: Code duplicated, block: B:117:0x0254  */
    /* JADX WARN: Code duplicated, block: B:118:0x0256  */
    /* JADX WARN: Code duplicated, block: B:120:0x0259  */
    /* JADX WARN: Code duplicated, block: B:126:0x026a  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:132:0x0292  */
    /* JADX WARN: Code duplicated, block: B:137:0x029b  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0329  */
    /* JADX WARN: Code duplicated, block: B:171:0x0345  */
    /* JADX WARN: Code duplicated, block: B:178:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[LOOP:0: B:57:0x012c->B:63:0x0143, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:85:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x01c2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC3443t abstractC3443t;
        boolean zMo3630b;
        boolean zMo3631c;
        MotionEvent motionEventObtain;
        int actionMasked;
        int actionIndex;
        int[] iArr;
        int i4;
        int i5;
        float f;
        float f4;
        int i6;
        int i7;
        AbstractC3443t abstractC3443t2;
        boolean zMo3630b2;
        boolean zMo3631c2;
        float f5;
        float f6;
        boolean z4;
        int i8;
        int iFindPointerIndex;
        int x4;
        int y4;
        int i9;
        int i10;
        boolean zM3646f;
        int[] iArr2;
        int i11;
        RunnableC3432i runnableC3432i;
        boolean z5;
        int iAbs;
        int i12;
        int iAbs2;
        int i13;
        ArrayList arrayList;
        int size;
        int i14;
        C3429f c3429f;
        if (!this.f6230y && !this.f6231z) {
            int action = motionEvent.getAction();
            C3429f c3429f2 = this.f6225t;
            if (c3429f2 == null) {
                if (action != 0) {
                    arrayList = this.f6224s;
                    size = arrayList.size();
                    for (i14 = 0; i14 < size; i14++) {
                        c3429f = (C3429f) arrayList.get(i14);
                        if (c3429f.m5986c(motionEvent)) {
                            this.f6225t = c3429f;
                        }
                    }
                }
                abstractC3443t = this.f6222q;
                if (abstractC3443t != null) {
                    zMo3630b = abstractC3443t.mo3630b();
                    zMo3631c = this.f6222q.mo3631c();
                    if (this.f6190O == null) {
                        this.f6190O = VelocityTracker.obtain();
                    }
                    motionEventObtain = MotionEvent.obtain(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    actionIndex = motionEvent.getActionIndex();
                    iArr = this.f6216m0;
                    if (actionMasked == 0) {
                        iArr[1] = 0;
                        iArr[0] = 0;
                    }
                    motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            this.f6190O.addMovement(motionEventObtain);
                            VelocityTracker velocityTracker = this.f6190O;
                            i5 = this.f6197V;
                            velocityTracker.computeCurrentVelocity(1000, i5);
                            if (zMo3630b) {
                                f = -this.f6190O.getXVelocity(this.f6189N);
                            } else {
                                f = 0.0f;
                            }
                            if (zMo3631c) {
                                f4 = -this.f6190O.getYVelocity(this.f6189N);
                            } else {
                                f4 = 0.0f;
                            }
                            if (f == 0.0f || f4 != 0.0f) {
                                i6 = (int) f;
                                i7 = (int) f4;
                                abstractC3443t2 = this.f6222q;
                                if (abstractC3443t2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f6230y) {
                                    zMo3630b2 = abstractC3443t2.mo3630b();
                                    zMo3631c2 = this.f6222q.mo3631c();
                                    int i15 = this.f6196U;
                                    if (zMo3630b2 || Math.abs(i6) < i15) {
                                        i6 = 0;
                                    }
                                    if (zMo3631c2 || Math.abs(i7) < i15) {
                                        i7 = 0;
                                    }
                                    if (i6 == 0 || i7 != 0) {
                                        f5 = i6;
                                        f6 = i7;
                                        if (!dispatchNestedPreFling(f5, f6)) {
                                            if (!zMo3630b2 || zMo3631c2) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            dispatchNestedFling(f5, f6, z4);
                                            i8 = zMo3630b2;
                                            if (z4) {
                                                if (zMo3631c2) {
                                                    i8 = (zMo3630b2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().m3120g(i8, 1);
                                                int i16 = -i5;
                                                int iMax = Math.max(i16, Math.min(i6, i5));
                                                int iMax2 = Math.max(i16, Math.min(i7, i5));
                                                RunnableC3414D runnableC3414D = this.f6201c0;
                                                runnableC3414D.f11621o.setScrollState(2);
                                                runnableC3414D.f11616j = 0;
                                                runnableC3414D.f11615i = 0;
                                                runnableC3414D.f11617k.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                runnableC3414D.m5976a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            } else {
                                setScrollState(0);
                            }
                            m3655p();
                        } else if (actionMasked != 2) {
                            iFindPointerIndex = motionEvent.findPointerIndex(this.f6189N);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6189N + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y4 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            i9 = this.f6193R - x4;
                            i10 = this.f6194S - y4;
                            zM3646f = m3646f(i9, i10, 0, this.f6214l0, this.f6212k0);
                            iArr2 = this.f6212k0;
                            if (zM3646f) {
                                int[] iArr3 = this.f6214l0;
                                i9 -= iArr3[0];
                                i10 -= iArr3[1];
                                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                                iArr[0] = iArr[0] + iArr2[0];
                                iArr[1] = iArr[1] + iArr2[1];
                            }
                            if (this.f6188M != 1) {
                                if (zMo3630b) {
                                    iAbs2 = Math.abs(i9);
                                    i13 = this.f6195T;
                                    if (iAbs2 > i13) {
                                        if (i9 > 0) {
                                            i9 -= i13;
                                        } else {
                                            i9 += i13;
                                        }
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                } else {
                                    z5 = false;
                                }
                                if (zMo3631c) {
                                    iAbs = Math.abs(i10);
                                    i12 = this.f6195T;
                                    if (iAbs > i12) {
                                        if (i10 > 0) {
                                            i10 -= i12;
                                        } else {
                                            i10 += i12;
                                        }
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f6188M == 1) {
                                this.f6193R = x4 - iArr2[0];
                                this.f6194S = y4 - iArr2[1];
                                if (zMo3630b) {
                                    i11 = i9;
                                } else {
                                    i11 = 0;
                                }
                                m3656q(i11, zMo3631c ? i10 : 0, motionEventObtain);
                                runnableC3432i = this.f6202d0;
                                if (runnableC3432i != null && (i9 != 0 || i10 != 0)) {
                                    runnableC3432i.m5989a(this, i9, i10);
                                }
                            }
                        } else if (actionMasked != 3) {
                            m3655p();
                            setScrollState(0);
                        } else if (actionMasked != 5) {
                            this.f6189N = motionEvent.getPointerId(actionIndex);
                            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f6193R = x5;
                            this.f6191P = x5;
                            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f6194S = y5;
                            this.f6192Q = y5;
                        } else if (actionMasked == 6) {
                            m3653n(motionEvent);
                        }
                        motionEventObtain.recycle();
                        return true;
                    }
                    this.f6189N = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.f6193R = x6;
                    this.f6191P = x6;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.f6194S = y6;
                    this.f6192Q = y6;
                    i4 = zMo3630b;
                    if (zMo3631c) {
                        i4 = (zMo3630b ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m3120g(i4, 0);
                    this.f6190O.addMovement(motionEventObtain);
                    motionEventObtain.recycle();
                    return true;
                }
            } else if (action == 0) {
                this.f6225t = null;
                if (action != 0) {
                    arrayList = this.f6224s;
                    size = arrayList.size();
                    while (i14 < size) {
                        c3429f = (C3429f) arrayList.get(i14);
                        if (c3429f.m5986c(motionEvent)) {
                            this.f6225t = c3429f;
                        }
                    }
                }
                abstractC3443t = this.f6222q;
                if (abstractC3443t != null) {
                    zMo3630b = abstractC3443t.mo3630b();
                    zMo3631c = this.f6222q.mo3631c();
                    if (this.f6190O == null) {
                        this.f6190O = VelocityTracker.obtain();
                    }
                    motionEventObtain = MotionEvent.obtain(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    actionIndex = motionEvent.getActionIndex();
                    iArr = this.f6216m0;
                    if (actionMasked == 0) {
                        iArr[1] = 0;
                        iArr[0] = 0;
                    }
                    motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            this.f6190O.addMovement(motionEventObtain);
                            VelocityTracker velocityTracker2 = this.f6190O;
                            i5 = this.f6197V;
                            velocityTracker2.computeCurrentVelocity(1000, i5);
                            if (zMo3630b) {
                                f = -this.f6190O.getXVelocity(this.f6189N);
                            } else {
                                f = 0.0f;
                            }
                            if (zMo3631c) {
                                f4 = -this.f6190O.getYVelocity(this.f6189N);
                            } else {
                                f4 = 0.0f;
                            }
                            if (f == 0.0f) {
                                i6 = (int) f;
                                i7 = (int) f4;
                                abstractC3443t2 = this.f6222q;
                                if (abstractC3443t2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f6230y) {
                                    zMo3630b2 = abstractC3443t2.mo3630b();
                                    zMo3631c2 = this.f6222q.mo3631c();
                                    int i17 = this.f6196U;
                                    if (zMo3630b2) {
                                        i6 = 0;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (zMo3631c2) {
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                    }
                                    if (i6 == 0) {
                                        f5 = i6;
                                        f6 = i7;
                                        if (!dispatchNestedPreFling(f5, f6)) {
                                            if (zMo3630b2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f5, f6, z4);
                                            i8 = zMo3630b2;
                                            if (z4) {
                                                if (zMo3631c2) {
                                                    i8 = (zMo3630b2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().m3120g(i8, 1);
                                                int i18 = -i5;
                                                int iMax3 = Math.max(i18, Math.min(i6, i5));
                                                int iMax4 = Math.max(i18, Math.min(i7, i5));
                                                RunnableC3414D runnableC3414D2 = this.f6201c0;
                                                runnableC3414D2.f11621o.setScrollState(2);
                                                runnableC3414D2.f11616j = 0;
                                                runnableC3414D2.f11615i = 0;
                                                runnableC3414D2.f11617k.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                runnableC3414D2.m5976a();
                                            }
                                        }
                                    } else {
                                        f5 = i6;
                                        f6 = i7;
                                        if (!dispatchNestedPreFling(f5, f6)) {
                                            if (zMo3630b2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f5, f6, z4);
                                            i8 = zMo3630b2;
                                            if (z4) {
                                                if (zMo3631c2) {
                                                    i8 = (zMo3630b2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().m3120g(i8, 1);
                                                int i19 = -i5;
                                                int iMax5 = Math.max(i19, Math.min(i6, i5));
                                                int iMax6 = Math.max(i19, Math.min(i7, i5));
                                                RunnableC3414D runnableC3414D3 = this.f6201c0;
                                                runnableC3414D3.f11621o.setScrollState(2);
                                                runnableC3414D3.f11616j = 0;
                                                runnableC3414D3.f11615i = 0;
                                                runnableC3414D3.f11617k.fling(0, 0, iMax5, iMax6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                runnableC3414D3.m5976a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            } else {
                                i6 = (int) f;
                                i7 = (int) f4;
                                abstractC3443t2 = this.f6222q;
                                if (abstractC3443t2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f6230y) {
                                    zMo3630b2 = abstractC3443t2.mo3630b();
                                    zMo3631c2 = this.f6222q.mo3631c();
                                    int i110 = this.f6196U;
                                    if (zMo3630b2) {
                                        i6 = 0;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (zMo3631c2) {
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                    }
                                    if (i6 == 0) {
                                        f5 = i6;
                                        f6 = i7;
                                        if (!dispatchNestedPreFling(f5, f6)) {
                                            if (zMo3630b2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f5, f6, z4);
                                            i8 = zMo3630b2;
                                            if (z4) {
                                                if (zMo3631c2) {
                                                    i8 = (zMo3630b2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().m3120g(i8, 1);
                                                int i111 = -i5;
                                                int iMax7 = Math.max(i111, Math.min(i6, i5));
                                                int iMax8 = Math.max(i111, Math.min(i7, i5));
                                                RunnableC3414D runnableC3414D4 = this.f6201c0;
                                                runnableC3414D4.f11621o.setScrollState(2);
                                                runnableC3414D4.f11616j = 0;
                                                runnableC3414D4.f11615i = 0;
                                                runnableC3414D4.f11617k.fling(0, 0, iMax7, iMax8, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                runnableC3414D4.m5976a();
                                            }
                                        }
                                    } else {
                                        f5 = i6;
                                        f6 = i7;
                                        if (!dispatchNestedPreFling(f5, f6)) {
                                            if (zMo3630b2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f5, f6, z4);
                                            i8 = zMo3630b2;
                                            if (z4) {
                                                if (zMo3631c2) {
                                                    i8 = (zMo3630b2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().m3120g(i8, 1);
                                                int i112 = -i5;
                                                int iMax9 = Math.max(i112, Math.min(i6, i5));
                                                int iMax10 = Math.max(i112, Math.min(i7, i5));
                                                RunnableC3414D runnableC3414D5 = this.f6201c0;
                                                runnableC3414D5.f11621o.setScrollState(2);
                                                runnableC3414D5.f11616j = 0;
                                                runnableC3414D5.f11615i = 0;
                                                runnableC3414D5.f11617k.fling(0, 0, iMax9, iMax10, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                runnableC3414D5.m5976a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            }
                            m3655p();
                        } else if (actionMasked != 2) {
                            iFindPointerIndex = motionEvent.findPointerIndex(this.f6189N);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6189N + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y4 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            i9 = this.f6193R - x4;
                            i10 = this.f6194S - y4;
                            zM3646f = m3646f(i9, i10, 0, this.f6214l0, this.f6212k0);
                            iArr2 = this.f6212k0;
                            if (zM3646f) {
                                int[] iArr4 = this.f6214l0;
                                i9 -= iArr4[0];
                                i10 -= iArr4[1];
                                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                                iArr[0] = iArr[0] + iArr2[0];
                                iArr[1] = iArr[1] + iArr2[1];
                            }
                            if (this.f6188M != 1) {
                                if (zMo3630b) {
                                    iAbs2 = Math.abs(i9);
                                    i13 = this.f6195T;
                                    if (iAbs2 > i13) {
                                        if (i9 > 0) {
                                            i9 -= i13;
                                        } else {
                                            i9 += i13;
                                        }
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                } else {
                                    z5 = false;
                                }
                                if (zMo3631c) {
                                    iAbs = Math.abs(i10);
                                    i12 = this.f6195T;
                                    if (iAbs > i12) {
                                        if (i10 > 0) {
                                            i10 -= i12;
                                        } else {
                                            i10 += i12;
                                        }
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f6188M == 1) {
                                this.f6193R = x4 - iArr2[0];
                                this.f6194S = y4 - iArr2[1];
                                if (zMo3630b) {
                                    i11 = i9;
                                } else {
                                    i11 = 0;
                                }
                                m3656q(i11, zMo3631c ? i10 : 0, motionEventObtain);
                                runnableC3432i = this.f6202d0;
                                if (runnableC3432i != null) {
                                    runnableC3432i.m5989a(this, i9, i10);
                                }
                            }
                        } else if (actionMasked != 3) {
                            m3655p();
                            setScrollState(0);
                        } else if (actionMasked != 5) {
                            this.f6189N = motionEvent.getPointerId(actionIndex);
                            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f6193R = x7;
                            this.f6191P = x7;
                            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f6194S = y7;
                            this.f6192Q = y7;
                        } else if (actionMasked == 6) {
                            m3653n(motionEvent);
                        }
                        motionEventObtain.recycle();
                        return true;
                    }
                    this.f6189N = motionEvent.getPointerId(0);
                    int x8 = (int) (motionEvent.getX() + 0.5f);
                    this.f6193R = x8;
                    this.f6191P = x8;
                    int y8 = (int) (motionEvent.getY() + 0.5f);
                    this.f6194S = y8;
                    this.f6192Q = y8;
                    i4 = zMo3630b;
                    if (zMo3631c) {
                        i4 = (zMo3630b ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m3120g(i4, 0);
                    this.f6190O.addMovement(motionEventObtain);
                    motionEventObtain.recycle();
                    return true;
                }
            } else {
                int i20 = c3429f2.f11667a;
                if (c3429f2.f11683q != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean zM5985b = c3429f2.m5985b(motionEvent.getX(), motionEvent.getY());
                        boolean zM5984a = c3429f2.m5984a(motionEvent.getX(), motionEvent.getY());
                        if (zM5985b || zM5984a) {
                            if (zM5984a) {
                                c3429f2.f11684r = 1;
                                c3429f2.f11677k = (int) motionEvent.getX();
                            } else if (zM5985b) {
                                c3429f2.f11684r = 2;
                                c3429f2.f11676j = (int) motionEvent.getY();
                            }
                            c3429f2.m5987e(2);
                        }
                    } else if (motionEvent.getAction() == 1 && c3429f2.f11683q == 2) {
                        c3429f2.f11676j = 0.0f;
                        c3429f2.f11677k = 0.0f;
                        c3429f2.m5987e(1);
                        c3429f2.f11684r = 0;
                    } else if (motionEvent.getAction() == 2 && c3429f2.f11683q == 2) {
                        c3429f2.m5988f();
                        if (c3429f2.f11684r == 1) {
                            float x9 = motionEvent.getX();
                            int[] iArr5 = c3429f2.f11686t;
                            iArr5[0] = i20;
                            int i21 = c3429f2.f11678l - i20;
                            iArr5[1] = i21;
                            float fMax = Math.max(i20, Math.min(i21, x9));
                            if (Math.abs(0 - fMax) >= 2.0f) {
                                float f7 = c3429f2.f11677k;
                                int iComputeHorizontalScrollRange = c3429f2.f11680n.computeHorizontalScrollRange();
                                c3429f2.f11680n.computeHorizontalScrollOffset();
                                int iM5983d = C3429f.m5983d(f7, fMax, iArr5, iComputeHorizontalScrollRange, 0, c3429f2.f11678l);
                                if (iM5983d != 0) {
                                    c3429f2.f11680n.scrollBy(iM5983d, 0);
                                }
                                c3429f2.f11677k = fMax;
                            }
                        }
                        if (c3429f2.f11684r == 2) {
                            float y9 = motionEvent.getY();
                            int[] iArr6 = c3429f2.f11685s;
                            iArr6[0] = i20;
                            int i22 = c3429f2.f11679m - i20;
                            iArr6[1] = i22;
                            float fMax2 = Math.max(i20, Math.min(i22, y9));
                            if (Math.abs(0 - fMax2) >= 2.0f) {
                                float f8 = c3429f2.f11676j;
                                int iComputeVerticalScrollRange = c3429f2.f11680n.computeVerticalScrollRange();
                                c3429f2.f11680n.computeVerticalScrollOffset();
                                int iM5983d2 = C3429f.m5983d(f8, fMax2, iArr6, iComputeVerticalScrollRange, 0, c3429f2.f11679m);
                                if (iM5983d2 != 0) {
                                    c3429f2.f11680n.scrollBy(0, iM5983d2);
                                }
                                c3429f2.f11676j = fMax2;
                            }
                        }
                    }
                }
                if (action == 3 || action == 1) {
                    this.f6225t = null;
                }
            }
            m3655p();
            setScrollState(0);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m3655p() {
        VelocityTracker velocityTracker = this.f6190O;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        m3658s(0);
        EdgeEffect edgeEffect = this.f6183H;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f6183H.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6184I;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f6184I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6185J;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f6185J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6186K;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f6186K.isFinished();
        }
        if (zIsFinished) {
            Field field = AbstractC1583A.f5416a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:45:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x0171  */
    /* JADX WARN: Code duplicated, block: B:49:0x0175  */
    /* JADX WARN: Code duplicated, block: B:52:0x017a  */
    /* JADX WARN: Code duplicated, block: B:54:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d6  */
    /* JADX INFO: renamed from: q */
    public final void m3656q(int i4, int i5, MotionEvent motionEvent) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        m3644d();
        if (!this.f6223r.isEmpty()) {
            invalidate();
        }
        int[] iArr = this.f6212k0;
        boolean z4 = false;
        boolean z5 = true;
        if (m3647g(iArr, 0)) {
            int i6 = this.f6193R;
            int i7 = iArr[0];
            this.f6193R = i6 - i7;
            int i8 = this.f6194S;
            int i9 = iArr[1];
            this.f6194S = i8 - i9;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i7, i9);
            }
            int[] iArr2 = this.f6216m0;
            iArr2[0] = iArr2[0] + iArr[0];
            iArr2[1] = iArr2[1] + iArr[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x4 = motionEvent.getX();
                float f = 0;
                float y4 = motionEvent.getY();
                if (f < 0.0f) {
                    if (this.f6183H == null) {
                        this.f6182G.getClass();
                        EdgeEffect edgeEffect3 = new EdgeEffect(getContext());
                        this.f6183H = edgeEffect3;
                        if (this.f6217n) {
                            edgeEffect3.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                        } else {
                            edgeEffect3.setSize(getMeasuredHeight(), getMeasuredWidth());
                        }
                    }
                    AbstractC2028c.m4265a(this.f6183H, (-f) / getWidth(), 1.0f - (y4 / getHeight()));
                } else if (f <= 0.0f) {
                    if (f < 0.0f) {
                        if (this.f6184I == null) {
                            this.f6182G.getClass();
                            edgeEffect2 = new EdgeEffect(getContext());
                            this.f6184I = edgeEffect2;
                            if (this.f6217n) {
                                edgeEffect2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect2.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        AbstractC2028c.m4265a(this.f6184I, (-f) / getHeight(), x4 / getWidth());
                    } else if (f > 0.0f) {
                        if (this.f6186K == null) {
                            this.f6182G.getClass();
                            edgeEffect = new EdgeEffect(getContext());
                            this.f6186K = edgeEffect;
                            if (this.f6217n) {
                                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        AbstractC2028c.m4265a(this.f6186K, f / getHeight(), 1.0f - (x4 / getWidth()));
                    } else {
                        z5 = z4;
                    }
                    if (z5 || f != 0.0f || f != 0.0f) {
                        Field field = AbstractC1583A.f5416a;
                        postInvalidateOnAnimation();
                    }
                } else {
                    if (this.f6185J == null) {
                        this.f6182G.getClass();
                        EdgeEffect edgeEffect4 = new EdgeEffect(getContext());
                        this.f6185J = edgeEffect4;
                        if (this.f6217n) {
                            edgeEffect4.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                        } else {
                            edgeEffect4.setSize(getMeasuredHeight(), getMeasuredWidth());
                        }
                    }
                    AbstractC2028c.m4265a(this.f6185J, f / getWidth(), y4 / getHeight());
                }
                z4 = true;
                if (f < 0.0f) {
                    if (this.f6184I == null) {
                        this.f6182G.getClass();
                        edgeEffect2 = new EdgeEffect(getContext());
                        this.f6184I = edgeEffect2;
                        if (this.f6217n) {
                            edgeEffect2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                        } else {
                            edgeEffect2.setSize(getMeasuredWidth(), getMeasuredHeight());
                        }
                    }
                    AbstractC2028c.m4265a(this.f6184I, (-f) / getHeight(), x4 / getWidth());
                } else if (f > 0.0f) {
                    if (this.f6186K == null) {
                        this.f6182G.getClass();
                        edgeEffect = new EdgeEffect(getContext());
                        this.f6186K = edgeEffect;
                        if (this.f6217n) {
                            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                        } else {
                            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
                        }
                    }
                    AbstractC2028c.m4265a(this.f6186K, f / getHeight(), 1.0f - (x4 / getWidth()));
                } else {
                    z5 = z4;
                }
                if (z5) {
                    Field field2 = AbstractC1583A.f5416a;
                    postInvalidateOnAnimation();
                } else {
                    Field field3 = AbstractC1583A.f5416a;
                    postInvalidateOnAnimation();
                }
            }
            m3643c(i4, i5);
        }
        if (awakenScrollBars()) {
            return;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: r */
    public final void m3657r(int i4, int i5) {
        int iRound;
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f6230y) {
            return;
        }
        int i6 = !abstractC3443t.mo3630b() ? 0 : i4;
        int i7 = !this.f6222q.mo3631c() ? 0 : i5;
        if (i6 == 0 && i7 == 0) {
            return;
        }
        RunnableC3414D runnableC3414D = this.f6201c0;
        RecyclerView recyclerView = runnableC3414D.f11621o;
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        boolean z4 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt(0);
        int iSqrt2 = (int) Math.sqrt((i7 * i7) + (i6 * i6));
        int width = z4 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i8 = width / 2;
        float f = width;
        float f4 = i8;
        float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f4) + f4;
        if (iSqrt > 0) {
            iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
        } else {
            if (!z4) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
        }
        int iMin = Math.min(iRound, 2000);
        Interpolator interpolator = runnableC3414D.f11618l;
        InterpolatorC3437n interpolatorC3437n = f6175s0;
        if (interpolator != interpolatorC3437n) {
            runnableC3414D.f11618l = interpolatorC3437n;
            runnableC3414D.f11617k = new OverScroller(recyclerView.getContext(), interpolatorC3437n);
        }
        recyclerView.setScrollState(2);
        runnableC3414D.f11616j = 0;
        runnableC3414D.f11615i = 0;
        runnableC3414D.f11617k.startScroll(0, 0, i6, i7, iMin);
        runnableC3414D.m5976a();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z4) {
        m3641j(view);
        view.clearAnimation();
        m3641j(view);
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f6222q.getClass();
        if (this.f6180E <= 0 && view2 != null) {
            m3654o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        return this.f6222q.m5996G(this, view, rect, z4, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        ArrayList arrayList = this.f6224s;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C3429f) arrayList.get(i4)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f6229x != 0 || this.f6230y) {
            return;
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m3658s(int i4) {
        getScrollingChildHelper().m3121h(i4);
    }

    @Override // android.view.View
    public final void scrollBy(int i4, int i5) {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f6230y) {
            return;
        }
        boolean zMo3630b = abstractC3443t.mo3630b();
        boolean zMo3631c = this.f6222q.mo3631c();
        if (zMo3630b || zMo3631c) {
            if (!zMo3630b) {
                i4 = 0;
            }
            if (!zMo3631c) {
                i5 = 0;
            }
            m3656q(i4, i5, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (this.f6180E <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f6176A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C3416F c3416f) {
        this.f6208i0 = c3416f;
        AbstractC1583A.m2996a(this, c3416f);
    }

    public void setAdapter(AbstractC3438o abstractC3438o) {
        setLayoutFrozen(false);
        AbstractC3441r abstractC3441r = this.f6187L;
        if (abstractC3441r != null) {
            abstractC3441r.mo5981a();
        }
        AbstractC3443t abstractC3443t = this.f6222q;
        C2515b c2515b = this.f6207i;
        if (abstractC3443t != null) {
            abstractC3443t.m5994E();
            this.f6222q.m5995F(c2515b);
        }
        ((ArrayList) c2515b.f8723c).clear();
        ArrayList arrayList = (ArrayList) c2515b.f8724d;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            throw AbstractC1489d.m2664n(size, arrayList);
        }
        arrayList.clear();
        C3430g c3430g = ((RecyclerView) c2515b.f8726f).f6203e0;
        c3430g.getClass();
        c3430g.f11692c = 0;
        C2488j0 c2488j0 = this.f6211k;
        c2488j0.m4833o((ArrayList) c2488j0.f8628c);
        c2488j0.m4833o((ArrayList) c2488j0.f8629d);
        ArrayList arrayList2 = (ArrayList) c2515b.f8723c;
        RecyclerView recyclerView = (RecyclerView) c2515b.f8726f;
        ArrayList arrayList3 = (ArrayList) c2515b.f8724d;
        arrayList2.clear();
        int size2 = arrayList3.size() - 1;
        if (size2 >= 0) {
            throw AbstractC1489d.m2664n(size2, arrayList3);
        }
        arrayList3.clear();
        C3430g c3430g2 = recyclerView.f6203e0;
        c3430g2.getClass();
        c3430g2.f11692c = 0;
        if (((C3448y) c2515b.f8725e) == null) {
            C3448y c3448y = new C3448y();
            c3448y.f11728a = new SparseArray();
            c3448y.f11729b = 0;
            c2515b.f8725e = c3448y;
        }
        C3448y c3448y2 = (C3448y) c2515b.f8725e;
        if (c3448y2.f11729b == 0) {
            SparseArray sparseArray = c3448y2.f11728a;
            if (sparseArray.size() > 0) {
                ((AbstractC3447x) sparseArray.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f6204f0.f11611b = true;
        this.f6179D = this.f6179D;
        this.f6178C = true;
        int iM4828i = this.f6213l.m4828i();
        for (int i4 = 0; i4 < iM4828i; i4++) {
            m3641j(this.f6213l.m4827h(i4));
        }
        m3652m();
        int size3 = arrayList3.size();
        for (int i5 = 0; i5 < size3; i5++) {
            if (arrayList3.get(i5) != null) {
                throw new ClassCastException();
            }
        }
        int size4 = arrayList3.size() - 1;
        if (size4 >= 0) {
            throw AbstractC1489d.m2664n(size4, arrayList3);
        }
        arrayList3.clear();
        C3430g c3430g3 = recyclerView.f6203e0;
        c3430g3.getClass();
        c3430g3.f11692c = 0;
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC3439p interfaceC3439p) {
        if (interfaceC3439p == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z4) {
        if (z4 != this.f6217n) {
            this.f6186K = null;
            this.f6184I = null;
            this.f6185J = null;
            this.f6183H = null;
        }
        this.f6217n = z4;
        super.setClipToPadding(z4);
        if (this.f6228w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C3440q c3440q) {
        c3440q.getClass();
        this.f6182G = c3440q;
        this.f6186K = null;
        this.f6184I = null;
        this.f6185J = null;
        this.f6183H = null;
    }

    public void setHasFixedSize(boolean z4) {
        this.f6227v = z4;
    }

    public void setItemAnimator(AbstractC3441r abstractC3441r) {
        AbstractC3441r abstractC3441r2 = this.f6187L;
        if (abstractC3441r2 != null) {
            abstractC3441r2.mo5981a();
            this.f6187L.f11713a = null;
        }
        this.f6187L = abstractC3441r;
        if (abstractC3441r != null) {
            abstractC3441r.f11713a = this.f6206h0;
        }
    }

    public void setItemViewCacheSize(int i4) {
        C2515b c2515b = this.f6207i;
        c2515b.f8721a = i4;
        c2515b.m4907d();
    }

    public void setLayoutFrozen(boolean z4) {
        if (z4 != this.f6230y) {
            m3642b("Do not setLayoutFrozen in layout or scroll");
            if (!z4) {
                this.f6230y = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6230y = true;
            this.f6231z = true;
            setScrollState(0);
            RunnableC3414D runnableC3414D = this.f6201c0;
            runnableC3414D.f11621o.removeCallbacks(runnableC3414D);
            runnableC3414D.f11617k.abortAnimation();
        }
    }

    public void setLayoutManager(AbstractC3443t abstractC3443t) {
        if (abstractC3443t == this.f6222q) {
            return;
        }
        setScrollState(0);
        RunnableC3414D runnableC3414D = this.f6201c0;
        runnableC3414D.f11621o.removeCallbacks(runnableC3414D);
        runnableC3414D.f11617k.abortAnimation();
        AbstractC3443t abstractC3443t2 = this.f6222q;
        C2515b c2515b = this.f6207i;
        if (abstractC3443t2 != null) {
            AbstractC3441r abstractC3441r = this.f6187L;
            if (abstractC3441r != null) {
                abstractC3441r.mo5981a();
            }
            this.f6222q.m5994E();
            this.f6222q.m5995F(c2515b);
            ((ArrayList) c2515b.f8723c).clear();
            ArrayList arrayList = (ArrayList) c2515b.f8724d;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                throw AbstractC1489d.m2664n(size, arrayList);
            }
            arrayList.clear();
            C3430g c3430g = ((RecyclerView) c2515b.f8726f).f6203e0;
            c3430g.getClass();
            c3430g.f11692c = 0;
            if (this.f6226u) {
                AbstractC3443t abstractC3443t3 = this.f6222q;
                abstractC3443t3.f11723e = false;
                abstractC3443t3.mo3639z(this);
            }
            this.f6222q.m5998I(null);
            this.f6222q = null;
        } else {
            ((ArrayList) c2515b.f8723c).clear();
            ArrayList arrayList2 = (ArrayList) c2515b.f8724d;
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                throw AbstractC1489d.m2664n(size2, arrayList2);
            }
            arrayList2.clear();
            C3430g c3430g2 = ((RecyclerView) c2515b.f8726f).f6203e0;
            c3430g2.getClass();
            c3430g2.f11692c = 0;
        }
        C2488j0 c2488j0 = this.f6213l;
        C2396o c2396o = (C2396o) c2488j0.f8627b;
        ((C3143y0) c2488j0.f8628c).m5776d();
        ArrayList arrayList3 = (ArrayList) c2488j0.f8629d;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            m3641j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
        }
        RecyclerView recyclerView = (RecyclerView) c2396o.f8324j;
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            m3641j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f6222q = abstractC3443t;
        if (abstractC3443t != null) {
            if (abstractC3443t.f11720b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC3443t + " is already attached to a RecyclerView:" + abstractC3443t.f11720b.m3648h());
            }
            abstractC3443t.m5998I(this);
            if (this.f6226u) {
                this.f6222q.f11723e = true;
            }
        }
        c2515b.m4907d();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        C1613g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f5468d) {
            ViewGroup viewGroup = scrollingChildHelper.f5467c;
            Field field = AbstractC1583A.f5416a;
            AbstractC1624r.m3159z(viewGroup);
        }
        scrollingChildHelper.f5468d = z4;
    }

    public void setOnFlingListener(AbstractC3445v abstractC3445v) {
    }

    @Deprecated
    public void setOnScrollListener(AbstractC3446w abstractC3446w) {
    }

    public void setPreserveFocusAfterLayout(boolean z4) {
        this.f6200b0 = z4;
    }

    public void setRecycledViewPool(C3448y c3448y) {
        C2515b c2515b = this.f6207i;
        C3448y c3448y2 = (C3448y) c2515b.f8725e;
        if (c3448y2 != null) {
            c3448y2.f11729b--;
        }
        c2515b.f8725e = c3448y;
        if (c3448y != null) {
            ((RecyclerView) c2515b.f8726f).getAdapter();
        }
    }

    public void setRecyclerListener(InterfaceC3449z interfaceC3449z) {
    }

    public void setScrollState(int i4) {
        if (i4 == this.f6188M) {
            return;
        }
        this.f6188M = i4;
        if (i4 != 2) {
            RunnableC3414D runnableC3414D = this.f6201c0;
            runnableC3414D.f11621o.removeCallbacks(runnableC3414D);
            runnableC3414D.f11617k.abortAnimation();
        }
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            abstractC3443t.mo3659D(i4);
        }
        ArrayList arrayList = this.f6205g0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC3446w) this.f6205g0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i4) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i4 != 0) {
            if (i4 == 1) {
                this.f6195T = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i4 + "; using default value");
        }
        this.f6195T = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC3413C abstractC3413C) {
        this.f6207i.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return getScrollingChildHelper().m3120g(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m3121h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC3443t abstractC3443t = this.f6222q;
        if (abstractC3443t != null) {
            return abstractC3443t.mo3616n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m3648h());
    }
}
