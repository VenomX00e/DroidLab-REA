package p113a1;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: a1.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1622p {
    /* JADX INFO: renamed from: a */
    public static WindowInsets m3131a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: b */
    public static WindowInsets m3132b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: c */
    public static void m3133c(View view) {
        view.requestApplyInsets();
    }
}
