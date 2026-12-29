package p155j2;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC1859a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import p008B2.C0039g;
import p013C2.RunnableC0136w;
import p018D2.RunnableC0334o3;
import p068O1.C1142f;
import p074P2.C1235d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p110Z2.C1522a;
import p111a.AbstractC1541a;
import p146h2.C2142a;
import p146h2.C2144c;
import p146h2.C2145d;
import p151i2.AbstractC2228f;
import p151i2.C2233k;
import p151i2.InterfaceC2225c;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;
import p160k2.AbstractC2433r;
import p160k2.C2422g;
import p170m2.C2539d;
import p176o.C2596e;
import p176o.C2597f;
import p197s2.HandlerC3065d;
import p210v2.C3200a;
import p215w2.C3272a;
import p220x2.C3337b;

/* JADX INFO: renamed from: j2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2326k implements InterfaceC2229g, InterfaceC2230h {

    /* JADX INFO: renamed from: b */
    public final InterfaceC2225c f8080b;

    /* JADX INFO: renamed from: c */
    public final C2317b f8081c;

    /* JADX INFO: renamed from: d */
    public final C1522a f8082d;

    /* JADX INFO: renamed from: g */
    public final int f8085g;

    /* JADX INFO: renamed from: h */
    public final BinderC2334s f8086h;

    /* JADX INFO: renamed from: i */
    public boolean f8087i;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2319d f8091m;

    /* JADX INFO: renamed from: a */
    public final LinkedList f8079a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final HashSet f8083e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashMap f8084f = new HashMap();

    /* JADX INFO: renamed from: j */
    public final ArrayList f8088j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public C2142a f8089k = null;

    /* JADX INFO: renamed from: l */
    public int f8090l = 0;

    public C2326k(C2319d c2319d, AbstractC2228f abstractC2228f) {
        this.f8091m = c2319d;
        Looper looper = c2319d.f8076m.getLooper();
        C0039g c0039gM4398a = abstractC2228f.m4398a();
        C1235d c1235d = new C1235d((C2597f) c0039gM4398a.f98j, (String) c0039gM4398a.f99k, (String) c0039gM4398a.f100l);
        AbstractC1541a abstractC1541a = (AbstractC1541a) abstractC2228f.f7673c.f5312j;
        AbstractC2433r.m4773b(abstractC1541a);
        InterfaceC2225c interfaceC2225cMo2852q = abstractC1541a.mo2852q(abstractC2228f.f7671a, looper, c1235d, abstractC2228f.f7674d, this, this);
        String str = abstractC2228f.f7672b;
        if (str != null && (interfaceC2225cMo2852q instanceof AbstractC1859a)) {
            ((AbstractC1859a) interfaceC2225cMo2852q).f6490r = str;
        }
        if (str != null && (interfaceC2225cMo2852q instanceof AbstractServiceConnectionC2323h)) {
            AbstractC1489d.m2671u(interfaceC2225cMo2852q);
            throw null;
        }
        this.f8080b = interfaceC2225cMo2852q;
        this.f8081c = abstractC2228f.f7675e;
        this.f8082d = new C1522a(9);
        this.f8085g = abstractC2228f.f7676f;
        if (!interfaceC2225cMo2852q.mo3792i()) {
            this.f8086h = null;
            return;
        }
        Context context = c2319d.f8068e;
        HandlerC3065d handlerC3065d = c2319d.f8076m;
        C0039g c0039gM4398a2 = abstractC2228f.m4398a();
        this.f8086h = new BinderC2334s(context, handlerC3065d, new C1235d((C2597f) c0039gM4398a2.f98j, (String) c0039gM4398a2.f99k, (String) c0039gM4398a2.f100l));
    }

    @Override // p151i2.InterfaceC2229g
    /* JADX INFO: renamed from: a */
    public final void mo4400a(int i4) {
        Looper looperMyLooper = Looper.myLooper();
        HandlerC3065d handlerC3065d = this.f8091m.f8076m;
        if (looperMyLooper == handlerC3065d.getLooper()) {
            m4506i(i4);
        } else {
            handlerC3065d.post(new RunnableC0334o3(this, i4));
        }
    }

    @Override // p151i2.InterfaceC2229g
    /* JADX INFO: renamed from: b */
    public final void mo4401b() {
        Looper looperMyLooper = Looper.myLooper();
        HandlerC3065d handlerC3065d = this.f8091m.f8076m;
        if (looperMyLooper == handlerC3065d.getLooper()) {
            m4505h();
        } else {
            handlerC3065d.post(new RunnableC0136w(9, this));
        }
    }

    @Override // p151i2.InterfaceC2230h
    /* JADX INFO: renamed from: c */
    public final void mo4402c(C2142a c2142a) {
        m4512o(c2142a, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m4501d(C2142a c2142a) {
        HashSet hashSet = this.f8083e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (AbstractC2433r.m4775d(c2142a, C2142a.f7400m)) {
                this.f8080b.mo3790g();
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4502e(Status status) {
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        m4503f(status, null, false);
    }

    /* JADX INFO: renamed from: f */
    public final void m4503f(Status status, Exception exc, boolean z4) {
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f8079a.iterator();
        while (it.hasNext()) {
            AbstractC2330o abstractC2330o = (AbstractC2330o) it.next();
            if (!z4 || abstractC2330o.f8096a == 2) {
                if (status != null) {
                    abstractC2330o.mo4518c(status);
                } else {
                    abstractC2330o.mo4519d(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4504g() {
        LinkedList linkedList = this.f8079a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC2330o abstractC2330o = (AbstractC2330o) arrayList.get(i4);
            if (!this.f8080b.isConnected()) {
                return;
            }
            if (m4508k(abstractC2330o)) {
                linkedList.remove(abstractC2330o);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4505h() {
        C2319d c2319d = this.f8091m;
        AbstractC2433r.m4772a(c2319d.f8076m);
        this.f8089k = null;
        m4501d(C2142a.f7400m);
        HandlerC3065d handlerC3065d = c2319d.f8076m;
        if (this.f8087i) {
            C2317b c2317b = this.f8081c;
            handlerC3065d.removeMessages(11, c2317b);
            handlerC3065d.removeMessages(9, c2317b);
            this.f8087i = false;
        }
        Iterator it = this.f8084f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        m4504g();
        m4507j();
    }

    /* JADX INFO: renamed from: i */
    public final void m4506i(int i4) {
        C2319d c2319d = this.f8091m;
        HandlerC3065d handlerC3065d = c2319d.f8076m;
        AbstractC2433r.m4772a(c2319d.f8076m);
        this.f8089k = null;
        this.f8087i = true;
        String strMo3791h = this.f8080b.mo3791h();
        C1522a c1522a = this.f8082d;
        c1522a.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i4 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i4 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strMo3791h != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strMo3791h);
        }
        c1522a.m2754I(true, new Status(20, sb.toString(), null, null));
        C2317b c2317b = this.f8081c;
        handlerC3065d.sendMessageDelayed(Message.obtain(handlerC3065d, 9, c2317b), 5000L);
        handlerC3065d.sendMessageDelayed(Message.obtain(handlerC3065d, 11, c2317b), 120000L);
        ((SparseIntArray) c2319d.f8070g.f5312j).clear();
        Iterator it = this.f8084f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4507j() {
        C2319d c2319d = this.f8091m;
        HandlerC3065d handlerC3065d = c2319d.f8076m;
        C2317b c2317b = this.f8081c;
        handlerC3065d.removeMessages(12, c2317b);
        handlerC3065d.sendMessageDelayed(handlerC3065d.obtainMessage(12, c2317b), c2319d.f8064a);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4508k(AbstractC2330o abstractC2330o) {
        C2144c c2144c;
        if (abstractC2330o == null) {
            C1522a c1522a = this.f8082d;
            InterfaceC2225c interfaceC2225c = this.f8080b;
            abstractC2330o.mo4521f(c1522a, interfaceC2225c.mo3792i());
            try {
                abstractC2330o.mo4520e(this);
                return true;
            } catch (DeadObjectException unused) {
                mo4400a(1);
                interfaceC2225c.mo3786b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        C2144c[] c2144cArrMo4517b = abstractC2330o.mo4517b(this);
        if (c2144cArrMo4517b == null || c2144cArrMo4517b.length == 0) {
            c2144c = null;
            break;
        }
        C2144c[] c2144cArrMo3789f = this.f8080b.mo3789f();
        if (c2144cArrMo3789f == null) {
            c2144cArrMo3789f = new C2144c[0];
        }
        C2596e c2596e = new C2596e(c2144cArrMo3789f.length);
        for (C2144c c2144c2 : c2144cArrMo3789f) {
            c2596e.put(c2144c2.f7408i, Long.valueOf(c2144c2.m4326a()));
        }
        int length = c2144cArrMo4517b.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                c2144c = null;
                break;
            }
            c2144c = c2144cArrMo4517b[i4];
            Long l4 = (Long) c2596e.get(c2144c.f7408i);
            if (l4 == null || l4.longValue() < c2144c.m4326a()) {
                break;
            }
            i4++;
        }
        if (c2144c == null) {
            C1522a c1522a2 = this.f8082d;
            InterfaceC2225c interfaceC2225c2 = this.f8080b;
            abstractC2330o.mo4521f(c1522a2, interfaceC2225c2.mo3792i());
            try {
                abstractC2330o.mo4520e(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo4400a(1);
                interfaceC2225c2.mo3786b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.f8080b.getClass().getName() + " could not execute call because it requires feature (" + c2144c.f7408i + ", " + c2144c.m4326a() + ").");
        if (!this.f8091m.f8077n || !abstractC2330o.mo4516a(this)) {
            abstractC2330o.mo4519d(new C2233k(c2144c));
            return true;
        }
        C2327l c2327l = new C2327l(this.f8081c, c2144c);
        int iIndexOf = this.f8088j.indexOf(c2327l);
        if (iIndexOf >= 0) {
            C2327l c2327l2 = (C2327l) this.f8088j.get(iIndexOf);
            this.f8091m.f8076m.removeMessages(15, c2327l2);
            HandlerC3065d handlerC3065d = this.f8091m.f8076m;
            handlerC3065d.sendMessageDelayed(Message.obtain(handlerC3065d, 15, c2327l2), 5000L);
        } else {
            this.f8088j.add(c2327l);
            HandlerC3065d handlerC3065d2 = this.f8091m.f8076m;
            handlerC3065d2.sendMessageDelayed(Message.obtain(handlerC3065d2, 15, c2327l), 5000L);
            HandlerC3065d handlerC3065d3 = this.f8091m.f8076m;
            handlerC3065d3.sendMessageDelayed(Message.obtain(handlerC3065d3, 16, c2327l), 120000L);
            C2142a c2142a = new C2142a(2, null);
            if (!m4509l(c2142a)) {
                this.f8091m.m4498b(c2142a, this.f8085g);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4509l(C2142a c2142a) {
        synchronized (C2319d.f8062q) {
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m4510m() {
        C2319d c2319d = this.f8091m;
        AbstractC2433r.m4772a(c2319d.f8076m);
        InterfaceC2225c interfaceC2225c = this.f8080b;
        if (interfaceC2225c.isConnected() || interfaceC2225c.mo3788e()) {
            return;
        }
        try {
            C1522a c1522a = c2319d.f8070g;
            Context context = c2319d.f8068e;
            SparseIntArray sparseIntArray = (SparseIntArray) c1522a.f5312j;
            AbstractC2433r.m4773b(context);
            int iMo4397d = interfaceC2225c.mo4397d();
            int iM4333b = ((SparseIntArray) c1522a.f5312j).get(iMo4397d, -1);
            if (iM4333b == -1) {
                iM4333b = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= sparseIntArray.size()) {
                        iM4333b = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i4);
                    if (iKeyAt > iMo4397d && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (iM4333b == -1) {
                    iM4333b = ((C2145d) c1522a.f5313k).m4333b(context, iMo4397d);
                }
                sparseIntArray.put(iMo4397d, iM4333b);
            }
            if (iM4333b != 0) {
                C2142a c2142a = new C2142a(iM4333b, null);
                Log.w("GoogleApiManager", "The service for " + interfaceC2225c.getClass().getName() + " is not available: " + c2142a.toString());
                m4512o(c2142a, null);
                return;
            }
            C1142f c1142f = new C1142f();
            c1142f.f4261f = c2319d;
            c1142f.f4259d = null;
            c1142f.f4260e = null;
            c1142f.f4256a = false;
            c1142f.f4257b = interfaceC2225c;
            c1142f.f4258c = this.f8081c;
            if (interfaceC2225c.mo3792i()) {
                BinderC2334s binderC2334s = this.f8086h;
                AbstractC2433r.m4773b(binderC2334s);
                Handler handler = binderC2334s.f8111c;
                C1235d c1235d = binderC2334s.f8114f;
                C3272a c3272a = binderC2334s.f8115g;
                if (c3272a != null) {
                    c3272a.disconnect();
                }
                c1235d.f4539f = Integer.valueOf(System.identityHashCode(binderC2334s));
                binderC2334s.f8115g = (C3272a) binderC2334s.f8112d.mo2852q(binderC2334s.f8110b, handler.getLooper(), c1235d, (C3200a) c1235d.f4538e, binderC2334s, binderC2334s);
                binderC2334s.f8116h = c1142f;
                Set set = binderC2334s.f8113e;
                if (set == null || set.isEmpty()) {
                    handler.post(new RunnableC0136w(11, binderC2334s));
                } else {
                    C3272a c3272a2 = binderC2334s.f8115g;
                    c3272a2.getClass();
                    c3272a2.mo3787c(new C2422g(c3272a2));
                }
            }
            try {
                interfaceC2225c.mo3787c(c1142f);
            } catch (SecurityException e2) {
                m4512o(new C2142a(10), e2);
            }
        } catch (IllegalStateException e4) {
            m4512o(new C2142a(10), e4);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4511n(AbstractC2330o abstractC2330o) {
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        boolean zIsConnected = this.f8080b.isConnected();
        LinkedList linkedList = this.f8079a;
        if (zIsConnected) {
            if (m4508k(abstractC2330o)) {
                m4507j();
                return;
            } else {
                linkedList.add(abstractC2330o);
                return;
            }
        }
        linkedList.add(abstractC2330o);
        C2142a c2142a = this.f8089k;
        if (c2142a == null || c2142a.f7402j == 0 || c2142a.f7403k == null) {
            m4510m();
        } else {
            m4512o(c2142a, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m4512o(C2142a c2142a, RuntimeException runtimeException) {
        C3272a c3272a;
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        BinderC2334s binderC2334s = this.f8086h;
        if (binderC2334s != null && (c3272a = binderC2334s.f8115g) != null) {
            c3272a.disconnect();
        }
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        this.f8089k = null;
        ((SparseIntArray) this.f8091m.f8070g.f5312j).clear();
        m4501d(c2142a);
        if ((this.f8080b instanceof C2539d) && c2142a.f7402j != 24) {
            C2319d c2319d = this.f8091m;
            c2319d.f8065b = true;
            HandlerC3065d handlerC3065d = c2319d.f8076m;
            handlerC3065d.sendMessageDelayed(handlerC3065d.obtainMessage(19), 300000L);
        }
        if (c2142a.f7402j == 4) {
            m4502e(C2319d.f8061p);
            return;
        }
        if (this.f8079a.isEmpty()) {
            this.f8089k = c2142a;
            return;
        }
        if (runtimeException != null) {
            AbstractC2433r.m4772a(this.f8091m.f8076m);
            m4503f(null, runtimeException, false);
            return;
        }
        if (!this.f8091m.f8077n) {
            m4502e(C2319d.m4495c(this.f8081c, c2142a));
            return;
        }
        m4503f(C2319d.m4495c(this.f8081c, c2142a), null, true);
        if (this.f8079a.isEmpty() || m4509l(c2142a) || this.f8091m.m4498b(c2142a, this.f8085g)) {
            return;
        }
        if (c2142a.f7402j == 18) {
            this.f8087i = true;
        }
        if (!this.f8087i) {
            m4502e(C2319d.m4495c(this.f8081c, c2142a));
            return;
        }
        C2319d c2319d2 = this.f8091m;
        C2317b c2317b = this.f8081c;
        HandlerC3065d handlerC3065d2 = c2319d2.f8076m;
        handlerC3065d2.sendMessageDelayed(Message.obtain(handlerC3065d2, 9, c2317b), 5000L);
    }

    /* JADX INFO: renamed from: p */
    public final void m4513p(C2142a c2142a) {
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        InterfaceC2225c interfaceC2225c = this.f8080b;
        interfaceC2225c.mo3786b("onSignInFailed for " + interfaceC2225c.getClass().getName() + " with " + String.valueOf(c2142a));
        m4512o(c2142a, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m4514q() {
        AbstractC2433r.m4772a(this.f8091m.f8076m);
        Status status = C2319d.f8060o;
        m4502e(status);
        this.f8082d.m2754I(false, status);
        for (AbstractC2322g abstractC2322g : (AbstractC2322g[]) this.f8084f.keySet().toArray(new AbstractC2322g[0])) {
            m4511n(new C2336u(new C3337b()));
        }
        m4501d(new C2142a(4));
        InterfaceC2225c interfaceC2225c = this.f8080b;
        if (interfaceC2225c.isConnected()) {
            interfaceC2225c.mo3793j(new C1496k(28, this));
        }
    }
}
