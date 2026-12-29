package p195s;

import p029F3.InterfaceC0559G;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p207v.C3182g;
import p207v.InterfaceC3181f;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.F */
/* JADX INFO: loaded from: classes.dex */
public final class C3012F extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10348m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3182g f10349n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC3181f f10350o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0559G f10351p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3012F(C3182g c3182g, InterfaceC3181f interfaceC3181f, InterfaceC0559G interfaceC0559G, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10349n = c3182g;
        this.f10350o = interfaceC3181f;
        this.f10351p = interfaceC0559G;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3012F) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3012F(this.f10349n, this.f10350o, this.f10351p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f10348m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f10348m = 1;
            Object objM5808a = this.f10349n.m5808a(this.f10350o, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5808a == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        InterfaceC0559G interfaceC0559G = this.f10351p;
        if (interfaceC0559G != null) {
            interfaceC0559G.mo1092a();
        }
        return C2246m.f7694a;
    }
}
