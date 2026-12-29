package p132e1;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: e1.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2036k {
    /* JADX INFO: renamed from: a */
    public static boolean m4279a(PopupWindow popupWindow) {
        return popupWindow.getOverlapAnchor();
    }

    /* JADX INFO: renamed from: b */
    public static int m4280b(PopupWindow popupWindow) {
        return popupWindow.getWindowLayoutType();
    }

    /* JADX INFO: renamed from: c */
    public static void m4281c(PopupWindow popupWindow, boolean z4) {
        popupWindow.setOverlapAnchor(z4);
    }

    /* JADX INFO: renamed from: d */
    public static void m4282d(PopupWindow popupWindow, int i4) {
        popupWindow.setWindowLayoutType(i4);
    }
}
