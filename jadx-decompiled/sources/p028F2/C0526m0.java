package p028F2;

import android.content.Context;
import p152i3.C2246m;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0526m0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2417m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2418n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f2419o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Context f2420p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0526m0(boolean z4, Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2419o = z4;
        this.f2420p = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0526m0) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0526m0 c0526m0 = new C0526m0(this.f2419o, this.f2420p, interfaceC2542c);
        c0526m0.f2418n = obj;
        return c0526m0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2403v c2403v = (C2403v) this.f2418n;
        int i4 = this.f2417m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0524l0 c0524l0 = new C0524l0(new C3294r(), this.f2419o, this.f2420p, null);
            this.f2418n = null;
            this.f2417m = 1;
            Object objM4724C0 = c2403v.m4724C0(c0524l0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4724C0 == enumC2577a) {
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
