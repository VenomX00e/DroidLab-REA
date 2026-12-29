package p222y;

import p035H.C0654A0;
import p035H.C0724h0;
import p035H.C0726i0;
import p058M0.C1062m;
import p068O1.C1142f;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p158k0.C2396o;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.C2736A;
import p190r.AbstractC2854d;
import p190r.InterfaceC2870l;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;
import p217x.C3326s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.G */
/* JADX INFO: loaded from: classes.dex */
public final class C3351G extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11314m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f11315n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0654A0 f11316o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f11317p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2396o f11318q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f11319r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC2870l f11320s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3351G(C0654A0 c0654a0, int i4, C2396o c2396o, float f, InterfaceC2870l interfaceC2870l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11316o = c0654a0;
        this.f11317p = i4;
        this.f11318q = c2396o;
        this.f11319r = f;
        this.f11320s = interfaceC2870l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3351G) mo584k((InterfaceC3084P) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3351G c3351g = new C3351G(this.f11316o, this.f11317p, this.f11318q, this.f11319r, this.f11320s, interfaceC2542c);
        c3351g.f11315n = obj;
        return c3351g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, java.util.List] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        int i4;
        int i5 = this.f11314m;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC3084P interfaceC3084P = (InterfaceC3084P) this.f11315n;
            int i6 = this.f11317p;
            this.f11316o.mo63f(interfaceC3084P, new Integer(i6));
            C2396o c2396o = this.f11318q;
            AbstractC3348D abstractC3348D = (AbstractC3348D) c2396o.f8324j;
            AbstractC3348D abstractC3348D2 = (AbstractC3348D) c2396o.f8324j;
            boolean z4 = i6 > abstractC3348D.f11291d;
            int i7 = (((C3366k) AbstractC2349l.m4552X(abstractC3348D.m5939h().f11418a)).f11367a - abstractC3348D2.f11291d) + 1;
            Object obj2 = null;
            if (((z4 && i6 > ((C3366k) AbstractC2349l.m4552X(abstractC3348D2.m5939h().f11418a)).f11367a) || (!z4 && i6 < abstractC3348D2.f11291d)) && Math.abs(i6 - abstractC3348D2.f11291d) >= 3) {
                if (z4) {
                }
                float fM5942k = 0 / abstractC3348D2.m5942k();
                C1142f c1142f = abstractC3348D2.f11290c;
                ((C0726i0) c1142f.f4258c).m1413h(i4);
                C3326s c3326s = (C3326s) c1142f.f4261f;
                if (i4 != c3326s.f11247j) {
                    c3326s.f11247j = i4;
                    int i8 = (i4 / 30) * 30;
                    c3326s.f11246i.setValue(AbstractC3457a.m6028W(Math.max(i8 - 100, 0), i8 + 130));
                }
                ((C0724h0) c1142f.f4259d).m1411h(fM5942k);
                c1142f.f4260e = null;
                C2736A c2736a = (C2736A) abstractC3348D2.f11310w.getValue();
                if (c2736a != null) {
                    c2736a.m5251k();
                }
            }
            ?? r4 = abstractC3348D2.m5939h().f11418a;
            int size = r4.size();
            for (int i9 = 0; i9 < size; i9++) {
                Object obj3 = r4.get(i9);
                if (((C3366k) obj3).f11367a == i6) {
                    obj2 = obj3;
                    break;
                }
            }
            C3366k c3366k = (C3366k) obj2;
            float fM5938g = (c3366k == null ? ((i6 - abstractC3348D2.m5938g()) * (((C3378w) abstractC3348D2.f11302o.getValue()).f11420c + abstractC3348D2.m5941j())) - (((C0724h0) abstractC3348D2.f11290c.f4259d).m1410g() * abstractC3348D2.m5942k()) : c3366k.f11378l) + this.f11319r;
            C1062m c1062m = new C1062m(new C3292p(), 9, interfaceC3084P);
            this.f11314m = 1;
            Object objM5477d = AbstractC2854d.m5477d(fM5938g, this.f11320s, c1062m, this, 4);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5477d == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
