package p035H;

import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0725i extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public static final C0725i f2949k;

    /* JADX INFO: renamed from: l */
    public static final C0725i f2950l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2951j;

    static {
        int i4 = 2;
        f2949k = new C0725i(i4, 0);
        f2950l = new C0725i(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0725i(int i4, int i5) {
        super(i4);
        this.f2951j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f2951j) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                }
                break;
            default:
                C0741q c0741q2 = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q2.m1429A()) {
                    c0741q2.m1442O();
                }
                break;
        }
        return C2246m.f7694a;
    }
}
