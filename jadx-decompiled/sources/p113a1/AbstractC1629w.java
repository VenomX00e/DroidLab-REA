package p113a1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import p128d1.AbstractC2016a;

/* JADX INFO: renamed from: a1.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1629w {
    /* JADX INFO: renamed from: a */
    public static View.AccessibilityDelegate m3190a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* JADX INFO: renamed from: b */
    public static ContentCaptureSession m3191b(View view) {
        return view.getContentCaptureSession();
    }

    /* JADX INFO: renamed from: c */
    public static List<Rect> m3192c(View view) {
        return view.getSystemGestureExclusionRects();
    }

    /* JADX INFO: renamed from: d */
    public static void m3193d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4, int i5) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i4, i5);
    }

    /* JADX INFO: renamed from: e */
    public static void m3194e(View view, AbstractC2016a abstractC2016a) {
        view.setContentCaptureSession(null);
    }

    /* JADX INFO: renamed from: f */
    public static void m3195f(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }
}
