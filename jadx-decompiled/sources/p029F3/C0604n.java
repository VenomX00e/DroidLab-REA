package p029F3;

import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0604n {

    /* JADX INFO: renamed from: a */
    public final Object f2572a;

    /* JADX INFO: renamed from: b */
    public final C0586e f2573b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3207f f2574c;

    /* JADX INFO: renamed from: d */
    public final Object f2575d;

    /* JADX INFO: renamed from: e */
    public final Throwable f2576e;

    public C0604n(Object obj, C0586e c0586e, InterfaceC3207f interfaceC3207f, Object obj2, Throwable th) {
        this.f2572a = obj;
        this.f2573b = c0586e;
        this.f2574c = interfaceC3207f;
        this.f2575d = obj2;
        this.f2576e = th;
    }

    /* JADX INFO: renamed from: a */
    public static C0604n m1190a(C0604n c0604n, C0586e c0586e, Throwable th, int i4) {
        Object obj = c0604n.f2572a;
        if ((i4 & 2) != 0) {
            c0586e = c0604n.f2573b;
        }
        C0586e c0586e2 = c0586e;
        InterfaceC3207f interfaceC3207f = c0604n.f2574c;
        Object obj2 = c0604n.f2575d;
        if ((i4 & 16) != 0) {
            th = c0604n.f2576e;
        }
        c0604n.getClass();
        return new C0604n(obj, c0586e2, interfaceC3207f, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0604n)) {
            return false;
        }
        C0604n c0604n = (C0604n) obj;
        return AbstractC3284h.m5894a(this.f2572a, c0604n.f2572a) && AbstractC3284h.m5894a(this.f2573b, c0604n.f2573b) && AbstractC3284h.m5894a(this.f2574c, c0604n.f2574c) && AbstractC3284h.m5894a(this.f2575d, c0604n.f2575d) && AbstractC3284h.m5894a(this.f2576e, c0604n.f2576e);
    }

    public final int hashCode() {
        Object obj = this.f2572a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0586e c0586e = this.f2573b;
        int iHashCode2 = (iHashCode + (c0586e == null ? 0 : c0586e.hashCode())) * 31;
        InterfaceC3207f interfaceC3207f = this.f2574c;
        int iHashCode3 = (iHashCode2 + (interfaceC3207f == null ? 0 : interfaceC3207f.hashCode())) * 31;
        Object obj2 = this.f2575d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f2576e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2572a + ", cancelHandler=" + this.f2573b + ", onCancellation=" + this.f2574c + ", idempotentResume=" + this.f2575d + ", cancelCause=" + this.f2576e + ')';
    }

    public /* synthetic */ C0604n(Object obj, C0586e c0586e, InterfaceC3207f interfaceC3207f, Throwable th, int i4) {
        this(obj, (i4 & 2) != 0 ? null : c0586e, (i4 & 4) != 0 ? null : interfaceC3207f, (Object) null, (i4 & 16) != 0 ? null : th);
    }
}
