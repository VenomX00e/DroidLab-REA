package io.flutter.plugin.editing;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillValue;
import p023E2.C0417j;
import p068O1.C1146j;
import p103Y.C1476r;
import p106Y2.C1501p;
import p106Y2.C1503r;

/* JADX INFO: renamed from: io.flutter.plugin.editing.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2267i implements InterfaceC2259a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2268j f7782a;

    public /* synthetic */ C2267i(C2268j c2268j) {
        this.f7782a = c2268j;
    }

    /* JADX INFO: renamed from: a */
    public void m4424a(int i4, C1501p c1501p) {
        C2268j c2268j = this.f7782a;
        View view = c2268j.f7783a;
        c2268j.m4428c();
        c2268j.f7788f = c1501p;
        c2268j.f7787e = new C1146j(2, i4);
        c2268j.f7790h.m4421e(c2268j);
        C0417j c0417j = c1501p.f5236j;
        c2268j.f7790h = new C2264f(c0417j != null ? (C1503r) c0417j.f2045k : null, view);
        if (c0417j == null) {
            c2268j.f7789g = null;
        } else {
            C1501p[] c1501pArr = c1501p.f5238l;
            SparseArray sparseArray = new SparseArray();
            c2268j.f7789g = sparseArray;
            if (c1501pArr == null) {
                sparseArray.put(((String) c0417j.f2043i).hashCode(), c1501p);
            } else {
                for (C1501p c1501p2 : c1501pArr) {
                    C0417j c0417j2 = c1501p2.f5236j;
                    if (c0417j2 != null) {
                        String str = (String) c0417j2.f2043i;
                        c2268j.f7789g.put(str.hashCode(), c1501p2);
                        c2268j.f7785c.notifyValueChanged(view, str.hashCode(), AutofillValue.forText(((C1503r) c0417j2.f2045k).f5243a));
                    }
                }
            }
        }
        c2268j.f7791i = true;
        if (c2268j.f7787e.f4270b == 3) {
            c2268j.f7798p = false;
        }
        c2268j.f7795m = null;
        c2268j.f7790h.m4417a(c2268j);
    }

    /* JADX INFO: renamed from: b */
    public void m4425b(double d3, double d4, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z4 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d5 = dArr[12];
        double d6 = dArr[15];
        double d7 = d5 / d6;
        dArr2[1] = d7;
        dArr2[0] = d7;
        double d8 = dArr[13] / d6;
        dArr2[3] = d8;
        dArr2[2] = d8;
        C1476r c1476r = new C1476r(z4, dArr, dArr2);
        c1476r.m2607c(d3, 0.0d);
        c1476r.m2607c(d3, d4);
        c1476r.m2607c(0.0d, d4);
        C2268j c2268j = this.f7782a;
        double d9 = c2268j.f7783a.getContext().getResources().getDisplayMetrics().density;
        c2268j.f7795m = new Rect((int) (dArr2[0] * d9), (int) (dArr2[2] * d9), (int) Math.ceil(dArr2[1] * d9), (int) Math.ceil(dArr2[3] * d9));
    }

    /* JADX INFO: renamed from: c */
    public void m4426c(C1503r c1503r) {
        C1503r c1503r2;
        int i4;
        int i5;
        C2268j c2268j = this.f7782a;
        View view = c2268j.f7783a;
        if (!c2268j.f7791i && (c1503r2 = c2268j.f7797o) != null && (i4 = c1503r2.f5246d) >= 0 && (i5 = c1503r2.f5247e) > i4) {
            int i6 = i5 - i4;
            int i7 = c1503r.f5247e;
            int i8 = c1503r.f5246d;
            boolean z4 = true;
            if (i6 == i7 - i8) {
                int i9 = 0;
                while (true) {
                    if (i9 >= i6) {
                        z4 = false;
                        break;
                    } else if (c1503r2.f5243a.charAt(i9 + i4) != c1503r.f5243a.charAt(i9 + i8)) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            c2268j.f7791i = z4;
        }
        c2268j.f7797o = c1503r;
        c2268j.f7790h.m4422f(c1503r);
        if (c2268j.f7791i) {
            c2268j.f7784b.restartInput(view);
            c2268j.f7791i = false;
        }
    }
}
