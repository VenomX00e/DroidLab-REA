package p137f3;

import java.util.List;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2110k extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7301m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2095J f7302n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ List f7303o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2110k(C2095J c2095j, List list, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7302n = c2095j;
        this.f7303o = list;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2110k) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2110k(this.f7302n, this.f7303o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7301m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        this.f7301m = 1;
        Object objM4311h = C2095J.m4311h(this.f7302n, this.f7303o, this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objM4311h == enumC2577a ? enumC2577a : objM4311h;
    }
}
