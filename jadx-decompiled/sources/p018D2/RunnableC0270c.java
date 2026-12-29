package p018D2;

import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0270c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1063i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC3202a f1064j;

    public /* synthetic */ RunnableC0270c(int i4, InterfaceC3202a interfaceC3202a) {
        this.f1063i = i4;
        this.f1064j = interfaceC3202a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1063i) {
            case 0:
                this.f1064j.mo135a();
                break;
            case 1:
                this.f1064j.mo135a();
                break;
            default:
                this.f1064j.mo135a();
                break;
        }
    }
}
