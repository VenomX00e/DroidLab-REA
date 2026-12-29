package p123c0;

import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p107Z.C1509f;
import p112a0.InterfaceC1571o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1847a {

    /* JADX INFO: renamed from: a */
    public InterfaceC0906b f6417a;

    /* JADX INFO: renamed from: b */
    public EnumC0914j f6418b;

    /* JADX INFO: renamed from: c */
    public InterfaceC1571o f6419c;

    /* JADX INFO: renamed from: d */
    public long f6420d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1847a)) {
            return false;
        }
        C1847a c1847a = (C1847a) obj;
        return AbstractC3284h.m5894a(this.f6417a, c1847a.f6417a) && this.f6418b == c1847a.f6418b && AbstractC3284h.m5894a(this.f6419c, c1847a.f6419c) && C1509f.m2736a(this.f6420d, c1847a.f6420d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6420d) + ((this.f6419c.hashCode() + ((this.f6418b.hashCode() + (this.f6417a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f6417a + ", layoutDirection=" + this.f6418b + ", canvas=" + this.f6419c + ", size=" + ((Object) C1509f.m2741f(this.f6420d)) + ')';
    }
}
