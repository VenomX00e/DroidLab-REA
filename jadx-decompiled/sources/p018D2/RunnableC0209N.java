package p018D2;

/* JADX INFO: renamed from: D2.N */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0209N implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f715i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0236U f716j;

    public /* synthetic */ RunnableC0209N(C0236U c0236u, int i4) {
        this.f715i = i4;
        this.f716j = c0236u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f715i) {
            case 0:
                C0236U c0236u = this.f716j;
                c0236u.f880b.removeCallbacks(c0236u.f891m);
                c0236u.m583d(true);
                break;
            default:
                this.f716j.m583d(false);
                break;
        }
    }
}
