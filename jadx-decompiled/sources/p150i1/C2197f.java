package p150i1;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2197f extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public int f7581m;

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2197f c2197f = new C2197f(1, (InterfaceC2542c) obj);
        C2246m c2246m = C2246m.f7694a;
        c2197f.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7581m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f7581m = 1;
            throw null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(obj);
        return C2246m.f7694a;
    }
}
