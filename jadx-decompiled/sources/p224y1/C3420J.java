package p224y1;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: y1.J */
/* JADX INFO: loaded from: classes.dex */
public final class C3420J {

    /* JADX INFO: renamed from: a */
    public final ArrayList f11638a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f11639b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public int f11640c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public final int f11641d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StaggeredGridLayoutManager f11642e;

    public C3420J(StaggeredGridLayoutManager staggeredGridLayoutManager, int i4) {
        this.f11642e = staggeredGridLayoutManager;
        this.f11641d = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m5977a(int i4) {
        int i5 = this.f11640c;
        if (i5 != Integer.MIN_VALUE) {
            return i5;
        }
        if (this.f11638a.size() == 0) {
            return i4;
        }
        ArrayList arrayList = this.f11638a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        C3417G c3417g = (C3417G) view.getLayoutParams();
        this.f11640c = this.f11642e.f6234j.mo2190d(view);
        c3417g.getClass();
        return this.f11640c;
    }
}
