package p079R;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import p005B.AbstractC0025a;
import p044J.C0902d;
import p106Y2.AbstractC1489d;
import p163l0.AbstractC2517d;
import p217x.C3315h;

/* JADX INFO: renamed from: R.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1305w {

    /* JADX INFO: renamed from: a */
    public int f4741a;

    /* JADX INFO: renamed from: b */
    public Object f4742b;

    /* JADX INFO: renamed from: c */
    public Object f4743c;

    /* JADX INFO: renamed from: a */
    public void m2344a(int i4) {
        if (i4 < 0 || i4 >= this.f4741a) {
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "Index ", ", size ");
            sbM2668r.append(this.f4741a);
            throw new IndexOutOfBoundsException(sbM2668r.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public C3315h m2345b(int i4) {
        m2344a(i4);
        C3315h c3315h = (C3315h) this.f4743c;
        if (c3315h != null) {
            int i5 = c3315h.f11209a;
            if (i4 < c3315h.f11210b + i5 && i5 <= i4) {
                return c3315h;
            }
        }
        C0902d c0902d = (C0902d) this.f4742b;
        C3315h c3315h2 = (C3315h) c0902d.f3517i[AbstractC2517d.m4916i(i4, c0902d)];
        this.f4743c = c3315h2;
        return c3315h2;
    }

    /* JADX INFO: renamed from: c */
    public int m2346c() {
        int i4 = this.f4741a;
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        View viewFindViewById = ((Activity) this.f4742b).findViewById(i4);
        if (viewFindViewById != null) {
            return viewFindViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "FlutterView with ID ", "not found"));
    }

    /* JADX INFO: renamed from: d */
    public void m2347d(int i4) {
        int i5 = this.f4741a;
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        View viewFindViewById = ((Activity) this.f4742b).findViewById(i5);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i5, "FlutterView with ID ", "not found"));
        }
        if (viewFindViewById.getContentSensitivity() == i4) {
            return;
        }
        viewFindViewById.setContentSensitivity(i4);
        viewFindViewById.invalidate();
    }
}
