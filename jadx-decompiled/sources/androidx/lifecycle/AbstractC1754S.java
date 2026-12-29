package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.S */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1754S {

    /* JADX INFO: renamed from: a */
    public static final List f6099a = AbstractC2350m.m4592u(Application.class, C1747K.class);

    /* JADX INFO: renamed from: b */
    public static final List f6100b = AbstractC2350m.m4591t(C1747K.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m3585a(Class cls, List list) {
        AbstractC3284h.m5898e(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC3284h.m5897d(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC3284h.m5897d(parameterTypes, "constructor.parameterTypes");
            List listM4541w0 = AbstractC2348k.m4541w0(parameterTypes);
            if (list.equals(listM4541w0)) {
                return constructor;
            }
            if (list.size() == listM4541w0.size() && listM4541w0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC1755T m3586b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC1755T) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Failed to access " + cls, e2);
        } catch (InstantiationException e4) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e5.getCause());
        }
    }
}
