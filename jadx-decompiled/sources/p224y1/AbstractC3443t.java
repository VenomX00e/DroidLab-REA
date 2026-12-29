package p224y1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p106Y2.AbstractC1489d;
import p113a1.AbstractC1583A;
import p158k0.C2396o;
import p162l.C2488j0;
import p163l0.C2515b;
import p199t.C3143y0;
import p219x1.AbstractC3335a;

/* JADX INFO: renamed from: y1.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3443t {

    /* JADX INFO: renamed from: a */
    public C2488j0 f11719a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f11720b;

    /* JADX INFO: renamed from: c */
    public final C3422L f11721c;

    /* JADX INFO: renamed from: d */
    public final C3422L f11722d;

    /* JADX INFO: renamed from: e */
    public boolean f11723e;

    /* JADX INFO: renamed from: f */
    public int f11724f;

    /* JADX INFO: renamed from: g */
    public int f11725g;

    public AbstractC3443t() {
        C3442s c3442s = new C3442s(this, 0);
        C3442s c3442s2 = new C3442s(this, 1);
        this.f11721c = new C3422L(c3442s);
        this.f11722d = new C3422L(c3442s2);
        this.f11723e = false;
    }

    /* JADX INFO: renamed from: e */
    public static int m5991e(int i4, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i5, i6) : size;
        }
        return Math.min(size, Math.max(i5, i6));
    }

    /* JADX INFO: renamed from: v */
    public static void m5992v(View view) {
        ((C3444u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public static C3434k m5993w(Context context, AttributeSet attributeSet, int i4, int i5) {
        C3434k c3434k = new C3434k(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3335a.f11265a, i4, i5);
        c3434k.f11705b = typedArrayObtainStyledAttributes.getInt(0, 1);
        c3434k.f11706c = typedArrayObtainStyledAttributes.getInt(9, 1);
        c3434k.f11707d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        c3434k.f11708e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        typedArrayObtainStyledAttributes.recycle();
        return c3434k;
    }

    /* JADX INFO: renamed from: A */
    public void mo3619A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f11720b;
        C2515b c2515b = recyclerView.f6207i;
        C3412B c3412b = recyclerView.f6204f0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z4 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f11720b.canScrollVertically(-1) && !this.f11720b.canScrollHorizontally(-1) && !this.f11720b.canScrollHorizontally(1)) {
            z4 = false;
        }
        accessibilityEvent.setScrollable(z4);
        this.f11720b.getClass();
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo3620B(Parcelable parcelable);

    /* JADX INFO: renamed from: C */
    public abstract Parcelable mo3621C();

    /* JADX INFO: renamed from: D */
    public void mo3659D(int i4) {
    }

    /* JADX INFO: renamed from: E */
    public final void m5994E() {
        int iM6000p = m6000p() - 1;
        if (iM6000p < 0) {
            return;
        }
        RecyclerView.m3641j(m5999o(iM6000p));
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final void m5995F(C2515b c2515b) {
        ArrayList arrayList = (ArrayList) c2515b.f8723c;
        int size = arrayList.size();
        int i4 = size - 1;
        if (i4 >= 0) {
            throw AbstractC1489d.m2664n(i4, arrayList);
        }
        arrayList.clear();
        if (size > 0) {
            this.f11720b.invalidate();
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m5996G(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z5) {
        boolean z6;
        int iM6002s = m6002s();
        int iM6004u = m6004u();
        int iM6003t = this.f11724f - m6003t();
        int iM6001r = this.f11725g - m6001r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i4 = left - iM6002s;
        int iMin = Math.min(0, i4);
        int i5 = top - iM6004u;
        int iMin2 = Math.min(0, i5);
        int i6 = iWidth - iM6003t;
        int iMax = Math.max(0, i6);
        int iMax2 = Math.max(0, iHeight - iM6001r);
        RecyclerView recyclerView2 = this.f11720b;
        Field field = AbstractC1583A.f5416a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i4, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i6);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i5, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i7 = iArr[0];
        int i8 = iArr[1];
        if (z5) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM6002s2 = m6002s();
            int iM6004u2 = m6004u();
            int iM6003t2 = this.f11724f - m6003t();
            int iM6001r2 = this.f11725g - m6001r();
            Rect rect2 = this.f11720b.f6219o;
            int[] iArr2 = RecyclerView.f6172p0;
            C3444u c3444u = (C3444u) focusedChild.getLayoutParams();
            Rect rect3 = c3444u.f11726a;
            z6 = false;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) c3444u).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) c3444u).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) c3444u).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) c3444u).bottomMargin);
            if (rect2.left - i7 >= iM6003t2 || rect2.right - i7 <= iM6002s2 || rect2.top - i8 >= iM6001r2 || rect2.bottom - i8 <= iM6004u2) {
                return false;
            }
        } else {
            z6 = false;
        }
        if (i7 == 0 && i8 == 0) {
            return z6;
        }
        if (z4) {
            recyclerView.scrollBy(i7, i8);
            return 1;
        }
        recyclerView.m3657r(i7, i8);
        return r11;
    }

    /* JADX INFO: renamed from: H */
    public final void m5997H() {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m5998I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f11720b = null;
            this.f11719a = null;
            this.f11724f = 0;
            this.f11725g = 0;
            return;
        }
        this.f11720b = recyclerView;
        this.f11719a = recyclerView.f6213l;
        this.f11724f = recyclerView.getWidth();
        this.f11725g = recyclerView.getHeight();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3629a(String str);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo3630b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo3631c();

    /* JADX INFO: renamed from: d */
    public boolean mo3613d(C3444u c3444u) {
        return c3444u != null;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo3632f(C3412B c3412b);

    /* JADX INFO: renamed from: g */
    public abstract void mo3633g(C3412B c3412b);

    /* JADX INFO: renamed from: h */
    public abstract int mo3634h(C3412B c3412b);

    /* JADX INFO: renamed from: i */
    public abstract int mo3635i(C3412B c3412b);

    /* JADX INFO: renamed from: j */
    public abstract void mo3636j(C3412B c3412b);

    /* JADX INFO: renamed from: k */
    public abstract int mo3637k(C3412B c3412b);

    /* JADX INFO: renamed from: l */
    public abstract C3444u mo3614l();

    /* JADX INFO: renamed from: m */
    public C3444u mo3615m(Context context, AttributeSet attributeSet) {
        return new C3444u(context, attributeSet);
    }

    /* JADX INFO: renamed from: n */
    public C3444u mo3616n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3444u) {
            return new C3444u((C3444u) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3444u((ViewGroup.MarginLayoutParams) layoutParams) : new C3444u(layoutParams);
    }

    /* JADX INFO: renamed from: o */
    public final View m5999o(int i4) {
        C2488j0 c2488j0 = this.f11719a;
        if (c2488j0 == null) {
            return null;
        }
        C3143y0 c3143y0 = (C3143y0) c2488j0.f8628c;
        int i5 = -1;
        if (i4 >= 0) {
            int childCount = ((RecyclerView) ((C2396o) c2488j0.f8627b).f8324j).getChildCount();
            int i6 = i4;
            while (i6 < childCount) {
                int iM5774b = i4 - (i6 - c3143y0.m5774b(i6));
                if (iM5774b == 0) {
                    i5 = i6;
                    while (c3143y0.m5775c(i5)) {
                        i5++;
                    }
                    break;
                }
                i6 += iM5774b;
            }
        }
        return ((RecyclerView) ((C2396o) c2488j0.f8627b).f8324j).getChildAt(i5);
    }

    /* JADX INFO: renamed from: p */
    public final int m6000p() {
        C2488j0 c2488j0 = this.f11719a;
        if (c2488j0 != null) {
            return ((RecyclerView) ((C2396o) c2488j0.f8627b).f8324j).getChildCount() - ((ArrayList) c2488j0.f8629d).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public int mo3617q(C2515b c2515b, C3412B c3412b) {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    /* JADX INFO: renamed from: r */
    public final int m6001r() {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public final int m6002s() {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public final int m6003t() {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m6004u() {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public int mo3618x(C2515b c2515b, C3412B c3412b) {
        RecyclerView recyclerView = this.f11720b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    /* JADX INFO: renamed from: y */
    public abstract boolean mo3638y();

    /* JADX INFO: renamed from: z */
    public abstract void mo3639z(RecyclerView recyclerView);
}
