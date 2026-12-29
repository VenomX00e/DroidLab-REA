package p018D2;

import p029F3.C0602m;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0361v0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f1814m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0602m f1815n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0361v0(C0602m c0602m, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f1815n = c0602m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0361v0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0361v0(this.f1815n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f1814m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        this.f1814m = 1;
        Object objM1189e0 = this.f1815n.m1189e0(this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objM1189e0 == enumC2577a ? enumC2577a : objM1189e0;
    }
}
