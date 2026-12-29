package p018D2;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.E1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0175E1 implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f498i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0203L1 f499j;

    public /* synthetic */ C0175E1(C0203L1 c0203l1, int i4) {
        this.f498i = i4;
        this.f499j = c0203l1;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f498i) {
            case 0:
                C0203L1 c0203l1 = this.f499j;
                if (!c0203l1.f652g) {
                    C0203L1.m492q(c0203l1);
                }
                break;
            default:
                C0203L1 c0203l2 = this.f499j;
                if (!c0203l2.f652g) {
                    C0203L1.m492q(c0203l2);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
