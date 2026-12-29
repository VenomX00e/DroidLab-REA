package p195s;

import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3045l extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10436m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10437n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3046m f10438o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3045l(C3046m c3046m, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10438o = c3046m;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3045l) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3045l c3045l = new C3045l(this.f10438o, interfaceC2542c);
        c3045l.f10437n = obj;
        return c3045l;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10436m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2403v c2403v = (C2403v) this.f10437n;
            C3044k c3044k = new C3044k(this.f10438o, null);
            this.f10436m = 1;
            Object objM4604c = AbstractC2360w.m4604c(c2403v, c3044k, this);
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
