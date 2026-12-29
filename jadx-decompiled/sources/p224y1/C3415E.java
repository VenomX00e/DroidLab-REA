package p224y1;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p113a1.C1608b;
import p119b1.C1833h;
import p163l0.C2515b;

/* JADX INFO: renamed from: y1.E */
/* JADX INFO: loaded from: classes.dex */
public final class C3415E extends C1608b {

    /* JADX INFO: renamed from: d */
    public final C3416F f11622d;

    public C3415E(C3416F c3416f) {
        this.f11622d = c3416f;
    }

    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: c */
    public final void mo3093c(View view, C1833h c1833h) {
        this.f5454a.onInitializeAccessibilityNodeInfo(view, c1833h.f6412a);
        C3416F c3416f = this.f11622d;
        RecyclerView recyclerView = c3416f.f11623d;
        RecyclerView recyclerView2 = c3416f.f11623d;
        if (recyclerView.m3651l() || recyclerView2.getLayoutManager() == null) {
            return;
        }
        recyclerView2.getLayoutManager().getClass();
        RecyclerView.m3641j(view);
    }

    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: d */
    public final boolean mo3094d(View view, int i4, Bundle bundle) {
        if (super.mo3094d(view, i4, bundle)) {
            return true;
        }
        C3416F c3416f = this.f11622d;
        RecyclerView recyclerView = c3416f.f11623d;
        RecyclerView recyclerView2 = c3416f.f11623d;
        if (!recyclerView.m3651l() && recyclerView2.getLayoutManager() != null) {
            C2515b c2515b = recyclerView2.getLayoutManager().f11720b.f6207i;
        }
        return false;
    }
}
