package p028F2;

import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import p018D2.C0342q1;
import p019D3.AbstractC0388i;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p029F3.C0603m0;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p053K3.C0983c;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p156j3.C2357t;
import p163l0.AbstractC2517d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.S */
/* JADX INFO: loaded from: classes.dex */
public final class C0493S {

    /* JADX INFO: renamed from: a */
    public static final C0983c f2306a;

    /* JADX INFO: renamed from: b */
    public static C0601l0 f2307b;

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f2308c;

    /* JADX INFO: renamed from: d */
    public static final C0342q1 f2309d;

    /* JADX INFO: renamed from: e */
    public static final C0870Q f2310e;

    /* JADX INFO: renamed from: f */
    public static final C0870Q f2311f;

    /* JADX INFO: renamed from: g */
    public static final C0870Q f2312g;

    static {
        C0603m0 c0603m0M1200c = AbstractC0624y.m1200c();
        C1090e c1090e = AbstractC0557E.f2515a;
        f2306a = AbstractC0624y.m1199b(AbstractC2517d.m4923p(c0603m0M1200c, ExecutorC1089d.f4068k));
        f2308c = new ConcurrentHashMap();
        f2309d = new C0342q1(64);
        C0870Q c0870qM1659a = AbstractC0860G.m1659a(C2357t.f8136i);
        f2310e = c0870qM1659a;
        f2311f = c0870qM1659a;
        f2312g = AbstractC0860G.m1659a(null);
    }

    /* JADX INFO: renamed from: a */
    public static final void m1076a(Context context) throws IllegalAccessException, InvocationTargetException {
        C0601l0 c0601l0 = f2307b;
        if (c0601l0 != null) {
            c0601l0.mo1112a(null);
        }
        f2307b = AbstractC0624y.m1215r(f2306a, null, new C0492Q(context, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1077b(StatusBarNotification statusBarNotification, Context context) {
        Notification notification = statusBarNotification.getNotification();
        int i4 = notification != null ? notification.flags : 0;
        return ((i4 & 2) == 0 && (i4 & 512) == 0 && !AbstractC3284h.m5894a(statusBarNotification.getPackageName(), context.getPackageName())) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static C0488M m1078c(StatusBarNotification statusBarNotification, Context context) {
        Bitmap bitmapM923V;
        Icon smallIcon;
        Drawable drawableLoadDrawable;
        C0342q1 c0342q1;
        String key;
        CharSequence charSequence;
        CharSequence charSequence2;
        Notification notification = statusBarNotification.getNotification();
        Bitmap bitmapM923V2 = null;
        Bundle bundle = notification != null ? notification.extras : null;
        String string = (bundle == null || (charSequence2 = bundle.getCharSequence("android.title")) == null) ? null : charSequence2.toString();
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = (bundle == null || (charSequence = bundle.getCharSequence("android.text")) == null) ? null : charSequence.toString();
        if (string2 == null) {
            string2 = "";
        }
        String str2 = string2;
        String packageName = statusBarNotification.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        String str3 = packageName;
        ConcurrentHashMap concurrentHashMap = f2308c;
        Object string3 = concurrentHashMap.get(str3);
        if (string3 == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str3, 0);
                AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                string3 = packageManager.getApplicationLabel(applicationInfo).toString();
            } catch (Throwable unused) {
                string3 = str3;
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, string3);
            if (objPutIfAbsent != null) {
                string3 = objPutIfAbsent;
            }
        }
        String str4 = (String) string3;
        C0342q1 c0342q2 = f2309d;
        synchronized (c0342q2) {
            bitmapM923V = (Bitmap) c0342q2.get(str3);
        }
        if (bitmapM923V == null) {
            try {
                try {
                    Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str3);
                    AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                    bitmapM923V = AbstractC0388i.m923V(applicationIcon);
                } catch (Throwable unused2) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (notification2 != null && (smallIcon = notification2.getSmallIcon()) != null && (drawableLoadDrawable = smallIcon.loadDrawable(context)) != null) {
                        bitmapM923V2 = AbstractC0388i.m923V(drawableLoadDrawable);
                    }
                    bitmapM923V = bitmapM923V2;
                    if (bitmapM923V != null) {
                        c0342q1 = f2309d;
                        synchronized (c0342q1) {
                        }
                    }
                    Bitmap bitmap = bitmapM923V;
                    key = statusBarNotification.getKey();
                    if (key == null) {
                        key = "";
                    }
                    AbstractC3284h.m5895b(str4);
                    return new C0488M(key, str3, str4, str, str2, statusBarNotification.getPostTime(), bitmap);
                }
            } catch (Throwable unused3) {
                bitmapM923V = bitmapM923V2;
            }
            if (bitmapM923V != null && str3.length() > 0) {
                c0342q1 = f2309d;
                synchronized (c0342q1) {
                }
            }
        }
        Bitmap bitmap2 = bitmapM923V;
        key = statusBarNotification.getKey();
        if (key == null) {
            key = "";
        }
        AbstractC3284h.m5895b(str4);
        return new C0488M(key, str3, str4, str, str2, statusBarNotification.getPostTime(), bitmap2);
    }
}
