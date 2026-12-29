package p162l;

import androidx.appcompat.widget.SearchView;
import p135f1.AbstractC2083b;

/* JADX INFO: renamed from: l.Q */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2460Q implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8542i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ SearchView f8543j;

    public /* synthetic */ RunnableC2460Q(SearchView searchView, int i4) {
        this.f8542i = i4;
        this.f8543j = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8542i) {
            case 0:
                this.f8543j.m3243q();
                break;
            default:
                AbstractC2083b abstractC2083b = this.f8543j.f5631W;
                if (abstractC2083b instanceof ViewOnClickListenerC2476d0) {
                    abstractC2083b.mo4306b(null);
                }
                break;
        }
    }
}
