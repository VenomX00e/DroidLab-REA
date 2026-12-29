package p137f3;

import android.content.Context;
import java.util.List;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p158k0.C2396o;
import p164l1.C2525h;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2108i extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f7295m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2095J f7296n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ List f7297o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2108i(C2095J c2095j, List list, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7296n = c2095j;
        this.f7297o = list;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2108i) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2108i(this.f7296n, this.f7297o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f7295m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        Context context = this.f7296n.f7267i;
        if (context == null) {
            AbstractC3284h.m5903j("context");
            throw null;
        }
        C2396o c2396oM4312a = AbstractC2096K.m4312a(context);
        C2107h c2107h = new C2107h(this.f7297o, null);
        this.f7295m = 1;
        Object objMo4385i = c2396oM4312a.mo4385i(new C2525h(c2107h, null), this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objMo4385i == enumC2577a ? enumC2577a : objMo4385i;
    }
}
