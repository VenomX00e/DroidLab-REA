package p113a1;

import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: a1.X */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1605X {
    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ WindowInsetsAnimation m3073b(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo m3075d(int i4) {
        return new AccessibilityNodeInfo.CollectionInfo(i4, 1, false);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo m3076e(int i4, boolean z4) {
        return new AccessibilityNodeInfo.CollectionItemInfo(i4, 1, 0, 1, z4);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo m3087p(int i4) {
        return new AccessibilityNodeInfo.CollectionInfo(1, i4, false);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo m3088q(int i4, boolean z4) {
        return new AccessibilityNodeInfo.CollectionItemInfo(0, 1, i4, 1, z4);
    }
}
