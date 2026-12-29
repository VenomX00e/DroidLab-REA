package p150i1;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2217u extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public int f7641m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2166E f7642n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2217u(C2166E c2166e, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f7642n = c2166e;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        return new C2217u(this.f7642n, (InterfaceC2542c) obj).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7641m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        this.f7641m = 1;
        Object objMo64h = this.f7642n.mo64h(this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objMo64h == enumC2577a ? enumC2577a : objMo64h;
    }
}
