package p027F1;

import p111a.AbstractC1541a;
import p195s.AbstractC3030Y;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0464g extends AbstractC1541a {

    /* JADX INFO: renamed from: b */
    public final Object f2186b;

    /* JADX INFO: renamed from: c */
    public final int f2187c;

    /* JADX INFO: renamed from: d */
    public final C0458a f2188d;

    public C0464g(Object obj, int i4, C0458a c0458a) {
        AbstractC3284h.m5898e(obj, "value");
        AbstractC3030Y.m5730a(i4, "verificationMode");
        this.f2186b = obj;
        this.f2187c = i4;
        this.f2188d = c0458a;
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: R */
    public final AbstractC1541a mo1052R(String str, InterfaceC3204c interfaceC3204c) {
        Object obj = this.f2186b;
        return ((Boolean) interfaceC3204c.mo64h(obj)).booleanValue() ? this : new C0463f(obj, str, this.f2188d, this.f2187c);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: u */
    public final Object mo1053u() {
        return this.f2186b;
    }
}
