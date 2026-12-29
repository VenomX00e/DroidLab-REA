package p162l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p113a1.AbstractC1583A;
import p132e1.AbstractC2036k;
import p135f1.C2082a;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;
import p157k.AbstractC2373k;
import p157k.InterfaceC2379q;

/* JADX INFO: renamed from: l.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2452I implements InterfaceC2379q {

    /* JADX INFO: renamed from: E */
    public static final Method f8496E;

    /* JADX INFO: renamed from: F */
    public static final Method f8497F;

    /* JADX INFO: renamed from: B */
    public Rect f8499B;

    /* JADX INFO: renamed from: C */
    public boolean f8500C;

    /* JADX INFO: renamed from: D */
    public final C2499p f8501D;

    /* JADX INFO: renamed from: i */
    public final Context f8502i;

    /* JADX INFO: renamed from: j */
    public ListAdapter f8503j;

    /* JADX INFO: renamed from: k */
    public C2454K f8504k;

    /* JADX INFO: renamed from: m */
    public int f8506m;

    /* JADX INFO: renamed from: n */
    public int f8507n;

    /* JADX INFO: renamed from: o */
    public boolean f8508o;

    /* JADX INFO: renamed from: p */
    public boolean f8509p;

    /* JADX INFO: renamed from: q */
    public boolean f8510q;

    /* JADX INFO: renamed from: s */
    public C2082a f8512s;

    /* JADX INFO: renamed from: t */
    public View f8513t;

    /* JADX INFO: renamed from: u */
    public AbstractC2373k f8514u;

    /* JADX INFO: renamed from: z */
    public final Handler f8519z;

    /* JADX INFO: renamed from: l */
    public int f8505l = -2;

    /* JADX INFO: renamed from: r */
    public int f8511r = 0;

    /* JADX INFO: renamed from: v */
    public final RunnableC2449F f8515v = new RunnableC2449F(this, 1);

    /* JADX INFO: renamed from: w */
    public final ViewOnTouchListenerC2451H f8516w = new ViewOnTouchListenerC2451H(this);

    /* JADX INFO: renamed from: x */
    public final C2450G f8517x = new C2450G(this);

    /* JADX INFO: renamed from: y */
    public final RunnableC2449F f8518y = new RunnableC2449F(this, 0);

    /* JADX INFO: renamed from: A */
    public final Rect f8498A = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f8496E = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f8497F = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC2452I(Context context, int i4) {
        int resourceId;
        this.f8502i = context;
        this.f8519z = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC2126a.f7371k, i4, 0);
        this.f8506m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f8507n = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f8508o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C2499p c2499p = new C2499p(context, null, i4, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC2126a.f7375o, i4, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            AbstractC2036k.m4281c(c2499p, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c2499p.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC2135a.m4324a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f8501D = c2499p;
        c2499p.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m4799b(ListAdapter listAdapter) {
        C2082a c2082a = this.f8512s;
        if (c2082a == null) {
            this.f8512s = new C2082a(1, this);
        } else {
            ListAdapter listAdapter2 = this.f8503j;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c2082a);
            }
        }
        this.f8503j = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f8512s);
        }
        C2454K c2454k = this.f8504k;
        if (c2454k != null) {
            c2454k.setAdapter(this.f8503j);
        }
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: d */
    public final void mo4649d() {
        int i4;
        int iMakeMeasureSpec;
        C2454K c2454k;
        C2454K c2454k2 = this.f8504k;
        Context context = this.f8502i;
        C2499p c2499p = this.f8501D;
        if (c2454k2 == null) {
            C2454K c2454k3 = new C2454K(context, !this.f8500C);
            c2454k3.setHoverListener((C2455L) this);
            this.f8504k = c2454k3;
            c2454k3.setAdapter(this.f8503j);
            this.f8504k.setOnItemClickListener(this.f8514u);
            this.f8504k.setFocusable(true);
            this.f8504k.setFocusableInTouchMode(true);
            this.f8504k.setOnItemSelectedListener(new C2448E(0, this));
            this.f8504k.setOnScrollListener(this.f8517x);
            c2499p.setContentView(this.f8504k);
        }
        Drawable background = c2499p.getBackground();
        Rect rect = this.f8498A;
        if (background != null) {
            background.getPadding(rect);
            int i5 = rect.top;
            i4 = rect.bottom + i5;
            if (!this.f8508o) {
                this.f8507n = -i5;
            }
        } else {
            rect.setEmpty();
            i4 = 0;
        }
        int maxAvailableHeight = c2499p.getMaxAvailableHeight(this.f8513t, this.f8507n, c2499p.getInputMethodMode() == 2);
        int i6 = this.f8505l;
        if (i6 != -2) {
            iMakeMeasureSpec = i6 != -1 ? View.MeasureSpec.makeMeasureSpec(i6, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int iM4902a = this.f8504k.m4902a(iMakeMeasureSpec, maxAvailableHeight);
        int paddingBottom = iM4902a + (iM4902a > 0 ? this.f8504k.getPaddingBottom() + this.f8504k.getPaddingTop() + i4 : 0);
        this.f8501D.getInputMethodMode();
        AbstractC2036k.m4282d(c2499p, 1002);
        if (c2499p.isShowing()) {
            View view = this.f8513t;
            Field field = AbstractC1583A.f5416a;
            if (view.isAttachedToWindow()) {
                int width = this.f8505l;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f8513t.getWidth();
                }
                c2499p.setOutsideTouchable(true);
                c2499p.update(this.f8513t, this.f8506m, this.f8507n, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f8505l;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f8513t.getWidth();
        }
        c2499p.setWidth(width2);
        c2499p.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f8496E;
            if (method != null) {
                try {
                    method.invoke(c2499p, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            c2499p.setIsClippedToScreen(true);
        }
        c2499p.setOutsideTouchable(true);
        c2499p.setTouchInterceptor(this.f8516w);
        if (this.f8510q) {
            AbstractC2036k.m4281c(c2499p, this.f8509p);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f8497F;
            if (method2 != null) {
                try {
                    method2.invoke(c2499p, this.f8499B);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            c2499p.setEpicenterBounds(this.f8499B);
        }
        c2499p.showAsDropDown(this.f8513t, this.f8506m, this.f8507n, this.f8511r);
        this.f8504k.setSelection(-1);
        if ((!this.f8500C || this.f8504k.isInTouchMode()) && (c2454k = this.f8504k) != null) {
            c2454k.setListSelectionHidden(true);
            c2454k.requestLayout();
        }
        if (this.f8500C) {
            return;
        }
        this.f8519z.post(this.f8518y);
    }

    @Override // p157k.InterfaceC2379q
    public final void dismiss() {
        C2499p c2499p = this.f8501D;
        c2499p.dismiss();
        c2499p.setContentView(null);
        this.f8504k = null;
        this.f8519z.removeCallbacks(this.f8515v);
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: g */
    public final ListView mo4651g() {
        return this.f8504k;
    }

    @Override // p157k.InterfaceC2379q
    /* JADX INFO: renamed from: k */
    public final boolean mo4654k() {
        return this.f8501D.isShowing();
    }
}
