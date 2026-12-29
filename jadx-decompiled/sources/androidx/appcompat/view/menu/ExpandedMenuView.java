package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p157k.InterfaceC2370h;
import p157k.MenuItemC2372j;
import p162l.C2488j0;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC2370h, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: i */
    public static final int[] f5525i = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C2488j0 c2488j0M4819k = C2488j0.m4819k(context, attributeSet, f5525i, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) c2488j0M4819k.f8628c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c2488j0M4819k.m4825f(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c2488j0M4819k.m4825f(1));
        }
        c2488j0M4819k.m4832n();
    }

    @Override // p157k.InterfaceC2370h
    /* JADX INFO: renamed from: a */
    public final boolean mo3218a(MenuItemC2372j menuItemC2372j) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        throw null;
    }
}
