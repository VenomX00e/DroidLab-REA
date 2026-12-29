package p023E2;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: E2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0416i {

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeInfo f2040a;

    /* JADX INFO: renamed from: b */
    public final Rect f2041b;

    /* JADX INFO: renamed from: c */
    public final int f2042c;

    public C0416i(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect, int i4) {
        this.f2040a = accessibilityNodeInfo;
        this.f2041b = rect;
        this.f2042c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0416i)) {
            return false;
        }
        C0416i c0416i = (C0416i) obj;
        return AbstractC3284h.m5894a(this.f2040a, c0416i.f2040a) && AbstractC3284h.m5894a(this.f2041b, c0416i.f2041b) && this.f2042c == c0416i.f2042c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2042c) + ((this.f2041b.hashCode() + (this.f2040a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(node=");
        sb.append(this.f2040a);
        sb.append(", bounds=");
        sb.append(this.f2041b);
        sb.append(", confidence=");
        return AbstractC0025a.m50l(sb, this.f2042c, ")");
    }
}
