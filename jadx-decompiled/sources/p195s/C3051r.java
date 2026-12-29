package p195s;

import p106Y2.C1496k;
import p107Z.C1507d;
import p112a0.C1563g;
import p112a0.C1567k;
import p123c0.C1848b;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p186q0.C2738C;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p216w3.C3295s;

/* JADX INFO: renamed from: s.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3051r extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1507d f10463j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3295s f10464k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f10465l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1567k f10466m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3051r(C1507d c1507d, C3295s c3295s, long j4, C1567k c1567k) {
        super(1);
        this.f10463j = c1507d;
        this.f10464k = c3295s;
        this.f10465l = j4;
        this.f10466m = c1567k;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2738C c2738c = (C2738C) obj;
        c2738c.m5275b();
        C1507d c1507d = this.f10463j;
        float f = c1507d.f5256a;
        float f4 = c1507d.f5257b;
        C3295s c3295s = this.f10464k;
        long j4 = this.f10465l;
        C1567k c1567k = this.f10466m;
        C1848b c1848b = c2738c.f9346i;
        ((C1496k) c1848b.f6422j.f98j).m2690D(f, f4);
        try {
            InterfaceC1850d.m3760V(c2738c, (C1563g) c3295s.f11164i, j4, 0L, 0.0f, c1567k, 890);
            return C2246m.f7694a;
        } finally {
            ((C1496k) c1848b.f6422j.f98j).m2690D(-f, -f4);
        }
    }
}
