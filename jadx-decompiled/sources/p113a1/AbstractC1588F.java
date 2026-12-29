package p113a1;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: a1.F */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1588F {
    /* JADX INFO: renamed from: a */
    public static boolean m3003a(ViewParent viewParent, View view, float f, float f4, boolean z4) {
        return viewParent.onNestedFling(view, f, f4, z4);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3004b(ViewParent viewParent, View view, float f, float f4) {
        return viewParent.onNestedPreFling(view, f, f4);
    }

    /* JADX INFO: renamed from: c */
    public static void m3005c(ViewParent viewParent, View view, int i4, int i5, int[] iArr) {
        viewParent.onNestedPreScroll(view, i4, i5, iArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m3006d(ViewParent viewParent, View view, int i4, int i5, int i6, int i7) {
        viewParent.onNestedScroll(view, i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: e */
    public static void m3007e(ViewParent viewParent, View view, View view2, int i4) {
        viewParent.onNestedScrollAccepted(view, view2, i4);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3008f(ViewParent viewParent, View view, View view2, int i4) {
        return viewParent.onStartNestedScroll(view, view2, i4);
    }

    /* JADX INFO: renamed from: g */
    public static void m3009g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
