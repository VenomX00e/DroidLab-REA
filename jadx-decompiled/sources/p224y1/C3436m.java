package p224y1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import p072P0.AbstractC1223s;

/* JADX INFO: renamed from: y1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3436m extends AbstractC1223s {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f11712b;

    public C3436m(AbstractC3443t abstractC3443t, int i4) {
        this.f11712b = i4;
        new Rect();
        this.f4505a = abstractC3443t;
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: d */
    public final int mo2190d(View view) {
        int right;
        int i4;
        switch (this.f11712b) {
            case 0:
                C3444u c3444u = (C3444u) view.getLayoutParams();
                ((AbstractC3443t) this.f4505a).getClass();
                right = view.getRight() + ((C3444u) view.getLayoutParams()).f11726a.right;
                i4 = ((ViewGroup.MarginLayoutParams) c3444u).rightMargin;
                break;
            default:
                C3444u c3444u2 = (C3444u) view.getLayoutParams();
                ((AbstractC3443t) this.f4505a).getClass();
                right = view.getBottom() + ((C3444u) view.getLayoutParams()).f11726a.bottom;
                i4 = ((ViewGroup.MarginLayoutParams) c3444u2).bottomMargin;
                break;
        }
        return right + i4;
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: e */
    public final int mo2191e(View view) {
        int left;
        int i4;
        switch (this.f11712b) {
            case 0:
                C3444u c3444u = (C3444u) view.getLayoutParams();
                ((AbstractC3443t) this.f4505a).getClass();
                left = view.getLeft() - ((C3444u) view.getLayoutParams()).f11726a.left;
                i4 = ((ViewGroup.MarginLayoutParams) c3444u).leftMargin;
                break;
            default:
                C3444u c3444u2 = (C3444u) view.getLayoutParams();
                ((AbstractC3443t) this.f4505a).getClass();
                left = view.getTop() - ((C3444u) view.getLayoutParams()).f11726a.top;
                i4 = ((ViewGroup.MarginLayoutParams) c3444u2).topMargin;
                break;
        }
        return left - i4;
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: f */
    public final int mo2192f() {
        int i4;
        int iM6003t;
        switch (this.f11712b) {
            case 0:
                AbstractC3443t abstractC3443t = (AbstractC3443t) this.f4505a;
                i4 = abstractC3443t.f11724f;
                iM6003t = abstractC3443t.m6003t();
                break;
            default:
                AbstractC3443t abstractC3443t2 = (AbstractC3443t) this.f4505a;
                i4 = abstractC3443t2.f11725g;
                iM6003t = abstractC3443t2.m6001r();
                break;
        }
        return i4 - iM6003t;
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: g */
    public final int mo2193g() {
        switch (this.f11712b) {
            case 0:
                return ((AbstractC3443t) this.f4505a).m6002s();
            default:
                return ((AbstractC3443t) this.f4505a).m6004u();
        }
    }

    @Override // p072P0.AbstractC1223s
    /* JADX INFO: renamed from: h */
    public final int mo2194h() {
        int iM6002s;
        int iM6003t;
        switch (this.f11712b) {
            case 0:
                AbstractC3443t abstractC3443t = (AbstractC3443t) this.f4505a;
                iM6002s = abstractC3443t.f11724f - abstractC3443t.m6002s();
                iM6003t = abstractC3443t.m6003t();
                break;
            default:
                AbstractC3443t abstractC3443t2 = (AbstractC3443t) this.f4505a;
                iM6002s = abstractC3443t2.f11725g - abstractC3443t2.m6004u();
                iM6003t = abstractC3443t2.m6001r();
                break;
        }
        return iM6002s - iM6003t;
    }
}
