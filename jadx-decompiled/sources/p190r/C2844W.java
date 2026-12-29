package p190r;

import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3295s;

/* JADX INFO: renamed from: r.W */
/* JADX INFO: loaded from: classes.dex */
public final class C2844W extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3295s f9699j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f9700k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC2862h f9701l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2872m f9702m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC3204c f9703n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2844W(C3295s c3295s, float f, InterfaceC2862h interfaceC2862h, C2872m c2872m, InterfaceC3204c interfaceC3204c) {
        super(1);
        this.f9699j = c3295s;
        this.f9700k = f;
        this.f9701l = interfaceC2862h;
        this.f9702m = c2872m;
        this.f9703n = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f9699j.f11164i;
        AbstractC3284h.m5895b(obj2);
        AbstractC2854d.m5482i((C2868k) obj2, jLongValue, this.f9700k, this.f9701l, this.f9702m, this.f9703n);
        return C2246m.f7694a;
    }
}
