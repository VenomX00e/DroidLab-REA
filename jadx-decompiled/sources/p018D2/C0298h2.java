package p018D2;

import android.graphics.drawable.Drawable;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0298h2 {

    /* JADX INFO: renamed from: a */
    public final String f1229a;

    /* JADX INFO: renamed from: b */
    public final Drawable f1230b;

    public C0298h2(String str, Drawable drawable) {
        AbstractC3284h.m5898e(str, "label");
        this.f1229a = str;
        this.f1230b = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0298h2)) {
            return false;
        }
        C0298h2 c0298h2 = (C0298h2) obj;
        return AbstractC3284h.m5894a(this.f1229a, c0298h2.f1229a) && AbstractC3284h.m5894a(this.f1230b, c0298h2.f1230b);
    }

    public final int hashCode() {
        int iHashCode = this.f1229a.hashCode() * 31;
        Drawable drawable = this.f1230b;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        return "AppInfoCacheEntry(label=" + this.f1229a + ", icon=" + this.f1230b + ")";
    }
}
