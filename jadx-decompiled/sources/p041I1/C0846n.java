package p041I1;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p013C2.AbstractC0139z;
import p027F1.C0459b;
import p059M1.C1076a;
import p113a1.AbstractC1594L;
import p113a1.C1591I;
import p113a1.C1592J;
import p113a1.C1593K;
import p113a1.C1603V;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0846n implements InterfaceC0845m {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f3288b = 0;

    static {
        AbstractC2350m.m4576e(1, 2, 4, 8, 16, 32, 64, 128);
    }

    /* JADX INFO: renamed from: a */
    public static C0844l m1623a(Activity activity) throws Exception {
        Rect rect;
        AbstractC1594L c1592j;
        C1603V c1603vMo3012b;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            rect = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
            AbstractC3284h.m5897d(rect, "wm.currentWindowMetrics.bounds");
        } else if (i4 >= 29) {
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect = new Rect((Rect) objInvoke);
            } catch (IllegalAccessException e2) {
                Log.w("n", e2);
                rect = m1624b(activity);
            } catch (NoSuchFieldException e4) {
                Log.w("n", e4);
                rect = m1624b(activity);
            } catch (NoSuchMethodException e5) {
                Log.w("n", e5);
                rect = m1624b(activity);
            } catch (InvocationTargetException e6) {
                Log.w("n", e6);
                rect = m1624b(activity);
            }
        } else if (i4 >= 28) {
            rect = m1624b(activity);
        } else {
            rect = new Rect();
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            defaultDisplay.getRectSize(rect);
            if (!activity.isInMultiWindowMode()) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i5 = rect.bottom + dimensionPixelSize;
                if (i5 == point.y) {
                    rect.bottom = i5;
                } else {
                    int i6 = rect.right + dimensionPixelSize;
                    if (i6 == point.x) {
                        rect.right = i6;
                    }
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 30) {
            if (i7 >= 30) {
                c1592j = new C1593K();
            } else {
                c1592j = i7 >= 29 ? new C1592J() : new C1591I();
            }
            c1603vMo3012b = c1592j.mo3012b();
            AbstractC3284h.m5897d(c1603vMo3012b, "{\n            WindowInse…ilder().build()\n        }");
        } else {
            if (i7 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            c1603vMo3012b = C1076a.f3989a.m1948a(activity);
        }
        return new C0844l(new C0459b(rect), c1603vMo3012b);
    }

    /* JADX INFO: renamed from: b */
    public static Rect m1624b(Activity activity) {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutoutM414m = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                AbstractC3284h.m5896c(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e2) {
            Log.w("n", e2);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e4) {
            Log.w("n", e4);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e5) {
            Log.w("n", e5);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e6) {
            Log.w("n", e6);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        AbstractC3284h.m5897d(defaultDisplay, "currentDisplay");
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i4 = rect.bottom + dimensionPixelSize;
            if (i4 == point.y) {
                rect.bottom = i4;
            } else {
                int i5 = rect.right + dimensionPixelSize;
                if (i5 == point.x) {
                    rect.right = i5;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (AbstractC0139z.m423v(obj2)) {
                    displayCutoutM414m = AbstractC0139z.m414m(obj2);
                }
            } catch (ClassNotFoundException e7) {
                Log.w("n", e7);
            } catch (IllegalAccessException e8) {
                Log.w("n", e8);
            } catch (InstantiationException e9) {
                Log.w("n", e9);
            } catch (NoSuchFieldException e10) {
                Log.w("n", e10);
            } catch (NoSuchMethodException e11) {
                Log.w("n", e11);
            } catch (InvocationTargetException e12) {
                Log.w("n", e12);
            }
            if (displayCutoutM414m != null) {
                if (rect.left == displayCutoutM414m.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutoutM414m.getSafeInsetRight()) {
                    rect.right = displayCutoutM414m.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutoutM414m.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutoutM414m.getSafeInsetBottom()) {
                    rect.bottom = displayCutoutM414m.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }
}
