package p068O1;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import com.google.android.gms.internal.play_billing.AbstractC1951k;
import com.google.android.gms.internal.play_billing.AbstractC1978t;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1865B1;
import com.google.android.gms.internal.play_billing.C1868C1;
import com.google.android.gms.internal.play_billing.C1921a;
import com.google.android.gms.internal.play_billing.C1931d0;
import com.google.android.gms.internal.play_billing.C1932d1;
import com.google.android.gms.internal.play_billing.C1934e0;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1938f1;
import com.google.android.gms.internal.play_billing.C1941g1;
import com.google.android.gms.internal.play_billing.C1944h1;
import com.google.android.gms.internal.play_billing.C1947i1;
import com.google.android.gms.internal.play_billing.C1959m1;
import com.google.android.gms.internal.play_billing.C1962n1;
import com.google.android.gms.internal.play_billing.C1963o;
import com.google.android.gms.internal.play_billing.C1968p1;
import com.google.android.gms.internal.play_billing.C1971q1;
import com.google.android.gms.internal.play_billing.C1972r;
import com.google.android.gms.internal.play_billing.C1990x;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import com.google.android.gms.internal.play_billing.InterfaceC1927c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p011C0.C0072s;
import p013C2.C0090P;
import p013C2.RunnableC0131r;
import p053K3.C1000t;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p109Z1.C1518h;
import p133e3.C2054N;
import p133e3.C2057c;
import p133e3.C2064j;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.c */
/* JADX INFO: loaded from: classes.dex */
public class C1139c {

    /* JADX INFO: renamed from: A */
    public boolean f4218A;

    /* JADX INFO: renamed from: B */
    public boolean f4219B;

    /* JADX INFO: renamed from: C */
    public final C1145i f4220C;

    /* JADX INFO: renamed from: D */
    public final boolean f4221D;

    /* JADX INFO: renamed from: E */
    public ExecutorService f4222E;

    /* JADX INFO: renamed from: F */
    public final Long f4223F;

    /* JADX INFO: renamed from: G */
    public final AbstractC2686a f4224G;

    /* JADX INFO: renamed from: c */
    public final String f4227c;

    /* JADX INFO: renamed from: d */
    public final String f4228d;

    /* JADX INFO: renamed from: f */
    public volatile C1134M f4230f;

    /* JADX INFO: renamed from: g */
    public final Context f4231g;

    /* JADX INFO: renamed from: h */
    public final C0072s f4232h;

    /* JADX INFO: renamed from: i */
    public volatile InterfaceC1927c f4233i;

    /* JADX INFO: renamed from: j */
    public volatile ServiceConnectionC1160x f4234j;

    /* JADX INFO: renamed from: k */
    public boolean f4235k;

    /* JADX INFO: renamed from: l */
    public boolean f4236l;

    /* JADX INFO: renamed from: n */
    public boolean f4238n;

    /* JADX INFO: renamed from: o */
    public boolean f4239o;

    /* JADX INFO: renamed from: p */
    public boolean f4240p;

    /* JADX INFO: renamed from: q */
    public boolean f4241q;

    /* JADX INFO: renamed from: r */
    public boolean f4242r;

    /* JADX INFO: renamed from: s */
    public boolean f4243s;

    /* JADX INFO: renamed from: t */
    public boolean f4244t;

    /* JADX INFO: renamed from: u */
    public boolean f4245u;

    /* JADX INFO: renamed from: v */
    public boolean f4246v;

    /* JADX INFO: renamed from: w */
    public boolean f4247w;

    /* JADX INFO: renamed from: x */
    public boolean f4248x;

    /* JADX INFO: renamed from: y */
    public boolean f4249y;

    /* JADX INFO: renamed from: z */
    public boolean f4250z;

    /* JADX INFO: renamed from: a */
    public final Object f4225a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile int f4226b = 0;

    /* JADX INFO: renamed from: e */
    public final Handler f4229e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    public int f4237m = 0;

    public C1139c(C1145i c1145i, Context context, C1496k c1496k, C0090P c0090p, C1138b c1138b) {
        long jNextLong = new Random().nextLong();
        this.f4223F = Long.valueOf(jNextLong);
        this.f4224G = AbstractC1951k.f6657a;
        this.f4227c = "8.0.0";
        String strM2049F = m2049F();
        this.f4228d = strM2049F;
        this.f4231g = context.getApplicationContext();
        C1959m1 c1959m1M4014x = C1962n1.m4014x();
        c1959m1M4014x.m4047c();
        C1962n1.m4012v((C1962n1) c1959m1M4014x.f6719j);
        if (strM2049F != null) {
            c1959m1M4014x.m4047c();
            C1962n1.m4013w((C1962n1) c1959m1M4014x.f6719j, strM2049F);
        }
        String packageName = this.f4231g.getPackageName();
        c1959m1M4014x.m4047c();
        C1962n1.m4010t((C1962n1) c1959m1M4014x.f6719j, packageName);
        c1959m1M4014x.m4047c();
        C1962n1.m4007q((C1962n1) c1959m1M4014x.f6719j, jNextLong);
        c1959m1M4014x.m4047c();
        C1962n1.m4011u((C1962n1) c1959m1M4014x.f6719j);
        int i4 = Build.VERSION.SDK_INT;
        c1959m1M4014x.m4047c();
        C1962n1.m4004n((C1962n1) c1959m1M4014x.f6719j, i4);
        c1959m1M4014x.m4001d();
        try {
            int i5 = this.f4231g.getPackageManager().getPackageInfo(this.f4231g.getPackageName(), 0).versionCode;
            c1959m1M4014x.m4047c();
            C1962n1.m4005o((C1962n1) c1959m1M4014x.f6719j, i5);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Error getting app version code.", th);
        }
        this.f4232h = new C0072s(this.f4231g, (C1962n1) c1959m1M4014x.m4045a());
        if (c1496k == null) {
            AbstractC1987w.m4069h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f4230f = new C1134M(this.f4231g, c1496k, c0090p, this.f4232h);
        this.f4220C = c1145i;
        this.f4221D = c0090p != null;
    }

    /* JADX INFO: renamed from: F */
    public static String m2049F() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Future m2050i(Callable callable, long j4, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new RunnableC0131r(futureSubmit, 12, runnable), (long) (j4 * 0.95d));
            return futureSubmit;
        } catch (Exception e2) {
            AbstractC1987w.m4070i("BillingClient", "Async task throws exception!", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ void m2051y(C1139c c1139c, int i4) {
        c1139c.f4237m = i4;
        c1139c.f4219B = i4 >= 26;
        c1139c.f4218A = i4 >= 24;
        c1139c.f4250z = i4 >= 23;
        c1139c.f4249y = i4 >= 21;
        c1139c.f4248x = i4 >= 20;
        c1139c.f4247w = i4 >= 19;
        c1139c.f4246v = i4 >= 18;
        c1139c.f4245u = i4 >= 17;
        c1139c.f4244t = i4 >= 16;
        c1139c.f4243s = i4 >= 15;
        c1139c.f4242r = i4 >= 14;
        c1139c.f4241q = i4 >= 12;
        c1139c.f4240p = i4 >= 9;
        c1139c.f4239o = i4 >= 8;
        c1139c.f4238n = i4 >= 6;
    }

    /* JADX INFO: renamed from: z */
    public static void m2052z(C1139c c1139c, int i4) {
        if (i4 != 0) {
            c1139c.m2077s(0);
            return;
        }
        synchronized (c1139c.f4225a) {
            try {
                if (c1139c.f4226b == 3) {
                    return;
                }
                c1139c.m2077s(2);
                C1134M c1134m = c1139c.f4230f != null ? c1139c.f4230f : null;
                if (c1134m != null) {
                    boolean z4 = c1139c.f4249y;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    c1134m.f4195a = z4;
                    C1133L c1133l = (C1133L) c1134m.f4201g;
                    Context context = (Context) c1134m.f4196b;
                    c1133l.m2039a(context, intentFilter2);
                    if (!c1134m.f4195a) {
                        ((C1133L) c1134m.f4200f).m2039a(context, intentFilter);
                        return;
                    }
                    C1133L c1133l2 = (C1133L) c1134m.f4200f;
                    synchronized (c1133l2) {
                        try {
                            if (c1133l2.f4192a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(c1133l2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != c1133l2.f4193b ? 4 : 2);
                            } else {
                                context.registerReceiver(c1133l2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            c1133l2.f4192a = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final Handler m2053A() {
        return Looper.myLooper() == null ? this.f4229e : new Handler(Looper.myLooper());
    }

    /* JADX INFO: renamed from: B */
    public final C1122A m2054B(C1144h c1144h, int i4, String str, Exception exc) {
        AbstractC1987w.m4070i("BillingClient", str, exc);
        m2062K(i4, 7, c1144h, AbstractC1129H.m2034a(exc));
        return new C1122A(c1144h.f4265a, c1144h.f4267c, new ArrayList(), new ArrayList());
    }

    /* JADX INFO: renamed from: C */
    public final C1144h m2055C() {
        AbstractC1987w.m4068g("BillingClient", "Service connection is valid. No need to re-initialize.");
        C1938f1 c1938f1M3984t = C1941g1.m3984t();
        c1938f1M3984t.m4047c();
        C1941g1.m3983s((C1941g1) c1938f1M3984t.f6719j, 6);
        C1865B1 c1865b1M3815r = C1868C1.m3815r();
        c1865b1M3815r.m4047c();
        C1868C1.m3814q((C1868C1) c1865b1M3815r.f6719j);
        c1865b1M3815r.m3808d(false);
        c1865b1M3815r.m3809e();
        c1938f1M3984t.m4047c();
        C1941g1.m3982r((C1941g1) c1938f1M3984t.f6719j, (C1868C1) c1865b1M3815r.m4045a());
        m2075q((C1941g1) c1938f1M3984t.m4045a());
        return AbstractC1131J.f4172i;
    }

    /* JADX INFO: renamed from: D */
    public final C1144h m2056D() {
        int[] iArr = {0, 3};
        synchronized (this.f4225a) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (this.f4226b == iArr[i4]) {
                    return AbstractC1131J.f4173j;
                }
            }
            return AbstractC1131J.f4171h;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m2057E() {
        if (TextUtils.isEmpty(null)) {
            this.f4231g.getPackageName();
        }
    }

    /* JADX INFO: renamed from: G */
    public final C0072s m2058G(C1144h c1144h, int i4, String str, Exception exc) {
        m2062K(i4, 9, c1144h, AbstractC1129H.m2034a(exc));
        AbstractC1987w.m4070i("BillingClient", str, exc);
        return new C0072s(15, c1144h, null, false);
    }

    /* JADX INFO: renamed from: H */
    public final void m2059H(int i4, int i5, C1144h c1144h) {
        C1941g1 c1941g1 = null;
        C1935e1 c1935e1 = null;
        if (c1144h.f4265a == 0) {
            int i6 = AbstractC1129H.f4157a;
            try {
                C1938f1 c1938f1M3984t = C1941g1.m3984t();
                c1938f1M3984t.m4047c();
                C1941g1.m3983s((C1941g1) c1938f1M3984t.f6719j, 5);
                C1968p1 c1968p1M4037o = C1971q1.m4037o();
                c1968p1M4037o.m4047c();
                C1971q1.m4036n((C1971q1) c1968p1M4037o.f6719j, i5);
                C1971q1 c1971q1 = (C1971q1) c1968p1M4037o.m4045a();
                c1938f1M3984t.m4047c();
                C1941g1.m3980p((C1941g1) c1938f1M3984t.f6719j, c1971q1);
                c1941g1 = (C1941g1) c1938f1M3984t.m4045a();
            } catch (Exception e2) {
                AbstractC1987w.m4070i("BillingLogger", "Unable to create logging payload", e2);
            }
            m2075q(c1941g1);
            return;
        }
        int i7 = AbstractC1129H.f4157a;
        try {
            C1932d1 c1932d1M3974v = C1935e1.m3974v();
            C1944h1 c1944h1M3995s = C1947i1.m3995s();
            int i8 = c1144h.f4265a;
            c1944h1M3995s.m4047c();
            C1947i1.m3994r((C1947i1) c1944h1M3995s.f6719j, i8);
            String str = c1144h.f4267c;
            c1944h1M3995s.m4047c();
            C1947i1.m3991o((C1947i1) c1944h1M3995s.f6719j, str);
            c1944h1M3995s.m3988d(i4);
            c1932d1M3974v.m3959d(c1944h1M3995s);
            c1932d1M3974v.m3961f(5);
            C1968p1 c1968p1M4037o2 = C1971q1.m4037o();
            c1968p1M4037o2.m4047c();
            C1971q1.m4036n((C1971q1) c1968p1M4037o2.f6719j, i5);
            C1971q1 c1971q2 = (C1971q1) c1968p1M4037o2.m4045a();
            c1932d1M3974v.m4047c();
            C1935e1.m3970r((C1935e1) c1932d1M3974v.f6719j, c1971q2);
            c1935e1 = (C1935e1) c1932d1M3974v.m4045a();
        } catch (Exception e4) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to create logging payload", e4);
        }
        m2074p(c1935e1);
    }

    /* JADX INFO: renamed from: I */
    public final void m2060I(int i4, int i5, C1144h c1144h) {
        try {
            int i6 = AbstractC1129H.f4157a;
            m2074p(AbstractC1129H.m2035b(i4, i5, c1144h, null, EnumC1953k1.f6662j));
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m2061J(int i4, C1144h c1144h, long j4) {
        try {
            int i5 = AbstractC1129H.f4157a;
            try {
                this.f4232h.m166v(AbstractC1129H.m2035b(i4, 2, c1144h, null, EnumC1953k1.f6662j), this.f4237m, j4);
            } catch (Throwable th) {
                AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m2062K(int i4, int i5, C1144h c1144h, String str) {
        try {
            int i6 = AbstractC1129H.f4157a;
            m2074p(AbstractC1129H.m2035b(i4, i5, c1144h, str, EnumC1953k1.f6662j));
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m2063L(int i4, C1144h c1144h, long j4, boolean z4) {
        try {
            int i5 = AbstractC1129H.f4157a;
            try {
                this.f4232h.m168x(AbstractC1129H.m2035b(i4, 2, c1144h, null, EnumC1953k1.f6662j), this.f4237m, j4, z4);
            } catch (Throwable th) {
                AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m2064M(int i4, C1144h c1144h, String str, long j4, boolean z4) {
        try {
            int i5 = AbstractC1129H.f4157a;
            try {
                this.f4232h.m168x(AbstractC1129H.m2035b(i4, 2, c1144h, str, EnumC1953k1.f6662j), this.f4237m, j4, z4);
            } catch (Throwable th) {
                AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m2065N(C1144h c1144h) {
        if (Thread.interrupted()) {
            return;
        }
        this.f4229e.post(new RunnableC0131r(this, 8, c1144h));
    }

    /* JADX INFO: renamed from: a */
    public void mo2028a(C0090P c0090p, C1000t c1000t) {
        if (m2050i(new CallableC1155s(this, c0090p, c1000t, 0), 30000L, new RunnableC0131r(this, 7, c0090p), m2053A(), m2067h()) == null) {
            C1144h c1144hM2056D = m2056D();
            m2060I(25, 3, c1144hM2056D);
            c0090p.m175e(c1144hM2056D);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo2029b(C0090P c0090p, C1000t c1000t) {
        if (m2050i(new CallableC1155s(this, c0090p, c1000t, 1), 30000L, new RunnableC0131r(this, c0090p, c1000t), m2053A(), m2067h()) == null) {
            C1144h c1144hM2056D = m2056D();
            m2060I(25, 4, c1144hM2056D);
            C2054N.m4296a(AbstractC2686a.m5202q(c1144hM2056D), (C2057c) c0090p.f262j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #5 {, blocks: (B:20:0x004f, B:22:0x0053), top: B:50:0x004f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public void mo2030c() {
        ExecutorService executorService;
        try {
            int i4 = AbstractC1129H.f4157a;
            m2075q(AbstractC1129H.m2036c(12, EnumC1953k1.f6662j));
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
        synchronized (this.f4225a) {
            try {
                if (this.f4230f != null) {
                    C1134M c1134m = this.f4230f;
                    C1133L c1133l = (C1133L) c1134m.f4200f;
                    Context context = (Context) c1134m.f4196b;
                    c1133l.m2040b(context);
                    ((C1133L) c1134m.f4201g).m2040b(context);
                    try {
                        AbstractC1987w.m4068g("BillingClient", "Unbinding from service.");
                        m2079u();
                    } catch (Throwable th2) {
                        AbstractC1987w.m4070i("BillingClient", "There was an exception while unbinding from the service while ending connection!", th2);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.f4222E;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.f4222E = null;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            AbstractC1987w.m4070i("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th3);
                        } catch (Throwable th4) {
                            m2077s(3);
                            throw th4;
                        }
                    }
                    m2077s(3);
                } else {
                    AbstractC1987w.m4068g("BillingClient", "Unbinding from service.");
                    m2079u();
                    synchronized (this) {
                        executorService = this.f4222E;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.f4222E = null;
                        }
                        m2077s(3);
                    }
                }
            } catch (Throwable th5) {
                AbstractC1987w.m4070i("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th5);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x028a A[EDGE_INSN: B:116:0x028a->B:84:0x01d2 BREAK  A[LOOP:5: B:77:0x019d->B:96:0x0219]] */
    /* JADX WARN: Code duplicated, block: B:201:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:203:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:317:0x0759  */
    /* JADX WARN: Code duplicated, block: B:341:0x04ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [O1.c] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r5v10, types: [long] */
    /* JADX WARN: Type inference failed for: r5v11, types: [long] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /* JADX INFO: renamed from: d */
    public C1144h mo2031d(Activity activity, final C1142f c1142f) {
        String str;
        String str2;
        C1144h c1144hM2037a;
        C1147k c1147k;
        C1144h c1144hM2037a2;
        long j4;
        boolean z4;
        String str3;
        Future futureM2050i;
        String str4;
        ?? r6;
        ?? r4;
        ?? r7;
        ?? r5;
        int iM2654d;
        int i4;
        String string;
        String str5;
        boolean z5;
        long j5;
        long j6;
        String str6;
        boolean z6;
        int i5;
        long jNextLong = new Random().nextLong();
        if (this.f4230f == null || ((C1496k) this.f4230f.f4197c) == null) {
            C1144h c1144h = AbstractC1131J.f4162D;
            m2061J(12, c1144h, jNextLong);
            return c1144h;
        }
        if (!m2080v()) {
            C1144h c1144h2 = AbstractC1131J.f4173j;
            m2061J(2, c1144h2, jNextLong);
            m2065N(c1144h2);
            return c1144h2;
        }
        synchronized (this.f4225a) {
            try {
                if (this.f4234j != null) {
                    this.f4234j.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) c1142f.f4261f);
        AbstractC1978t abstractC1978t = (AbstractC1978t) c1142f.f4260e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            throw new ClassCastException();
        }
        C1972r c1972r = (C1972r) abstractC1978t.iterator();
        C1140d c1140d = (C1140d) (c1972r.hasNext() ? c1972r.next() : null);
        C1150n c1150n = c1140d.f4251a;
        String str7 = c1150n.f4293c;
        String str8 = c1150n.f4294d;
        if (str8.equals("subs") && !this.f4235k) {
            AbstractC1987w.m4069h("BillingClient", "Current client doesn't support subscriptions.");
            C1144h c1144h3 = AbstractC1131J.f4175l;
            m2063L(9, c1144h3, jNextLong, false);
            m2065N(c1144h3);
            return c1144h3;
        }
        if (((String) c1142f.f4257b) == null && ((String) c1142f.f4258c) == null) {
            C1125D c1125d = (C1125D) c1142f.f4259d;
            c1125d.getClass();
            if (c1125d.f4148a == 0 && !c1142f.f4256a) {
                AbstractC1978t abstractC1978t2 = (AbstractC1978t) c1142f.f4260e;
                if (abstractC1978t2 != null) {
                    int size = abstractC1978t2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                    }
                }
            } else if (!this.f4238n) {
                AbstractC1987w.m4069h("BillingClient", "Current client doesn't support extra params for buy intent.");
                C1144h c1144h4 = AbstractC1131J.f4169f;
                m2063L(18, c1144h4, jNextLong, false);
                m2065N(c1144h4);
                return c1144h4;
            }
        } else if (!this.f4238n) {
            AbstractC1987w.m4069h("BillingClient", "Current client doesn't support extra params for buy intent.");
            C1144h c1144h5 = AbstractC1131J.f4169f;
            m2063L(18, c1144h5, jNextLong, false);
            m2065N(c1144h5);
            return c1144h5;
        }
        if (arrayList.size() > 1 && !this.f4244t) {
            AbstractC1987w.m4069h("BillingClient", "Current client doesn't support multi-item purchases.");
            C1144h c1144h6 = AbstractC1131J.f4179p;
            m2063L(19, c1144h6, jNextLong, false);
            m2065N(c1144h6);
            return c1144h6;
        }
        if (!abstractC1978t.isEmpty() && !this.f4245u) {
            AbstractC1987w.m4069h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            C1144h c1144h7 = AbstractC1131J.f4181r;
            m2063L(20, c1144h7, jNextLong, false);
            m2065N(c1144h7);
            return c1144h7;
        }
        if (!((AbstractC1978t) c1142f.f4260e).isEmpty()) {
            C1140d c1140d2 = (C1140d) ((AbstractC1978t) c1142f.f4260e).get(0);
            int i7 = 1;
            str = null;
            while (true) {
                if (i7 >= ((AbstractC1978t) c1142f.f4260e).size()) {
                    str2 = str7;
                    C1150n c1150n2 = c1140d2.f4251a;
                    String strOptString = c1150n2.f4292b.optString("packageName");
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    AbstractC1978t abstractC1978t3 = (AbstractC1978t) c1142f.f4260e;
                    int size2 = abstractC1978t3.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size2) {
                            AbstractC1978t abstractC1978t4 = abstractC1978t3;
                            C1140d c1140d3 = (C1140d) abstractC1978t3.get(i8);
                            int i9 = size2;
                            C1150n c1150n3 = c1140d3.f4251a;
                            int i10 = i8;
                            String str9 = c1150n3.f4293c;
                            HashSet hashSet2 = hashSet;
                            String str10 = c1150n3.f4293c;
                            if (c1150n3.f4300j != null && c1140d3.f4252b == null) {
                                c1144hM2037a = AbstractC1131J.m2037a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str9);
                                break;
                            }
                            if (map.containsKey(str9)) {
                                c1144hM2037a = AbstractC1131J.m2037a(5, "ProductId can not be duplicated. Invalid product id: " + str10 + ".");
                                break;
                            }
                            map.put(str10, c1140d3);
                            if (!c1150n2.f4294d.equals("play_pass_subs") && !c1150n3.f4294d.equals("play_pass_subs") && !strOptString.equals(c1150n3.f4292b.optString("packageName"))) {
                                c1144hM2037a = AbstractC1131J.m2037a(5, "All products must have the same package name.");
                                break;
                            }
                            i8 = i10 + 1;
                            size2 = i9;
                            abstractC1978t3 = abstractC1978t4;
                            hashSet = hashSet2;
                        } else {
                            Iterator it2 = hashSet.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    ArrayList arrayList2 = c1150n2.f4301k;
                                    String str11 = c1140d2.f4252b;
                                    if (str11 != null && arrayList2 != null) {
                                        int size3 = arrayList2.size();
                                        int i11 = 0;
                                        do {
                                            if (i11 >= size3) {
                                                c1147k = null;
                                                break;
                                            }
                                            Object obj = arrayList2.get(i11);
                                            i11++;
                                            c1147k = (C1147k) obj;
                                        } while (!str11.equals(c1147k.f4275d));
                                        if (c1147k != null && c1147k.f4278g != null) {
                                            c1144hM2037a = AbstractC1131J.m2037a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                            break;
                                        }
                                        c1144hM2037a = AbstractC1131J.f4172i;
                                        break;
                                    }
                                    c1144hM2037a = AbstractC1131J.f4172i;
                                    break;
                                }
                                String str12 = (String) it2.next();
                                if (map.containsKey(str12)) {
                                    c1144hM2037a = AbstractC1131J.m2037a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str12 + ".");
                                    break;
                                }
                            }
                        }
                    }
                    c1144hM2037a2 = c1144hM2037a;
                    break;
                }
                C1140d c1140d4 = (C1140d) ((AbstractC1978t) c1142f.f4260e).get(i7);
                str2 = str7;
                if (!c1140d4.f4251a.f4294d.equals(c1140d2.f4251a.f4294d) && !c1140d4.f4251a.f4294d.equals("play_pass_subs")) {
                    c1144hM2037a2 = AbstractC1131J.m2037a(5, "All products should have same ProductType.");
                    break;
                }
                i7++;
                str7 = str2;
            }
        } else {
            str2 = str7;
            c1144hM2037a2 = AbstractC1131J.f4172i;
            str = null;
        }
        if (c1144hM2037a2 != AbstractC1131J.f4172i) {
            m2063L(108, c1144hM2037a2, jNextLong, false);
            m2065N(c1144hM2037a2);
            return c1144hM2037a2;
        }
        Bundle bundle = null;
        long j7 = r4;
        if (this.f4238n) {
            boolean z7 = this.f4240p;
            boolean z8 = this.f4247w;
            this.f4220C.getClass();
            boolean z9 = this.f4220C.f4268a;
            boolean z10 = this.f4221D;
            String str13 = this.f4227c;
            String str14 = this.f4228d;
            long jLongValue = this.f4223F.longValue();
            this.f4231g.getPackageName();
            int i12 = AbstractC1987w.f6721a;
            final Bundle bundle2 = new Bundle();
            AbstractC1987w.m4063b(bundle2, str13, str14, jLongValue);
            bundle2.putLong("billingClientTransactionId", j7);
            int i13 = ((C1125D) c1142f.f4259d).f4148a;
            if (i13 != 0) {
                bundle2.putInt("prorationMode", i13);
            }
            if (!TextUtils.isEmpty((String) c1142f.f4257b)) {
                bundle2.putString("accountId", (String) c1142f.f4257b);
            }
            if (!TextUtils.isEmpty((String) c1142f.f4258c)) {
                bundle2.putString("obfuscatedProfileId", (String) c1142f.f4258c);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str)));
            }
            if (!TextUtils.isEmpty((String) ((C1125D) c1142f.f4259d).f4149b)) {
                bundle2.putString("oldSkuPurchaseToken", (String) ((C1125D) c1142f.f4259d).f4149b);
            }
            if (TextUtils.isEmpty(str)) {
                str5 = str;
            } else {
                str5 = str;
                bundle2.putString("oldSkuPurchaseId", str5);
            }
            ((C1125D) c1142f.f4259d).getClass();
            if (!TextUtils.isEmpty(str5)) {
                ((C1125D) c1142f.f4259d).getClass();
                bundle2.putString("originalExternalTransactionId", str5);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle2.putString("paymentsPurchaseParams", str5);
            }
            if (z7) {
                z5 = true;
                bundle2.putBoolean("enablePendingPurchases", true);
            } else {
                z5 = true;
            }
            if (z8 && z9) {
                bundle2.putBoolean("enablePendingPurchaseForSubscriptions", z5);
            }
            if (z10) {
                bundle2.putBoolean("enableAlternativeBilling", z5);
            }
            ArrayList arrayList3 = new ArrayList();
            C1972r c1972rListIterator = ((AbstractC1978t) c1142f.f4260e).listIterator(0);
            while (c1972rListIterator.hasNext()) {
            }
            if (!arrayList3.isEmpty()) {
                C1931d0 c1931d0M3965n = C1934e0.m3965n();
                c1931d0M3965n.m4047c();
                C1934e0.m3966o((C1934e0) c1931d0M3965n.f6719j, arrayList3);
                bundle2.putByteArray("subscriptionProductReplacementParamsList", ((C1934e0) c1931d0M3965n.m4045a()).m3986a());
            }
            if (arrayList.isEmpty()) {
                ArrayList<String> arrayList4 = new ArrayList<>(abstractC1978t.size() - 1);
                ArrayList<String> arrayList5 = new ArrayList<>(abstractC1978t.size() - 1);
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<String> arrayList7 = new ArrayList<>();
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<Integer> arrayList9 = new ArrayList<>();
                int i14 = 0;
                while (i14 < abstractC1978t.size()) {
                    C1140d c1140d5 = (C1140d) abstractC1978t.get(i14);
                    C1150n c1150n4 = c1140d5.f4251a;
                    if (!c1150n4.f4298h.isEmpty()) {
                        arrayList6.add(c1150n4.f4298h);
                    }
                    arrayList7.add(c1140d5.f4252b);
                    String str15 = c1150n4.f4299i;
                    ArrayList arrayList10 = c1150n4.f4301k;
                    if (arrayList10 != null && !arrayList10.isEmpty()) {
                        ArrayList arrayList11 = c1150n4.f4301k;
                        int size4 = arrayList11.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 < size4) {
                                Object obj2 = arrayList11.get(i15);
                                int i16 = i15 + 1;
                                C1147k c1147k2 = (C1147k) obj2;
                                j6 = j7;
                                if (TextUtils.isEmpty(c1147k2.f4277f)) {
                                    i15 = i16;
                                    j7 = j6;
                                } else {
                                    str6 = c1147k2.f4277f;
                                }
                            }
                            if (!TextUtils.isEmpty(str6)) {
                                arrayList8.add(str6);
                            }
                            if (i14 > 0) {
                                arrayList4.add(((C1140d) abstractC1978t.get(i14)).f4251a.f4293c);
                                arrayList5.add(((C1140d) abstractC1978t.get(i14)).f4251a.f4294d);
                            }
                            i14++;
                            j7 = j6;
                        }
                    }
                    j6 = j7;
                    str6 = str15;
                    if (!TextUtils.isEmpty(str6)) {
                        arrayList8.add(str6);
                    }
                    if (i14 > 0) {
                        arrayList4.add(((C1140d) abstractC1978t.get(i14)).f4251a.f4293c);
                        arrayList5.add(((C1140d) abstractC1978t.get(i14)).f4251a.f4294d);
                    }
                    i14++;
                    j7 = j6;
                }
                j5 = j7;
                bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList7);
                if (!arrayList9.isEmpty()) {
                    bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList9);
                }
                if (!arrayList6.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList6);
                }
                if (!arrayList8.isEmpty()) {
                    bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList8);
                }
                if (!arrayList4.isEmpty()) {
                    bundle2.putStringArrayList("additionalSkus", arrayList4);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList5);
                }
            } else {
                ArrayList<String> arrayList12 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    it3.next().getClass();
                    throw new ClassCastException();
                }
                if (!arrayList12.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList12);
                }
                if (arrayList.size() > 1) {
                    ArrayList<String> arrayList13 = new ArrayList<>(arrayList.size() - 1);
                    ArrayList<String> arrayList14 = new ArrayList<>(arrayList.size() - 1);
                    if (1 < arrayList.size()) {
                        throw AbstractC1489d.m2664n(1, arrayList);
                    }
                    bundle2.putStringArrayList("additionalSkus", arrayList13);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList14);
                }
                j5 = j7;
            }
            if (bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f4242r) {
                C1144h c1144h8 = AbstractC1131J.f4180q;
                m2063L(21, c1144h8, j5, false);
                m2065N(c1144h8);
                return c1144h8;
            }
            j4 = j5;
            z4 = false;
            if (TextUtils.isEmpty(c1140d.f4251a.f4292b.optString("packageName"))) {
                z6 = false;
            } else {
                bundle2.putString("skuPackageName", c1140d.f4251a.f4292b.optString("packageName"));
                z6 = true;
            }
            str3 = null;
            if (!TextUtils.isEmpty(null)) {
                bundle2.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                AbstractC1987w.m4069h("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle2.putString("proxyPackage", stringExtra);
                try {
                    bundle2.putString("proxyPackageVersion", this.f4231g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle2.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.f4245u && !abstractC1978t.isEmpty()) {
                i5 = 17;
            } else if (this.f4243s && z6) {
                i5 = 15;
            } else {
                i5 = this.f4240p ? 9 : 6;
            }
            final int i17 = i5;
            final String str16 = str2;
            final String str17 = str8;
            futureM2050i = m2050i(new Callable(i17, str16, str17, c1142f, bundle2) { // from class: O1.N

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f4203b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f4204c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f4205d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Bundle f4206e;

                {
                    this.f4206e = bundle2;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleM4064c;
                    InterfaceC1927c interfaceC1927c;
                    C1139c c1139c = this.f4202a;
                    int i18 = this.f4203b;
                    String str18 = this.f4204c;
                    String str19 = this.f4205d;
                    Bundle bundle3 = this.f4206e;
                    try {
                        synchronized (c1139c.f4225a) {
                            interfaceC1927c = c1139c.f4233i;
                        }
                        if (interfaceC1927c == null) {
                            return AbstractC1987w.m4064c(107, AbstractC1131J.f4173j);
                        }
                        return ((C1921a) interfaceC1927c).m3928h(i18, c1139c.f4231g.getPackageName(), str18, str19, bundle3);
                    } catch (DeadObjectException e2) {
                        C1144h c1144h9 = AbstractC1131J.f4173j;
                        String strM2034a = AbstractC1129H.m2034a(e2);
                        bundleM4064c = AbstractC1987w.m4064c(5, c1144h9);
                        if (strM2034a != null) {
                            bundleM4064c.putString("ADDITIONAL_LOG_DETAILS", strM2034a);
                        }
                        return bundleM4064c;
                    } catch (Exception e4) {
                        C1144h c1144h10 = AbstractC1131J.f4171h;
                        String strM2034a2 = AbstractC1129H.m2034a(e4);
                        bundleM4064c = AbstractC1987w.m4064c(5, c1144h10);
                        if (strM2034a2 != null) {
                            bundleM4064c.putString("ADDITIONAL_LOG_DETAILS", strM2034a2);
                        }
                        return bundleM4064c;
                    }
                }
            }, 5000L, null, this.f4229e, m2067h());
            str4 = str17;
            bundle = bundle2;
        } else {
            j4 = j7;
            z4 = false;
            str3 = str;
            String str18 = str8;
            futureM2050i = m2050i(new CallableC1155s(this, str2, str18, 4), 5000L, null, this.f4229e, m2067h());
            str4 = str18;
        }
        try {
            if (futureM2050i == null) {
                try {
                    C1144h c1144h9 = AbstractC1131J.f4166c;
                    m2063L(25, c1144h9, j4, z4);
                    m2065N(c1144h9);
                    return c1144h9;
                } catch (CancellationException e2) {
                    e = e2;
                    r7 = z4;
                    r5 = j4;
                    AbstractC1987w.m4070i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    C1144h c1144h10 = AbstractC1131J.f4174k;
                    m2064M(4, c1144h10, AbstractC1129H.m2034a(e), r5, r7);
                    m2065N(c1144h10);
                    return c1144h10;
                } catch (TimeoutException e4) {
                    e = e4;
                    r7 = z4;
                    r5 = j4;
                    AbstractC1987w.m4070i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    C1144h c1144h11 = AbstractC1131J.f4174k;
                    m2064M(4, c1144h11, AbstractC1129H.m2034a(e), r5, r7);
                    m2065N(c1144h11);
                    return c1144h11;
                } catch (Exception e5) {
                    e = e5;
                    r6 = z4;
                    r4 = j4;
                    AbstractC1987w.m4070i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    C1144h c1144h12 = AbstractC1131J.f4173j;
                    m2064M(5, c1144h12, AbstractC1129H.m2034a(e), r4, r6);
                    m2065N(c1144h12);
                    return c1144h12;
                }
            }
            boolean z11 = z4;
            long j8 = j4;
            Bundle bundle3 = (Bundle) futureM2050i.get(5000L, TimeUnit.MILLISECONDS);
            int iM4062a = AbstractC1987w.m4062a("BillingClient", bundle3);
            String strM4067f = AbstractC1987w.m4067f("BillingClient", bundle3);
            if (iM4062a == 0) {
                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle3.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j8);
                intent2.putExtra("wasServiceAutoReconnected", z11);
                activity.startActivity(intent2);
                return AbstractC1131J.f4172i;
            }
            AbstractC1987w.m4069h("BillingClient", "Unable to buy item, Error response code: " + iM4062a);
            C1144h c1144hM2037a3 = AbstractC1131J.m2037a(iM4062a, strM4067f);
            if (bundle3 == null) {
                i4 = 1;
                iM2654d = 1;
            } else {
                try {
                    Object obj3 = bundle3.get("LOG_REASON");
                    if (obj3 != null) {
                        if (obj3 instanceof Integer) {
                            iM2654d = AbstractC1489d.m2654d(((Integer) obj3).intValue());
                            i4 = 1;
                        } else {
                            AbstractC1987w.m4069h("BillingClient", "Unexpected type for bundle log reason: " + obj3.getClass().getName());
                        }
                    }
                } catch (Throwable th2) {
                    AbstractC1987w.m4069h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                }
                i4 = 1;
                iM2654d = 1;
            }
            if (iM2654d == i4) {
                iM2654d = 23;
            }
            if (bundle3 == null) {
                string = str3;
            } else {
                try {
                    string = bundle3.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th3) {
                    AbstractC1987w.m4069h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                    string = str3;
                }
            }
            try {
                m2064M(iM2654d, c1144hM2037a3, string, j8, z11);
                m2065N(c1144hM2037a3);
                return c1144hM2037a3;
            } catch (CancellationException e6) {
                e = e6;
                r5 = j8;
                r7 = z11;
                AbstractC1987w.m4070i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                C1144h c1144h13 = AbstractC1131J.f4174k;
                m2064M(4, c1144h13, AbstractC1129H.m2034a(e), r5, r7);
                m2065N(c1144h13);
                return c1144h13;
            } catch (TimeoutException e7) {
                e = e7;
                r5 = j8;
                r7 = z11;
                AbstractC1987w.m4070i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                C1144h c1144h14 = AbstractC1131J.f4174k;
                m2064M(4, c1144h14, AbstractC1129H.m2034a(e), r5, r7);
                m2065N(c1144h14);
                return c1144h14;
            } catch (Exception e8) {
                e = e8;
                r4 = j8;
                r6 = z11;
                AbstractC1987w.m4070i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                C1144h c1144h15 = AbstractC1131J.f4173j;
                m2064M(5, c1144h15, AbstractC1129H.m2034a(e), r4, r6);
                m2065N(c1144h15);
                return c1144h15;
            }
        } catch (CancellationException e9) {
            e = e9;
            r5 = str4;
            r7 = bundle;
        } catch (TimeoutException e10) {
            e = e10;
            r5 = str4;
            r7 = bundle;
        } catch (Exception e11) {
            e = e11;
            r4 = str4;
            r6 = bundle;
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo2032e(C1151o c1151o, C1518h c1518h) {
        if (m2050i(new CallableC1155s(this, c1518h, c1151o, 2), 30000L, new RunnableC0131r(this, 14, c1518h), m2053A(), m2067h()) == null) {
            C1144h c1144hM2056D = m2056D();
            m2060I(25, 7, c1144hM2056D);
            C1972r c1972r = AbstractC1978t.f6712j;
            C1990x c1990x = C1990x.f6726m;
            c1518h.m2744b(c1144hM2056D, new C0072s(c1990x, 12, c1990x));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2066f(final Activity activity, final C0090P c0090p) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        int i4 = 16;
        if (!m2080v()) {
            m2060I(2, 16, AbstractC1131J.f4173j);
            return;
        }
        if (!this.f4249y) {
            AbstractC1987w.m4069h("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            m2060I(66, 16, AbstractC1131J.f4161C);
            return;
        }
        Handler handler = this.f4229e;
        final ResultReceiverC1158v resultReceiverC1158v = new ResultReceiverC1158v(this, handler, c0090p);
        if (m2050i(new Callable() { // from class: O1.O
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC1927c interfaceC1927c;
                C1139c c1139c = this.f4207a;
                C0090P c0090p2 = c0090p;
                Activity activity2 = activity;
                ResultReceiverC1158v resultReceiverC1158v2 = resultReceiverC1158v;
                try {
                    synchronized (c1139c.f4225a) {
                        interfaceC1927c = c1139c.f4233i;
                    }
                    if (interfaceC1927c == null) {
                        c1139c.m2073o(c0090p2, AbstractC1131J.f4173j, 107, null);
                        return null;
                    }
                    String packageName = c1139c.f4231g.getPackageName();
                    String str = c1139c.f4227c;
                    String str2 = c1139c.f4228d;
                    long jLongValue = c1139c.f4223F.longValue();
                    int i5 = AbstractC1987w.f6721a;
                    Bundle bundle = new Bundle();
                    AbstractC1987w.m4063b(bundle, str, str2, jLongValue);
                    ((C1921a) interfaceC1927c).m3933m(packageName, bundle, new BinderC1162z(new WeakReference(activity2), resultReceiverC1158v2));
                    return null;
                } catch (DeadObjectException e2) {
                    c1139c.m2073o(c0090p2, AbstractC1131J.f4173j, 74, e2);
                    return null;
                } catch (Exception e4) {
                    c1139c.m2073o(c0090p2, AbstractC1131J.f4171h, 74, e4);
                    return null;
                }
            }
        }, 30000L, new RunnableC0131r(this, i4, c0090p), handler, m2067h()) == null) {
            m2060I(25, 16, m2056D());
        } else {
            C1144h c1144h = AbstractC1131J.f4164a;
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo2033g(C2064j c2064j) {
        m2078t(c2064j);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized ExecutorService m2067h() {
        try {
            if (this.f4222E == null) {
                this.f4222E = Executors.newFixedThreadPool(AbstractC1987w.f6721a, new ThreadFactoryC1157u(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4222E;
    }

    /* JADX INFO: renamed from: j */
    public final void m2068j(C0090P c0090p, C1144h c1144h, int i4, Exception exc) {
        AbstractC1987w.m4070i("BillingClient", "Error in acknowledge purchase!", exc);
        m2062K(i4, 3, c1144h, AbstractC1129H.m2034a(exc));
        c0090p.m175e(c1144h);
    }

    /* JADX INFO: renamed from: k */
    public final void m2069k(C0090P c0090p, C1144h c1144h, int i4, Exception exc) {
        m2062K(i4, 14, c1144h, AbstractC1129H.m2034a(exc));
        C2054N.m4296a(AbstractC2686a.m5202q(c1144h), (C2057c) c0090p.f262j);
    }

    /* JADX INFO: renamed from: l */
    public final void m2070l(C0090P c0090p, C1144h c1144h, int i4, String str, Exception exc) {
        AbstractC1987w.m4070i("BillingClient", str, exc);
        m2062K(i4, 4, c1144h, AbstractC1129H.m2034a(exc));
        C2054N.m4296a(AbstractC2686a.m5202q(c1144h), (C2057c) c0090p.f262j);
    }

    /* JADX INFO: renamed from: m */
    public final void m2071m(C0090P c0090p, C1144h c1144h, int i4, Exception exc) {
        m2062K(i4, 15, c1144h, AbstractC1129H.m2034a(exc));
        c0090p.m176f(c1144h);
    }

    /* JADX INFO: renamed from: n */
    public final void m2072n(C0090P c0090p, C1144h c1144h, int i4, Exception exc) {
        AbstractC1987w.m4070i("BillingClient", "getBillingConfig got an exception.", exc);
        m2062K(i4, 13, c1144h, AbstractC1129H.m2034a(exc));
        c0090p.m177g(c1144h);
    }

    /* JADX INFO: renamed from: o */
    public final void m2073o(C0090P c0090p, C1144h c1144h, int i4, Exception exc) {
        m2062K(i4, 16, c1144h, AbstractC1129H.m2034a(exc));
        C2054N.m4296a(AbstractC2686a.m5202q(c1144h), (C2057c) c0090p.f262j);
    }

    /* JADX INFO: renamed from: p */
    public final void m2074p(C1935e1 c1935e1) {
        try {
            this.f4232h.m165u(c1935e1, this.f4237m);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m2075q(C1941g1 c1941g1) {
        try {
            C0072s c0072s = this.f4232h;
            int i4 = this.f4237m;
            c0072s.getClass();
            try {
                C1959m1 c1959m1 = (C1959m1) ((C1962n1) c0072s.f200j).m4057g();
                c1959m1.m4047c();
                C1962n1.m4006p((C1962n1) c1959m1.f6719j, i4);
                C1962n1 c1962n1 = (C1962n1) c1959m1.m4045a();
                c0072s.f200j = c1962n1;
                try {
                    c0072s.m153D(c1941g1, c1962n1);
                } catch (Throwable th) {
                    AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th3);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m2076r(int i4, C1144h c1144h) {
        try {
            int i5 = AbstractC1129H.f4157a;
            C1932d1 c1932d1 = (C1932d1) AbstractC1129H.m2035b(i4, 6, c1144h, null, EnumC1953k1.f6662j).m4057g();
            C1865B1 c1865b1M3815r = C1868C1.m3815r();
            c1865b1M3815r.m3808d(false);
            c1865b1M3815r.m3809e();
            c1932d1.m3960e(c1865b1M3815r);
            m2074p((C1935e1) c1932d1.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2077s(int i4) {
        String str;
        String str2;
        synchronized (this.f4225a) {
            try {
                if (this.f4226b == 3) {
                    return;
                }
                int i5 = this.f4226b;
                if (i5 == 0) {
                    str = "DISCONNECTED";
                } else if (i5 != 1) {
                    str = i5 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i4 == 0) {
                    str2 = "DISCONNECTED";
                } else if (i4 != 1) {
                    str2 = i4 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                AbstractC1987w.m4068g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.f4226b = i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2078t(C2064j c2064j) {
        int i4;
        C1144h c1144hM2055C;
        synchronized (this.f4225a) {
            try {
                if (m2082x()) {
                    c1144hM2055C = m2055C();
                } else if (this.f4226b == 1) {
                    AbstractC1987w.m4069h("BillingClient", "Client is already in the process of connecting to billing service.");
                    c1144hM2055C = AbstractC1131J.f4167d;
                    m2076r(37, c1144hM2055C);
                } else if (this.f4226b == 3) {
                    AbstractC1987w.m4069h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    c1144hM2055C = AbstractC1131J.f4173j;
                    m2076r(38, c1144hM2055C);
                } else {
                    m2077s(1);
                    m2079u();
                    AbstractC1987w.m4068g("BillingClient", "Starting in-app billing setup.");
                    this.f4234j = new ServiceConnectionC1160x(this, c2064j);
                    C1963o c1963o = this.f4234j.f4325b;
                    c1963o.f6684c = 0L;
                    c1963o.f6683b = false;
                    c1963o.m4015a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> listQueryIntentServices = this.f4231g.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i4 = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        i4 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                AbstractC1987w.m4069h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.f4227c);
                                synchronized (this.f4225a) {
                                    try {
                                        if (this.f4226b == 2) {
                                            c1144hM2055C = m2055C();
                                        } else if (this.f4226b != 1) {
                                            AbstractC1987w.m4069h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                            c1144hM2055C = AbstractC1131J.f4173j;
                                            m2076r(105, c1144hM2055C);
                                        } else {
                                            ServiceConnectionC1160x serviceConnectionC1160x = this.f4234j;
                                            if (this.f4231g.bindService(intent2, serviceConnectionC1160x, 1)) {
                                                AbstractC1987w.m4068g("BillingClient", "Service was bonded successfully.");
                                                c1144hM2055C = null;
                                            } else {
                                                AbstractC1987w.m4069h("BillingClient", "Connection to Billing service is blocked.");
                                                i4 = 39;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        } else {
                            AbstractC1987w.m4069h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    m2077s(0);
                    AbstractC1987w.m4068g("BillingClient", "Billing service unavailable on device.");
                    c1144hM2055C = AbstractC1131J.f4165b;
                    m2076r(i4, c1144hM2055C);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1144hM2055C != null) {
            c2064j.m4300b(c1144hM2055C);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2079u() {
        synchronized (this.f4225a) {
            if (this.f4234j != null) {
                try {
                    this.f4231g.unbindService(this.f4234j);
                    this.f4233i = null;
                    this.f4234j = null;
                } catch (Throwable th) {
                    try {
                        AbstractC1987w.m4070i("BillingClient", "There was an exception while unbinding service!", th);
                        this.f4233i = null;
                        this.f4234j = null;
                    } catch (Throwable th2) {
                        this.f4233i = null;
                        this.f4234j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2080v() {
        try {
            AbstractC1987w.m4068g("BillingClient", "Already connected or not opted into auto reconnection.");
            C1144h c1144h = AbstractC1131J.f4172i;
            TimeUnit.MILLISECONDS.getClass();
            int i4 = c1144h.f4265a;
            if (i4 == 0) {
                AbstractC1987w.m4068g("BillingClient", "Reconnection succeeded with result: " + i4);
            } else {
                AbstractC1987w.m4069h("BillingClient", "Reconnection failed with result: " + i4);
            }
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            AbstractC1987w.m4070i("BillingClient", "Error during reconnection attempt: ", e2);
        }
        return m2082x();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m2081w() {
        AbstractC2686a abstractC2686a = this.f4224G;
        if (abstractC2686a == null) {
            throw new NullPointerException("ticker");
        }
        long jMo3996T = abstractC2686a.mo3996T();
        long j4 = 30000;
        int i4 = 1;
        long jConvert = 30000;
        while (i4 <= 3) {
            try {
                if (Math.max(0L, jConvert) <= 0) {
                    AbstractC1987w.m4069h("BillingClient", "No time remaining for reconnection attempt.");
                    return m2082x();
                }
                AbstractC1987w.m4068g("BillingClient", "Already connected or not opted into auto reconnection.");
                C1144h c1144h = AbstractC1131J.f4172i;
                TimeUnit.MILLISECONDS.getClass();
                int i5 = c1144h.f4265a;
                if (i5 == 0) {
                    AbstractC1987w.m4068g("BillingClient", "Reconnection succeeded with result: " + i5);
                    return m2082x();
                }
                AbstractC1987w.m4069h("BillingClient", "Reconnection failed with result: " + i5);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long jMo3996T2 = (abstractC2686a.mo3996T() - jMo3996T) + 0;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                jConvert = j4 - timeUnit.convert(jMo3996T2, timeUnit2);
                long j5 = j4;
                long jPow = ((long) Math.pow(2.0d, i4 - 1)) * 1000;
                if (jConvert < jPow) {
                    AbstractC1987w.m4069h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return m2082x();
                }
                if (i4 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jConvert = j5 - timeUnit.convert((abstractC2686a.mo3996T() - jMo3996T) + 0, timeUnit2);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        AbstractC1987w.m4070i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i4++;
                j4 = j5;
            } catch (Exception e4) {
                if (e4 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                AbstractC1987w.m4070i("BillingClient", "Error during reconnection attempt: ", e4);
            }
        }
        AbstractC1987w.m4069h("BillingClient", "Max retries reached.");
        return m2082x();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m2082x() {
        boolean z4;
        synchronized (this.f4225a) {
            try {
                z4 = false;
                if (this.f4226b == 2 && this.f4233i != null && this.f4234j != null) {
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public C1139c(C1145i c1145i, Context context, C1496k c1496k, C1138b c1138b) {
        long jNextLong = new Random().nextLong();
        this.f4223F = Long.valueOf(jNextLong);
        this.f4224G = AbstractC1951k.f6657a;
        this.f4227c = "8.0.0";
        String strM2049F = m2049F();
        this.f4228d = strM2049F;
        this.f4231g = context.getApplicationContext();
        C1959m1 c1959m1M4014x = C1962n1.m4014x();
        c1959m1M4014x.m4047c();
        C1962n1.m4012v((C1962n1) c1959m1M4014x.f6719j);
        if (strM2049F != null) {
            c1959m1M4014x.m4047c();
            C1962n1.m4013w((C1962n1) c1959m1M4014x.f6719j, strM2049F);
        }
        String packageName = this.f4231g.getPackageName();
        c1959m1M4014x.m4047c();
        C1962n1.m4010t((C1962n1) c1959m1M4014x.f6719j, packageName);
        c1959m1M4014x.m4047c();
        C1962n1.m4007q((C1962n1) c1959m1M4014x.f6719j, jNextLong);
        c1959m1M4014x.m4047c();
        C1962n1.m4011u((C1962n1) c1959m1M4014x.f6719j);
        int i4 = Build.VERSION.SDK_INT;
        c1959m1M4014x.m4047c();
        C1962n1.m4004n((C1962n1) c1959m1M4014x.f6719j, i4);
        c1959m1M4014x.m4001d();
        try {
            int i5 = this.f4231g.getPackageManager().getPackageInfo(this.f4231g.getPackageName(), 0).versionCode;
            c1959m1M4014x.m4047c();
            C1962n1.m4005o((C1962n1) c1959m1M4014x.f6719j, i5);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Error getting app version code.", th);
        }
        this.f4232h = new C0072s(this.f4231g, (C1962n1) c1959m1M4014x.m4045a());
        if (c1496k == null) {
            AbstractC1987w.m4069h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f4230f = new C1134M(this.f4231g, c1496k, null, this.f4232h);
        this.f4220C = c1145i;
        this.f4221D = false;
        this.f4231g.getPackageName();
    }

    public C1139c(Context context, C1138b c1138b) {
        long jNextLong = new Random().nextLong();
        this.f4223F = Long.valueOf(jNextLong);
        this.f4224G = AbstractC1951k.f6657a;
        this.f4227c = "8.0.0";
        String strM2049F = m2049F();
        this.f4228d = strM2049F;
        this.f4231g = context.getApplicationContext();
        C1959m1 c1959m1M4014x = C1962n1.m4014x();
        c1959m1M4014x.m4047c();
        C1962n1.m4012v((C1962n1) c1959m1M4014x.f6719j);
        if (strM2049F != null) {
            c1959m1M4014x.m4047c();
            C1962n1.m4013w((C1962n1) c1959m1M4014x.f6719j, strM2049F);
        }
        String packageName = this.f4231g.getPackageName();
        c1959m1M4014x.m4047c();
        C1962n1.m4010t((C1962n1) c1959m1M4014x.f6719j, packageName);
        c1959m1M4014x.m4047c();
        C1962n1.m4007q((C1962n1) c1959m1M4014x.f6719j, jNextLong);
        c1959m1M4014x.m4047c();
        C1962n1.m4011u((C1962n1) c1959m1M4014x.f6719j);
        int i4 = Build.VERSION.SDK_INT;
        c1959m1M4014x.m4047c();
        C1962n1.m4004n((C1962n1) c1959m1M4014x.f6719j, i4);
        c1959m1M4014x.m4001d();
        try {
            int i5 = this.f4231g.getPackageManager().getPackageInfo(this.f4231g.getPackageName(), 0).versionCode;
            c1959m1M4014x.m4047c();
            C1962n1.m4005o((C1962n1) c1959m1M4014x.f6719j, i5);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Error getting app version code.", th);
        }
        this.f4232h = new C0072s(this.f4231g, (C1962n1) c1959m1M4014x.m4045a());
        this.f4231g.getPackageName();
    }

    public C1139c(C1145i c1145i, Context context, C1138b c1138b) {
        long jNextLong = new Random().nextLong();
        this.f4223F = Long.valueOf(jNextLong);
        this.f4224G = AbstractC1951k.f6657a;
        this.f4227c = "8.0.0";
        String strM2049F = m2049F();
        this.f4228d = strM2049F;
        this.f4231g = context.getApplicationContext();
        C1959m1 c1959m1M4014x = C1962n1.m4014x();
        c1959m1M4014x.m4047c();
        C1962n1.m4012v((C1962n1) c1959m1M4014x.f6719j);
        if (strM2049F != null) {
            c1959m1M4014x.m4047c();
            C1962n1.m4013w((C1962n1) c1959m1M4014x.f6719j, strM2049F);
        }
        String packageName = this.f4231g.getPackageName();
        c1959m1M4014x.m4047c();
        C1962n1.m4010t((C1962n1) c1959m1M4014x.f6719j, packageName);
        c1959m1M4014x.m4047c();
        C1962n1.m4007q((C1962n1) c1959m1M4014x.f6719j, jNextLong);
        c1959m1M4014x.m4047c();
        C1962n1.m4011u((C1962n1) c1959m1M4014x.f6719j);
        int i4 = Build.VERSION.SDK_INT;
        c1959m1M4014x.m4047c();
        C1962n1.m4004n((C1962n1) c1959m1M4014x.f6719j, i4);
        c1959m1M4014x.m4001d();
        try {
            int i5 = this.f4231g.getPackageManager().getPackageInfo(this.f4231g.getPackageName(), 0).versionCode;
            c1959m1M4014x.m4047c();
            C1962n1.m4005o((C1962n1) c1959m1M4014x.f6719j, i5);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Error getting app version code.", th);
        }
        this.f4232h = new C0072s(this.f4231g, (C1962n1) c1959m1M4014x.m4045a());
        AbstractC1987w.m4069h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f4230f = new C1134M(this.f4231g, null, null, this.f4232h);
        this.f4220C = c1145i;
        this.f4231g.getPackageName();
    }
}
