package p029F3;

import p156j3.C2347j;

/* JADX INFO: renamed from: F3.O */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0567O extends AbstractC0612r {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f2529n = 0;

    /* JADX INFO: renamed from: k */
    public long f2530k;

    /* JADX INFO: renamed from: l */
    public boolean f2531l;

    /* JADX INFO: renamed from: m */
    public C2347j f2532m;

    /* JADX INFO: renamed from: p */
    public final void m1106p(boolean z4) {
        long j4 = this.f2530k - (z4 ? 4294967296L : 1L);
        this.f2530k = j4;
        if (j4 <= 0 && this.f2531l) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1107q(AbstractC0556D abstractC0556D) {
        C2347j c2347j = this.f2532m;
        if (c2347j == null) {
            c2347j = new C2347j();
            this.f2532m = c2347j;
        }
        c2347j.addLast(abstractC0556D);
    }

    /* JADX INFO: renamed from: r */
    public abstract Thread mo1108r();

    public abstract void shutdown();

    /* JADX INFO: renamed from: v */
    public final void m1109v(boolean z4) {
        this.f2530k = (z4 ? 4294967296L : 1L) + this.f2530k;
        if (z4) {
            return;
        }
        this.f2531l = true;
    }

    /* JADX INFO: renamed from: x */
    public abstract long mo1105x();

    /* JADX INFO: renamed from: y */
    public final boolean m1110y() {
        C2347j c2347j = this.f2532m;
        if (c2347j == null) {
            return false;
        }
        AbstractC0556D abstractC0556D = (AbstractC0556D) (c2347j.isEmpty() ? null : c2347j.removeFirst());
        if (abstractC0556D == null) {
            return false;
        }
        abstractC0556D.run();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public void mo1111z(long j4, AbstractRunnableC0564L abstractRunnableC0564L) {
        RunnableC0625z.f2610r.m1103E(j4, abstractRunnableC0564L);
    }
}
