package io.flutter.plugin.platform;

import android.util.SparseArray;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C2255h;
import io.flutter.plugin.editing.C2268j;
import io.flutter.view.C2294i;
import java.util.HashMap;
import java.util.HashSet;
import p005B.AbstractC0025a;
import p011C0.C0072s;
import p068O1.C1143g;
import p069O2.AbstractActivityC1166c;
import p069O2.C1170g;
import p069O2.C1176m;
import p074P2.C1234c;
import p074P2.C1239h;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;

/* JADX INFO: renamed from: io.flutter.plugin.platform.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2277i implements InterfaceC2275g {

    /* JADX INFO: renamed from: B */
    public final C0072s f7822B;

    /* JADX INFO: renamed from: j */
    public AbstractActivityC1166c f7825j;

    /* JADX INFO: renamed from: k */
    public C1176m f7826k;

    /* JADX INFO: renamed from: m */
    public C2255h f7828m;

    /* JADX INFO: renamed from: n */
    public C2268j f7829n;

    /* JADX INFO: renamed from: o */
    public C1496k f7830o;

    /* JADX INFO: renamed from: l */
    public FlutterJNI f7827l = null;

    /* JADX INFO: renamed from: w */
    public int f7838w = 0;

    /* JADX INFO: renamed from: x */
    public boolean f7839x = false;

    /* JADX INFO: renamed from: y */
    public boolean f7840y = true;

    /* JADX INFO: renamed from: C */
    public final C1496k f7823C = new C1496k(26, this);

    /* JADX INFO: renamed from: i */
    public final C1239h f7824i = new C1239h(2);

    /* JADX INFO: renamed from: q */
    public final HashMap f7832q = new HashMap();

    /* JADX INFO: renamed from: p */
    public final C2269a f7831p = new C2269a();

    /* JADX INFO: renamed from: r */
    public final HashMap f7833r = new HashMap();

    /* JADX INFO: renamed from: u */
    public final SparseArray f7836u = new SparseArray();

    /* JADX INFO: renamed from: z */
    public final HashSet f7841z = new HashSet();

    /* JADX INFO: renamed from: A */
    public final HashSet f7821A = new HashSet();

    /* JADX INFO: renamed from: v */
    public final SparseArray f7837v = new SparseArray();

    /* JADX INFO: renamed from: s */
    public final SparseArray f7834s = new SparseArray();

    /* JADX INFO: renamed from: t */
    public final SparseArray f7835t = new SparseArray();

    public C2277i() {
        if (C0072s.f198l == null) {
            C0072s.f198l = new C0072s(17);
        }
        this.f7822B = C0072s.f198l;
    }

    /* JADX INFO: renamed from: a */
    public static void m4432a(C2277i c2277i, C1143g c1143g) {
        int i4 = c1143g.f4264c;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalStateException(AbstractC0025a.m50l(AbstractC1489d.m2668r(i4, "Trying to create a view with unknown direction value: ", "(view id: "), c1143g.f4262a, ")"));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4433b() {
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f7836u;
            if (i4 >= sparseArray.size()) {
                return;
            }
            C2270b c2270b = (C2270b) sparseArray.valueAt(i4);
            c2270b.mo2113a();
            c2270b.f4358i.close();
            i4++;
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: c */
    public final void mo2755c(C2294i c2294i) {
        this.f7831p.f7799a = c2294i;
    }

    /* JADX INFO: renamed from: d */
    public final void m4434d(boolean z4) {
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f7836u;
            if (i4 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i4);
            C2270b c2270b = (C2270b) sparseArray.valueAt(i4);
            if (this.f7841z.contains(Integer.valueOf(iKeyAt))) {
                C1234c c1234c = this.f7826k.f4393p;
                if (c1234c != null) {
                    c2270b.mo2115c(c1234c.f4511b);
                }
                z4 &= c2270b.m2117e();
            } else {
                if (!this.f7839x) {
                    c2270b.mo2113a();
                }
                c2270b.setVisibility(8);
                this.f7826k.removeView(c2270b);
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f7835t;
            if (i5 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i5);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f7821A.contains(Integer.valueOf(iKeyAt2)) || (!z4 && this.f7840y)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i5++;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.k] */
    /* JADX INFO: renamed from: e */
    public final void m4435e() {
        if (!this.f7840y || this.f7839x) {
            return;
        }
        C1176m c1176m = this.f7826k;
        c1176m.f4389l.mo2116d();
        C1170g c1170g = c1176m.f4388k;
        if (c1170g == null) {
            C1170g c1170g2 = new C1170g(c1176m.getContext(), c1176m.getWidth(), c1176m.getHeight(), 1);
            c1176m.f4388k = c1170g2;
            c1176m.addView(c1170g2);
        } else {
            c1170g.m2118g(c1176m.getWidth(), c1176m.getHeight());
        }
        c1176m.f4390m = c1176m.f4389l;
        C1170g c1170g3 = c1176m.f4388k;
        c1176m.f4389l = c1170g3;
        C1234c c1234c = c1176m.f4393p;
        if (c1234c != null) {
            c1170g3.mo2115c(c1234c.f4511b);
        }
        this.f7839x = true;
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: f */
    public final boolean mo2756f(int i4) {
        return this.f7832q.containsKey(Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: g */
    public final int m4436g(double d3) {
        return (int) Math.round(d3 * ((double) this.f7825j.getResources().getDisplayMetrics().density));
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: l */
    public final void mo2759l(int i4) {
        if (mo2756f(i4)) {
            ((AbstractC2284p) this.f7832q.get(Integer.valueOf(i4))).getClass();
        } else if (this.f7834s.get(i4) != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC2275g
    /* JADX INFO: renamed from: n */
    public final void mo2760n() {
        this.f7831p.f7799a = null;
    }
}
