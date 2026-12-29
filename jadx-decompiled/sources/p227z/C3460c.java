package p227z;

import java.util.concurrent.CancellationException;
import p009B3.C0044d;
import p029F3.C0590g;
import p029F3.InterfaceC0620v;
import p035H.C0721g;
import p044J.C0902d;
import p107Z.C1507d;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p158k0.C2387f;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2760Z;
import p199t.C3108h;
import p199t.C3114k;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: z.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3460c extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11737m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3463f f11738n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC2760Z f11739o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AbstractC3285i f11740p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3460c(C3463f c3463f, AbstractC2760Z abstractC2760Z, InterfaceC3202a interfaceC3202a, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11738n = c3463f;
        this.f11739o = abstractC2760Z;
        this.f11740p = (AbstractC3285i) interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3460c) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [v3.a, w3.i] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3460c(this.f11738n, this.f11739o, this.f11740p, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Type inference failed for: r7v0, types: [v3.a, w3.i] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objM1180q;
        int i4;
        boolean z4;
        int i5 = this.f11737m;
        C2246m c2246m = C2246m.f7694a;
        boolean z5 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C3463f c3463f = this.f11738n;
        C3114k c3114k = c3463f.f11750v;
        C3459b c3459b = new C3459b(c3463f, this.f11739o, this.f11740p);
        this.f11737m = 1;
        c3114k.getClass();
        C1507d c1507d = (C1507d) c3459b.mo135a();
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (c1507d == null || c3114k.m5761E0(c1507d, c3114k.f10686C)) {
            objM1180q = c2246m;
        } else {
            C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(this));
            c0590g.m1181r();
            C3108h c3108h = new C3108h(c3459b, c0590g);
            C2387f c2387f = c3114k.f10691y;
            C0902d c0902d = c2387f.f8297a;
            C1507d c1507d2 = (C1507d) c3459b.mo135a();
            if (c1507d2 == null) {
                c0590g.resumeWith(c2246m);
            } else {
                c0590g.m1183t(new C0721g(c2387f, 22, c3108h));
                int i6 = new C0044d(0, c0902d.f3519k - 1, 1).f108j;
                if (i6 >= 0) {
                    while (true) {
                        C1507d c1507d3 = (C1507d) ((C3108h) c0902d.f3517i[i6]).f10657a.mo135a();
                        if (c1507d3 != null) {
                            z4 = z5;
                            C1507d c1507d4 = new C1507d(Math.max(c1507d2.f5256a, c1507d3.f5256a), Math.max(c1507d2.f5257b, c1507d3.f5257b), Math.min(c1507d2.f5258c, c1507d3.f5258c), Math.min(c1507d2.f5259d, c1507d3.f5259d));
                            if (!c1507d4.equals(c1507d2)) {
                                if (!c1507d4.equals(c1507d3)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i7 = c0902d.f3519k - 1;
                                    if (i7 <= i6) {
                                        while (true) {
                                            ((C3108h) c0902d.f3517i[i6]).f10658b.mo1166l(cancellationException);
                                            if (i7 == i6) {
                                                break;
                                            }
                                            i7++;
                                        }
                                    }
                                }
                            } else {
                                c0902d.m1674b(i6 + 1, c3108h);
                                break;
                            }
                        } else {
                            z4 = z5;
                        }
                        if (i6 != 0) {
                            i6--;
                            z5 = z4;
                        } else {
                            i4 = 0;
                        }
                    }
                    if (!c3114k.f10687D) {
                        c3114k.m5762F0();
                    }
                } else {
                    i4 = 0;
                }
                c0902d.m1674b(i4, c3108h);
                if (!c3114k.f10687D) {
                    c3114k.m5762F0();
                }
            }
            objM1180q = c0590g.m1180q();
            if (objM1180q != enumC2577a) {
                objM1180q = c2246m;
            }
        }
        return objM1180q == enumC2577a ? enumC2577a : c2246m;
    }
}
