package p150i1;

import java.lang.reflect.InvocationTargetException;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2170I extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7484m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7485n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2173L f7486o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2170I(C2173L c2173l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7486o = c2173l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2170I) mo584k((C2184X) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2170I c2170i = new C2170I(this.f7486o, interfaceC2542c);
        c2170i.f7485n = obj;
        return c2170i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws IllegalAccessException, InvocationTargetException {
        int i4 = this.f7484m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2184X c2184x = (C2184X) this.f7485n;
            this.f7484m = 1;
            Object objM4378b = C2173L.m4378b(this.f7486o, c2184x, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4378b == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
