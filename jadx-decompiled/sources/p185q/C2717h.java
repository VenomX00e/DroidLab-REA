package p185q;

import p035H.C0713d;
import p035H.C0741q;
import p071P.C1192b;
import p087T.C1356d;
import p087T.InterfaceC1364l;
import p134f0.C2081a;
import p152i3.C2246m;
import p163l0.AbstractC2517d;
import p177o0.C2618A;
import p190r.C2861g0;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2717h extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9244j = 1;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f9245k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9246l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9247m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9248n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f9249o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f9250p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2717h(C2081a c2081a, String str, InterfaceC1364l interfaceC1364l, C1356d c1356d, C2618A c2618a, int i4) {
        super(2);
        this.f9247m = c2081a;
        this.f9248n = str;
        this.f9245k = interfaceC1364l;
        this.f9249o = c1356d;
        this.f9250p = c2618a;
        this.f9246l = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f9244j) {
            case 0:
                ((Number) obj2).intValue();
                C2861g0 c2861g0 = (C2861g0) this.f9247m;
                InterfaceC3204c interfaceC3204c = (InterfaceC3204c) this.f9248n;
                InterfaceC3204c interfaceC3204c2 = (InterfaceC3204c) this.f9249o;
                C1192b c1192b = (C1192b) this.f9250p;
                AbstractC2517d.m4909b(c2861g0, this.f9245k, interfaceC3204c, interfaceC3204c2, c1192b, (C0741q) obj, C0713d.m1379Q(this.f9246l | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C2081a c2081a = (C2081a) this.f9247m;
                String str = (String) this.f9248n;
                C1356d c1356d = (C1356d) this.f9249o;
                C2618A c2618a = (C2618A) this.f9250p;
                AbstractC2517d.m4910c(c2081a, str, this.f9245k, c1356d, c2618a, (C0741q) obj, C0713d.m1379Q(this.f9246l | 1));
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2717h(C2861g0 c2861g0, InterfaceC1364l interfaceC1364l, InterfaceC3204c interfaceC3204c, InterfaceC3204c interfaceC3204c2, C1192b c1192b, int i4) {
        super(2);
        this.f9247m = c2861g0;
        this.f9245k = interfaceC1364l;
        this.f9248n = interfaceC3204c;
        this.f9249o = interfaceC3204c2;
        this.f9250p = c1192b;
        this.f9246l = i4;
    }
}
