package p222y;

import java.util.List;
import p075Q.InterfaceC1254k;
import p156j3.C2358u;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p217x.C3303E;

/* JADX INFO: renamed from: y.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3357b extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11332j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f11333k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3357b(int i4, Object obj) {
        super(0);
        this.f11332j = i4;
        this.f11333k = obj;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f11332j) {
            case 0:
                Object obj = ((List) this.f11333k).get(2);
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            default:
                return new C3303E((InterfaceC1254k) this.f11333k, C2358u.f8137i);
        }
    }
}
