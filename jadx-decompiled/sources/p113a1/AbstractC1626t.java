package p113a1;

import android.view.View;
import android.view.autofill.AutofillId;
import java.util.Collection;

/* JADX INFO: renamed from: a1.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1626t {
    /* JADX INFO: renamed from: a */
    public static void m3164a(View view, Collection<View> collection, int i4) {
        view.addKeyboardNavigationClusters(collection, i4);
    }

    /* JADX INFO: renamed from: b */
    public static AutofillId m3165b(View view) {
        return view.getAutofillId();
    }

    /* JADX INFO: renamed from: c */
    public static int m3166c(View view) {
        return view.getImportantForAutofill();
    }

    /* JADX INFO: renamed from: d */
    public static int m3167d(View view) {
        return view.getNextClusterForwardId();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3168e(View view) {
        return view.hasExplicitFocusable();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3169f(View view) {
        return view.isFocusedByDefault();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3170g(View view) {
        return view.isImportantForAutofill();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3171h(View view) {
        return view.isKeyboardNavigationCluster();
    }

    /* JADX INFO: renamed from: i */
    public static View m3172i(View view, View view2, int i4) {
        return view.keyboardNavigationClusterSearch(view2, i4);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m3173j(View view) {
        return view.restoreDefaultFocus();
    }

    /* JADX INFO: renamed from: k */
    public static void m3174k(View view, String... strArr) {
        view.setAutofillHints(strArr);
    }

    /* JADX INFO: renamed from: l */
    public static void m3175l(View view, boolean z4) {
        view.setFocusedByDefault(z4);
    }

    /* JADX INFO: renamed from: m */
    public static void m3176m(View view, int i4) {
        view.setImportantForAutofill(i4);
    }

    /* JADX INFO: renamed from: n */
    public static void m3177n(View view, boolean z4) {
        view.setKeyboardNavigationCluster(z4);
    }

    /* JADX INFO: renamed from: o */
    public static void m3178o(View view, int i4) {
        view.setNextClusterForwardId(i4);
    }

    /* JADX INFO: renamed from: p */
    public static void m3179p(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }
}
