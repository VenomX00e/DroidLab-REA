package p113a1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: renamed from: a1.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1603V {

    /* JADX INFO: renamed from: a */
    public final C1601T f5447a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i4 = C1600S.f5444q;
        } else {
            int i5 = C1601T.f5445b;
        }
    }

    public C1603V(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.f5447a = new C1600S(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f5447a = new C1599Q(this, windowInsets);
        } else if (i4 >= 28) {
            this.f5447a = new C1597O(this, windowInsets);
        } else {
            this.f5447a = new C1596N(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1603V m3069a(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        C1603V c1603v = new C1603V(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = AbstractC1583A.f5416a;
            C1603V c1603vM3160a = AbstractC1625s.m3160a(view);
            C1601T c1601t = c1603v.f5447a;
            c1601t.mo3024o(c1603vM3160a);
            c1601t.mo3019d(view.getRootView());
        }
        return c1603v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1603V) {
            return Objects.equals(this.f5447a, ((C1603V) obj).f5447a);
        }
        return false;
    }

    public final int hashCode() {
        C1601T c1601t = this.f5447a;
        if (c1601t == null) {
            return 0;
        }
        return c1601t.hashCode();
    }

    public C1603V() {
        this.f5447a = new C1601T(this);
    }
}
