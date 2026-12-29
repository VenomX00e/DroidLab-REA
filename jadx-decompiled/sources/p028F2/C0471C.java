package p028F2;

import p029F3.InterfaceC0620v;
import p035H.C0726i0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p190r.AbstractC2889y;
import p190r.C2852c;
import p190r.C2869k0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0471C extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2214m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f2215n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2852c f2216o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0726i0 f2217p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0471C(int i4, C2852c c2852c, C0726i0 c0726i0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2215n = i4;
        this.f2216o = c2852c;
        this.f2217p = c0726i0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0471C) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0471C(this.f2215n, this.f2216o, this.f2217p, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2214m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0726i0 c0726i0 = this.f2217p;
            int iM1412g = c0726i0.m1412g();
            int i5 = this.f2215n;
            if (i5 != iM1412g) {
                c0726i0.m1413h(i5);
                C2852c c2852c = this.f2216o;
                Float f = new Float(((Number) c2852c.m5469c()).floatValue() + 180.0f);
                C2869k0 c2869k0M5487n = AbstractC2854d.m5487n(2000, 2, AbstractC2889y.f9876a);
                this.f2214m = 1;
                Object objM5468b = C2852c.m5468b(c2852c, f, c2869k0M5487n, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM5468b == enumC2577a) {
                    return enumC2577a;
                }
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
