package io.flutter.plugin.platform;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.ScrollCaptureTarget;
import android.view.View;

/* JADX INFO: renamed from: io.flutter.plugin.platform.o */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2283o {
    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ ScrollCaptureSession m4439c(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ScrollCaptureTarget m4440d(View view, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(view, rect, point, scrollCaptureCallback);
    }
}
