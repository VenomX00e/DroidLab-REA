package p208v0;

import p045J0.C0912h;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: v0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3189d extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C3189d f10885k;

    /* JADX INFO: renamed from: l */
    public static final C3189d f10886l;

    /* JADX INFO: renamed from: m */
    public static final C3189d f10887m;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10888j;

    static {
        int i4 = 1;
        f10885k = new C3189d(i4, 0);
        f10886l = new C3189d(i4, 1);
        f10887m = new C3189d(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3189d(int i4, int i5) {
        super(i4);
        this.f10888j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10888j) {
            case 0:
                ((Number) obj).longValue();
                return C2246m.f7694a;
            case 1:
                return Integer.valueOf(((C3198m) obj).f10909b);
            default:
                C0912h c0912h = ((C3198m) obj).f10910c;
                return Integer.valueOf(c0912h.f3544d - c0912h.f3542b);
        }
    }
}
