package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p013C2.RunnableC0136w;
import p113a1.AbstractC1583A;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;
import p153j.C2309d;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;
import p158k0.C2396o;
import p162l.AbstractC2506s0;
import p162l.C2458O;
import p162l.C2475d;
import p162l.C2481g;
import p162l.C2488j0;
import p162l.C2492l0;
import p162l.C2494m0;
import p162l.C2495n;
import p162l.C2497o;
import p162l.C2498o0;
import p162l.C2500p0;
import p162l.C2505s;
import p162l.InterfaceC2496n0;
import p162l.InterfaceC2509v;
import p162l.ViewOnClickListenerC2490k0;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public int f5693A;

    /* JADX INFO: renamed from: B */
    public C2458O f5694B;

    /* JADX INFO: renamed from: C */
    public int f5695C;

    /* JADX INFO: renamed from: D */
    public int f5696D;

    /* JADX INFO: renamed from: E */
    public final int f5697E;

    /* JADX INFO: renamed from: F */
    public CharSequence f5698F;

    /* JADX INFO: renamed from: G */
    public CharSequence f5699G;

    /* JADX INFO: renamed from: H */
    public ColorStateList f5700H;

    /* JADX INFO: renamed from: I */
    public ColorStateList f5701I;

    /* JADX INFO: renamed from: J */
    public boolean f5702J;

    /* JADX INFO: renamed from: K */
    public boolean f5703K;

    /* JADX INFO: renamed from: L */
    public final ArrayList f5704L;

    /* JADX INFO: renamed from: M */
    public final ArrayList f5705M;

    /* JADX INFO: renamed from: N */
    public final int[] f5706N;

    /* JADX INFO: renamed from: O */
    public final C2396o f5707O;

    /* JADX INFO: renamed from: P */
    public C2500p0 f5708P;

    /* JADX INFO: renamed from: Q */
    public C2492l0 f5709Q;

    /* JADX INFO: renamed from: R */
    public boolean f5710R;

    /* JADX INFO: renamed from: S */
    public final RunnableC0136w f5711S;

    /* JADX INFO: renamed from: i */
    public ActionMenuView f5712i;

    /* JADX INFO: renamed from: j */
    public C2505s f5713j;

    /* JADX INFO: renamed from: k */
    public C2505s f5714k;

    /* JADX INFO: renamed from: l */
    public C2495n f5715l;

    /* JADX INFO: renamed from: m */
    public C2497o f5716m;

    /* JADX INFO: renamed from: n */
    public final Drawable f5717n;

    /* JADX INFO: renamed from: o */
    public final CharSequence f5718o;

    /* JADX INFO: renamed from: p */
    public C2495n f5719p;

    /* JADX INFO: renamed from: q */
    public View f5720q;

    /* JADX INFO: renamed from: r */
    public Context f5721r;

    /* JADX INFO: renamed from: s */
    public int f5722s;

    /* JADX INFO: renamed from: t */
    public int f5723t;

    /* JADX INFO: renamed from: u */
    public int f5724u;

    /* JADX INFO: renamed from: v */
    public final int f5725v;

    /* JADX INFO: renamed from: w */
    public final int f5726w;

    /* JADX INFO: renamed from: x */
    public int f5727x;

    /* JADX INFO: renamed from: y */
    public int f5728y;

    /* JADX INFO: renamed from: z */
    public int f5729z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f5697E = 8388627;
        this.f5704L = new ArrayList();
        this.f5705M = new ArrayList();
        this.f5706N = new int[2];
        this.f5707O = new C2396o(3, this);
        this.f5711S = new RunnableC0136w(14, this);
        C2488j0 c2488j0M4819k = C2488j0.m4819k(getContext(), attributeSet, AbstractC2126a.f7380t, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        this.f5723t = typedArray.getResourceId(28, 0);
        this.f5724u = typedArray.getResourceId(19, 0);
        this.f5697E = typedArray.getInteger(0, 8388627);
        this.f5725v = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f5693A = dimensionPixelOffset;
        this.f5729z = dimensionPixelOffset;
        this.f5728y = dimensionPixelOffset;
        this.f5727x = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f5727x = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f5728y = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f5729z = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f5693A = dimensionPixelOffset5;
        }
        this.f5726w = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m3258d();
        C2458O c2458o = this.f5694B;
        c2458o.f8541h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c2458o.f8538e = dimensionPixelSize;
            c2458o.f8534a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c2458o.f8539f = dimensionPixelSize2;
            c2458o.f8535b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c2458o.m4807a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f5695C = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f5696D = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f5717n = c2488j0M4819k.m4825f(4);
        this.f5718o = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f5721r = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM4825f = c2488j0M4819k.m4825f(16);
        if (drawableM4825f != null) {
            setNavigationIcon(drawableM4825f);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM4825f2 = c2488j0M4819k.m4825f(11);
        if (drawableM4825f2 != null) {
            setLogo(drawableM4825f2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c2488j0M4819k.m4823d(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c2488j0M4819k.m4823d(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        c2488j0M4819k.m4832n();
    }

    /* JADX INFO: renamed from: g */
    public static C2494m0 m3251g() {
        C2494m0 c2494m0 = new C2494m0(-2, -2);
        c2494m0.f8648b = 0;
        c2494m0.f8647a = 8388627;
        return c2494m0;
    }

    private MenuInflater getMenuInflater() {
        return new C2309d(getContext());
    }

    /* JADX INFO: renamed from: h */
    public static C2494m0 m3252h(ViewGroup.LayoutParams layoutParams) {
        boolean z4 = layoutParams instanceof C2494m0;
        if (z4) {
            C2494m0 c2494m0 = (C2494m0) layoutParams;
            C2494m0 c2494m1 = new C2494m0(c2494m0);
            c2494m1.f8648b = 0;
            c2494m1.f8648b = c2494m0.f8648b;
            return c2494m1;
        }
        if (z4) {
            C2494m0 c2494m2 = new C2494m0((C2494m0) layoutParams);
            c2494m2.f8648b = 0;
            return c2494m2;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C2494m0 c2494m3 = new C2494m0(layoutParams);
            c2494m3.f8648b = 0;
            return c2494m3;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C2494m0 c2494m4 = new C2494m0(marginLayoutParams);
        c2494m4.f8648b = 0;
        ((ViewGroup.MarginLayoutParams) c2494m4).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c2494m4).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c2494m4).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c2494m4).bottomMargin = marginLayoutParams.bottomMargin;
        return c2494m4;
    }

    /* JADX INFO: renamed from: j */
    public static int m3253j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: k */
    public static int m3254k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: a */
    public final void m3255a(int i4, ArrayList arrayList) {
        Field field = AbstractC1583A.f5416a;
        boolean z4 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, getLayoutDirection());
        arrayList.clear();
        if (!z4) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                C2494m0 c2494m0 = (C2494m0) childAt.getLayoutParams();
                if (c2494m0.f8648b == 0 && m3267q(childAt)) {
                    int i6 = c2494m0.f8647a;
                    Field field2 = AbstractC1583A.f5416a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            C2494m0 c2494m1 = (C2494m0) childAt2.getLayoutParams();
            if (c2494m1.f8648b == 0 && m3267q(childAt2)) {
                int i8 = c2494m1.f8647a;
                Field field3 = AbstractC1583A.f5416a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i8, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3256b(View view, boolean z4) {
        C2494m0 c2494m0M3252h;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c2494m0M3252h = m3251g();
        } else {
            c2494m0M3252h = !checkLayoutParams(layoutParams) ? m3252h(layoutParams) : (C2494m0) layoutParams;
        }
        c2494m0M3252h.f8648b = 1;
        if (!z4 || this.f5720q == null) {
            addView(view, c2494m0M3252h);
        } else {
            view.setLayoutParams(c2494m0M3252h);
            this.f5705M.add(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3257c() {
        if (this.f5719p == null) {
            C2495n c2495n = new C2495n(getContext());
            this.f5719p = c2495n;
            c2495n.setImageDrawable(this.f5717n);
            this.f5719p.setContentDescription(this.f5718o);
            C2494m0 c2494m0M3251g = m3251g();
            c2494m0M3251g.f8647a = (this.f5725v & 112) | 8388611;
            c2494m0M3251g.f8648b = 2;
            this.f5719p.setLayoutParams(c2494m0M3251g);
            this.f5719p.setOnClickListener(new ViewOnClickListenerC2490k0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C2494m0);
    }

    /* JADX INFO: renamed from: d */
    public final void m3258d() {
        if (this.f5694B == null) {
            C2458O c2458o = new C2458O();
            c2458o.f8534a = 0;
            c2458o.f8535b = 0;
            c2458o.f8536c = Integer.MIN_VALUE;
            c2458o.f8537d = Integer.MIN_VALUE;
            c2458o.f8538e = 0;
            c2458o.f8539f = 0;
            c2458o.f8540g = false;
            c2458o.f8541h = false;
            this.f5694B = c2458o;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3259e() {
        if (this.f5712i == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f5712i = actionMenuView;
            actionMenuView.setPopupTheme(this.f5722s);
            this.f5712i.setOnMenuItemClickListener(this.f5707O);
            this.f5712i.getClass();
            C2494m0 c2494m0M3251g = m3251g();
            c2494m0M3251g.f8647a = (this.f5725v & 112) | 8388613;
            this.f5712i.setLayoutParams(c2494m0M3251g);
            m3256b(this.f5712i, false);
        }
        ActionMenuView actionMenuView2 = this.f5712i;
        if (actionMenuView2.f5595x == null) {
            MenuC2371i menuC2371i = (MenuC2371i) actionMenuView2.getMenu();
            if (this.f5709Q == null) {
                this.f5709Q = new C2492l0(this);
            }
            this.f5712i.setExpandedActionViewsExclusive(true);
            menuC2371i.m4667b(this.f5709Q, this.f5721r);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3260f() {
        if (this.f5715l == null) {
            this.f5715l = new C2495n(getContext());
            C2494m0 c2494m0M3251g = m3251g();
            c2494m0M3251g.f8647a = (this.f5725v & 112) | 8388611;
            this.f5715l.setLayoutParams(c2494m0M3251g);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m3251g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m3252h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C2495n c2495n = this.f5719p;
        if (c2495n != null) {
            return c2495n.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C2495n c2495n = this.f5719p;
        if (c2495n != null) {
            return c2495n.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C2458O c2458o = this.f5694B;
        if (c2458o != null) {
            return c2458o.f8540g ? c2458o.f8534a : c2458o.f8535b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f5696D;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C2458O c2458o = this.f5694B;
        if (c2458o != null) {
            return c2458o.f8534a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C2458O c2458o = this.f5694B;
        if (c2458o != null) {
            return c2458o.f8535b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C2458O c2458o = this.f5694B;
        if (c2458o != null) {
            return c2458o.f8540g ? c2458o.f8535b : c2458o.f8534a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f5695C;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC2371i menuC2371i;
        ActionMenuView actionMenuView = this.f5712i;
        return (actionMenuView == null || (menuC2371i = actionMenuView.f5595x) == null || !menuC2371i.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f5696D, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = AbstractC1583A.f5416a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = AbstractC1583A.f5416a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f5695C, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C2497o c2497o = this.f5716m;
        if (c2497o != null) {
            return c2497o.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C2497o c2497o = this.f5716m;
        if (c2497o != null) {
            return c2497o.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m3259e();
        return this.f5712i.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        C2495n c2495n = this.f5715l;
        if (c2495n != null) {
            return c2495n.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C2495n c2495n = this.f5715l;
        if (c2495n != null) {
            return c2495n.getDrawable();
        }
        return null;
    }

    public C2481g getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        m3259e();
        return this.f5712i.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f5721r;
    }

    public int getPopupTheme() {
        return this.f5722s;
    }

    public CharSequence getSubtitle() {
        return this.f5699G;
    }

    public final TextView getSubtitleTextView() {
        return this.f5714k;
    }

    public CharSequence getTitle() {
        return this.f5698F;
    }

    public int getTitleMarginBottom() {
        return this.f5693A;
    }

    public int getTitleMarginEnd() {
        return this.f5728y;
    }

    public int getTitleMarginStart() {
        return this.f5727x;
    }

    public int getTitleMarginTop() {
        return this.f5729z;
    }

    public final TextView getTitleTextView() {
        return this.f5713j;
    }

    public InterfaceC2509v getWrapper() {
        Drawable drawable;
        if (this.f5708P == null) {
            C2500p0 c2500p0 = new C2500p0();
            c2500p0.f8666l = 0;
            c2500p0.f8655a = this;
            c2500p0.f8662h = getTitle();
            c2500p0.f8663i = getSubtitle();
            c2500p0.f8661g = c2500p0.f8662h != null;
            c2500p0.f8660f = getNavigationIcon();
            C2488j0 c2488j0M4819k = C2488j0.m4819k(getContext(), null, AbstractC2126a.f7361a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
            c2500p0.f8667m = c2488j0M4819k.m4825f(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                c2500p0.f8661g = true;
                c2500p0.f8662h = text;
                if ((c2500p0.f8656b & 8) != 0) {
                    c2500p0.f8655a.setTitle(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                c2500p0.f8663i = text2;
                if ((c2500p0.f8656b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableM4825f = c2488j0M4819k.m4825f(20);
            if (drawableM4825f != null) {
                c2500p0.f8659e = drawableM4825f;
                c2500p0.m4846c();
            }
            Drawable drawableM4825f2 = c2488j0M4819k.m4825f(17);
            if (drawableM4825f2 != null) {
                c2500p0.f8658d = drawableM4825f2;
                c2500p0.m4846c();
            }
            if (c2500p0.f8660f == null && (drawable = c2500p0.f8667m) != null) {
                c2500p0.f8660f = drawable;
                Toolbar toolbar = c2500p0.f8655a;
                if ((c2500p0.f8656b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            c2500p0.m4844a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = c2500p0.f8657c;
                if (view != null && (c2500p0.f8656b & 16) != 0) {
                    removeView(view);
                }
                c2500p0.f8657c = viewInflate;
                if (viewInflate != null && (c2500p0.f8656b & 16) != 0) {
                    addView(viewInflate);
                }
                c2500p0.m4844a(c2500p0.f8656b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                m3258d();
                this.f5694B.m4807a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f5723t = resourceId2;
                C2505s c2505s = this.f5713j;
                if (c2505s != null) {
                    c2505s.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f5724u = resourceId3;
                C2505s c2505s2 = this.f5714k;
                if (c2505s2 != null) {
                    c2505s2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c2488j0M4819k.m4832n();
            if (R.string.abc_action_bar_up_description != c2500p0.f8666l) {
                c2500p0.f8666l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = c2500p0.f8666l;
                    c2500p0.f8664j = i4 != 0 ? getContext().getString(i4) : null;
                    c2500p0.m4845b();
                }
            }
            c2500p0.f8664j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC2490k0(c2500p0));
            this.f5708P = c2500p0;
        }
        return this.f5708P;
    }

    /* JADX INFO: renamed from: i */
    public final int m3261i(View view, int i4) {
        C2494m0 c2494m0 = (C2494m0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int i6 = c2494m0.f8647a & 112;
        if (i6 != 16 && i6 != 48 && i6 != 80) {
            i6 = this.f5697E & 112;
        }
        if (i6 == 48) {
            return getPaddingTop() - i5;
        }
        if (i6 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c2494m0).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) c2494m0).topMargin;
        if (iMax < i7) {
            iMax = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) c2494m0).bottomMargin;
            if (i8 < i9) {
                iMax = Math.max(0, iMax - (i9 - i8));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3262l(View view) {
        return view.getParent() == this || this.f5705M.contains(view);
    }

    /* JADX INFO: renamed from: m */
    public final int m3263m(View view, int i4, int i5, int[] iArr) {
        C2494m0 c2494m0 = (C2494m0) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) c2494m0).leftMargin - iArr[0];
        int iMax = Math.max(0, i6) + i4;
        iArr[0] = Math.max(0, -i6);
        int iM3261i = m3261i(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM3261i, iMax + measuredWidth, view.getMeasuredHeight() + iM3261i);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c2494m0).rightMargin + iMax;
    }

    /* JADX INFO: renamed from: n */
    public final int m3264n(View view, int i4, int i5, int[] iArr) {
        C2494m0 c2494m0 = (C2494m0) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) c2494m0).rightMargin - iArr[1];
        int iMax = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int iM3261i = m3261i(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM3261i, iMax, view.getMeasuredHeight() + iM3261i);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c2494m0).leftMargin);
    }

    /* JADX INFO: renamed from: o */
    public final int m3265o(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i9) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + iMax + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f5711S);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5703K = false;
        }
        if (!this.f5703K) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f5703K = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5703K = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iM3263m;
        int iM3264n;
        int iMax;
        int iMin;
        boolean zM3267q;
        boolean zM3267q2;
        int measuredHeight;
        C2505s c2505s;
        C2505s c2505s2;
        C2494m0 c2494m0;
        C2494m0 c2494m1;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int paddingTop;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iMax2;
        int i17;
        int i18;
        int i19;
        int i20;
        ArrayList arrayList;
        int size;
        int iM3263m2;
        int i21;
        int size2;
        int i22;
        int i23;
        int size3;
        int i24;
        int i25;
        int measuredWidth;
        int i26;
        int i27;
        int i28;
        int size4;
        Field field = AbstractC1583A.f5416a;
        boolean z6 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.f5706N;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i7 - i5) : 0;
        if (m3267q(this.f5715l)) {
            if (z6) {
                iM3264n = m3264n(this.f5715l, i29, iMin2, iArr);
                iM3263m = paddingLeft;
            } else {
                iM3263m = m3263m(this.f5715l, paddingLeft, iMin2, iArr);
            }
            if (m3267q(this.f5719p)) {
                if (z6) {
                    iM3264n = m3264n(this.f5719p, iM3264n, iMin2, iArr);
                } else {
                    iM3263m = m3263m(this.f5719p, iM3263m, iMin2, iArr);
                }
            }
            if (m3267q(this.f5712i)) {
                if (z6) {
                    iM3263m = m3263m(this.f5712i, iM3263m, iMin2, iArr);
                } else {
                    iM3264n = m3264n(this.f5712i, iM3264n, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM3263m);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - iM3264n));
            iMax = Math.max(iM3263m, currentContentInsetLeft);
            iMin = Math.min(iM3264n, i29 - currentContentInsetRight);
            if (m3267q(this.f5720q)) {
                if (z6) {
                    iMin = m3264n(this.f5720q, iMin, iMin2, iArr);
                } else {
                    iMax = m3263m(this.f5720q, iMax, iMin2, iArr);
                }
            }
            if (m3267q(this.f5716m)) {
                if (z6) {
                    iMin = m3264n(this.f5716m, iMin, iMin2, iArr);
                } else {
                    iMax = m3263m(this.f5716m, iMax, iMin2, iArr);
                }
            }
            zM3267q = m3267q(this.f5713j);
            zM3267q2 = m3267q(this.f5714k);
            if (zM3267q) {
                C2494m0 c2494m2 = (C2494m0) this.f5713j.getLayoutParams();
                measuredHeight = this.f5713j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2494m2).topMargin + ((ViewGroup.MarginLayoutParams) c2494m2).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM3267q2) {
                C2494m0 c2494m3 = (C2494m0) this.f5714k.getLayoutParams();
                measuredHeight = this.f5714k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2494m3).topMargin + ((ViewGroup.MarginLayoutParams) c2494m3).bottomMargin + measuredHeight;
            }
            if (zM3267q || zM3267q2) {
                if (zM3267q) {
                    c2505s = this.f5713j;
                } else {
                    c2505s = this.f5714k;
                }
                if (zM3267q2) {
                    c2505s2 = this.f5714k;
                } else {
                    c2505s2 = this.f5713j;
                }
                c2494m0 = (C2494m0) c2505s.getLayoutParams();
                c2494m1 = (C2494m0) c2505s2.getLayoutParams();
                i8 = measuredHeight;
                z5 = (!zM3267q && this.f5713j.getMeasuredWidth() > 0) || (zM3267q2 && this.f5714k.getMeasuredWidth() > 0);
                i9 = this.f5697E & 112;
                i10 = iMax;
                if (i9 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
                } else if (i9 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                    i17 = ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
                    if (iMax2 < i17) {
                        iMax2 = i17;
                    } else {
                        i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                        i19 = ((ViewGroup.MarginLayoutParams) c2494m0).bottomMargin;
                        i20 = this.f5693A;
                        if (i18 < i19 + i20) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin + i20) - i18));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin) - this.f5693A) - i8;
                }
                if (z6) {
                    if (z5) {
                        i14 = this.f5727x;
                    } else {
                        i14 = 0;
                    }
                    int i30 = i14 - iArr[1];
                    iMin -= Math.max(0, i30);
                    iArr[1] = Math.max(0, -i30);
                    if (zM3267q) {
                        C2494m0 c2494m4 = (C2494m0) this.f5713j.getLayoutParams();
                        int measuredWidth2 = iMin - this.f5713j.getMeasuredWidth();
                        int measuredHeight2 = this.f5713j.getMeasuredHeight() + paddingTop;
                        this.f5713j.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i15 = measuredWidth2 - this.f5728y;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c2494m4).bottomMargin;
                    } else {
                        i15 = iMin;
                    }
                    if (zM3267q2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                        this.f5714k.layout(iMin - this.f5714k.getMeasuredWidth(), i31, iMin, this.f5714k.getMeasuredHeight() + i31);
                        i16 = iMin - this.f5728y;
                    } else {
                        i16 = iMin;
                    }
                    if (z5) {
                        iMin = Math.min(i15, i16);
                    }
                    iMax = i10;
                } else {
                    if (z5) {
                        i11 = this.f5727x;
                    } else {
                        i11 = 0;
                    }
                    int i32 = i11 - iArr[0];
                    iMax = Math.max(0, i32) + i10;
                    iArr[0] = Math.max(0, -i32);
                    if (zM3267q) {
                        C2494m0 c2494m5 = (C2494m0) this.f5713j.getLayoutParams();
                        int measuredWidth3 = this.f5713j.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f5713j.getMeasuredHeight() + paddingTop;
                        this.f5713j.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i12 = measuredWidth3 + this.f5728y;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c2494m5).bottomMargin;
                    } else {
                        i12 = iMax;
                    }
                    if (zM3267q2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f5714k.getMeasuredWidth() + iMax;
                        this.f5714k.layout(iMax, i33, measuredWidth4, this.f5714k.getMeasuredHeight() + i33);
                        i13 = measuredWidth4 + this.f5728y;
                    } else {
                        i13 = iMax;
                    }
                    if (z5) {
                        iMax = Math.max(i12, i13);
                    }
                }
            }
            arrayList = this.f5704L;
            m3255a(3, arrayList);
            size = arrayList.size();
            iM3263m2 = iMax;
            for (i21 = 0; i21 < size; i21++) {
                iM3263m2 = m3263m((View) arrayList.get(i21), iM3263m2, iMin2, iArr);
            }
            m3255a(5, arrayList);
            size2 = arrayList.size();
            for (i22 = 0; i22 < size2; i22++) {
                iMin = m3264n((View) arrayList.get(i22), iMin, iMin2, iArr);
            }
            m3255a(1, arrayList);
            int i34 = iArr[0];
            i23 = iArr[1];
            size3 = arrayList.size();
            i24 = i34;
            i25 = 0;
            measuredWidth = 0;
            while (i25 < size3) {
                View view = (View) arrayList.get(i25);
                C2494m0 c2494m6 = (C2494m0) view.getLayoutParams();
                int i35 = i23;
                int i36 = ((ViewGroup.MarginLayoutParams) c2494m6).leftMargin - i24;
                int i37 = ((ViewGroup.MarginLayoutParams) c2494m6).rightMargin - i35;
                int iMax3 = Math.max(0, i36);
                int iMax4 = Math.max(0, i37);
                int iMax5 = Math.max(0, -i36);
                int iMax6 = Math.max(0, -i37);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i25++;
                i24 = iMax5;
                i23 = iMax6;
            }
            i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i28 = measuredWidth + i27;
            if (i27 >= iM3263m2) {
                if (i28 > iMin) {
                    iM3263m2 = i27 - (i28 - iMin);
                } else {
                    iM3263m2 = i27;
                }
            }
            size4 = arrayList.size();
            for (i26 = 0; i26 < size4; i26++) {
                iM3263m2 = m3263m((View) arrayList.get(i26), iM3263m2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iM3263m = paddingLeft;
        iM3264n = i29;
        if (m3267q(this.f5719p)) {
            if (z6) {
                iM3264n = m3264n(this.f5719p, iM3264n, iMin2, iArr);
            } else {
                iM3263m = m3263m(this.f5719p, iM3263m, iMin2, iArr);
            }
        }
        if (m3267q(this.f5712i)) {
            if (z6) {
                iM3263m = m3263m(this.f5712i, iM3263m, iMin2, iArr);
            } else {
                iM3264n = m3264n(this.f5712i, iM3264n, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM3263m);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - iM3264n));
        iMax = Math.max(iM3263m, currentContentInsetLeft2);
        iMin = Math.min(iM3264n, i29 - currentContentInsetRight2);
        if (m3267q(this.f5720q)) {
            if (z6) {
                iMin = m3264n(this.f5720q, iMin, iMin2, iArr);
            } else {
                iMax = m3263m(this.f5720q, iMax, iMin2, iArr);
            }
        }
        if (m3267q(this.f5716m)) {
            if (z6) {
                iMin = m3264n(this.f5716m, iMin, iMin2, iArr);
            } else {
                iMax = m3263m(this.f5716m, iMax, iMin2, iArr);
            }
        }
        zM3267q = m3267q(this.f5713j);
        zM3267q2 = m3267q(this.f5714k);
        if (zM3267q) {
            C2494m0 c2494m7 = (C2494m0) this.f5713j.getLayoutParams();
            measuredHeight = this.f5713j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2494m7).topMargin + ((ViewGroup.MarginLayoutParams) c2494m7).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM3267q2) {
            C2494m0 c2494m8 = (C2494m0) this.f5714k.getLayoutParams();
            measuredHeight = this.f5714k.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2494m8).topMargin + ((ViewGroup.MarginLayoutParams) c2494m8).bottomMargin + measuredHeight;
        }
        if (zM3267q) {
            if (zM3267q) {
                c2505s = this.f5713j;
            } else {
                c2505s = this.f5714k;
            }
            if (zM3267q2) {
                c2505s2 = this.f5714k;
            } else {
                c2505s2 = this.f5713j;
            }
            c2494m0 = (C2494m0) c2505s.getLayoutParams();
            c2494m1 = (C2494m0) c2505s2.getLayoutParams();
            i8 = measuredHeight;
            if (zM3267q) {
            }
            i9 = this.f5697E & 112;
            i10 = iMax;
            if (i9 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
            } else if (i9 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
                if (iMax2 < i17) {
                    iMax2 = i17;
                } else {
                    i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) c2494m0).bottomMargin;
                    i20 = this.f5693A;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin) - this.f5693A) - i8;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f5727x;
                } else {
                    i14 = 0;
                }
                int i38 = i14 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zM3267q) {
                    C2494m0 c2494m9 = (C2494m0) this.f5713j.getLayoutParams();
                    int measuredWidth5 = iMin - this.f5713j.getMeasuredWidth();
                    int measuredHeight4 = this.f5713j.getMeasuredHeight() + paddingTop;
                    this.f5713j.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i15 = measuredWidth5 - this.f5728y;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c2494m9).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zM3267q2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                    this.f5714k.layout(iMin - this.f5714k.getMeasuredWidth(), i39, iMin, this.f5714k.getMeasuredHeight() + i39);
                    i16 = iMin - this.f5728y;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = i10;
            } else {
                if (z5) {
                    i11 = this.f5727x;
                } else {
                    i11 = 0;
                }
                int i310 = i11 - iArr[0];
                iMax = Math.max(0, i310) + i10;
                iArr[0] = Math.max(0, -i310);
                if (zM3267q) {
                    C2494m0 c2494m10 = (C2494m0) this.f5713j.getLayoutParams();
                    int measuredWidth6 = this.f5713j.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f5713j.getMeasuredHeight() + paddingTop;
                    this.f5713j.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i12 = measuredWidth6 + this.f5728y;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c2494m10).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zM3267q2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f5714k.getMeasuredWidth() + iMax;
                    this.f5714k.layout(iMax, i311, measuredWidth7, this.f5714k.getMeasuredHeight() + i311);
                    i13 = measuredWidth7 + this.f5728y;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        } else {
            if (zM3267q) {
                c2505s = this.f5713j;
            } else {
                c2505s = this.f5714k;
            }
            if (zM3267q2) {
                c2505s2 = this.f5714k;
            } else {
                c2505s2 = this.f5713j;
            }
            c2494m0 = (C2494m0) c2505s.getLayoutParams();
            c2494m1 = (C2494m0) c2505s2.getLayoutParams();
            i8 = measuredHeight;
            if (zM3267q) {
            }
            i9 = this.f5697E & 112;
            i10 = iMax;
            if (i9 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
            } else if (i9 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) c2494m0).topMargin + this.f5729z;
                if (iMax2 < i17) {
                    iMax2 = i17;
                } else {
                    i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) c2494m0).bottomMargin;
                    i20 = this.f5693A;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c2494m1).bottomMargin) - this.f5693A) - i8;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f5727x;
                } else {
                    i14 = 0;
                }
                int i312 = i14 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zM3267q) {
                    C2494m0 c2494m11 = (C2494m0) this.f5713j.getLayoutParams();
                    int measuredWidth8 = iMin - this.f5713j.getMeasuredWidth();
                    int measuredHeight6 = this.f5713j.getMeasuredHeight() + paddingTop;
                    this.f5713j.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i15 = measuredWidth8 - this.f5728y;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c2494m11).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zM3267q2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                    this.f5714k.layout(iMin - this.f5714k.getMeasuredWidth(), i313, iMin, this.f5714k.getMeasuredHeight() + i313);
                    i16 = iMin - this.f5728y;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = i10;
            } else {
                if (z5) {
                    i11 = this.f5727x;
                } else {
                    i11 = 0;
                }
                int i314 = i11 - iArr[0];
                iMax = Math.max(0, i314) + i10;
                iArr[0] = Math.max(0, -i314);
                if (zM3267q) {
                    C2494m0 c2494m12 = (C2494m0) this.f5713j.getLayoutParams();
                    int measuredWidth9 = this.f5713j.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f5713j.getMeasuredHeight() + paddingTop;
                    this.f5713j.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i12 = measuredWidth9 + this.f5728y;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c2494m12).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zM3267q2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C2494m0) this.f5714k.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f5714k.getMeasuredWidth() + iMax;
                    this.f5714k.layout(iMax, i315, measuredWidth10, this.f5714k.getMeasuredHeight() + i315);
                    i13 = measuredWidth10 + this.f5728y;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        }
        arrayList = this.f5704L;
        m3255a(3, arrayList);
        size = arrayList.size();
        iM3263m2 = iMax;
        while (i21 < size) {
            iM3263m2 = m3263m((View) arrayList.get(i21), iM3263m2, iMin2, iArr);
        }
        m3255a(5, arrayList);
        size2 = arrayList.size();
        while (i22 < size2) {
            iMin = m3264n((View) arrayList.get(i22), iMin, iMin2, iArr);
        }
        m3255a(1, arrayList);
        int i316 = iArr[0];
        i23 = iArr[1];
        size3 = arrayList.size();
        i24 = i316;
        i25 = 0;
        measuredWidth = 0;
        while (i25 < size3) {
            View view2 = (View) arrayList.get(i25);
            C2494m0 c2494m13 = (C2494m0) view2.getLayoutParams();
            int i317 = i23;
            int i318 = ((ViewGroup.MarginLayoutParams) c2494m13).leftMargin - i24;
            int i319 = ((ViewGroup.MarginLayoutParams) c2494m13).rightMargin - i317;
            int iMax7 = Math.max(0, i318);
            int iMax8 = Math.max(0, i319);
            int iMax9 = Math.max(0, -i318);
            int iMax10 = Math.max(0, -i319);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i25++;
            i24 = iMax9;
            i23 = iMax10;
        }
        i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i28 = measuredWidth + i27;
        if (i27 >= iM3263m2) {
            if (i28 > iMin) {
                iM3263m2 = i27 - (i28 - iMin);
            } else {
                iM3263m2 = i27;
            }
        }
        size4 = arrayList.size();
        while (i26 < size4) {
            iM3263m2 = m3263m((View) arrayList.get(i26), iM3263m2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int iM3253j;
        int iMax;
        int iCombineMeasuredStates;
        int iM3253j2;
        int iM3254k;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zM4855a = AbstractC2506s0.m4855a(this);
        int i6 = !zM4855a ? 1 : 0;
        int i7 = 0;
        if (m3267q(this.f5715l)) {
            m3266p(this.f5715l, i4, 0, i5, this.f5726w);
            iM3253j = m3253j(this.f5715l) + this.f5715l.getMeasuredWidth();
            iMax = Math.max(0, m3254k(this.f5715l) + this.f5715l.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f5715l.getMeasuredState());
        } else {
            iM3253j = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m3267q(this.f5719p)) {
            m3266p(this.f5719p, i4, 0, i5, this.f5726w);
            iM3253j = m3253j(this.f5719p) + this.f5719p.getMeasuredWidth();
            iMax = Math.max(iMax, m3254k(this.f5719p) + this.f5719p.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5719p.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM3253j);
        int iMax4 = Math.max(0, currentContentInsetStart - iM3253j);
        int[] iArr = this.f5706N;
        iArr[zM4855a ? 1 : 0] = iMax4;
        if (m3267q(this.f5712i)) {
            m3266p(this.f5712i, i4, iMax3, i5, this.f5726w);
            iM3253j2 = m3253j(this.f5712i) + this.f5712i.getMeasuredWidth();
            iMax = Math.max(iMax, m3254k(this.f5712i) + this.f5712i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5712i.getMeasuredState());
        } else {
            iM3253j2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM3253j2);
        iArr[i6] = Math.max(0, currentContentInsetEnd - iM3253j2);
        if (m3267q(this.f5720q)) {
            iMax5 += m3265o(this.f5720q, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, m3254k(this.f5720q) + this.f5720q.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5720q.getMeasuredState());
        }
        if (m3267q(this.f5716m)) {
            iMax5 += m3265o(this.f5716m, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, m3254k(this.f5716m) + this.f5716m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5716m.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((C2494m0) childAt.getLayoutParams()).f8648b == 0 && m3267q(childAt)) {
                iMax5 += m3265o(childAt, i4, iMax5, i5, 0, iArr);
                int iMax6 = Math.max(iMax, m3254k(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i9 = iMax5;
        int i10 = this.f5729z + this.f5693A;
        int i11 = this.f5727x + this.f5728y;
        if (m3267q(this.f5713j)) {
            m3265o(this.f5713j, i4, i9 + i11, i5, i10, iArr);
            int iM3253j3 = m3253j(this.f5713j) + this.f5713j.getMeasuredWidth();
            iM3254k = m3254k(this.f5713j) + this.f5713j.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f5713j.getMeasuredState());
            iMax2 = iM3253j3;
        } else {
            iM3254k = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m3267q(this.f5714k)) {
            iMax2 = Math.max(iMax2, m3265o(this.f5714k, i4, i9 + i11, i5, i10 + iM3254k, iArr));
            iM3254k += m3254k(this.f5714k) + this.f5714k.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f5714k.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iM3254k);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i9 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16);
        if (!this.f5710R) {
            i7 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (m3267q(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i7 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C2498o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2498o0 c2498o0 = (C2498o0) parcelable;
        super.onRestoreInstanceState(c2498o0.f7399i);
        ActionMenuView actionMenuView = this.f5712i;
        MenuC2371i menuC2371i = actionMenuView != null ? actionMenuView.f5595x : null;
        int i4 = c2498o0.f8653k;
        if (i4 != 0 && this.f5709Q != null && menuC2371i != null && (menuItemFindItem = menuC2371i.findItem(i4)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c2498o0.f8654l) {
            RunnableC0136w runnableC0136w = this.f5711S;
            removeCallbacks(runnableC0136w);
            post(runnableC0136w);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        m3258d();
        C2458O c2458o = this.f5694B;
        boolean z4 = i4 == 1;
        if (z4 == c2458o.f8540g) {
            return;
        }
        c2458o.f8540g = z4;
        if (!c2458o.f8541h) {
            c2458o.f8534a = c2458o.f8538e;
            c2458o.f8535b = c2458o.f8539f;
            return;
        }
        if (z4) {
            int i5 = c2458o.f8537d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = c2458o.f8538e;
            }
            c2458o.f8534a = i5;
            int i6 = c2458o.f8536c;
            if (i6 == Integer.MIN_VALUE) {
                i6 = c2458o.f8539f;
            }
            c2458o.f8535b = i6;
            return;
        }
        int i7 = c2458o.f8536c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = c2458o.f8538e;
        }
        c2458o.f8534a = i7;
        int i8 = c2458o.f8537d;
        if (i8 == Integer.MIN_VALUE) {
            i8 = c2458o.f8539f;
        }
        c2458o.f8535b = i8;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2481g c2481g;
        C2475d c2475d;
        MenuItemC2372j menuItemC2372j;
        C2498o0 c2498o0 = new C2498o0(super.onSaveInstanceState());
        C2492l0 c2492l0 = this.f5709Q;
        if (c2492l0 != null && (menuItemC2372j = c2492l0.f8642j) != null) {
            c2498o0.f8653k = menuItemC2372j.f8217a;
        }
        ActionMenuView actionMenuView = this.f5712i;
        c2498o0.f8654l = (actionMenuView == null || (c2481g = actionMenuView.f5589A) == null || (c2475d = c2481g.f8614z) == null || !c2475d.m4695b()) ? false : true;
        return c2498o0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5702J = false;
        }
        if (!this.f5702J) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f5702J = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5702J = false;
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m3266p(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m3267q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setCollapsible(boolean z4) {
        this.f5710R = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f5696D) {
            this.f5696D = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f5695C) {
            this.f5695C = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(AbstractC2135a.m4324a(getContext(), i4));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m3260f();
        this.f5715l.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC2496n0 interfaceC2496n0) {
    }

    public void setOverflowIcon(Drawable drawable) {
        m3259e();
        this.f5712i.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.f5722s != i4) {
            this.f5722s = i4;
            if (i4 == 0) {
                this.f5721r = getContext();
            } else {
                this.f5721r = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitleMarginBottom(int i4) {
        this.f5693A = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f5728y = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f5727x = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.f5729z = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C2494m0 c2494m0 = new C2494m0(context, attributeSet);
        c2494m0.f8647a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7362b);
        c2494m0.f8647a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c2494m0.f8648b = 0;
        return c2494m0;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m3257c();
        }
        C2495n c2495n = this.f5719p;
        if (c2495n != null) {
            c2495n.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m3257c();
            this.f5719p.setImageDrawable(drawable);
        } else {
            C2495n c2495n = this.f5719p;
            if (c2495n != null) {
                c2495n.setImageDrawable(this.f5717n);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f5716m == null) {
                this.f5716m = new C2497o(getContext(), 0);
            }
            if (!m3262l(this.f5716m)) {
                m3256b(this.f5716m, true);
            }
        } else {
            C2497o c2497o = this.f5716m;
            if (c2497o != null && m3262l(c2497o)) {
                removeView(this.f5716m);
                this.f5705M.remove(this.f5716m);
            }
        }
        C2497o c2497o2 = this.f5716m;
        if (c2497o2 != null) {
            c2497o2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f5716m == null) {
            this.f5716m = new C2497o(getContext(), 0);
        }
        C2497o c2497o = this.f5716m;
        if (c2497o != null) {
            c2497o.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m3260f();
        }
        C2495n c2495n = this.f5715l;
        if (c2495n != null) {
            c2495n.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m3260f();
            if (!m3262l(this.f5715l)) {
                m3256b(this.f5715l, true);
            }
        } else {
            C2495n c2495n = this.f5715l;
            if (c2495n != null && m3262l(c2495n)) {
                removeView(this.f5715l);
                this.f5705M.remove(this.f5715l);
            }
        }
        C2495n c2495n2 = this.f5715l;
        if (c2495n2 != null) {
            c2495n2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C2505s c2505s = this.f5714k;
            if (c2505s != null && m3262l(c2505s)) {
                removeView(this.f5714k);
                this.f5705M.remove(this.f5714k);
            }
        } else {
            if (this.f5714k == null) {
                Context context = getContext();
                C2505s c2505s2 = new C2505s(context, null);
                this.f5714k = c2505s2;
                c2505s2.setSingleLine();
                this.f5714k.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f5724u;
                if (i4 != 0) {
                    this.f5714k.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.f5701I;
                if (colorStateList != null) {
                    this.f5714k.setTextColor(colorStateList);
                }
            }
            if (!m3262l(this.f5714k)) {
                m3256b(this.f5714k, true);
            }
        }
        C2505s c2505s3 = this.f5714k;
        if (c2505s3 != null) {
            c2505s3.setText(charSequence);
        }
        this.f5699G = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f5701I = colorStateList;
        C2505s c2505s = this.f5714k;
        if (c2505s != null) {
            c2505s.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C2505s c2505s = this.f5713j;
            if (c2505s != null && m3262l(c2505s)) {
                removeView(this.f5713j);
                this.f5705M.remove(this.f5713j);
            }
        } else {
            if (this.f5713j == null) {
                Context context = getContext();
                C2505s c2505s2 = new C2505s(context, null);
                this.f5713j = c2505s2;
                c2505s2.setSingleLine();
                this.f5713j.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f5723t;
                if (i4 != 0) {
                    this.f5713j.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.f5700H;
                if (colorStateList != null) {
                    this.f5713j.setTextColor(colorStateList);
                }
            }
            if (!m3262l(this.f5713j)) {
                m3256b(this.f5713j, true);
            }
        }
        C2505s c2505s3 = this.f5713j;
        if (c2505s3 != null) {
            c2505s3.setText(charSequence);
        }
        this.f5698F = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f5700H = colorStateList;
        C2505s c2505s = this.f5713j;
        if (c2505s != null) {
            c2505s.setTextColor(colorStateList);
        }
    }
}
