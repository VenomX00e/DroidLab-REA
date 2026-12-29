package p119b1;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1829d {
    /* JADX INFO: renamed from: a */
    public static Object m3709a(int i4, float f, float f4, float f5) {
        return new AccessibilityNodeInfo.RangeInfo(i4, f, f4, f5);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3710b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static void m3711c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
