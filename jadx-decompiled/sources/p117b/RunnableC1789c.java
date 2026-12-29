package p117b;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: b.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1789c implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f6256i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractActivityC1798l f6257j;

    public /* synthetic */ RunnableC1789c(AbstractActivityC1798l abstractActivityC1798l, int i4) {
        this.f6256i = i4;
        this.f6257j = abstractActivityC1798l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6256i) {
            case 0:
                AbstractActivityC1798l abstractActivityC1798l = this.f6257j;
                AbstractC3284h.m5898e(abstractActivityC1798l, "this$0");
                abstractActivityC1798l.invalidateOptionsMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!AbstractC3284h.m5894a(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e4) {
                    if (!AbstractC3284h.m5894a(e4.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e4;
                    }
                    return;
                }
        }
    }
}
