package p087T;

import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: T.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1358f implements InterfaceC1364l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1364l f4897a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1364l f4898b;

    public C1358f(InterfaceC1364l interfaceC1364l, InterfaceC1364l interfaceC1364l2) {
        this.f4897a = interfaceC1364l;
        this.f4898b = interfaceC1364l2;
    }

    @Override // p087T.InterfaceC1364l
    /* JADX INFO: renamed from: a */
    public final Object mo2413a(Object obj, InterfaceC3206e interfaceC3206e) {
        return this.f4898b.mo2413a(this.f4897a.mo2413a(obj, interfaceC3206e), interfaceC3206e);
    }

    @Override // p087T.InterfaceC1364l
    /* JADX INFO: renamed from: c */
    public final boolean mo2414c(InterfaceC3204c interfaceC3204c) {
        return this.f4897a.mo2414c(interfaceC3204c) && this.f4898b.mo2414c(interfaceC3204c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1358f)) {
            return false;
        }
        C1358f c1358f = (C1358f) obj;
        return AbstractC3284h.m5894a(this.f4897a, c1358f.f4897a) && AbstractC3284h.m5894a(this.f4898b, c1358f.f4898b);
    }

    public final int hashCode() {
        return (this.f4898b.hashCode() * 31) + this.f4897a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) mo2413a("", C1357e.f4896j)) + ']';
    }
}
