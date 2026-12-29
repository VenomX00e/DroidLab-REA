package p119b1;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import p106Y2.C1496k;

/* JADX INFO: renamed from: b1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1834i extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a */
    public final C1496k f6415a;

    public C1834i(C1496k c1496k) {
        this.f6415a = c1496k;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f6415a.mo2696i(i4, new C1833h(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        C1833h c1833hMo2697l = this.f6415a.mo2697l(i4);
        if (c1833hMo2697l == null) {
            return null;
        }
        return c1833hMo2697l.f6412a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i4) {
        this.f6415a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        C1833h c1833hMo2698n = this.f6415a.mo2698n();
        if (c1833hMo2698n == null) {
            return null;
        }
        return c1833hMo2698n.f6412a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i4, int i5, Bundle bundle) {
        return this.f6415a.mo2705z(i4, i5, bundle);
    }
}
