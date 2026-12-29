package p068O1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1876F0;
import com.google.android.gms.internal.play_billing.C1877F1;
import com.google.android.gms.internal.play_billing.C1880G1;
import com.google.android.gms.internal.play_billing.C1883H1;
import com.google.android.gms.internal.play_billing.C1886I1;
import com.google.android.gms.internal.play_billing.C1889J1;
import com.google.android.gms.internal.play_billing.C1909U;
import com.google.android.gms.internal.play_billing.C1919Z;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1941g1;
import com.google.android.gms.internal.play_billing.C1962n1;
import com.google.android.gms.internal.play_billing.EnumC1905S;
import com.google.android.gms.internal.play_billing.EnumC1953k1;
import com.google.android.gms.internal.play_billing.InterfaceC1945i;
import com.google.android.gms.internal.play_billing.InterfaceFutureC1913W;
import com.google.android.gms.internal.play_billing.RunnableC1907T;
import com.google.android.gms.internal.play_billing.RunnableC1915X;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p011C0.C0072s;
import p013C2.C0090P;
import p053K3.C1000t;
import p106Y2.C1496k;
import p108Z0.InterfaceC1510a;
import p109Z1.C1518h;
import p133e3.C2064j;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: O1.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1128G extends C1139c {

    /* JADX INFO: renamed from: H */
    public final Context f4152H;

    /* JADX INFO: renamed from: I */
    public volatile int f4153I;

    /* JADX INFO: renamed from: J */
    public volatile InterfaceC1945i f4154J;

    /* JADX INFO: renamed from: K */
    public volatile ServiceConnectionC1127F f4155K;

    /* JADX INFO: renamed from: L */
    public volatile ScheduledExecutorService f4156L;

    public C1128G(Context context, C1138b c1138b) {
        super(context, c1138b);
        this.f4153I = 0;
        this.f4152H = context;
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceFutureC1913W m2023O(int i4) {
        if (!m2027V()) {
            AbstractC1987w.m4069h("BillingClientTesting", "Billing Override Service is not ready.");
            m2024P(94, 28, AbstractC1131J.m2037a(-1, "Billing Override Service connection is disconnected."));
            return new C1909U(0);
        }
        C1125D c1125d = new C1125D(i4, this);
        C1880G1 c1880g1 = new C1880G1();
        c1880g1.f6547c = new C1889J1();
        C1886I1 c1886i1 = new C1886I1(c1880g1);
        c1880g1.f6546b = c1886i1;
        c1880g1.f6545a = C1125D.class;
        try {
            c1125d.m2018d(c1880g1);
            c1880g1.f6545a = "billingOverrideService.getBillingOverride";
            return c1886i1;
        } catch (Exception e2) {
            C1876F0 c1876f0 = new C1876F0(e2);
            AbstractC2686a abstractC2686a = C1877F1.f6535n;
            C1883H1 c1883h1 = c1886i1.f6558j;
            if (abstractC2686a.mo3819Y(c1883h1, null, c1876f0)) {
                C1877F1.m3821c(c1883h1);
            }
            return c1886i1;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m2024P(int i4, int i5, C1144h c1144h) {
        int i6 = AbstractC1129H.f4157a;
        C1935e1 c1935e1M2035b = AbstractC1129H.m2035b(i4, i5, c1144h, null, EnumC1953k1.f6662j);
        Objects.requireNonNull(c1935e1M2035b, "ApiFailure should not be null");
        this.f4232h.m164t(c1935e1M2035b);
    }

    /* JADX INFO: renamed from: Q */
    public final void m2025Q(int i4) {
        int i5 = AbstractC1129H.f4157a;
        C1941g1 c1941g1M2036c = AbstractC1129H.m2036c(i4, EnumC1953k1.f6662j);
        Objects.requireNonNull(c1941g1M2036c, "ApiSuccess should not be null");
        C0072s c0072s = this.f4232h;
        c0072s.getClass();
        try {
            c0072s.m153D(c1941g1M2036c, (C1962n1) c0072s.f200j);
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m2026R(int i4, InterfaceC1510a interfaceC1510a, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        InterfaceFutureC1913W interfaceFutureC1913WM2023O = m2023O(i4);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.f4156L == null) {
                    this.f4156L = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.f4156L;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!interfaceFutureC1913WM2023O.isDone()) {
            C1919Z c1919z = new C1919Z();
            c1919z.f6627p = interfaceFutureC1913WM2023O;
            RunnableC1915X runnableC1915X = new RunnableC1915X();
            runnableC1915X.f6626i = c1919z;
            c1919z.f6628q = scheduledExecutorService.schedule(runnableC1915X, 28500L, timeUnit);
            interfaceFutureC1913WM2023O.mo3824a(runnableC1915X, EnumC1905S.f6606i);
            interfaceFutureC1913WM2023O = c1919z;
        }
        C1122A c1122a = new C1122A(this, i4, interfaceC1510a, runnable);
        interfaceFutureC1913WM2023O.mo3824a(new RunnableC1907T(interfaceFutureC1913WM2023O, c1122a), m2067h());
    }

    /* JADX INFO: renamed from: V */
    public final synchronized boolean m2027V() {
        return (this.f4153I != 2 || this.f4154J == null || this.f4155K == null) ? false : true;
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: a */
    public final void mo2028a(C0090P c0090p, C1000t c1000t) {
        m2026R(3, new C1123B(2, c0090p), new RunnableC1124C(this, c1000t, c0090p, 2));
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: b */
    public final void mo2029b(C0090P c0090p, C1000t c1000t) {
        m2026R(4, new C1123B(c0090p, c1000t), new RunnableC1124C(this, c1000t, c0090p, 1));
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: c */
    public final void mo2030c() {
        synchronized (this) {
            m2025Q(27);
            try {
                try {
                    if (this.f4155K != null && this.f4154J != null) {
                        AbstractC1987w.m4068g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.f4152H.unbindService(this.f4155K);
                        this.f4155K = new ServiceConnectionC1127F(this);
                    }
                    this.f4154J = null;
                    if (this.f4156L != null) {
                        this.f4156L.shutdownNow();
                        this.f4156L = null;
                    }
                } catch (RuntimeException e2) {
                    AbstractC1987w.m4070i("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e2);
                }
                this.f4153I = 3;
            } catch (Throwable th) {
                this.f4153I = 3;
                throw th;
            }
        }
        super.mo2030c();
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: d */
    public final C1144h mo2031d(Activity activity, C1142f c1142f) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) m2023O(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e2) {
            m2024P(102, 28, AbstractC1131J.f4163E);
            AbstractC1987w.m4070i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e2);
        } catch (Exception e4) {
            if (e4 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            m2024P(95, 28, AbstractC1131J.f4163E);
            AbstractC1987w.m4070i("BillingClientTesting", "An error occurred while retrieving billing override.", e4);
        }
        if (iIntValue > 0) {
            C1144h c1144hM2037a = AbstractC1131J.m2037a(iIntValue, "Billing override value was set by a license tester.");
            m2024P(93, 2, c1144hM2037a);
            m2065N(c1144hM2037a);
            return c1144hM2037a;
        }
        try {
            return super.mo2031d(activity, c1142f);
        } catch (Exception e5) {
            C1144h c1144h = AbstractC1131J.f4171h;
            m2024P(103, 2, c1144h);
            AbstractC1987w.m4070i("BillingClientTesting", "An internal error occurred.", e5);
            return c1144h;
        }
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: e */
    public final void mo2032e(C1151o c1151o, C1518h c1518h) {
        m2026R(7, new C1123B(0, c1518h), new RunnableC1124C(this, c1151o, c1518h, 0));
    }

    @Override // p068O1.C1139c
    /* JADX INFO: renamed from: g */
    public final void mo2033g(C2064j c2064j) {
        synchronized (this) {
            if (m2027V()) {
                AbstractC1987w.m4068g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                m2025Q(26);
            } else {
                int i4 = 1;
                if (this.f4153I == 1) {
                    AbstractC1987w.m4069h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.f4153I == 3) {
                    AbstractC1987w.m4069h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    m2024P(38, 26, AbstractC1131J.m2037a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.f4153I = 1;
                    AbstractC1987w.m4068g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.f4155K = new ServiceConnectionC1127F(this);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.f4152H;
                    List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i4 = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                AbstractC1987w.m4069h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.f4155K, 1)) {
                                    AbstractC1987w.m4068g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    AbstractC1987w.m4069h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i4 = 39;
                        }
                    }
                    this.f4153I = 0;
                    AbstractC1987w.m4068g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    m2024P(i4, 26, AbstractC1131J.m2037a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        m2078t(c2064j);
    }

    public C1128G(C1145i c1145i, Context context, C1138b c1138b) {
        super(c1145i, context, c1138b);
        this.f4153I = 0;
        this.f4152H = context;
    }

    public C1128G(C1145i c1145i, Context context, C1496k c1496k, C1138b c1138b) {
        super(c1145i, context, c1496k, c1138b);
        this.f4153I = 0;
        this.f4152H = context;
    }

    public C1128G(C1145i c1145i, Context context, C1496k c1496k, C0090P c0090p, C1138b c1138b) {
        super(c1145i, context, c1496k, c0090p, c1138b);
        this.f4153I = 0;
        this.f4152H = context;
    }
}
