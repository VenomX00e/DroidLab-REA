package p072P0;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import p008B2.C0039g;
import p224y1.AbstractC3443t;
import p224y1.C3436m;

/* JADX INFO: renamed from: P0.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1223s {

    /* JADX INFO: renamed from: a */
    public Object f4505a = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public static AbstractC1223s m2189c(AbstractC3443t abstractC3443t, int i4) {
        if (i4 == 0) {
            return new C3436m(abstractC3443t, 0);
        }
        if (i4 == 1) {
            return new C3436m(abstractC3443t, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo2164a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    public abstract void mo2165b(C0039g c0039g);

    /* JADX INFO: renamed from: d */
    public abstract int mo2190d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo2191e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo2192f();

    /* JADX INFO: renamed from: g */
    public abstract int mo2193g();

    /* JADX INFO: renamed from: h */
    public abstract int mo2194h();
}
