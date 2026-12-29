package p214w1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: w1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3268i {
    /* JADX INFO: renamed from: a */
    public static PackageInfo m5882a(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}
