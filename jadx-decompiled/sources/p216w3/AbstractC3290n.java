package p216w3;

import p005B.AbstractC0025a;
import p014C3.InterfaceC0140a;
import p014C3.InterfaceC0144e;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: w3.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3290n extends AbstractC3278b implements InterfaceC0144e {

    /* JADX INFO: renamed from: o */
    public final boolean f11159o;

    public AbstractC3290n(Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f11159o = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3290n) {
            AbstractC3290n abstractC3290n = (AbstractC3290n) obj;
            return m5888e().equals(abstractC3290n.m5888e()) && this.f11149l.equals(abstractC3290n.f11149l) && this.f11150m.equals(abstractC3290n.f11150m) && AbstractC3284h.m5894a(this.f11147j, abstractC3290n.f11147j);
        }
        if (obj instanceof InterfaceC0144e) {
            return obj.equals(m5904i());
        }
        return false;
    }

    public final int hashCode() {
        return this.f11150m.hashCode() + AbstractC0025a.m41c(m5888e().hashCode() * 31, 31, this.f11149l);
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC0140a m5904i() {
        if (this.f11159o) {
            return this;
        }
        InterfaceC0140a interfaceC0140a = this.f11146i;
        if (interfaceC0140a != null) {
            return interfaceC0140a;
        }
        InterfaceC0140a interfaceC0140aMo1797d = mo1797d();
        this.f11146i = interfaceC0140aMo1797d;
        return interfaceC0140aMo1797d;
    }

    public final String toString() {
        InterfaceC0140a interfaceC0140aM5904i = m5904i();
        return interfaceC0140aM5904i != this ? interfaceC0140aM5904i.toString() : AbstractC1489d.m2667q(new StringBuilder("property "), this.f11149l, " (Kotlin reflection is not available)");
    }
}
