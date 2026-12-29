package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p013C2.RunnableC0136w;
import p033G2.C0641j;
import p074P2.C1235d;
import p106Y2.C1496k;
import p146h2.AbstractC2146e;
import p146h2.C2142a;
import p146h2.C2144c;
import p146h2.C2145d;
import p151i2.InterfaceC2225c;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;
import p155j2.C2326k;
import p160k2.AbstractC2430o;
import p160k2.AbstractC2433r;
import p160k2.BinderC2435t;
import p160k2.C2414B;
import p160k2.C2415C;
import p160k2.C2419d;
import p160k2.C2422g;
import p160k2.C2432q;
import p160k2.C2437v;
import p160k2.C2438w;
import p160k2.C2439x;
import p160k2.C2440y;
import p160k2.HandlerC2434s;
import p160k2.InterfaceC2417b;
import p160k2.InterfaceC2420e;
import p160k2.ServiceConnectionC2436u;
import p193r2.C3003d;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1859a implements InterfaceC2225c {

    /* JADX INFO: renamed from: x */
    public static final C2144c[] f6472x = new C2144c[0];

    /* JADX INFO: renamed from: a */
    public volatile String f6473a;

    /* JADX INFO: renamed from: b */
    public C0641j f6474b;

    /* JADX INFO: renamed from: c */
    public final Context f6475c;

    /* JADX INFO: renamed from: d */
    public final C2414B f6476d;

    /* JADX INFO: renamed from: e */
    public final HandlerC2434s f6477e;

    /* JADX INFO: renamed from: f */
    public final Object f6478f;

    /* JADX INFO: renamed from: g */
    public final Object f6479g;

    /* JADX INFO: renamed from: h */
    public C2432q f6480h;

    /* JADX INFO: renamed from: i */
    public InterfaceC2417b f6481i;

    /* JADX INFO: renamed from: j */
    public IInterface f6482j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f6483k;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC2436u f6484l;

    /* JADX INFO: renamed from: m */
    public int f6485m;

    /* JADX INFO: renamed from: n */
    public final C2422g f6486n;

    /* JADX INFO: renamed from: o */
    public final C2422g f6487o;

    /* JADX INFO: renamed from: p */
    public final int f6488p;

    /* JADX INFO: renamed from: q */
    public final String f6489q;

    /* JADX INFO: renamed from: r */
    public volatile String f6490r;

    /* JADX INFO: renamed from: s */
    public C2142a f6491s;

    /* JADX INFO: renamed from: t */
    public boolean f6492t;

    /* JADX INFO: renamed from: u */
    public volatile C2439x f6493u;

    /* JADX INFO: renamed from: v */
    public final AtomicInteger f6494v;

    /* JADX INFO: renamed from: w */
    public final Set f6495w;

    public AbstractC1859a(Context context, Looper looper, int i4, C1235d c1235d, InterfaceC2229g interfaceC2229g, InterfaceC2230h interfaceC2230h) {
        synchronized (C2414B.f8362g) {
            try {
                if (C2414B.f8363h == null) {
                    C2414B.f8363h = new C2414B(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C2414B c2414b = C2414B.f8363h;
        Object obj = C2145d.f7411b;
        AbstractC2433r.m4773b(interfaceC2229g);
        AbstractC2433r.m4773b(interfaceC2230h);
        C2422g c2422g = new C2422g(interfaceC2229g);
        C2422g c2422g2 = new C2422g(interfaceC2230h);
        String str = (String) c1235d.f4537d;
        this.f6473a = null;
        this.f6478f = new Object();
        this.f6479g = new Object();
        this.f6483k = new ArrayList();
        this.f6485m = 1;
        this.f6491s = null;
        this.f6492t = false;
        this.f6493u = null;
        this.f6494v = new AtomicInteger(0);
        AbstractC2433r.m4774c(context, "Context must not be null");
        this.f6475c = context;
        AbstractC2433r.m4774c(looper, "Looper must not be null");
        AbstractC2433r.m4774c(c2414b, "Supervisor must not be null");
        this.f6476d = c2414b;
        this.f6477e = new HandlerC2434s(this, looper);
        this.f6488p = i4;
        this.f6486n = c2422g;
        this.f6487o = c2422g2;
        this.f6489q = str;
        Set set = (Set) c1235d.f4535b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f6495w = set;
    }

    /* JADX INFO: renamed from: s */
    public static /* bridge */ /* synthetic */ boolean m3784s(AbstractC1859a abstractC1859a, int i4, int i5, IInterface iInterface) {
        synchronized (abstractC1859a.f6478f) {
            try {
                if (abstractC1859a.f6485m != i4) {
                    return false;
                }
                abstractC1859a.m3802t(i5, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: a */
    public final Set mo3785a() {
        return mo3792i() ? this.f6495w : Collections.EMPTY_SET;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: b */
    public final void mo3786b(String str) {
        this.f6473a = str;
        disconnect();
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: c */
    public final void mo3787c(InterfaceC2417b interfaceC2417b) {
        this.f6481i = interfaceC2417b;
        m3802t(2, null);
    }

    @Override // p151i2.InterfaceC2225c
    public final void disconnect() {
        this.f6494v.incrementAndGet();
        synchronized (this.f6483k) {
            try {
                int size = this.f6483k.size();
                for (int i4 = 0; i4 < size; i4++) {
                    AbstractC2430o abstractC2430o = (AbstractC2430o) this.f6483k.get(i4);
                    synchronized (abstractC2430o) {
                        abstractC2430o.f8429a = null;
                    }
                }
                this.f6483k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f6479g) {
            this.f6480h = null;
        }
        m3802t(1, null);
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: e */
    public final boolean mo3788e() {
        boolean z4;
        synchronized (this.f6478f) {
            int i4 = this.f6485m;
            z4 = true;
            if (i4 != 2 && i4 != 3) {
                z4 = false;
            }
        }
        return z4;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: f */
    public final C2144c[] mo3789f() {
        C2439x c2439x = this.f6493u;
        if (c2439x == null) {
            return null;
        }
        return c2439x.f8448j;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: g */
    public final void mo3790g() {
        if (!isConnected() || this.f6474b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: h */
    public final String mo3791h() {
        return this.f6473a;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: i */
    public boolean mo3792i() {
        return false;
    }

    @Override // p151i2.InterfaceC2225c
    public final boolean isConnected() {
        boolean z4;
        synchronized (this.f6478f) {
            z4 = this.f6485m == 4;
        }
        return z4;
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: j */
    public final void mo3793j(C1496k c1496k) {
        ((C2326k) c1496k.f5212j).f8091m.f8076m.post(new RunnableC0136w(10, c1496k));
    }

    @Override // p151i2.InterfaceC2225c
    /* JADX INFO: renamed from: k */
    public final void mo3794k(InterfaceC2420e interfaceC2420e, Set set) {
        Bundle bundleMo3797n = mo3797n();
        String str = this.f6490r;
        int i4 = AbstractC2146e.f7413a;
        Scope[] scopeArr = C2419d.f8379w;
        Bundle bundle = new Bundle();
        int i5 = this.f6488p;
        C2144c[] c2144cArr = C2419d.f8380x;
        C2419d c2419d = new C2419d(6, i5, i4, null, null, scopeArr, bundle, null, c2144cArr, c2144cArr, true, 0, false, str);
        c2419d.f8384l = this.f6475c.getPackageName();
        c2419d.f8387o = bundleMo3797n;
        if (set != null) {
            c2419d.f8386n = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo3792i()) {
            c2419d.f8388p = new Account("<<default account>>", "com.google");
            if (interfaceC2420e != null) {
                c2419d.f8385m = ((C2415C) interfaceC2420e).f8371a;
            }
        }
        c2419d.f8389q = f6472x;
        c2419d.f8390r = mo3796m();
        if (this instanceof C3003d) {
            c2419d.f8393u = true;
        }
        try {
            synchronized (this.f6479g) {
                try {
                    C2432q c2432q = this.f6480h;
                    if (c2432q != null) {
                        c2432q.m4771a(new BinderC2435t(this, this.f6494v.get()), c2419d);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i6 = this.f6494v.get();
            HandlerC2434s handlerC2434s = this.f6477e;
            handlerC2434s.sendMessage(handlerC2434s.obtainMessage(6, i6, 3));
        } catch (RemoteException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i7 = this.f6494v.get();
            C2437v c2437v = new C2437v(this, 8, null, null);
            HandlerC2434s handlerC2434s2 = this.f6477e;
            handlerC2434s2.sendMessage(handlerC2434s2.obtainMessage(1, i7, -1, c2437v));
        } catch (SecurityException e5) {
            throw e5;
        } catch (RuntimeException e6) {
            e = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i8 = this.f6494v.get();
            C2437v c2437v2 = new C2437v(this, 8, null, null);
            HandlerC2434s handlerC2434s3 = this.f6477e;
            handlerC2434s3.sendMessage(handlerC2434s3.obtainMessage(1, i8, -1, c2437v2));
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract IInterface mo3795l(IBinder iBinder);

    /* JADX INFO: renamed from: m */
    public C2144c[] mo3796m() {
        return f6472x;
    }

    /* JADX INFO: renamed from: n */
    public Bundle mo3797n() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: o */
    public final IInterface m3798o() {
        IInterface iInterface;
        synchronized (this.f6478f) {
            try {
                if (this.f6485m == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f6482j;
                AbstractC2433r.m4774c(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: p */
    public abstract String mo3799p();

    /* JADX INFO: renamed from: q */
    public abstract String mo3800q();

    /* JADX INFO: renamed from: r */
    public boolean mo3801r() {
        return mo4397d() >= 211700000;
    }

    /* JADX INFO: renamed from: t */
    public final void m3802t(int i4, IInterface iInterface) {
        C0641j c0641j;
        if ((i4 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f6478f) {
            try {
                this.f6485m = i4;
                this.f6482j = iInterface;
                if (i4 == 1) {
                    ServiceConnectionC2436u serviceConnectionC2436u = this.f6484l;
                    if (serviceConnectionC2436u != null) {
                        C2414B c2414b = this.f6476d;
                        String str = (String) this.f6474b.f2672j;
                        AbstractC2433r.m4773b(str);
                        this.f6474b.getClass();
                        if (this.f6489q == null) {
                            this.f6475c.getClass();
                        }
                        c2414b.m4758a(str, serviceConnectionC2436u, this.f6474b.f2671i);
                        this.f6484l = null;
                    }
                } else if (i4 == 2 || i4 == 3) {
                    ServiceConnectionC2436u serviceConnectionC2436u2 = this.f6484l;
                    if (serviceConnectionC2436u2 != null && (c0641j = this.f6474b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) c0641j.f2672j) + " on com.google.android.gms");
                        C2414B c2414b2 = this.f6476d;
                        String str2 = (String) this.f6474b.f2672j;
                        AbstractC2433r.m4773b(str2);
                        this.f6474b.getClass();
                        if (this.f6489q == null) {
                            this.f6475c.getClass();
                        }
                        c2414b2.m4758a(str2, serviceConnectionC2436u2, this.f6474b.f2671i);
                        this.f6494v.incrementAndGet();
                    }
                    ServiceConnectionC2436u serviceConnectionC2436u3 = new ServiceConnectionC2436u(this, this.f6494v.get());
                    this.f6484l = serviceConnectionC2436u3;
                    String strMo3800q = mo3800q();
                    boolean zMo3801r = mo3801r();
                    this.f6474b = new C0641j(strMo3800q, zMo3801r);
                    if (zMo3801r && mo4397d() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f6474b.f2672j)));
                    }
                    C2414B c2414b3 = this.f6476d;
                    String str3 = (String) this.f6474b.f2672j;
                    AbstractC2433r.m4773b(str3);
                    this.f6474b.getClass();
                    String name = this.f6489q;
                    if (name == null) {
                        name = this.f6475c.getClass().getName();
                    }
                    if (!c2414b3.m4759b(new C2440y(str3, this.f6474b.f2671i), serviceConnectionC2436u3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.f6474b.f2672j) + " on com.google.android.gms");
                        int i5 = this.f6494v.get();
                        C2438w c2438w = new C2438w(this, 16);
                        HandlerC2434s handlerC2434s = this.f6477e;
                        handlerC2434s.sendMessage(handlerC2434s.obtainMessage(7, i5, -1, c2438w));
                    }
                } else if (i4 == 4) {
                    AbstractC2433r.m4773b(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
