package p190r;

import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p216w3.C3295s;

/* JADX INFO: renamed from: r.V */
/* JADX INFO: loaded from: classes.dex */
public final class C2843V extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3295s f9692j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9693k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC2862h f9694l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC2882r f9695m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2872m f9696n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f9697o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC3204c f9698p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2843V(C3295s c3295s, Object obj, InterfaceC2862h interfaceC2862h, AbstractC2882r abstractC2882r, C2872m c2872m, float f, InterfaceC3204c interfaceC3204c) {
        super(1);
        this.f9692j = c3295s;
        this.f9693k = obj;
        this.f9694l = interfaceC2862h;
        this.f9695m = abstractC2882r;
        this.f9696n = c2872m;
        this.f9697o = f;
        this.f9698p = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC2862h interfaceC2862h = this.f9694l;
        C2868k c2868k = new C2868k(this.f9693k, interfaceC2862h.mo5461d(), this.f9695m, jLongValue, interfaceC2862h.mo5462e(), jLongValue, new C2842U(this.f9696n, 0));
        AbstractC2854d.m5482i(c2868k, jLongValue, this.f9697o, this.f9694l, this.f9696n, this.f9698p);
        this.f9692j.f11164i = c2868k;
        return C2246m.f7694a;
    }
}
