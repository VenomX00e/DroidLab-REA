package p068O1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.AbstractBinderC1924b;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1862A1;
import com.google.android.gms.internal.play_billing.C1865B1;
import com.google.android.gms.internal.play_billing.C1868C1;
import com.google.android.gms.internal.play_billing.C1921a;
import com.google.android.gms.internal.play_billing.C1932d1;
import com.google.android.gms.internal.play_billing.C1935e1;
import com.google.android.gms.internal.play_billing.C1938f1;
import com.google.android.gms.internal.play_billing.C1941g1;
import com.google.android.gms.internal.play_billing.C1944h1;
import com.google.android.gms.internal.play_billing.C1947i1;
import com.google.android.gms.internal.play_billing.C1950j1;
import com.google.android.gms.internal.play_billing.C1963o;
import com.google.android.gms.internal.play_billing.C1995y1;
import com.google.android.gms.internal.play_billing.C1998z1;
import com.google.android.gms.internal.play_billing.InterfaceC1927c;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p011C0.C0072s;
import p013C2.RunnableC0136w;
import p133e3.C2064j;
import p183p2.AbstractC2686a;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: O1.x */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1160x implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final C2064j f4324a;

    /* JADX INFO: renamed from: b */
    public final C1963o f4325b;

    /* JADX INFO: renamed from: c */
    public final C1963o f4326c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1139c f4327d;

    public ServiceConnectionC1160x(C1139c c1139c, C2064j c2064j) {
        this.f4327d = c1139c;
        AbstractC2686a abstractC2686a = c1139c.f4224G;
        this.f4325b = new C1963o(abstractC2686a);
        this.f4326c = new C1963o(abstractC2686a);
        this.f4324a = c2064j;
    }

    /* JADX INFO: renamed from: a */
    public final Long m2090a(boolean z4) {
        if (z4) {
            C1963o c1963o = this.f4325b;
            if (!c1963o.f6683b) {
                return null;
            }
            long jMo3996T = c1963o.f6682a.mo3996T();
            if (!c1963o.f6683b) {
                throw new IllegalStateException("This stopwatch is already stopped.");
            }
            c1963o.f6683b = false;
            long j4 = (jMo3996T - c1963o.f6685d) + c1963o.f6684c;
            c1963o.f6684c = j4;
            return Long.valueOf(TimeUnit.MILLISECONDS.convert(j4, TimeUnit.NANOSECONDS));
        }
        C1963o c1963o2 = this.f4326c;
        if (!c1963o2.f6683b) {
            return null;
        }
        long jMo3996T2 = c1963o2.f6682a.mo3996T();
        if (!c1963o2.f6683b) {
            throw new IllegalStateException("This stopwatch is already stopped.");
        }
        c1963o2.f6683b = false;
        long j5 = (jMo3996T2 - c1963o2.f6685d) + c1963o2.f6684c;
        c1963o2.f6684c = j5;
        return Long.valueOf(TimeUnit.MILLISECONDS.convert(j5, TimeUnit.NANOSECONDS));
    }

    /* JADX INFO: renamed from: b */
    public final void m2091b(C1144h c1144h, int i4, String str, boolean z4) {
        try {
            C1944h1 c1944h1M3995s = C1947i1.m3995s();
            int i5 = c1144h.f4265a;
            c1944h1M3995s.m4047c();
            C1947i1.m3994r((C1947i1) c1944h1M3995s.f6719j, i5);
            String str2 = c1144h.f4267c;
            c1944h1M3995s.m4047c();
            C1947i1.m3991o((C1947i1) c1944h1M3995s.f6719j, str2);
            c1944h1M3995s.m3988d(i4);
            if (str != null) {
                c1944h1M3995s.m4047c();
                C1947i1.m3990n((C1947i1) c1944h1M3995s.f6719j, str);
            }
            Long lM2090a = m2090a(z4);
            C1139c c1139c = this.f4327d;
            if (!z4) {
                C1995y1 c1995y1M4084p = C1998z1.m4084p();
                c1995y1M4084p.m4047c();
                C1998z1.m4082n((C1998z1) c1995y1M4084p.f6719j, (C1947i1) c1944h1M3995s.m4045a());
                if (lM2090a != null) {
                    long jLongValue = lM2090a.longValue();
                    c1995y1M4084p.m4047c();
                    C1998z1.m4083o((C1998z1) c1995y1M4084p.f6719j, jLongValue);
                }
                c1139c.f4232h.m150A((C1998z1) c1995y1M4084p.m4045a());
                return;
            }
            C1865B1 c1865b1M3815r = C1868C1.m3815r();
            c1865b1M3815r.m3808d(false);
            c1865b1M3815r.m3809e();
            if (lM2090a != null) {
                long jLongValue2 = lM2090a.longValue();
                c1865b1M3815r.m4047c();
                C1868C1.m3813p((C1868C1) c1865b1M3815r.f6719j, jLongValue2);
            }
            C1932d1 c1932d1M3974v = C1935e1.m3974v();
            c1932d1M3974v.m3959d(c1944h1M3995s);
            c1932d1M3974v.m3961f(6);
            c1932d1M3974v.m3960e(c1865b1M3815r);
            c1139c.m2074p((C1935e1) c1932d1M3974v.m4045a());
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2092c(C1144h c1144h) {
        C1139c c1139c = this.f4327d;
        synchronized (c1139c.f4225a) {
            try {
                if (c1139c.f4226b == 3) {
                    return;
                }
                try {
                    this.f4324a.m4300b(c1144h);
                } catch (Throwable th) {
                    AbstractC1987w.m4070i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z4;
        AbstractC1987w.m4069h("BillingClient", "Billing service died.");
        try {
            C1139c c1139c = this.f4327d;
            synchronized (c1139c.f4225a) {
                z4 = true;
                if (c1139c.f4226b != 1) {
                    z4 = false;
                }
            }
            if (z4) {
                C0072s c0072s = c1139c.f4232h;
                C1932d1 c1932d1M3974v = C1935e1.m3974v();
                c1932d1M3974v.m3961f(6);
                C1944h1 c1944h1M3995s = C1947i1.m3995s();
                c1944h1M3995s.m3988d(110);
                c1932d1M3974v.m3959d(c1944h1M3995s);
                C1865B1 c1865b1M3815r = C1868C1.m3815r();
                c1865b1M3815r.m3808d(false);
                c1865b1M3815r.m3809e();
                c1932d1M3974v.m3960e(c1865b1M3815r);
                c0072s.m164t((C1935e1) c1932d1M3974v.m4045a());
            } else {
                c1139c.f4232h.m170z(C1950j1.m3997n());
            }
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
        C1139c c1139c2 = this.f4327d;
        synchronized (c1139c2.f4225a) {
            if (c1139c2.f4226b != 3 && c1139c2.f4226b != 0) {
                c1139c2.m2077s(0);
                c1139c2.m2079u();
                try {
                    this.f4324a.m4299a();
                } catch (Throwable th2) {
                    AbstractC1987w.m4070i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1927c c1921a;
        AbstractC1987w.m4068g("BillingClient", "Billing service connected.");
        C1139c c1139c = this.f4327d;
        synchronized (c1139c.f4225a) {
            try {
                if (c1139c.f4226b == 3) {
                    return;
                }
                int i4 = AbstractBinderC1924b.f6637b;
                if (iBinder == null) {
                    c1921a = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    c1921a = iInterfaceQueryLocalInterface instanceof InterfaceC1927c ? (InterfaceC1927c) iInterfaceQueryLocalInterface : new C1921a(iBinder, "com.android.vending.billing.IInAppBillingService", 0);
                }
                c1139c.f4233i = c1921a;
                if (C1139c.m2050i(new Callable() { // from class: O1.w
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundle;
                        InterfaceC1927c interfaceC1927c;
                        int i5;
                        int i6;
                        ServiceConnectionC1160x serviceConnectionC1160x = this.f4323a;
                        C1139c c1139c2 = serviceConnectionC1160x.f4327d;
                        synchronized (c1139c2.f4225a) {
                            try {
                                if (c1139c2.f4226b == 3) {
                                    return null;
                                }
                                boolean z4 = c1139c2.f4226b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    bundle.putString("accountName", null);
                                    AbstractC1987w.m4063b(bundle, c1139c2.f4227c, c1139c2.f4228d, c1139c2.f4223F.longValue());
                                }
                                synchronized (c1139c2.f4225a) {
                                    interfaceC1927c = c1139c2.f4233i;
                                }
                                if (interfaceC1927c == null) {
                                    C1139c c1139c3 = serviceConnectionC1160x.f4327d;
                                    c1139c3.m2077s(0);
                                    C1144h c1144h = AbstractC1131J.f4173j;
                                    c1139c3.m2076r(107, c1144h);
                                    serviceConnectionC1160x.m2092c(c1144h);
                                    return null;
                                }
                                C1139c c1139c4 = serviceConnectionC1160x.f4327d;
                                String packageName = c1139c4.f4231g.getPackageName();
                                int iM3924d = 3;
                                int i7 = 25;
                                while (true) {
                                    if (i7 < 3) {
                                        i7 = 0;
                                        break;
                                    }
                                    if (bundle == null) {
                                        try {
                                            C1921a c1921a2 = (C1921a) interfaceC1927c;
                                            Parcel parcelM3956a = c1921a2.m3956a();
                                            parcelM3956a.writeInt(i7);
                                            parcelM3956a.writeString(packageName);
                                            parcelM3956a.writeString("subs");
                                            Parcel parcelM3957b = c1921a2.m3957b(parcelM3956a, 1);
                                            int i8 = parcelM3957b.readInt();
                                            parcelM3957b.recycle();
                                            iM3924d = i8;
                                        } catch (Exception e2) {
                                            AbstractC1987w.m4070i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e2);
                                            boolean z5 = e2 instanceof DeadObjectException;
                                            if (z5) {
                                                i5 = 91;
                                            } else if (e2 instanceof RemoteException) {
                                                i5 = 90;
                                            } else {
                                                i5 = e2 instanceof SecurityException ? 92 : 42;
                                            }
                                            String strM2034a = AbstractC2864i.m5503a(i5, 42) ? AbstractC1129H.m2034a(e2) : null;
                                            serviceConnectionC1160x.f4327d.m2077s(0);
                                            serviceConnectionC1160x.m2091b(z5 ? AbstractC1131J.f4173j : AbstractC1131J.f4171h, i5, strM2034a, z4);
                                            serviceConnectionC1160x.m2092c(z5 ? AbstractC1131J.f4173j : AbstractC1131J.f4171h);
                                        }
                                    } else {
                                        iM3924d = ((C1921a) interfaceC1927c).m3924d(i7, packageName, "subs", bundle);
                                    }
                                    if (iM3924d == 0) {
                                        AbstractC1987w.m4068g("BillingClient", "highestLevelSupportedForSubs: " + i7);
                                        break;
                                    }
                                    i7--;
                                }
                                c1139c4.f4236l = i7 >= 5;
                                c1139c4.f4235k = i7 >= 3;
                                if (i7 < 3) {
                                    AbstractC1987w.m4068g("BillingClient", "In-app billing API does not support subscription on this device.");
                                    i6 = 9;
                                } else {
                                    i6 = 1;
                                }
                                for (int i9 = 25; i9 >= 3; i9--) {
                                    if (bundle == null) {
                                        C1921a c1921a3 = (C1921a) interfaceC1927c;
                                        Parcel parcelM3956a2 = c1921a3.m3956a();
                                        parcelM3956a2.writeInt(i9);
                                        parcelM3956a2.writeString(packageName);
                                        parcelM3956a2.writeString("inapp");
                                        Parcel parcelM3957b2 = c1921a3.m3957b(parcelM3956a2, 1);
                                        int i10 = parcelM3957b2.readInt();
                                        parcelM3957b2.recycle();
                                        iM3924d = i10;
                                    } else {
                                        iM3924d = ((C1921a) interfaceC1927c).m3924d(i9, packageName, "inapp", bundle);
                                    }
                                    if (iM3924d == 0) {
                                        c1139c4.f4237m = i9;
                                        AbstractC1987w.m4068g("BillingClient", "mHighestLevelSupportedForInApp: " + i9);
                                        break;
                                    }
                                }
                                C1139c.m2051y(c1139c4, c1139c4.f4237m);
                                if (c1139c4.f4237m < 3) {
                                    AbstractC1987w.m4069h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                    i6 = 36;
                                }
                                C1139c.m2052z(c1139c4, iM3924d);
                                if (iM3924d != 0) {
                                    C1144h c1144h2 = AbstractC1131J.f4165b;
                                    serviceConnectionC1160x.m2091b(c1144h2, i6, null, z4);
                                    serviceConnectionC1160x.m2092c(c1144h2);
                                    return null;
                                }
                                try {
                                    Long lM2090a = serviceConnectionC1160x.m2090a(z4);
                                    if (z4) {
                                        C1938f1 c1938f1M3984t = C1941g1.m3984t();
                                        c1938f1M3984t.m4047c();
                                        C1941g1.m3983s((C1941g1) c1938f1M3984t.f6719j, 6);
                                        C1865B1 c1865b1M3815r = C1868C1.m3815r();
                                        c1865b1M3815r.m3808d(false);
                                        c1865b1M3815r.m3809e();
                                        if (lM2090a != null) {
                                            long jLongValue = lM2090a.longValue();
                                            c1865b1M3815r.m4047c();
                                            C1868C1.m3813p((C1868C1) c1865b1M3815r.f6719j, jLongValue);
                                        }
                                        C1139c c1139c5 = serviceConnectionC1160x.f4327d;
                                        c1938f1M3984t.m4047c();
                                        C1941g1.m3982r((C1941g1) c1938f1M3984t.f6719j, (C1868C1) c1865b1M3815r.m4045a());
                                        c1139c5.m2075q((C1941g1) c1938f1M3984t.m4045a());
                                    } else {
                                        C1995y1 c1995y1M4084p = C1998z1.m4084p();
                                        C1944h1 c1944h1M3995s = C1947i1.m3995s();
                                        c1944h1M3995s.m4047c();
                                        C1947i1.m3994r((C1947i1) c1944h1M3995s.f6719j, 0);
                                        c1995y1M4084p.m4047c();
                                        C1998z1.m4082n((C1998z1) c1995y1M4084p.f6719j, (C1947i1) c1944h1M3995s.m4045a());
                                        if (lM2090a != null) {
                                            long jLongValue2 = lM2090a.longValue();
                                            c1995y1M4084p.m4047c();
                                            C1998z1.m4083o((C1998z1) c1995y1M4084p.f6719j, jLongValue2);
                                        }
                                        serviceConnectionC1160x.f4327d.f4232h.m150A((C1998z1) c1995y1M4084p.m4045a());
                                    }
                                } catch (Throwable th) {
                                    AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
                                }
                                serviceConnectionC1160x.m2092c(AbstractC1131J.f4172i);
                                return null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }, 30000L, new RunnableC0136w(5, this), c1139c.m2053A(), c1139c.m2067h()) == null) {
                    C1144h c1144hM2056D = c1139c.m2056D();
                    c1139c.m2076r(25, c1144hM2056D);
                    m2092c(c1144hM2056D);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z4;
        AbstractC1987w.m4069h("BillingClient", "Billing service disconnected.");
        try {
            C1139c c1139c = this.f4327d;
            synchronized (c1139c.f4225a) {
                z4 = true;
                if (c1139c.f4226b != 1) {
                    z4 = false;
                }
            }
            if (z4) {
                C0072s c0072s = c1139c.f4232h;
                C1932d1 c1932d1M3974v = C1935e1.m3974v();
                c1932d1M3974v.m3961f(6);
                C1944h1 c1944h1M3995s = C1947i1.m3995s();
                c1944h1M3995s.m3988d(109);
                c1932d1M3974v.m3959d(c1944h1M3995s);
                C1865B1 c1865b1M3815r = C1868C1.m3815r();
                c1865b1M3815r.m3808d(false);
                c1865b1M3815r.m3809e();
                c1932d1M3974v.m3960e(c1865b1M3815r);
                c0072s.m164t((C1935e1) c1932d1M3974v.m4045a());
            } else {
                c1139c.f4232h.m151B(C1862A1.m3805n());
            }
        } catch (Throwable th) {
            AbstractC1987w.m4070i("BillingClient", "Unable to log.", th);
        }
        C1963o c1963o = this.f4326c;
        c1963o.f6684c = 0L;
        c1963o.f6683b = false;
        c1963o.m4015a();
        C1139c c1139c2 = this.f4327d;
        synchronized (c1139c2.f4225a) {
            try {
                if (c1139c2.f4226b == 3) {
                    return;
                }
                c1139c2.m2077s(0);
                try {
                    this.f4324a.m4299a();
                } catch (Throwable th2) {
                    AbstractC1987w.m4070i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
