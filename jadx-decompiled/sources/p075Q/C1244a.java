package p075Q;

import p008B2.C0039g;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Q.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1244a extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1245b f4554j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1257n f4555k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC1254k f4556l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f4557m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f4558n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object[] f4559o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1244a(C1245b c1245b, InterfaceC1257n interfaceC1257n, InterfaceC1254k interfaceC1254k, String str, Object obj, Object[] objArr) {
        super(0);
        this.f4554j = c1245b;
        this.f4555k = interfaceC1257n;
        this.f4556l = interfaceC1254k;
        this.f4557m = str;
        this.f4558n = obj;
        this.f4559o = objArr;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() throws NoSuchMethodException, ClassNotFoundException {
        boolean z4;
        C1245b c1245b = this.f4554j;
        InterfaceC1254k interfaceC1254k = c1245b.f4561j;
        InterfaceC1254k interfaceC1254k2 = this.f4556l;
        boolean z5 = true;
        if (interfaceC1254k != interfaceC1254k2) {
            c1245b.f4561j = interfaceC1254k2;
            z4 = true;
        } else {
            z4 = false;
        }
        String str = c1245b.f4562k;
        String str2 = this.f4557m;
        if (AbstractC3284h.m5894a(str, str2)) {
            z5 = z4;
        } else {
            c1245b.f4562k = str2;
        }
        c1245b.f4560i = this.f4555k;
        c1245b.f4563l = this.f4558n;
        c1245b.f4564m = this.f4559o;
        C0039g c0039g = c1245b.f4565n;
        if (c0039g != null && z5) {
            c0039g.m102U();
            c1245b.f4565n = null;
            c1245b.m2246d();
        }
        return C2246m.f7694a;
    }
}
