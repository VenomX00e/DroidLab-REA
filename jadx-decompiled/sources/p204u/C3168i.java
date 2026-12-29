package p204u;

import p035H.C0732l0;
import p152i3.C2246m;
import p190r.C2868k;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p216w3.C3292p;

/* JADX INFO: renamed from: u.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3168i extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10848j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f10849k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3292p f10850l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC3084P f10851m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC3204c f10852n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3168i(float f, C3292p c3292p, InterfaceC3084P interfaceC3084P, InterfaceC3204c interfaceC3204c, int i4) {
        super(1);
        this.f10848j = i4;
        this.f10849k = f;
        this.f10850l = c3292p;
        this.f10851m = interfaceC3084P;
        this.f10852n = interfaceC3204c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [v3.a, w3.i] */
    /* JADX WARN: Type inference failed for: r9v8, types: [v3.a, w3.i] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10848j) {
            case 0:
                C2868k c2868k = (C2868k) obj;
                C0732l0 c0732l0 = c2868k.f9821e;
                ?? r4 = c2868k.f9820d;
                C0732l0 c0732l1 = c2868k.f9825i;
                float fAbs = Math.abs(((Number) c0732l0.getValue()).floatValue());
                float f = this.f10849k;
                float fAbs2 = Math.abs(f);
                InterfaceC3204c interfaceC3204c = this.f10852n;
                InterfaceC3084P interfaceC3084P = this.f10851m;
                C3292p c3292p = this.f10850l;
                if (fAbs >= fAbs2) {
                    float fM5806c = AbstractC3170k.m5806c(((Number) c0732l0.getValue()).floatValue(), f);
                    float f4 = fM5806c - c3292p.f11161i;
                    float fMo5751a = interfaceC3084P.mo5751a(f4);
                    interfaceC3204c.mo64h(Float.valueOf(fMo5751a));
                    if (Math.abs(f4 - fMo5751a) > 0.5f) {
                        c0732l1.setValue(Boolean.FALSE);
                        r4.mo135a();
                    }
                    c0732l1.setValue(Boolean.FALSE);
                    r4.mo135a();
                    c3292p.f11161i = fM5806c;
                } else {
                    float fFloatValue = ((Number) c0732l0.getValue()).floatValue() - c3292p.f11161i;
                    float fMo5751a2 = interfaceC3084P.mo5751a(fFloatValue);
                    interfaceC3204c.mo64h(Float.valueOf(fMo5751a2));
                    if (Math.abs(fFloatValue - fMo5751a2) > 0.5f) {
                        c0732l1.setValue(Boolean.FALSE);
                        r4.mo135a();
                    }
                    c3292p.f11161i = ((Number) c0732l0.getValue()).floatValue();
                }
                break;
            default:
                C2868k c2868k2 = (C2868k) obj;
                float fM5806c2 = AbstractC3170k.m5806c(((Number) c2868k2.f9821e.getValue()).floatValue(), this.f10849k);
                C3292p c3292p2 = this.f10850l;
                float f5 = fM5806c2 - c3292p2.f11161i;
                float fMo5751a3 = this.f10851m.mo5751a(f5);
                this.f10852n.mo64h(Float.valueOf(fMo5751a3));
                if (Math.abs(f5 - fMo5751a3) > 0.5f || fM5806c2 != ((Number) c2868k2.f9821e.getValue()).floatValue()) {
                    c2868k2.f9825i.setValue(Boolean.FALSE);
                    c2868k2.f9820d.mo135a();
                }
                c3292p2.f11161i += fMo5751a3;
                break;
        }
        return C2246m.f7694a;
    }
}
