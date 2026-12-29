package p185q;

import p045J0.C0913i;
import p190r.AbstractC2854d;
import p190r.AbstractC2881q0;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2718i extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public static final C2718i f9251k;

    /* JADX INFO: renamed from: l */
    public static final C2718i f9252l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9253j;

    static {
        int i4 = 2;
        f9251k = new C2718i(i4, 0);
        f9252l = new C2718i(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2718i(int i4, int i5) {
        super(i4);
        this.f9253j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f9253j) {
            case 0:
                long j4 = ((C0913i) obj).f3545a;
                long j5 = ((C0913i) obj2).f3545a;
                Object obj3 = AbstractC2881q0.f9859a;
                return AbstractC2854d.m5486m(1, new C0913i(AbstractC3457a.m6040e(1, 1)));
            default:
                EnumC2732w enumC2732w = (EnumC2732w) obj2;
                return Boolean.valueOf(((EnumC2732w) obj) == enumC2732w && enumC2732w == EnumC2732w.f9292k);
        }
    }
}
