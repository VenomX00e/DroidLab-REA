package p006B0;

import java.util.HashMap;
import java.util.LinkedHashSet;
import p146h2.C2148g;
import p156j3.AbstractC2349l;
import p173n1.C2571p;
import p178o1.C2661a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: B0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0030b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f71a;

    /* JADX INFO: renamed from: b */
    public int f72b;

    /* JADX INFO: renamed from: c */
    public int f73c;

    /* JADX INFO: renamed from: d */
    public int f74d;

    /* JADX INFO: renamed from: e */
    public final Object f75e;

    /* JADX INFO: renamed from: f */
    public Object f76f;

    /* JADX INFO: renamed from: g */
    public Object f77g;

    public C0030b() {
        this.f71a = 0;
        this.f75e = new C2148g(13);
        this.f76f = new HashMap(0, 0.75f);
        this.f77g = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public Object m66a(Object obj) {
        synchronized (((C2148g) this.f75e)) {
            Object obj2 = ((HashMap) this.f76f).get(obj);
            if (obj2 == null) {
                this.f74d++;
                return null;
            }
            ((LinkedHashSet) this.f77g).remove(obj);
            ((LinkedHashSet) this.f77g).add(obj);
            this.f73c++;
            return obj2;
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m67b(Object obj, Object obj2) {
        Object objPut;
        Object objM4546R;
        Object obj3;
        if (obj == null) {
            throw null;
        }
        synchronized (((C2148g) this.f75e)) {
            try {
                this.f72b = m70e() + 1;
                objPut = ((HashMap) this.f76f).put(obj, obj2);
                if (objPut != null) {
                    this.f72b = m70e() - 1;
                }
                if (((LinkedHashSet) this.f77g).contains(obj)) {
                    ((LinkedHashSet) this.f77g).remove(obj);
                }
                ((LinkedHashSet) this.f77g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((C2148g) this.f75e)) {
                try {
                    if (m70e() >= 0 && (!((HashMap) this.f76f).isEmpty() || m70e() == 0)) {
                        if (((HashMap) this.f76f).isEmpty() != ((LinkedHashSet) this.f77g).isEmpty()) {
                            break;
                        }
                        if (m70e() <= 16 || ((HashMap) this.f76f).isEmpty()) {
                            objM4546R = null;
                            obj3 = null;
                        } else {
                            objM4546R = AbstractC2349l.m4546R((LinkedHashSet) this.f77g);
                            obj3 = ((HashMap) this.f76f).get(objM4546R);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            AbstractC3298v.m5909c((HashMap) this.f76f).remove(objM4546R);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f77g;
                            AbstractC3298v.m5907a(linkedHashSet);
                            linkedHashSet.remove(objM4546R);
                            int iM70e = m70e();
                            AbstractC3284h.m5895b(objM4546R);
                            this.f72b = iM70e - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objM4546R == null && obj3 == null) {
                return objPut;
            }
            AbstractC3284h.m5895b(objM4546R);
            AbstractC3284h.m5895b(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    /* JADX INFO: renamed from: c */
    public void m68c() {
        this.f72b = 1;
        this.f76f = (C2571p) this.f75e;
        this.f74d = 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m69d() {
        C2661a c2661aM4972b = ((C2571p) this.f76f).f8833b.m4972b();
        int iM5124a = c2661aM4972b.m5124a(6);
        return !(iM5124a == 0 || c2661aM4972b.f9064b.get(iM5124a + c2661aM4972b.f9063a) == 0) || this.f73c == 65039;
    }

    /* JADX INFO: renamed from: e */
    public int m70e() {
        int i4;
        synchronized (((C2148g) this.f75e)) {
            i4 = this.f72b;
        }
        return i4;
    }

    public String toString() {
        String str;
        switch (this.f71a) {
            case 0:
                synchronized (((C2148g) this.f75e)) {
                    try {
                        int i4 = this.f73c;
                        int i5 = this.f74d + i4;
                        str = "LruCache[maxSize=16,hits=" + this.f73c + ",misses=" + this.f74d + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C0030b(C2571p c2571p) {
        this.f71a = 1;
        this.f72b = 1;
        this.f75e = c2571p;
        this.f76f = c2571p;
    }
}
