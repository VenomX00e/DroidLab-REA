package p187q1;

import p162l.C2488j0;

/* JADX INFO: renamed from: q1.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2806c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f9581i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC2810g f9582j;

    public /* synthetic */ RunnableC2806c(DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g, int i4) {
        this.f9581i = i4;
        this.f9582j = dialogInterfaceOnCancelListenerC2810g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9581i) {
            case 0:
                this.f9582j.f9597s.onDismiss(null);
                break;
            default:
                DialogInterfaceOnCancelListenerC2810g dialogInterfaceOnCancelListenerC2810g = this.f9582j;
                if (dialogInterfaceOnCancelListenerC2810g.f9591m != null) {
                    if (dialogInterfaceOnCancelListenerC2810g.f9591m == null) {
                        C2488j0 c2488j0 = new C2488j0();
                        Object obj = DialogInterfaceOnCancelListenerC2810g.f9586x;
                        c2488j0.f8627b = obj;
                        c2488j0.f8628c = obj;
                        c2488j0.f8629d = obj;
                        dialogInterfaceOnCancelListenerC2810g.f9591m = c2488j0;
                    }
                    dialogInterfaceOnCancelListenerC2810g.f9591m.getClass();
                }
                break;
        }
    }
}
