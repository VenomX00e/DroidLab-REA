package p029F3;

/* JADX INFO: renamed from: F3.J */
/* JADX INFO: loaded from: classes.dex */
public final class C0562J extends AbstractRunnableC0564L {

    /* JADX INFO: renamed from: k */
    public final C0590g f2520k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC0566N f2521l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0562J(AbstractC0566N abstractC0566N, long j4, C0590g c0590g) {
        super(j4);
        this.f2521l = abstractC0566N;
        this.f2520k = c0590g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2520k.m1172C(this.f2521l);
    }

    @Override // p029F3.AbstractRunnableC0564L
    public final String toString() {
        return super.toString() + this.f2520k;
    }
}
