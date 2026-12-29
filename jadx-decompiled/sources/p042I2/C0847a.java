package p042I2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0847a {
    /* JADX INFO: renamed from: a */
    public static boolean m1625a(Context context) {
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSharedPreferences", 0);
        return sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1626b(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC3284h.m5898e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("droidlab_prefs", 0);
        if (m1625a(context)) {
            return true;
        }
        return !sharedPreferences.getBoolean("is_trial_expired", false) && jCurrentTimeMillis <= m1627c(context);
    }

    /* JADX INFO: renamed from: c */
    public static long m1627c(Context context) {
        long jLongValue;
        List listM4531m0 = AbstractC2348k.m4531m0(new Long[]{Long.valueOf(context.getSharedPreferences("droidlab_prefs", 0).getLong("trial_start_time", 0L)), Long.valueOf(context.getSharedPreferences("FlutterSharedPreferences", 0).getLong("flutter.droidlab_trial_start_time", 0L))});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM4531m0) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        Long l4 = (Long) AbstractC2349l.m4554Z(arrayList);
        if (l4 != null) {
            jLongValue = l4.longValue();
        } else {
            try {
                jLongValue = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
            } catch (Exception unused) {
                jLongValue = 0;
            }
        }
        if (jLongValue <= 0 || jLongValue > 9223372036249975807L) {
            return 0L;
        }
        return jLongValue + 604800000;
    }
}
