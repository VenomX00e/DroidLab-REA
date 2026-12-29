package p095V1;

import p147h3.InterfaceC2156a;

/* JADX INFO: renamed from: V1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1420a implements InterfaceC2156a {

    /* JADX INFO: renamed from: k */
    public static final Object f5046k = new Object();

    /* JADX INFO: renamed from: i */
    public volatile InterfaceC1421b f5047i;

    /* JADX INFO: renamed from: j */
    public volatile Object f5048j;

    /* JADX INFO: renamed from: a */
    public static InterfaceC2156a m2523a(InterfaceC1421b interfaceC1421b) {
        if (interfaceC1421b instanceof C1420a) {
            return interfaceC1421b;
        }
        C1420a c1420a = new C1420a();
        c1420a.f5048j = f5046k;
        c1420a.f5047i = interfaceC1421b;
        return c1420a;
    }

    @Override // p147h3.InterfaceC2156a
    public final Object get() {
        Object obj;
        Object obj2 = this.f5048j;
        Object obj3 = f5046k;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5048j;
                if (obj == obj3) {
                    obj = this.f5047i.get();
                    Object obj4 = this.f5048j;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f5048j = obj;
                    this.f5047i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
