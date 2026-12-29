package p185q;

import p190r.C2838P;
import p190r.InterfaceC2849a0;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.E */
/* JADX INFO: loaded from: classes.dex */
public final class C2693E extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9166j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2694F f9167k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2693E(C2694F c2694f, int i4) {
        super(1);
        this.f9166j = i4;
        this.f9167k = c2694f;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2707T c2707t;
        switch (this.f9166j) {
            case 0:
                InterfaceC2849a0 interfaceC2849a0 = (InterfaceC2849a0) obj;
                EnumC2732w enumC2732w = EnumC2732w.f9290i;
                EnumC2732w enumC2732w2 = EnumC2732w.f9291j;
                C2838P c2838p = null;
                if (!interfaceC2849a0.m5466a(enumC2732w, enumC2732w2)) {
                    if (interfaceC2849a0.m5466a(enumC2732w2, EnumC2732w.f9292k)) {
                        C2709V c2709v = this.f9167k.f9168A.f9184a;
                    } else {
                        c2838p = AbstractC2690B.f9157d;
                    }
                }
                return c2838p == null ? AbstractC2690B.f9157d : c2838p;
            default:
                InterfaceC2849a0 interfaceC2849a1 = (InterfaceC2849a0) obj;
                EnumC2732w enumC2732w3 = EnumC2732w.f9290i;
                EnumC2732w enumC2732w4 = EnumC2732w.f9291j;
                boolean zM5466a = interfaceC2849a1.m5466a(enumC2732w3, enumC2732w4);
                C2694F c2694f = this.f9167k;
                if (zM5466a) {
                    C2707T c2707t2 = c2694f.f9179z.f9181a.f9211b;
                    return c2707t2 != null ? c2707t2.f9208b : AbstractC2690B.f9156c;
                }
                if (interfaceC2849a1.m5466a(enumC2732w4, EnumC2732w.f9292k) && (c2707t = c2694f.f9168A.f9184a.f9211b) != null) {
                    return c2707t.f9208b;
                }
                return AbstractC2690B.f9156c;
        }
    }
}
