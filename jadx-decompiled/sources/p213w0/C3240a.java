package p213w0;

import p152i3.InterfaceC2236c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: w0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3240a {

    /* JADX INFO: renamed from: a */
    public final String f10994a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2236c f10995b;

    public C3240a(String str, InterfaceC2236c interfaceC2236c) {
        this.f10994a = str;
        this.f10995b = interfaceC2236c;
    }

    /* JADX INFO: renamed from: a */
    public final String m5832a() {
        return this.f10994a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3240a)) {
            return false;
        }
        C3240a c3240a = (C3240a) obj;
        return AbstractC3284h.m5894a(this.f10994a, c3240a.f10994a) && AbstractC3284h.m5894a(this.f10995b, c3240a.f10995b);
    }

    public final int hashCode() {
        String str = this.f10994a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC2236c interfaceC2236c = this.f10995b;
        return iHashCode + (interfaceC2236c != null ? interfaceC2236c.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f10994a + ", action=" + this.f10995b + ')';
    }
}
