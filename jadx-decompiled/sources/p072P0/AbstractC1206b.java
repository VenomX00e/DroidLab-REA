package p072P0;

import android.app.AppOpsManager;
import android.content.Context;

/* JADX INFO: renamed from: P0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1206b {
    /* JADX INFO: renamed from: a */
    public static <T> T m2157a(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* JADX INFO: renamed from: b */
    public static int m2158b(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOp(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m2159c(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static String m2160d(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}
