package p216w3;

import p005B.AbstractC0025a;
import p014C3.InterfaceC0140a;
import p152i3.InterfaceC2236c;

/* JADX INFO: renamed from: w3.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3282f extends AbstractC3278b implements InterfaceC3281e, InterfaceC0140a, InterfaceC2236c {

    /* JADX INFO: renamed from: o */
    public final int f11154o;

    /* JADX INFO: renamed from: p */
    public final int f11155p;

    public AbstractC3282f(int i4, Class cls, String str, String str2, int i5) {
        this(i4, C3277a.f11145i, cls, str, str2, i5, 0);
    }

    @Override // p216w3.InterfaceC3281e
    /* JADX INFO: renamed from: b */
    public final int mo5131b() {
        return this.f11154o;
    }

    @Override // p216w3.AbstractC3278b
    /* JADX INFO: renamed from: d */
    public final InterfaceC0140a mo1797d() {
        AbstractC3296t.f11165a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3282f) {
            AbstractC3282f abstractC3282f = (AbstractC3282f) obj;
            return this.f11149l.equals(abstractC3282f.f11149l) && this.f11150m.equals(abstractC3282f.f11150m) && this.f11155p == abstractC3282f.f11155p && this.f11154o == abstractC3282f.f11154o && AbstractC3284h.m5894a(this.f11147j, abstractC3282f.f11147j) && m5888e().equals(abstractC3282f.m5888e());
        }
        if (!(obj instanceof AbstractC3282f)) {
            return false;
        }
        InterfaceC0140a interfaceC0140a = this.f11146i;
        if (interfaceC0140a == null) {
            mo1797d();
            this.f11146i = this;
            interfaceC0140a = this;
        }
        return obj.equals(interfaceC0140a);
    }

    public final int hashCode() {
        m5888e();
        return this.f11150m.hashCode() + AbstractC0025a.m41c(m5888e().hashCode() * 31, 31, this.f11149l);
    }

    public final String toString() {
        InterfaceC0140a interfaceC0140a = this.f11146i;
        if (interfaceC0140a == null) {
            mo1797d();
            this.f11146i = this;
            interfaceC0140a = this;
        }
        if (interfaceC0140a != this) {
            return interfaceC0140a.toString();
        }
        String str = this.f11149l;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC0025a.m48j("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC3282f(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f11154o = i4;
        this.f11155p = 0;
    }
}
