package p199t;

import p008B2.C0039g;
import p045J0.C0918n;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3117l0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public long f10700m;

    /* JADX INFO: renamed from: n */
    public int f10701n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f10702o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3121n0 f10703p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3117l0(C3121n0 c3121n0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10703p = c3121n0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        long j4 = ((C0918n) obj).f3554a;
        C3117l0 c3117l0 = new C3117l0(this.f10703p, (InterfaceC2542c) obj2);
        c3117l0.f10702o = j4;
        return c3117l0.mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3117l0 c3117l0 = new C3117l0(this.f10703p, interfaceC2542c);
        c3117l0.f10702o = ((C0918n) obj).f3554a;
        return c3117l0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        int i4 = this.f10701n;
        C3121n0 c3121n0 = this.f10703p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            j4 = this.f10702o;
            C0039g c0039g = c3121n0.f10720e;
            this.f10702o = j4;
            this.f10701n = 1;
            obj = c0039g.m126z(j4, this);
            if (obj != enumC2577a) {
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            j4 = this.f10702o;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i4 == 2) {
                j5 = this.f10700m;
                j4 = this.f10702o;
                AbstractC3457a.m6026U(obj);
                j6 = ((C0918n) obj).f3554a;
                C0039g c0039g2 = c3121n0.f10720e;
                long jM1730d = C0918n.m1730d(j5, j6);
                this.f10702o = j4;
                this.f10700m = j6;
                this.f10701n = 3;
                obj = c0039g2.m125y(jM1730d, j6, this);
                if (obj != enumC2577a) {
                    j7 = j4;
                    j8 = j6;
                }
                return enumC2577a;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j8 = this.f10700m;
            j7 = this.f10702o;
            AbstractC3457a.m6026U(obj);
        }
        return new C0918n(C0918n.m1730d(j7, C0918n.m1730d(j8, ((C0918n) obj).f3554a)));
        long jM1730d2 = C0918n.m1730d(j4, ((C0918n) obj).f3554a);
        this.f10702o = j4;
        this.f10700m = jM1730d2;
        this.f10701n = 2;
        obj = c3121n0.m5765b(jM1730d2, this);
        if (obj != enumC2577a) {
            j5 = jM1730d2;
            j6 = ((C0918n) obj).f3554a;
            C0039g c0039g3 = c3121n0.f10720e;
            long jM1730d3 = C0918n.m1730d(j5, j6);
            this.f10702o = j4;
            this.f10700m = j6;
            this.f10701n = 3;
            obj = c0039g3.m125y(jM1730d3, j6, this);
            if (obj != enumC2577a) {
                j7 = j4;
                j8 = j6;
                return new C0918n(C0918n.m1730d(j7, C0918n.m1730d(j8, ((C0918n) obj).f3554a)));
            }
        }
        return enumC2577a;
    }
}
