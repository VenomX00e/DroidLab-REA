package p113a1;

import android.view.View;

/* JADX INFO: renamed from: a1.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1630x {
    /* JADX INFO: renamed from: a */
    public static int m3196a(View view) {
        return view.getImportantForContentCapture();
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3197b(View view) {
        return view.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3198c(View view) {
        return view.isImportantForContentCapture();
    }

    /* JADX INFO: renamed from: d */
    public static void m3199d(View view, int i4) {
        view.setImportantForContentCapture(i4);
    }

    /* JADX INFO: renamed from: e */
    public static void m3200e(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
