package p020E;

import p107Z.C1509f;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0399h extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f1929j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f1930k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3202a f1931l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f1932m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f1933n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC3204c f1934o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0399h(int i4, float f, InterfaceC3202a interfaceC3202a, long j4, long j5, InterfaceC3204c interfaceC3204c) {
        super(1);
        this.f1929j = i4;
        this.f1930k = f;
        this.f1931l = interfaceC3202a;
        this.f1932m = j4;
        this.f1933n = j5;
        this.f1934o = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
        int i4 = this.f1929j;
        float fMo1709m0 = this.f1930k;
        if (i4 != 0 && C1509f.m2737b(interfaceC1850d.mo3767c()) <= C1509f.m2739d(interfaceC1850d.mo3767c())) {
            fMo1709m0 += interfaceC1850d.mo1709m0(fM2737b);
        }
        float fMo1709m1 = fMo1709m0 / interfaceC1850d.mo1709m0(C1509f.m2739d(interfaceC1850d.mo3767c()));
        float fFloatValue = ((Number) this.f1931l.mo135a()).floatValue();
        float fMin = Math.min(fFloatValue, fMo1709m1) + fFloatValue;
        if (fMin <= 1.0f) {
            AbstractC0401j.m957b(fMin, 1.0f, fM2737b, this.f1929j, this.f1932m, interfaceC1850d);
        }
        AbstractC0401j.m957b(0.0f, fFloatValue, fM2737b, this.f1929j, this.f1933n, interfaceC1850d);
        this.f1934o.mo64h(interfaceC1850d);
        return C2246m.f7694a;
    }
}
