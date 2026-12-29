package p033G2;

import p013C2.RunnableC0079E;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.C3291o;

/* JADX INFO: renamed from: G2.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0644m implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0646o f2677i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f2678j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3291o f2679k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0643l f2680l;

    public /* synthetic */ C0644m(C0643l c0643l, C0646o c0646o, C3291o c3291o, boolean z4) {
        this.f2677i = c0646o;
        this.f2678j = z4;
        this.f2679k = c3291o;
        this.f2680l = c0643l;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C0646o c0646o = this.f2677i;
        c0646o.f2691b.post(new RunnableC0079E(this.f2680l, c0646o, this.f2679k, this.f2678j));
        return C2246m.f7694a;
    }
}
