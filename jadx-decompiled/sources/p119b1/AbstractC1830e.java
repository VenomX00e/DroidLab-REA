package p119b1;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: b1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1830e {
    /* JADX INFO: renamed from: a */
    public static C1832g m3712a(boolean z4, int i4, int i5, int i6, int i7, boolean z5, String str, String str2) {
        return new C1832g(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z4).setColumnIndex(i4).setRowIndex(i5).setColumnSpan(i6).setRowSpan(i7).setSelected(z5).setRowTitle(str).setColumnTitle(str2).build());
    }

    /* JADX INFO: renamed from: b */
    public static C1833h m3713b(AccessibilityNodeInfo accessibilityNodeInfo, int i4, int i5) {
        AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4, i5);
        if (child != null) {
            return new C1833h((Object) child);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m3714c(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
    }

    /* JADX INFO: renamed from: d */
    public static String m3715d(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
    }

    /* JADX INFO: renamed from: e */
    public static AccessibilityNodeInfo.ExtraRenderingInfo m3716e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    /* JADX INFO: renamed from: f */
    public static C1833h m3717f(AccessibilityNodeInfo accessibilityNodeInfo, int i4) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(i4);
        if (parent != null) {
            return new C1833h((Object) parent);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static String m3718g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3719h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* JADX INFO: renamed from: i */
    public static void m3720i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z4) {
        accessibilityNodeInfo.setTextSelectable(z4);
    }

    /* JADX INFO: renamed from: j */
    public static void m3721j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
