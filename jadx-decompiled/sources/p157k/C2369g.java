package p157k;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: k.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2369g extends BaseAdapter {

    /* JADX INFO: renamed from: i */
    public final MenuC2371i f8188i;

    /* JADX INFO: renamed from: j */
    public int f8189j = -1;

    /* JADX INFO: renamed from: k */
    public boolean f8190k;

    /* JADX INFO: renamed from: l */
    public final boolean f8191l;

    /* JADX INFO: renamed from: m */
    public final LayoutInflater f8192m;

    /* JADX INFO: renamed from: n */
    public final int f8193n;

    public C2369g(MenuC2371i menuC2371i, LayoutInflater layoutInflater, boolean z4, int i4) {
        this.f8191l = z4;
        this.f8192m = layoutInflater;
        this.f8188i = menuC2371i;
        this.f8193n = i4;
        m4664a();
    }

    /* JADX INFO: renamed from: a */
    public final void m4664a() {
        MenuC2371i menuC2371i = this.f8188i;
        MenuItemC2372j menuItemC2372j = menuC2371i.f8213s;
        if (menuItemC2372j != null) {
            menuC2371i.m4674i();
            ArrayList arrayList = menuC2371i.f8204j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((MenuItemC2372j) arrayList.get(i4)) == menuItemC2372j) {
                    this.f8189j = i4;
                    return;
                }
            }
        }
        this.f8189j = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MenuItemC2372j getItem(int i4) {
        ArrayList arrayListM4676k;
        boolean z4 = this.f8191l;
        MenuC2371i menuC2371i = this.f8188i;
        if (z4) {
            menuC2371i.m4674i();
            arrayListM4676k = menuC2371i.f8204j;
        } else {
            arrayListM4676k = menuC2371i.m4676k();
        }
        int i5 = this.f8189j;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return (MenuItemC2372j) arrayListM4676k.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM4676k;
        boolean z4 = this.f8191l;
        MenuC2371i menuC2371i = this.f8188i;
        if (z4) {
            menuC2371i.m4674i();
            arrayListM4676k = menuC2371i.f8204j;
        } else {
            arrayListM4676k = menuC2371i.m4676k();
        }
        return this.f8189j < 0 ? arrayListM4676k.size() : arrayListM4676k.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        boolean z4 = false;
        if (view == null) {
            view = this.f8192m.inflate(this.f8193n, viewGroup, false);
        }
        int i5 = getItem(i4).f8218b;
        int i6 = i4 - 1;
        int i7 = i6 >= 0 ? getItem(i6).f8218b : i5;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f8188i.mo4677l() && i5 != i7) {
            z4 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z4);
        InterfaceC2378p interfaceC2378p = (InterfaceC2378p) view;
        if (this.f8190k) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC2378p.mo3213a(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m4664a();
        super.notifyDataSetChanged();
    }
}
