package p199t;

import androidx.compose.foundation.gestures.AbstractC1653a;
import p107Z.C1506c;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3105f0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10633m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f10634n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3107g0 f10635o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3105f0(C3107g0 c3107g0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10635o = c3107g0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        long j4 = ((C1506c) obj).f5254a;
        C3105f0 c3105f0 = new C3105f0(this.f10635o, (InterfaceC2542c) obj2);
        c3105f0.f10634n = j4;
        return c3105f0.mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3105f0 c3105f0 = new C3105f0(this.f10635o, interfaceC2542c);
        c3105f0.f10634n = ((C1506c) obj).f5254a;
        return c3105f0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10633m;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        AbstractC3457a.m6026U(obj);
        long j4 = this.f10634n;
        C3121n0 c3121n0 = this.f10635o.f10648K;
        this.f10633m = 1;
        Object objM3277a = AbstractC1653a.m3277a(c3121n0, j4, this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        return objM3277a == enumC2577a ? enumC2577a : objM3277a;
    }
}
