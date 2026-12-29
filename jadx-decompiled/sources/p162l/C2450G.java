package p162l;

import android.widget.AbsListView;

/* JADX INFO: renamed from: l.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2450G implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2452I f8494a;

    public C2450G(AbstractC2452I abstractC2452I) {
        this.f8494a = abstractC2452I;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i4, int i5, int i6) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i4) {
        AbstractC2452I abstractC2452I = this.f8494a;
        RunnableC2449F runnableC2449F = abstractC2452I.f8515v;
        if (i4 != 1 || abstractC2452I.f8501D.getInputMethodMode() == 2 || abstractC2452I.f8501D.getContentView() == null) {
            return;
        }
        abstractC2452I.f8519z.removeCallbacks(runnableC2449F);
        runnableC2449F.run();
    }
}
