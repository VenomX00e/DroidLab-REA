package p028F2;

import android.content.Context;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p061M3.C1090e;
import p061M3.ExecutorC1089d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.B0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0470B0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2208m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Context f2209n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0497W f2210o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f2211p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f2212q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0717e0 f2213r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0470B0(Context context, C0497W c0497w, int i4, int i5, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2209n = context;
        this.f2210o = c0497w;
        this.f2211p = i4;
        this.f2212q = i5;
        this.f2213r = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0470B0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0470B0(this.f2209n, this.f2210o, this.f2211p, this.f2212q, this.f2213r, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f2208m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C1090e c1090e = AbstractC0557E.f2515a;
            ExecutorC1089d executorC1089d = ExecutorC1089d.f4068k;
            C0468A0 c0468a0 = new C0468A0(this.f2209n, this.f2210o, this.f2211p, this.f2212q, this.f2213r, null);
            this.f2208m = 1;
            Object objM1196A = AbstractC0624y.m1196A(executorC1089d, c0468a0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1196A == enumC2577a) {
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
