package p185q;

import p002A1.C0017c;
import p159k1.C2412i;
import p190r.InterfaceC2849a0;
import p190r.InterfaceC2890z;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2734y extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9300j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2695G f9301k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2696H f9302l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2734y(C2695G c2695g, C2696H c2696h, int i4) {
        super(1);
        this.f9300j = i4;
        this.f9301k = c2695g;
        this.f9302l = c2696h;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC2890z interfaceC2890z;
        InterfaceC2890z interfaceC2890z2;
        switch (this.f9300j) {
            case 0:
                InterfaceC2849a0 interfaceC2849a0 = (InterfaceC2849a0) obj;
                EnumC2732w enumC2732w = EnumC2732w.f9290i;
                EnumC2732w enumC2732w2 = EnumC2732w.f9291j;
                if (interfaceC2849a0.m5466a(enumC2732w, enumC2732w2)) {
                    C2697I c2697i = this.f9301k.f9181a.f9210a;
                    return (c2697i == null || (interfaceC2890z2 = c2697i.f9185a) == null) ? AbstractC2690B.f9155b : interfaceC2890z2;
                }
                if (!interfaceC2849a0.m5466a(enumC2732w2, EnumC2732w.f9292k)) {
                    return AbstractC2690B.f9155b;
                }
                C2697I c2697i2 = this.f9302l.f9184a.f9210a;
                return (c2697i2 == null || (interfaceC2890z = c2697i2.f9185a) == null) ? AbstractC2690B.f9155b : interfaceC2890z;
            case 1:
                int iOrdinal = ((EnumC2732w) obj).ordinal();
                float f = 0.0f;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f = 1.0f;
                    } else {
                        if (iOrdinal != 2) {
                            throw new C0017c();
                        }
                        if (this.f9302l.f9184a.f9210a == null) {
                            f = 1.0f;
                        }
                    }
                } else if (this.f9301k.f9181a.f9210a == null) {
                    f = 1.0f;
                }
                return Float.valueOf(f);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                InterfaceC2849a0 interfaceC2849a1 = (InterfaceC2849a0) obj;
                EnumC2732w enumC2732w3 = EnumC2732w.f9290i;
                EnumC2732w enumC2732w4 = EnumC2732w.f9291j;
                if (!interfaceC2849a1.m5466a(enumC2732w3, enumC2732w4) && interfaceC2849a1.m5466a(enumC2732w4, EnumC2732w.f9292k)) {
                    C2709V c2709v = this.f9302l.f9184a;
                    return AbstractC2690B.f9155b;
                }
                return AbstractC2690B.f9155b;
            default:
                int iOrdinal2 = ((EnumC2732w) obj).ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C0017c();
                    }
                    C2709V c2709v2 = this.f9302l.f9184a;
                }
                return Float.valueOf(1.0f);
        }
    }
}
