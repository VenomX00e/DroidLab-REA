package p059M1;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import p113a1.C1603V;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: M1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1076a {

    /* JADX INFO: renamed from: a */
    public static final C1076a f3989a = new C1076a();

    /* JADX INFO: renamed from: a */
    public final C1603V m1948a(Context context) {
        AbstractC3284h.m5898e(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        AbstractC3284h.m5897d(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return C1603V.m3069a(windowInsets, null);
    }
}
