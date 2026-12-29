package p191r0;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p229z1.C3493e;

/* JADX INFO: renamed from: r0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2949e0 extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f10101j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3493e f10102k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f10103l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2949e0(boolean z4, C3493e c3493e, String str) {
        super(0);
        this.f10101j = z4;
        this.f10102k = c3493e;
        this.f10103l = str;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        if (this.f10101j) {
            C3493e c3493e = this.f10102k;
            c3493e.getClass();
            String str = this.f10103l;
            AbstractC3284h.m5898e(str, "key");
            c3493e.f11811a.mo4959c(str);
        }
        return C2246m.f7694a;
    }
}
