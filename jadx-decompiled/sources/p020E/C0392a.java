package p020E;

import p030G.AbstractC0627b;
import p112a0.C1574r;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: E.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0392a extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C0392a f1915k;

    /* JADX INFO: renamed from: l */
    public static final C0392a f1916l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f1917j;

    static {
        int i4 = 0;
        f1915k = new C0392a(i4, 0);
        f1916l = new C0392a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0392a(int i4, int i5) {
        super(i4);
        this.f1917j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f1917j) {
            case 0:
                return new C1574r(C1574r.f5398b);
            default:
                return AbstractC0627b.f2615a;
        }
    }
}
