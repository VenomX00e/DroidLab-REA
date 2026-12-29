package p072P0;

import android.app.AppOpsManager;
import android.content.Context;

/* JADX INFO: renamed from: P0.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1207c {
    /* JADX INFO: renamed from: a */
    public static int m2161a(AppOpsManager appOpsManager, String str, int i4, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i4, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m2162b(Context context) {
        return context.getOpPackageName();
    }

    /* JADX INFO: renamed from: c */
    public static AppOpsManager m2163c(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }
}
