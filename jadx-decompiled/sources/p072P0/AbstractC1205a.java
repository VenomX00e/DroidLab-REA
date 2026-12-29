package p072P0;

import android.app.Activity;
import android.app.SharedElementCallback;

/* JADX INFO: renamed from: P0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1205a {
    /* JADX INFO: renamed from: a */
    public static void m2154a(Object obj) {
        ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
    }

    /* JADX INFO: renamed from: b */
    public static void m2155b(Activity activity, String[] strArr, int i4) {
        activity.requestPermissions(strArr, i4);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2156c(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
