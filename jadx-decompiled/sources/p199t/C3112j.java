package p199t;

import java.util.concurrent.CancellationException;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p158k0.C2387f;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.EnumC3025T;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3112j extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10671m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10672n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3114k f10673o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3070B0 f10674p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC3100d f10675q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3112j(C3114k c3114k, C3070B0 c3070b0, InterfaceC3100d interfaceC3100d, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10673o = c3114k;
        this.f10674p = c3070b0;
        this.f10675q = interfaceC3100d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3112j) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3112j c3112j = new C3112j(this.f10673o, this.f10674p, this.f10675q, interfaceC2542c);
        c3112j.f10672n = obj;
        return c3112j;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C3114k c3114k = this.f10673o;
        C2387f c2387f = c3114k.f10691y;
        int i4 = this.f10671m;
        try {
            try {
                if (i4 == 0) {
                    AbstractC3457a.m6026U(obj);
                    InterfaceC0574W interfaceC0574WM1209l = AbstractC0624y.m1209l(((InterfaceC0620v) this.f10672n).mo1127h());
                    c3114k.f10687D = true;
                    C3121n0 c3121n0 = c3114k.f10688v;
                    EnumC3025T enumC3025T = EnumC3025T.f10377i;
                    C3110i c3110i = new C3110i(this.f10674p, c3114k, this.f10675q, interfaceC0574WM1209l, null);
                    this.f10671m = 1;
                    Object objM5768e = c3121n0.m5768e(enumC3025T, c3110i, this);
                    EnumC2577a enumC2577a = EnumC2577a.f8847i;
                    if (objM5768e == enumC2577a) {
                        return enumC2577a;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC3457a.m6026U(obj);
                }
                c2387f.m4708e();
                c3114k.f10687D = false;
                c2387f.m4706b(null);
                c3114k.f10685B = false;
                return C2246m.f7694a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            c3114k.f10687D = false;
            c2387f.m4706b(null);
            c3114k.f10685B = false;
            throw th;
        }
    }
}
