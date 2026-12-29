package p162l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p157k.C2369g;
import p157k.MenuC2371i;
import p157k.MenuItemC2372j;

/* JADX INFO: renamed from: l.K */
/* JADX INFO: loaded from: classes.dex */
public final class C2454K extends AbstractC2513z {

    /* JADX INFO: renamed from: v */
    public final int f8520v;

    /* JADX INFO: renamed from: w */
    public final int f8521w;

    /* JADX INFO: renamed from: x */
    public InterfaceC2453J f8522x;

    /* JADX INFO: renamed from: y */
    public MenuItemC2372j f8523y;

    public C2454K(Context context, boolean z4) {
        super(context, z4);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f8520v = 21;
            this.f8521w = 22;
        } else {
            this.f8520v = 22;
            this.f8521w = 21;
        }
    }

    @Override // p162l.AbstractC2513z, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C2369g c2369g;
        int headersCount;
        int iPointToPosition;
        int i4;
        if (this.f8522x != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c2369g = (C2369g) headerViewListAdapter.getWrappedAdapter();
            } else {
                c2369g = (C2369g) adapter;
                headersCount = 0;
            }
            MenuItemC2372j item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i4 = iPointToPosition - headersCount) < 0 || i4 >= c2369g.getCount()) ? null : c2369g.getItem(i4);
            MenuItemC2372j menuItemC2372j = this.f8523y;
            if (menuItemC2372j != item) {
                MenuC2371i menuC2371i = c2369g.f8188i;
                if (menuItemC2372j != null) {
                    this.f8522x.mo2694c(menuC2371i, menuItemC2372j);
                }
                this.f8523y = item;
                if (item != null) {
                    this.f8522x.mo2693a(menuC2371i, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i4 == this.f8520v) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i4 != this.f8521w) {
            return super.onKeyDown(i4, keyEvent);
        }
        setSelection(-1);
        ((C2369g) getAdapter()).f8188i.m4668c(false);
        return true;
    }

    public void setHoverListener(InterfaceC2453J interfaceC2453J) {
        this.f8522x = interfaceC2453J;
    }

    @Override // p162l.AbstractC2513z, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
