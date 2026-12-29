package p214w1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import p063N0.AbstractFutureC1107g;
import p063N0.C1108h;
import p155j2.C2316a;

/* JADX INFO: renamed from: w1.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3270k {

    /* JADX INFO: renamed from: a */
    public static final C1108h f11127a = new C1108h();

    /* JADX INFO: renamed from: b */
    public static final Object f11128b = new Object();

    /* JADX INFO: renamed from: c */
    public static C2316a f11129c = null;

    /* JADX INFO: renamed from: a */
    public static long m5885a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC3268i.m5882a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static C2316a m5886b() {
        C2316a c2316a = new C2316a(16);
        f11129c = c2316a;
        C1108h c1108h = f11127a;
        c1108h.getClass();
        if (AbstractFutureC1107g.f4109n.mo1992i(c1108h, null, c2316a)) {
            AbstractFutureC1107g.m1994c(c1108h);
        }
        return f11129c;
    }

    /* JADX INFO: renamed from: c */
    public static void m5887c(Context context, boolean z4) {
        C3269j c3269jM5883a;
        int i4;
        if (z4 || f11129c == null) {
            synchronized (f11128b) {
                if (!z4) {
                    try {
                        if (f11129c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 28 && i5 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i6 = 0;
                    boolean z5 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z6 = file2.exists() && length2 > 0;
                    try {
                        long jM5885a = m5885a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                c3269jM5883a = C3269j.m5883a(file3);
                            } catch (IOException unused) {
                                m5886b();
                                return;
                            }
                        } else {
                            c3269jM5883a = null;
                        }
                        if (c3269jM5883a != null && c3269jM5883a.f11125c == jM5885a && (i4 = c3269jM5883a.f11124b) != 2) {
                            i6 = i4;
                        } else if (z5) {
                            i6 = 1;
                        } else if (z6) {
                            i6 = 2;
                        }
                        if (z4 && z6 && i6 != 1) {
                            i6 = 2;
                        }
                        if (c3269jM5883a != null && c3269jM5883a.f11124b == 2 && i6 == 1 && length < c3269jM5883a.f11126d) {
                            i6 = 3;
                        }
                        C3269j c3269j = new C3269j(1, i6, jM5885a, length2);
                        if (c3269jM5883a == null || !c3269jM5883a.equals(c3269j)) {
                            try {
                                c3269j.m5884b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        m5886b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        m5886b();
                        return;
                    }
                }
                m5886b();
            }
        }
    }
}
