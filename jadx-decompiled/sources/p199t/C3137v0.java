package p199t;

import p011C0.C0058e;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.C3054u;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3137v0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10774m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10775n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2403v f10776o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3054u f10777p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0058e f10778q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C3083O f10779r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3137v0(C2403v c2403v, C3054u c3054u, C0058e c0058e, C3083O c3083o, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10776o = c2403v;
        this.f10777p = c3054u;
        this.f10778q = c0058e;
        this.f10779r = c3083o;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3137v0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3137v0 c3137v0 = new C3137v0(this.f10776o, this.f10777p, this.f10778q, this.f10779r, interfaceC2542c);
        c3137v0.f10775n = obj;
        return c3137v0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10774m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3135u0 c3135u0 = new C3135u0((InterfaceC0620v) this.f10775n, this.f10777p, this.f10778q, this.f10779r, null);
            this.f10774m = 1;
            Object objM4604c = AbstractC2360w.m4604c(this.f10776o, c3135u0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM4604c == enumC2577a) {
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
