package io.flutter.plugin.platform;

import android.view.MotionEvent;
import io.flutter.view.C2294i;
import p069O2.C1170g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2270b extends C1170g {

    /* JADX INFO: renamed from: p */
    public C2269a f7800p;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C2269a c2269a = this.f7800p;
        if (c2269a != null) {
            C2294i c2294i = c2269a.f7799a;
            if (c2294i == null ? false : c2294i.m4469e(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
