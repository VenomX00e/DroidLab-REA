package p092U0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import p159k1.C2412i;

/* JADX INFO: renamed from: U0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1405b {
    /* JADX INFO: renamed from: a */
    public static int m2495a(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1407d.m2503a(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (NoSuchMethodException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        } catch (InvocationTargetException e5) {
            Log.e("IconCompat", "Unable to get icon resource", e5);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2496b(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1407d.m2504b(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.e("IconCompat", "Unable to get icon package", e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m2497c(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1407d.m2505c(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (NoSuchMethodException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        } catch (InvocationTargetException e5) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e5);
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Uri m2498d(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1407d.m2506d(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.e("IconCompat", "Unable to get icon uri", e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m2499e(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    /* JADX INFO: renamed from: f */
    public static Icon m2500f(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        String strM2496b;
        int i4 = iconCompat.f5848a;
        switch (i4) {
            case -1:
                return (Icon) iconCompat.f5849b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f5849b);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (i4 == -1) {
                    strM2496b = m2496b(iconCompat.f5849b);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + iconCompat);
                    }
                    String str = iconCompat.f5857j;
                    strM2496b = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.f5849b).split(":", -1)[0] : iconCompat.f5857j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strM2496b, iconCompat.f5852e);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f5849b, iconCompat.f5852e, iconCompat.f5853f);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f5849b);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                iconCreateWithBitmap = AbstractC1406c.m2502b((Bitmap) iconCompat.f5849b);
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = AbstractC1408e.m2507a(iconCompat.m3307c());
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m3307c());
                    }
                    InputStream inputStreamM3308d = iconCompat.m3308d(context);
                    if (inputStreamM3308d == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m3307c());
                    }
                    iconCreateWithBitmap = AbstractC1406c.m2502b(BitmapFactory.decodeStream(inputStreamM3308d));
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.f5854g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f5855h;
        if (mode != IconCompat.f5847k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }
}
