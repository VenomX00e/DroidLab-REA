package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import p003A2.C0020c;
import p069O2.C1176m;

/* JADX INFO: renamed from: io.flutter.view.e */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC2290e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AccessibilityManager f7854a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2294i f7855b;

    public AccessibilityManagerTouchExplorationStateChangeListenerC2290e(C2294i c2294i, AccessibilityManager accessibilityManager) {
        this.f7855b = c2294i;
        this.f7854a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z4) {
        C2294i c2294i = this.f7855b;
        if (c2294i.f7962t) {
            return;
        }
        boolean z5 = false;
        if (!z4) {
            c2294i.m4473i(false);
            C2293h c2293h = c2294i.f7957o;
            if (c2293h != null) {
                c2294i.m4471g(c2293h.f7915b, 256);
                c2294i.f7957o = null;
            }
        }
        C0020c c0020c = c2294i.f7960r;
        if (c0020c != null) {
            boolean zIsEnabled = this.f7854a.isEnabled();
            C1176m c1176m = (C1176m) c0020c.f43j;
            if (c1176m.f4393p.f4511b.f7735a.getIsSoftwareRenderingEnabled()) {
                c1176m.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z4) {
                z5 = true;
            }
            c1176m.setWillNotDraw(z5);
        }
    }
}
