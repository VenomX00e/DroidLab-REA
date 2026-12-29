package p035H;

import android.view.Choreographer;
import p029F3.C0590g;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p163l0.AbstractC2517d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2545f;
import p171m3.InterfaceC2546g;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p191r0.C2923Q;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0736n0 implements InterfaceC0705a0 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2966i;

    /* JADX INFO: renamed from: j */
    public final Object f2967j;

    /* JADX INFO: renamed from: k */
    public final Object f2968k;

    public C0736n0(Choreographer choreographer, C2923Q c2923q) {
        this.f2966i = 1;
        this.f2967j = choreographer;
        this.f2968k = c2923q;
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: f */
    public final InterfaceC2547h mo1160f(InterfaceC2546g interfaceC2546g) {
        switch (this.f2966i) {
            case 0:
                break;
        }
        return AbstractC2517d.m4921n(this, interfaceC2546g);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    @Override // p035H.InterfaceC0705a0
    /* JADX INFO: renamed from: g */
    public final Object mo1285g(InterfaceC3204c interfaceC3204c, InterfaceC2542c interfaceC2542c) {
        C0734m0 c0734m0;
        boolean z4;
        Object objM1180q;
        C0736n0 c0736n0;
        switch (this.f2966i) {
            case 0:
                if (interfaceC2542c instanceof C0734m0) {
                    c0734m0 = (C0734m0) interfaceC2542c;
                    int i4 = c0734m0.f2964p;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0734m0.f2964p = i4 - Integer.MIN_VALUE;
                    } else {
                        c0734m0 = new C0734m0(this, interfaceC2542c);
                    }
                } else {
                    c0734m0 = new C0734m0(this, interfaceC2542c);
                }
                Object obj = c0734m0.f2962n;
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                int i5 = c0734m0.f2964p;
                if (i5 == 0) {
                    AbstractC3457a.m6026U(obj);
                    C0694V c0694v = (C0694V) this.f2968k;
                    c0734m0.f2960l = this;
                    c0734m0.f2961m = interfaceC3204c;
                    c0734m0.f2964p = 1;
                    synchronized (c0694v.f2884a) {
                        z4 = c0694v.f2887d;
                    }
                    if (z4) {
                        objM1180q = C2246m.f7694a;
                    } else {
                        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(c0734m0));
                        c0590g.m1181r();
                        synchronized (c0694v.f2884a) {
                            c0694v.f2885b.add(c0590g);
                        }
                        c0590g.m1183t(new C0721g(c0694v, 1, c0590g));
                        objM1180q = c0590g.m1180q();
                        if (objM1180q != enumC2577a) {
                            objM1180q = C2246m.f7694a;
                        }
                    }
                    if (objM1180q != enumC2577a) {
                        c0736n0 = this;
                    }
                    return enumC2577a;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                    return obj;
                }
                interfaceC3204c = c0734m0.f2961m;
                c0736n0 = c0734m0.f2960l;
                AbstractC3457a.m6026U(obj);
                InterfaceC0705a0 interfaceC0705a0 = (InterfaceC0705a0) c0736n0.f2967j;
                c0734m0.f2960l = null;
                c0734m0.f2961m = null;
                c0734m0.f2964p = 2;
                Object objMo1285g = interfaceC0705a0.mo1285g(interfaceC3204c, c0734m0);
                if (objMo1285g != enumC2577a) {
                    return objMo1285g;
                }
                return enumC2577a;
            default:
                C2923Q c2923q = (C2923Q) this.f2968k;
                C0590g c0590g2 = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
                c0590g2.m1181r();
                ChoreographerFrameCallbackC0661E choreographerFrameCallbackC0661E = new ChoreographerFrameCallbackC0661E(c0590g2, this, interfaceC3204c);
                if (AbstractC3284h.m5894a(c2923q.f10015k, (Choreographer) this.f2967j)) {
                    synchronized (c2923q.f10017m) {
                        c2923q.f10019o.add(choreographerFrameCallbackC0661E);
                        if (!c2923q.f10022r) {
                            c2923q.f10022r = true;
                            c2923q.f10015k.postFrameCallback(c2923q.f10023s);
                        }
                        break;
                    }
                    c0590g2.m1183t(new C0721g(c2923q, 16, choreographerFrameCallbackC0661E));
                } else {
                    ((Choreographer) this.f2967j).postFrameCallback(choreographerFrameCallbackC0661E);
                    c0590g2.m1183t(new C0721g(this, 17, choreographerFrameCallbackC0661E));
                }
                return c0590g2.m1180q();
        }
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: i */
    public final Object mo1161i(Object obj, InterfaceC3206e interfaceC3206e) {
        switch (this.f2966i) {
            case 0:
                break;
        }
        return interfaceC3206e.mo63f(obj, this);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: o */
    public final InterfaceC2547h mo1162o(InterfaceC2547h interfaceC2547h) {
        switch (this.f2966i) {
            case 0:
                break;
        }
        return AbstractC2517d.m4923p(this, interfaceC2547h);
    }

    @Override // p171m3.InterfaceC2547h
    /* JADX INFO: renamed from: s */
    public final InterfaceC2545f mo1163s(InterfaceC2546g interfaceC2546g) {
        switch (this.f2966i) {
            case 0:
                break;
        }
        return AbstractC2517d.m4919l(this, interfaceC2546g);
    }

    public C0736n0(InterfaceC0705a0 interfaceC0705a0) {
        this.f2966i = 0;
        this.f2967j = interfaceC0705a0;
        this.f2968k = new C0694V();
    }
}
