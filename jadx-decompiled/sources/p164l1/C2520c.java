package p164l1;

import java.util.concurrent.atomic.AtomicBoolean;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: l1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2520c extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f8733m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f8734n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC2672i f8735o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2520c(InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f8735o = (AbstractC2672i) interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2520c) mo584k((C2519b) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2520c c2520c = new C2520c(this.f8735o, interfaceC2542c);
        c2520c.f8734n = obj;
        return c2520c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f8733m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2519b c2519b = (C2519b) this.f8734n;
            this.f8733m = 1;
            obj = this.f8735o.mo63f(c2519b, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        C2519b c2519b2 = (C2519b) obj;
        AbstractC3284h.m5896c(c2519b2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) c2519b2.f8732b.f8324j).set(true);
        return c2519b2;
    }
}
