package p016D0;

import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: D0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0152f extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C0152f f414k;

    /* JADX INFO: renamed from: l */
    public static final C0152f f415l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f416j;

    static {
        int i4 = 1;
        f414k = new C0152f(i4, 0);
        f415l = new C0152f(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0152f(int i4, int i5) {
        super(i4);
        this.f416j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object mo64h(Object obj) {
        switch (this.f416j) {
            case 0:
                return C2246m.f7694a;
            default:
                throw null;
        }
    }
}
