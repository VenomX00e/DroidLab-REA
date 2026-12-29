package p119b1;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1828c {

    /* JADX INFO: renamed from: c */
    public static final C1828c f6401c;

    /* JADX INFO: renamed from: d */
    public static final C1828c f6402d;

    /* JADX INFO: renamed from: e */
    public static final C1828c f6403e;

    /* JADX INFO: renamed from: f */
    public static final C1828c f6404f;

    /* JADX INFO: renamed from: g */
    public static final C1828c f6405g;

    /* JADX INFO: renamed from: h */
    public static final C1828c f6406h;

    /* JADX INFO: renamed from: i */
    public static final C1828c f6407i;

    /* JADX INFO: renamed from: j */
    public static final C1828c f6408j;

    /* JADX INFO: renamed from: a */
    public final Object f6409a;

    /* JADX INFO: renamed from: b */
    public final int f6410b;

    static {
        new C1828c(null, 1, null, null);
        new C1828c(null, 2, null, null);
        new C1828c(null, 4, null, null);
        new C1828c(null, 8, null, null);
        new C1828c(null, 16, null, null);
        new C1828c(null, 32, null, null);
        f6401c = new C1828c(null, 64, null, null);
        f6402d = new C1828c(null, 128, null, null);
        new C1828c(null, 256, null, AbstractC1835j.class);
        new C1828c(null, 512, null, AbstractC1835j.class);
        new C1828c(null, 1024, null, AbstractC1836k.class);
        new C1828c(null, 2048, null, AbstractC1836k.class);
        f6403e = new C1828c(null, 4096, null, null);
        f6404f = new C1828c(null, 8192, null, null);
        new C1828c(null, 16384, null, null);
        new C1828c(null, 32768, null, null);
        new C1828c(null, 65536, null, null);
        new C1828c(null, 131072, null, AbstractC1840o.class);
        new C1828c(null, 262144, null, null);
        new C1828c(null, 524288, null, null);
        new C1828c(null, 1048576, null, null);
        new C1828c(null, 2097152, null, AbstractC1841p.class);
        int i4 = Build.VERSION.SDK_INT;
        new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, AbstractC1838m.class);
        f6405g = new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        f6406h = new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        f6407i = new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        f6408j = new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        new C1828c(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null);
        new C1828c(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null);
        new C1828c(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null);
        new C1828c(i4 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null);
        new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, AbstractC1839n.class);
        new C1828c(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, AbstractC1837l.class);
        new C1828c(i4 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null);
        new C1828c(i4 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null);
        new C1828c(i4 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new C1828c(i4 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new C1828c(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null);
        new C1828c(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null);
        new C1828c(i4 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null);
        new C1828c(i4 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null);
        new C1828c(i4 >= 34 ? AbstractC1831f.m3722a() : null, R.id.accessibilityActionScrollInDirection, null, null);
    }

    public C1828c(int i4, String str) {
        this(null, i4, str, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1828c)) {
            return false;
        }
        Object obj2 = ((C1828c) obj).f6409a;
        Object obj3 = this.f6409a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f6409a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM3734d = C1833h.m3734d(this.f6410b);
        if (strM3734d.equals("ACTION_UNKNOWN")) {
            Object obj = this.f6409a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM3734d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM3734d);
        return sb.toString();
    }

    public C1828c(Object obj, int i4, CharSequence charSequence, Class cls) {
        this.f6410b = i4;
        if (obj == null) {
            this.f6409a = new AccessibilityNodeInfo.AccessibilityAction(i4, charSequence);
        } else {
            this.f6409a = obj;
        }
    }
}
