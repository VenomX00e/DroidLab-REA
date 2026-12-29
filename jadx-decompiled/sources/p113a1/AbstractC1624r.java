package p113a1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.lightsourcelabs.droidlab.R;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1624r {
    /* JADX INFO: renamed from: a */
    public static void m3134a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1603V m3135b(View view, C1603V c1603v, Rect rect) {
        C1601T c1601t = c1603v.f5447a;
        WindowInsets windowInsets = c1601t instanceof AbstractC1595M ? ((AbstractC1595M) c1601t).f5435c : null;
        if (windowInsets != null) {
            return C1603V.m3069a(view.computeSystemWindowInsets(windowInsets, rect), view);
        }
        rect.setEmpty();
        return c1603v;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3136c(View view, float f, float f4, boolean z4) {
        return view.dispatchNestedFling(f, f4, z4);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3137d(View view, float f, float f4) {
        return view.dispatchNestedPreFling(f, f4);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3138e(View view, int i4, int i5, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i4, i5, iArr, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3139f(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        return view.dispatchNestedScroll(i4, i5, i6, i7, iArr);
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m3140g(View view) {
        return view.getBackgroundTintList();
    }

    /* JADX INFO: renamed from: h */
    public static PorterDuff.Mode m3141h(View view) {
        return view.getBackgroundTintMode();
    }

    /* JADX INFO: renamed from: i */
    public static float m3142i(View view) {
        return view.getElevation();
    }

    /* JADX INFO: renamed from: j */
    public static C1603V m3143j(View view) {
        AbstractC1594L c1592j;
        if (AbstractC1590H.f5422d && view.isAttachedToWindow()) {
            try {
                Object obj = AbstractC1590H.f5419a.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) AbstractC1590H.f5420b.get(obj);
                    Rect rect2 = (Rect) AbstractC1590H.f5421c.get(obj);
                    if (rect != null && rect2 != null) {
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 30) {
                            c1592j = new C1593K();
                        } else {
                            c1592j = i4 >= 29 ? new C1592J() : new C1591I();
                        }
                        c1592j.mo3013c(C1369c.m2434a(rect.left, rect.top, rect.right, rect.bottom));
                        c1592j.mo3014d(C1369c.m2434a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                        C1603V c1603vMo3012b = c1592j.mo3012b();
                        c1603vMo3012b.f5447a.mo3024o(c1603vMo3012b);
                        c1603vMo3012b.f5447a.mo3019d(view.getRootView());
                        return c1603vMo3012b;
                    }
                }
            } catch (IllegalAccessException e2) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static String m3144k(View view) {
        return view.getTransitionName();
    }

    /* JADX INFO: renamed from: l */
    public static float m3145l(View view) {
        return view.getTranslationZ();
    }

    /* JADX INFO: renamed from: m */
    public static float m3146m(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m3147n(View view) {
        return view.hasNestedScrollingParent();
    }

    /* JADX INFO: renamed from: o */
    public static boolean m3148o(View view) {
        return view.isImportantForAccessibility();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m3149p(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* JADX INFO: renamed from: q */
    public static void m3150q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* JADX INFO: renamed from: r */
    public static void m3151r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* JADX INFO: renamed from: s */
    public static void m3152s(View view, float f) {
        view.setElevation(f);
    }

    /* JADX INFO: renamed from: t */
    public static void m3153t(View view, boolean z4) {
        view.setNestedScrollingEnabled(z4);
    }

    /* JADX INFO: renamed from: u */
    public static void m3154u(View view, InterfaceC1616j interfaceC1616j) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC1616j);
        }
        if (interfaceC1616j == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1623q(view, interfaceC1616j));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m3155v(View view, String str) {
        view.setTransitionName(str);
    }

    /* JADX INFO: renamed from: w */
    public static void m3156w(View view, float f) {
        view.setTranslationZ(f);
    }

    /* JADX INFO: renamed from: x */
    public static void m3157x(View view, float f) {
        view.setZ(f);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m3158y(View view, int i4) {
        return view.startNestedScroll(i4);
    }

    /* JADX INFO: renamed from: z */
    public static void m3159z(View view) {
        view.stopNestedScroll();
    }
}
