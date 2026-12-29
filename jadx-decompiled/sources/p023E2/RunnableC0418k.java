package p023E2;

/* JADX INFO: renamed from: E2.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0418k implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2047i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0419l f2048j;

    public /* synthetic */ RunnableC0418k(C0419l c0419l, int i4) {
        this.f2047i = i4;
        this.f2048j = c0419l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2047i) {
            case 0:
                C0415h c0415h = this.f2048j.f2056h;
                if (c0415h != null) {
                    c0415h.f2028n.m1000a(0.0f, 0.0f);
                }
                break;
            default:
                C0419l c0419l = this.f2048j;
                int iM987d = c0419l.m987d();
                if (iM987d != c0419l.f2058j) {
                    c0419l.f2058j = iM987d;
                }
                c0419l.m990g();
                break;
        }
    }
}
