package p224y1;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import p113a1.C1608b;
import p119b1.C1833h;
import p163l0.C2515b;

/* JADX INFO: renamed from: y1.F */
/* JADX INFO: loaded from: classes.dex */
public final class C3416F extends C1608b {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f11623d;

    public C3416F(RecyclerView recyclerView) {
        this.f11623d = recyclerView;
        new C3415E(this);
    }

    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: b */
    public final void mo3092b(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3092b(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if (!(view instanceof RecyclerView) || this.f11623d.m3651l()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo3619A(accessibilityEvent);
        }
    }

    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: c */
    public final void mo3093c(View view, C1833h c1833h) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1833h.f6412a;
        this.f5454a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        c1833h.m3740g("androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = this.f11623d;
        if (recyclerView.m3651l() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC3443t layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f11720b;
        C2515b c2515b = recyclerView2.f6207i;
        C3412B c3412b = recyclerView2.f6204f0;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f11720b.canScrollHorizontally(-1)) {
            c1833h.m3735a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f11720b.canScrollVertically(1) || layoutManager.f11720b.canScrollHorizontally(1)) {
            c1833h.m3735a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.mo3618x(c2515b, c3412b), layoutManager.mo3617q(c2515b, c3412b), false, 0));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p113a1.C1608b
    /* JADX INFO: renamed from: d */
    public final boolean mo3094d(View view, int i4, Bundle bundle) {
        int iM6004u;
        int iM6002s;
        if (super.mo3094d(view, i4, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f11623d;
        if (!recyclerView.m3651l() && recyclerView.getLayoutManager() != null) {
            AbstractC3443t layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f11720b;
            C2515b c2515b = recyclerView2.f6207i;
            if (i4 == 4096) {
                iM6004u = recyclerView2.canScrollVertically(1) ? (layoutManager.f11725g - layoutManager.m6004u()) - layoutManager.m6001r() : 0;
                if (layoutManager.f11720b.canScrollHorizontally(1)) {
                    iM6002s = (layoutManager.f11724f - layoutManager.m6002s()) - layoutManager.m6003t();
                } else {
                    iM6002s = 0;
                }
            } else if (i4 != 8192) {
                iM6002s = 0;
                iM6004u = 0;
            } else {
                iM6004u = recyclerView2.canScrollVertically(-1) ? -((layoutManager.f11725g - layoutManager.m6004u()) - layoutManager.m6001r()) : 0;
                if (layoutManager.f11720b.canScrollHorizontally(-1)) {
                    iM6002s = -((layoutManager.f11724f - layoutManager.m6002s()) - layoutManager.m6003t());
                } else {
                    iM6002s = 0;
                }
            }
            if (iM6004u != 0 || iM6002s != 0) {
                layoutManager.f11720b.m3657r(iM6002s, iM6004u);
                return true;
            }
        }
        return false;
    }
}
