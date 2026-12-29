package p222y;

import p035H.C0724h0;
import p035H.C0726i0;
import p068O1.C1142f;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.C2736A;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3206e;
import p217x.C3326s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.C */
/* JADX INFO: loaded from: classes.dex */
public final class C3347C extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11279m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3359d f11280n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f11281o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3347C(C3359d c3359d, int i4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11280n = c3359d;
        this.f11281o = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3347C) mo584k((InterfaceC3084P) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3347C(this.f11280n, this.f11281o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f11279m;
        C2246m c2246m = C2246m.f7694a;
        C3359d c3359d = this.f11280n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f11279m = 1;
            Object objM5921e = c3359d.f11309v.m5921e(this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5921e != enumC2577a) {
                objM5921e = c2246m;
            }
            if (objM5921e == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        double d3 = 0.0f;
        if (-0.5d > d3 || d3 > 0.5d) {
            throw new IllegalArgumentException("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5".toString());
        }
        int iM5935d = c3359d.m5935d(this.f11281o);
        C1142f c1142f = c3359d.f11290c;
        ((C0726i0) c1142f.f4258c).m1413h(iM5935d);
        C3326s c3326s = (C3326s) c1142f.f4261f;
        if (iM5935d != c3326s.f11247j) {
            c3326s.f11247j = iM5935d;
            int i5 = (iM5935d / 30) * 30;
            c3326s.f11246i.setValue(AbstractC3457a.m6028W(Math.max(i5 - 100, 0), i5 + 130));
        }
        ((C0724h0) c1142f.f4259d).m1411h(0.0f);
        c1142f.f4260e = null;
        C2736A c2736a = (C2736A) c3359d.f11310w.getValue();
        if (c2736a != null) {
            c2736a.m5251k();
        }
        return c2246m;
    }
}
