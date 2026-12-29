package p020E;

import p107Z.C1509f;
import p111a.AbstractC1541a;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0398g extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f1927j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f1928k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0398g(long j4, int i4) {
        super(1);
        this.f1927j = j4;
        this.f1928k = i4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
        float fMin = Math.min(interfaceC1850d.mo1711r(AbstractC0394c.f1920b), C1509f.m2737b(interfaceC1850d.mo3767c()));
        float fM2737b = (C1509f.m2737b(interfaceC1850d.mo3767c()) - fMin) / 2;
        long j4 = this.f1927j;
        if (this.f1928k == 1) {
            float f = fMin / 2.0f;
            InterfaceC1850d.m3756A(interfaceC1850d, j4, f, AbstractC2686a.m5193e((C1509f.m2739d(interfaceC1850d.mo3767c()) - f) - fM2737b, C1509f.m2737b(interfaceC1850d.mo3767c()) / 2.0f), null, 120);
        } else {
            InterfaceC1850d.m3757B(interfaceC1850d, j4, AbstractC2686a.m5193e((C1509f.m2739d(interfaceC1850d.mo3767c()) - fMin) - fM2737b, (C1509f.m2737b(interfaceC1850d.mo3767c()) - fMin) / 2.0f), AbstractC1541a.m2831k(fMin, fMin), null, 120);
        }
        return C2246m.f7694a;
    }
}
