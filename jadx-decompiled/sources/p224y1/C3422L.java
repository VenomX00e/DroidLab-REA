package p224y1;

import android.view.View;
import android.view.ViewGroup;
import p023E2.C0417j;
import p078Q2.C1273g;
import p110Z2.C1522a;
import p110Z2.InterfaceC1525d;
import p110Z2.InterfaceC1534m;

/* JADX INFO: renamed from: y1.L */
/* JADX INFO: loaded from: classes.dex */
public final class C3422L implements InterfaceC1525d {

    /* JADX INFO: renamed from: i */
    public final Object f11648i;

    /* JADX INFO: renamed from: j */
    public final Object f11649j;

    public C3422L(C3442s c3442s) {
        this.f11648i = c3442s;
        C3421K c3421k = new C3421K();
        c3421k.f11643a = 0;
        this.f11649j = c3421k;
    }

    /* JADX INFO: renamed from: a */
    public View m5979a(int i4, int i5, int i6, int i7) {
        int iM6002s;
        int i8;
        int iM6003t;
        View viewM5999o;
        int left;
        int i9;
        int right;
        int i10;
        C3421K c3421k = (C3421K) this.f11649j;
        C3442s c3442s = (C3442s) this.f11648i;
        switch (c3442s.f11717a) {
            case 0:
                iM6002s = c3442s.f11718b.m6002s();
                break;
            default:
                iM6002s = c3442s.f11718b.m6004u();
                break;
        }
        switch (c3442s.f11717a) {
            case 0:
                AbstractC3443t abstractC3443t = c3442s.f11718b;
                i8 = abstractC3443t.f11724f;
                iM6003t = abstractC3443t.m6003t();
                break;
            default:
                AbstractC3443t abstractC3443t2 = c3442s.f11718b;
                i8 = abstractC3443t2.f11725g;
                iM6003t = abstractC3443t2.m6001r();
                break;
        }
        int i11 = i8 - iM6003t;
        int i12 = i5 > i4 ? 1 : -1;
        View view = null;
        while (i4 != i5) {
            switch (c3442s.f11717a) {
                case 0:
                    viewM5999o = c3442s.f11718b.m5999o(i4);
                    break;
                default:
                    viewM5999o = c3442s.f11718b.m5999o(i4);
                    break;
            }
            switch (c3442s.f11717a) {
                case 0:
                    C3444u c3444u = (C3444u) viewM5999o.getLayoutParams();
                    left = viewM5999o.getLeft() - ((C3444u) viewM5999o.getLayoutParams()).f11726a.left;
                    i9 = ((ViewGroup.MarginLayoutParams) c3444u).leftMargin;
                    break;
                default:
                    C3444u c3444u2 = (C3444u) viewM5999o.getLayoutParams();
                    left = viewM5999o.getTop() - ((C3444u) viewM5999o.getLayoutParams()).f11726a.top;
                    i9 = ((ViewGroup.MarginLayoutParams) c3444u2).topMargin;
                    break;
            }
            int i13 = left - i9;
            switch (c3442s.f11717a) {
                case 0:
                    C3444u c3444u3 = (C3444u) viewM5999o.getLayoutParams();
                    right = viewM5999o.getRight() + ((C3444u) viewM5999o.getLayoutParams()).f11726a.right;
                    i10 = ((ViewGroup.MarginLayoutParams) c3444u3).rightMargin;
                    break;
                default:
                    C3444u c3444u4 = (C3444u) viewM5999o.getLayoutParams();
                    right = viewM5999o.getBottom() + ((C3444u) viewM5999o.getLayoutParams()).f11726a.bottom;
                    i10 = ((ViewGroup.MarginLayoutParams) c3444u4).bottomMargin;
                    break;
            }
            int i14 = right + i10;
            c3421k.f11644b = iM6002s;
            c3421k.f11645c = i11;
            c3421k.f11646d = i13;
            c3421k.f11647e = i14;
            if (i6 != 0) {
                c3421k.f11643a = i6;
                if (c3421k.m5978a()) {
                    return viewM5999o;
                }
            }
            if (i7 != 0) {
                c3421k.f11643a = i7;
                if (c3421k.m5978a()) {
                    view = viewM5999o;
                }
            }
            i4 += i12;
        }
        return view;
    }

    @Override // p110Z2.InterfaceC1525d
    /* JADX INFO: renamed from: d */
    public void mo157d(Object obj) throws Throwable {
        ((C1273g) this.f11648i).mo2127a(((InterfaceC1534m) ((C0417j) ((C1522a) this.f11649j).f5313k).f2045k).mo2774a(obj));
    }

    public C3422L(C1522a c1522a, C1273g c1273g) {
        this.f11649j = c1522a;
        this.f11648i = c1273g;
    }
}
