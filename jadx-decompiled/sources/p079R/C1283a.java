package p079R;

import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: R.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1283a extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4657j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3204c f4658k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3204c f4659l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1283a(InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, int i4) {
        super(1);
        this.f4657j = i4;
        this.f4658k = interfaceC3204c;
        this.f4659l = interfaceC3204c2;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4;
        switch (this.f4657j) {
            case 0:
                C1295m c1295m = (C1295m) obj;
                synchronized (AbstractC1298p.f4705b) {
                    i4 = AbstractC1298p.f4707d;
                    AbstractC1298p.f4707d = i4 + 1;
                }
                return new C1286d(i4, c1295m, this.f4658k, this.f4659l);
            case 1:
                this.f4658k.mo64h(obj);
                this.f4659l.mo64h(obj);
                return C2246m.f7694a;
            default:
                this.f4658k.mo64h(obj);
                this.f4659l.mo64h(obj);
                return C2246m.f7694a;
        }
    }
}
