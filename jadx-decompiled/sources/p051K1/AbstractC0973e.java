package p051K1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import p005B.AbstractC0025a;
import p027F1.C0459b;
import p041I1.C0834b;
import p041I1.C0835c;
import p041I1.C0843k;
import p041I1.C0844l;
import p041I1.C0846n;
import p113a1.AbstractC1594L;
import p113a1.C1591I;
import p113a1.C1592J;
import p113a1.C1593K;
import p113a1.C1603V;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0973e {
    /* JADX INFO: renamed from: a */
    public static C0835c m1768a(C0844l c0844l, FoldingFeature foldingFeature) {
        C0834b c0834b;
        C0834b c0834b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c0834b = C0834b.f3261o;
        } else {
            if (type != 2) {
                return null;
            }
            c0834b = C0834b.f3262p;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c0834b2 = C0834b.f3259m;
        } else {
            if (state != 2) {
                return null;
            }
            c0834b2 = C0834b.f3260n;
        }
        Rect bounds = foldingFeature.getBounds();
        AbstractC3284h.m5897d(bounds, "oemFeature.bounds");
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        if (i4 > i6) {
            throw new IllegalArgumentException(AbstractC0025a.m45g(i4, i6, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i5 > i7) {
            throw new IllegalArgumentException(AbstractC0025a.m45g(i5, i7, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
        Rect rectM1050a = c0844l.f3285a.m1050a();
        int i8 = i7 - i5;
        if (i8 == 0 && i6 - i4 == 0) {
            return null;
        }
        int i9 = i6 - i4;
        if (i9 != rectM1050a.width() && i8 != rectM1050a.height()) {
            return null;
        }
        if (i9 < rectM1050a.width() && i8 < rectM1050a.height()) {
            return null;
        }
        if (i9 == rectM1050a.width() && i8 == rectM1050a.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        AbstractC3284h.m5897d(bounds2, "oemFeature.bounds");
        return new C0835c(new C0459b(bounds2), c0834b, c0834b2);
    }

    /* JADX INFO: renamed from: b */
    public static C0843k m1769b(C0844l c0844l, WindowLayoutInfo windowLayoutInfo) {
        C0835c c0835cM1768a;
        AbstractC3284h.m5898e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        AbstractC3284h.m5897d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                AbstractC3284h.m5897d(foldingFeature, "feature");
                c0835cM1768a = m1768a(c0844l, foldingFeature);
            } else {
                c0835cM1768a = null;
            }
            if (c0835cM1768a != null) {
                arrayList.add(c0835cM1768a);
            }
        }
        return new C0843k(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static C0843k m1770c(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        boolean z4;
        AbstractC1594L c1592j;
        C0844l c0844l;
        AbstractC3284h.m5898e(windowLayoutInfo, "info");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            if (i4 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i5 = C0846n.f3288b;
            return m1769b(C0846n.m1623a((Activity) context), windowLayoutInfo);
        }
        int i6 = C0846n.f3288b;
        if (i4 >= 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            C1603V c1603vM3069a = C1603V.m3069a(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            AbstractC3284h.m5897d(bounds, "wm.currentWindowMetrics.bounds");
            c0844l = new C0844l(new C0459b(bounds), c1603vM3069a);
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    throw new IllegalArgumentException("Context " + context + " is not a UiContext");
                }
                z4 = baseContext instanceof Activity;
                if (z4 || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                AbstractC3284h.m5897d(baseContext, "iterator.baseContext");
            }
            if (z4) {
                c0844l = C0846n.m1623a((Activity) context);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                AbstractC3284h.m5897d(defaultDisplay, "wm.defaultDisplay");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 30) {
                    c1592j = new C1593K();
                } else {
                    c1592j = i7 >= 29 ? new C1592J() : new C1591I();
                }
                C1603V c1603vMo3012b = c1592j.mo3012b();
                AbstractC3284h.m5897d(c1603vMo3012b, "Builder().build()");
                c0844l = new C0844l(new C0459b(rect), c1603vMo3012b);
            }
        }
        return m1769b(c0844l, windowLayoutInfo);
    }
}
