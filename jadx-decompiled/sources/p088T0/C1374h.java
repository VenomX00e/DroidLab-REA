package p088T0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p080R0.AbstractC1312d;
import p084S0.C1321c;
import p084S0.C1322d;
import p102X0.C1456e;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: T0.h */
/* JADX INFO: loaded from: classes.dex */
public class C1374h extends AbstractC1312d {

    /* JADX INFO: renamed from: l */
    public static Class f4927l = null;

    /* JADX INFO: renamed from: m */
    public static Constructor f4928m = null;

    /* JADX INFO: renamed from: n */
    public static Method f4929n = null;

    /* JADX INFO: renamed from: o */
    public static Method f4930o = null;

    /* JADX INFO: renamed from: p */
    public static boolean f4931p = false;

    /* JADX INFO: renamed from: e */
    public final Class f4932e;

    /* JADX INFO: renamed from: f */
    public final Constructor f4933f;

    /* JADX INFO: renamed from: g */
    public final Method f4934g;

    /* JADX INFO: renamed from: h */
    public final Method f4935h;

    /* JADX INFO: renamed from: i */
    public final Method f4936i;

    /* JADX INFO: renamed from: j */
    public final Method f4937j;

    /* JADX INFO: renamed from: k */
    public final Method f4938k;

    public C1374h() throws NoSuchMethodException {
        Method methodMo2448b0;
        Constructor<?> constructor;
        Method methodM2444a0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM2444a0 = m2444a0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo2448b0 = mo2448b0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e2.getClass().getName()), e2);
            methodMo2448b0 = null;
            constructor = null;
            methodM2444a0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f4932e = cls;
        this.f4933f = constructor;
        this.f4934g = methodM2444a0;
        this.f4935h = method;
        this.f4936i = method2;
        this.f4937j = method3;
        this.f4938k = methodMo2448b0;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m2442W(Object obj, String str, int i4, boolean z4) throws NoSuchMethodException {
        m2443Z();
        try {
            return ((Boolean) f4929n.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m2443Z() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f4931p) {
            return;
        }
        f4931p = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        f4928m = constructor;
        f4927l = cls;
        f4929n = method2;
        f4930o = method;
    }

    /* JADX INFO: renamed from: a0 */
    public static Method m2444a0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: V */
    public final boolean m2445V(Context context, Object obj, String str, int i4, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f4934g.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: X */
    public Typeface mo2446X(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f4932e, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f4938k.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m2447Y(Object obj) {
        try {
            return ((Boolean) this.f4936i.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public Method mo2448b0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: k */
    public final Typeface mo2397k(Context context, C1321c c1321c, Resources resources, int i4) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f4934g;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                objNewInstance = this.f4933f.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                C1322d[] c1322dArr = c1321c.f4780a;
                int length = c1322dArr.length;
                int i5 = 0;
                while (i5 < length) {
                    C1322d c1322d = c1322dArr[i5];
                    Context context2 = context;
                    if (m2445V(context2, objNewInstance, c1322d.f4781a, c1322d.f4785e, c1322d.f4782b, c1322d.f4783c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c1322d.f4784d))) {
                        i5++;
                        context = context2;
                    } else {
                        try {
                            this.f4937j.invoke(objNewInstance, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
                if (m2447Y(objNewInstance)) {
                    return mo2446X(objNewInstance);
                }
            }
            return null;
        }
        m2443Z();
        try {
            Object objNewInstance2 = f4928m.newInstance(null);
            for (C1322d c1322d2 : c1321c.f4780a) {
                File fileM2805K = AbstractC1541a.m2805K(context);
                if (fileM2805K == null) {
                    return null;
                }
                try {
                    if (!AbstractC1541a.m2842y(fileM2805K, resources, c1322d2.f4786f) || !m2442W(objNewInstance2, fileM2805K.getPath(), c1322d2.f4782b, c1322d2.f4783c)) {
                        return null;
                    }
                    fileM2805K.delete();
                } catch (RuntimeException unused3) {
                } finally {
                    fileM2805K.delete();
                }
            }
            m2443Z();
            try {
                Object objNewInstance3 = Array.newInstance((Class<?>) f4927l, 1);
                Array.set(objNewInstance3, 0, objNewInstance2);
                return (Typeface) f4930o.invoke(null, objNewInstance3);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: l */
    public final Typeface mo2398l(Context context, C1456e[] c1456eArr, int i4) throws IOException {
        Object objNewInstance;
        Typeface typefaceMo2446X;
        boolean zBooleanValue;
        if (c1456eArr.length >= 1) {
            Method method = this.f4934g;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (C1456e c1456e : c1456eArr) {
                        if (c1456e.f5110e == 0) {
                            Uri uri = c1456e.f5106a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, AbstractC1541a.m2808N(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f4933f.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = c1456eArr.length;
                        int i5 = 0;
                        boolean z4 = false;
                        while (true) {
                            Method method2 = this.f4937j;
                            if (i5 >= length) {
                                if (!z4) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!m2447Y(objNewInstance) || (typefaceMo2446X = mo2446X(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceMo2446X, i4);
                            }
                            C1456e c1456e2 = c1456eArr[i5];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c1456e2.f5106a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f4935h.invoke(objNewInstance, byteBuffer, Integer.valueOf(c1456e2.f5107b), null, Integer.valueOf(c1456e2.f5108c), Integer.valueOf(c1456e2.f5109d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z4 = true;
                            }
                            i5++;
                            z4 = z4;
                        }
                    }
                } else {
                    C1456e c1456eMo2400p = mo2400p(c1456eArr, i4);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c1456eMo2400p.f5106a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c1456eMo2400p.f5108c).setItalic(c1456eMo2400p.f5109d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: m */
    public final Typeface mo2399m(Context context, Resources resources, int i4, String str, int i5) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f4934g;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.mo2399m(context, resources, i4, str, i5);
        }
        try {
            objNewInstance = this.f4933f.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!m2445V(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f4937j.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (m2447Y(objNewInstance)) {
                return mo2446X(objNewInstance);
            }
        }
        return null;
    }
}
