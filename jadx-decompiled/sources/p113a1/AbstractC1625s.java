package p113a1;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: a1.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1625s {
    /* JADX INFO: renamed from: a */
    public static C1603V m3160a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C1603V c1603vM3069a = C1603V.m3069a(rootWindowInsets, null);
        C1601T c1601t = c1603vM3069a.f5447a;
        c1601t.mo3024o(c1603vM3069a);
        c1601t.mo3019d(view.getRootView());
        return c1603vM3069a;
    }

    /* JADX INFO: renamed from: b */
    public static int m3161b(View view) {
        return view.getScrollIndicators();
    }

    /* JADX INFO: renamed from: c */
    public static void m3162c(View view, int i4) {
        view.setScrollIndicators(i4);
    }

    /* JADX INFO: renamed from: d */
    public static void m3163d(View view, int i4, int i5) {
        view.setScrollIndicators(i4, i5);
    }
}
