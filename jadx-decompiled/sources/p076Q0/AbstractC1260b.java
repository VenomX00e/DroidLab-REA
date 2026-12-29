package p076Q0;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import java.util.Objects;
import p005B.AbstractC0025a;
import p072P0.AbstractC1206b;
import p072P0.AbstractC1207c;

/* JADX INFO: renamed from: Q0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1260b {
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX INFO: renamed from: a */
    public static Intent m2256a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i4) {
        int iM2159c;
        if ((i4 & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i4 & 1);
        }
        String str2 = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        byte b4 = -1;
        if (context.checkPermission(str2, iMyPid, iMyUid) != -1) {
            String strM2160d = AbstractC1206b.m2160d(str2);
            if (strM2160d == null) {
                b4 = 0;
            } else if (packageName != null) {
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid || !Objects.equals(packageName2, packageName) || Build.VERSION.SDK_INT < 29) {
                    iM2159c = AbstractC1206b.m2159c((AppOpsManager) AbstractC1206b.m2157a(context, AppOpsManager.class), strM2160d, packageName);
                } else {
                    AppOpsManager appOpsManagerM2163c = AbstractC1207c.m2163c(context);
                    iM2159c = AbstractC1207c.m2161a(appOpsManagerM2163c, strM2160d, Binder.getCallingUid(), packageName);
                    if (iM2159c == 0) {
                        iM2159c = AbstractC1207c.m2161a(appOpsManagerM2163c, strM2160d, iMyUid, AbstractC1207c.m2162b(context));
                    }
                }
                if (iM2159c == 0) {
                    b4 = 0;
                } else {
                    b4 = -2;
                }
            } else {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid != null && packagesForUid.length > 0) {
                    packageName = packagesForUid[0];
                    int iMyUid3 = Process.myUid();
                    String packageName3 = context.getPackageName();
                    iM2159c = iMyUid3 == iMyUid ? AbstractC1206b.m2159c((AppOpsManager) AbstractC1206b.m2157a(context, AppOpsManager.class), strM2160d, packageName) : AbstractC1206b.m2159c((AppOpsManager) AbstractC1206b.m2157a(context, AppOpsManager.class), strM2160d, packageName);
                    if (iM2159c == 0) {
                        b4 = 0;
                    } else {
                        b4 = -2;
                    }
                }
            }
        }
        if (b4 == 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str2, handler);
        }
        throw new RuntimeException(AbstractC0025a.m48j("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    /* JADX INFO: renamed from: b */
    public static ComponentName m2257b(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }
}
