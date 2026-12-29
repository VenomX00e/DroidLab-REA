package p223y0;

import p075Q.C1245b;
import p075Q.InterfaceC1257n;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3403s implements InterfaceC1257n {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC3285i f11545i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC3285i f11546j;

    /* JADX WARN: Multi-variable type inference failed */
    public C3403s(InterfaceC3206e interfaceC3206e, InterfaceC3204c interfaceC3204c) {
        this.f11545i = (AbstractC3285i) interfaceC3206e;
        this.f11546j = (AbstractC3285i) interfaceC3204c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.c, w3.i] */
    @Override // p075Q.InterfaceC1257n
    /* JADX INFO: renamed from: a */
    public final Object mo154a(Object obj) {
        return this.f11546j.mo64h(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.e, w3.i] */
    @Override // p075Q.InterfaceC1257n
    /* JADX INFO: renamed from: b */
    public final Object mo155b(C1245b c1245b, Object obj) {
        return this.f11545i.mo63f(c1245b, obj);
    }
}
