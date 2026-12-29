package p190r;

import p035H.C0724h0;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C2846Y implements InterfaceC0706a1 {

    /* JADX INFO: renamed from: i */
    public final C2853c0 f9713i;

    /* JADX INFO: renamed from: j */
    public InterfaceC3204c f9714j;

    /* JADX INFO: renamed from: k */
    public AbstractC3285i f9715k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2847Z f9716l;

    /* JADX WARN: Multi-variable type inference failed */
    public C2846Y(C2847Z c2847z, C2853c0 c2853c0, InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2) {
        this.f9716l = c2847z;
        this.f9713i = c2853c0;
        this.f9714j = interfaceC3204c;
        this.f9715k = (AbstractC3285i) interfaceC3204c2;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r5v0, types: [v3.c, w3.i] */
    /* JADX INFO: renamed from: b */
    public final void m5464b(InterfaceC2849a0 interfaceC2849a0) {
        C2853c0 c2853c0 = this.f9713i;
        C0732l0 c0732l0 = c2853c0.f9745m;
        C0732l0 c0732l1 = c2853c0.f9742j;
        C0732l0 c0732l2 = c2853c0.f9748p;
        C0724h0 c0724h0 = c2853c0.f9746n;
        Object objMo64h = this.f9715k.mo64h(interfaceC2849a0.mo5221c());
        if (this.f9716l.f9719c.m5496f()) {
            c2853c0.m5473e(this.f9715k.mo64h(interfaceC2849a0.mo5220b()), objMo64h, (InterfaceC2890z) this.f9714j.mo64h(interfaceC2849a0));
            return;
        }
        InterfaceC2890z interfaceC2890z = (InterfaceC2890z) this.f9714j.mo64h(interfaceC2849a0);
        if (c2853c0.f9747o && AbstractC3284h.m5894a(objMo64h, null)) {
            return;
        }
        if (AbstractC3284h.m5894a(c0732l1.getValue(), objMo64h) && c0724h0.m1410g() == -1.0f) {
            return;
        }
        c0732l1.setValue(objMo64h);
        c2853c0.f9743k.setValue(interfaceC2890z);
        c2853c0.m5472d(c0724h0.m1410g() == -3.0f ? objMo64h : c0732l2.getValue(), !((Boolean) c0732l0.getValue()).booleanValue());
        c0732l0.setValue(Boolean.valueOf(c0724h0.m1410g() == -3.0f));
        if (c0724h0.m1410g() >= 0.0f) {
            c0732l2.setValue(c2853c0.m5470b().mo5459b((long) (c0724h0.m1410g() * c2853c0.m5470b().mo5460c())));
        } else if (c0724h0.m1410g() == -3.0f) {
            c0732l2.setValue(objMo64h);
        }
        c2853c0.f9747o = false;
        c0724h0.m1411h(-1.0f);
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        m5464b(this.f9716l.f9719c.m5495e());
        return this.f9713i.f9748p.getValue();
    }
}
