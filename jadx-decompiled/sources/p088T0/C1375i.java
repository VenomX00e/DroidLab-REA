package p088T0;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: T0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1375i extends C1374h {
    @Override // p088T0.C1374h
    /* JADX INFO: renamed from: X */
    public final Typeface mo2446X(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f4932e, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f4938k.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // p088T0.C1374h
    /* JADX INFO: renamed from: b0 */
    public final Method mo2448b0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
