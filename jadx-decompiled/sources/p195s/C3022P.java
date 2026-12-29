package p195s;

import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: s.P */
/* JADX INFO: loaded from: classes.dex */
public final class C3022P extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: k */
    public static final C3022P f10372k;

    /* JADX INFO: renamed from: l */
    public static final C3022P f10373l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10374j;

    static {
        int i4 = 0;
        f10372k = new C3022P(i4, 0);
        f10373l = new C3022P(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3022P(int i4, int i5) {
        super(i4);
        this.f10374j = i5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f10374j) {
            case 0:
                return C3007A.f10332a;
            default:
                return new C3031Z();
        }
    }
}
