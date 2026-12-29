package p127d0;

import p112a0.C1574r;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: d0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2002a extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C2002a f6910k;

    /* JADX INFO: renamed from: l */
    public static final C2002a f6911l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6912j;

    static {
        int i4 = 1;
        f6910k = new C2002a(i4, 0);
        f6911l = new C2002a(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2002a(int i4, int i5) {
        super(i4);
        this.f6912j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f6912j) {
            case 0:
                break;
            default:
                InterfaceC1850d.m3757B((InterfaceC1850d) obj, C1574r.f5402f, 0L, 0L, null, 126);
                break;
        }
        return C2246m.f7694a;
    }
}
