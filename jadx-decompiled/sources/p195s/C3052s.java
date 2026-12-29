package p195s;

import p008B2.C0039g;
import p106Y2.C1496k;
import p107Z.AbstractC1504a;
import p107Z.C1509f;
import p112a0.AbstractC1570n;
import p112a0.C1554M;
import p123c0.C1848b;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p186q0.C2738C;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: s.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3052s extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f10467j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC1570n f10468k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f10469l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ float f10470m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ float f10471n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f10472o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f10473p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C1853g f10474q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3052s(boolean z4, C1554M c1554m, long j4, float f, float f4, long j5, long j6, C1853g c1853g) {
        super(1);
        this.f10467j = z4;
        this.f10468k = c1554m;
        this.f10469l = j4;
        this.f10470m = f;
        this.f10471n = f4;
        this.f10472o = j5;
        this.f10473p = j6;
        this.f10474q = c1853g;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2738C c2738c = (C2738C) obj;
        c2738c.m5275b();
        C1848b c1848b = c2738c.f9346i;
        if (this.f10467j) {
            InterfaceC1850d.m3759U(c2738c, this.f10468k, 0L, 0L, this.f10469l, 0.0f, null, 246);
        } else {
            long j4 = this.f10469l;
            float fM2714b = AbstractC1504a.m2714b(j4);
            float f = this.f10470m;
            if (fM2714b < f) {
                float f4 = this.f10471n;
                float fM2739d = C1509f.m2739d(c1848b.mo3767c());
                float f5 = this.f10471n;
                float f6 = fM2739d - f5;
                float fM2737b = C1509f.m2737b(c1848b.mo3767c()) - f5;
                AbstractC1570n abstractC1570n = this.f10468k;
                long j5 = this.f10469l;
                C0039g c0039g = c1848b.f6422j;
                long jM88F = c0039g.m88F();
                c0039g.m87E().mo2940l();
                try {
                    ((C0039g) ((C1496k) c0039g.f98j).f5212j).m87E().mo2936h(f4, f4, f6, fM2737b, 0);
                    InterfaceC1850d.m3759U(c2738c, abstractC1570n, 0L, 0L, j5, 0.0f, null, 246);
                } finally {
                    c0039g.m87E().mo2939k();
                    c0039g.m101T(jM88F);
                }
            } else {
                InterfaceC1850d.m3759U(c2738c, this.f10468k, this.f10472o, this.f10473p, AbstractC2360w.m4618q(f, j4), 0.0f, this.f10474q, 208);
            }
        }
        return C2246m.f7694a;
    }
}
