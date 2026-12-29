package p162l;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import p092U0.AbstractC1410g;
import p092U0.InterfaceC1409f;

/* JADX INFO: renamed from: l.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2511x {

    /* JADX INFO: renamed from: a */
    public static final Rect f8702a = new Rect();

    /* JADX INFO: renamed from: b */
    public static final Class f8703b;

    static {
        try {
            f8703b = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static boolean m4895a(Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof InterfaceC1409f) {
                ((AbstractC1410g) ((InterfaceC1409f) drawable)).getClass();
                return m4895a(null);
            }
            if (drawable instanceof C2512y) {
                return m4895a(((C2512y) drawable).f8704i);
            }
            if (drawable instanceof ScaleDrawable) {
                return m4895a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!m4895a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static Rect m4896b(Drawable drawable) {
        byte b4;
        if (Build.VERSION.SDK_INT >= 29) {
            Insets opticalInsets = drawable.getOpticalInsets();
            Rect rect = new Rect();
            rect.left = opticalInsets.left;
            rect.right = opticalInsets.right;
            rect.top = opticalInsets.top;
            rect.bottom = opticalInsets.bottom;
            return rect;
        }
        Class cls = f8703b;
        if (cls != null) {
            try {
                boolean z4 = drawable instanceof InterfaceC1409f;
                Object obj = drawable;
                if (z4) {
                    ((AbstractC1410g) ((InterfaceC1409f) drawable)).getClass();
                    obj = null;
                }
                Object objInvoke = obj.getClass().getMethod("getOpticalInsets", null).invoke(obj, null);
                if (objInvoke != null) {
                    Rect rect2 = new Rect();
                    for (Field field : cls.getFields()) {
                        String name = field.getName();
                        switch (name.hashCode()) {
                            case -1383228885:
                                if (name.equals("bottom")) {
                                    b4 = 3;
                                } else {
                                    b4 = -1;
                                }
                                break;
                            case 115029:
                                if (name.equals("top")) {
                                    b4 = 1;
                                } else {
                                    b4 = -1;
                                }
                                break;
                            case 3317767:
                                if (name.equals("left")) {
                                    b4 = 0;
                                } else {
                                    b4 = -1;
                                }
                                break;
                            case 108511772:
                                if (name.equals("right")) {
                                    b4 = 2;
                                } else {
                                    b4 = -1;
                                }
                                break;
                            default:
                                b4 = -1;
                                break;
                        }
                        if (b4 == 0) {
                            rect2.left = field.getInt(objInvoke);
                        } else if (b4 == 1) {
                            rect2.top = field.getInt(objInvoke);
                        } else if (b4 == 2) {
                            rect2.right = field.getInt(objInvoke);
                        } else if (b4 == 3) {
                            rect2.bottom = field.getInt(objInvoke);
                        }
                    }
                    return rect2;
                }
            } catch (Exception unused) {
                Log.e("DrawableUtils", "Couldn't obtain the optical insets. Ignoring.");
            }
        }
        return f8702a;
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m4897c(int i4, PorterDuff.Mode mode) {
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i4) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
