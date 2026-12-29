package p177o0;

import p045J0.C0905a;
import p045J0.C0913i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o0.G */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2624G {

    /* JADX INFO: renamed from: i */
    public int f8985i;

    /* JADX INFO: renamed from: j */
    public int f8986j;

    /* JADX INFO: renamed from: k */
    public long f8987k = AbstractC3457a.m6040e(0, 0);

    /* JADX INFO: renamed from: l */
    public long f8988l = AbstractC2626I.f8993a;

    /* JADX INFO: renamed from: m */
    public long f8989m = 0;

    /* JADX INFO: renamed from: P */
    public final int m5083P() {
        return (int) (this.f8987k >> 32);
    }

    /* JADX INFO: renamed from: Q */
    public final void m5084Q() {
        this.f8985i = AbstractC3457a.m6059p((int) (this.f8987k >> 32), C0905a.m1699j(this.f8988l), C0905a.m1697h(this.f8988l));
        int iM6059p = AbstractC3457a.m6059p((int) (this.f8987k & 4294967295L), C0905a.m1698i(this.f8988l), C0905a.m1696g(this.f8988l));
        this.f8986j = iM6059p;
        int i4 = this.f8985i;
        long j4 = this.f8987k;
        this.f8989m = AbstractC2686a.m5192d((i4 - ((int) (j4 >> 32))) / 2, (iM6059p - ((int) (j4 & 4294967295L))) / 2);
    }

    /* JADX INFO: renamed from: T */
    public abstract void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c);

    /* JADX INFO: renamed from: W */
    public final void m5086W(long j4) {
        if (C0913i.m1718a(this.f8987k, j4)) {
            return;
        }
        this.f8987k = j4;
        m5084Q();
    }

    /* JADX INFO: renamed from: X */
    public final void m5087X(long j4) {
        if (C0905a.m1691b(this.f8988l, j4)) {
            return;
        }
        this.f8988l = j4;
        m5084Q();
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo5088f();
}
