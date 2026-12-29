package p157k;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: k.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2373k implements InterfaceC2379q, InterfaceC2377o, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: i */
    public Rect f8243i;

    /* JADX INFO: renamed from: m */
    public static int m4690m(ListAdapter listAdapter, Context context, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i5 = 0;
        int i6 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = listAdapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i7, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i4) {
                return i4;
            }
            if (measuredWidth > i5) {
                i5 = measuredWidth;
            }
        }
        return i5;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: a */
    public final boolean mo4691a(MenuItemC2372j menuItemC2372j) {
        return false;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: e */
    public final boolean mo4692e(MenuItemC2372j menuItemC2372j) {
        return false;
    }

    @Override // p157k.InterfaceC2377o
    /* JADX INFO: renamed from: i */
    public final void mo4693i(Context context, MenuC2371i menuC2371i) {
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo4655l(MenuC2371i menuC2371i);

    /* JADX INFO: renamed from: n */
    public abstract void mo4656n(View view);

    /* JADX INFO: renamed from: o */
    public abstract void mo4657o(boolean z4);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C2369g) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C2369g) listAdapter).f8188i.m4681p((MenuItem) listAdapter.getItem(i4), this, !(this instanceof ViewOnKeyListenerC2368f) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo4658p(int i4);

    /* JADX INFO: renamed from: q */
    public abstract void mo4659q(int i4);

    /* JADX INFO: renamed from: r */
    public abstract void mo4660r(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: s */
    public abstract void mo4661s(boolean z4);

    /* JADX INFO: renamed from: t */
    public abstract void mo4662t(int i4);
}
