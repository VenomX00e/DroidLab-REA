package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;
import p003A2.C0020c;
import p008B2.C0039g;
import p069O2.C1176m;

/* JADX INFO: renamed from: io.flutter.view.d */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerAccessibilityStateChangeListenerC2289d implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2294i f7853a;

    public AccessibilityManagerAccessibilityStateChangeListenerC2289d(C2294i c2294i) {
        this.f7853a = c2294i;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z4) {
        C2294i c2294i = this.f7853a;
        C0039g c0039g = c2294i.f7944b;
        if (c2294i.f7962t) {
            return;
        }
        if (z4) {
            ((FlutterJNI) c0039g.f99k).setSemanticsEnabled(true);
        } else {
            c2294i.m4473i(false);
            ((FlutterJNI) c0039g.f99k).setSemanticsEnabled(false);
        }
        C0020c c0020c = c2294i.f7960r;
        if (c0020c != null) {
            boolean zIsTouchExplorationEnabled = c2294i.f7945c.isTouchExplorationEnabled();
            C1176m c1176m = (C1176m) c0020c.f43j;
            if (c1176m.f4393p.f4511b.f7735a.getIsSoftwareRenderingEnabled()) {
                c1176m.setWillNotDraw(false);
            } else {
                c1176m.setWillNotDraw((z4 || zIsTouchExplorationEnabled) ? false : true);
            }
        }
    }
}
