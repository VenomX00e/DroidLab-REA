package p204u;

import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p216w3.C3292p;

/* JADX INFO: renamed from: u.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3162c extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10824j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3292p f10825k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3204c f10826l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3162c(C3292p c3292p, InterfaceC3204c interfaceC3204c, int i4) {
        super(1);
        this.f10824j = i4;
        this.f10825k = c3292p;
        this.f10826l = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10824j) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                C3292p c3292p = this.f10825k;
                float f = c3292p.f11161i - fFloatValue;
                c3292p.f11161i = f;
                this.f10826l.mo64h(Float.valueOf(f));
                break;
            default:
                float fFloatValue2 = ((Number) obj).floatValue();
                C3292p c3292p2 = this.f10825k;
                float f4 = c3292p2.f11161i - fFloatValue2;
                c3292p2.f11161i = f4;
                this.f10826l.mo64h(Float.valueOf(f4));
                break;
        }
        return C2246m.f7694a;
    }
}
