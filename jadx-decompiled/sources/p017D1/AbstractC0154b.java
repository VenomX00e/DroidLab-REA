package p017D1;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p176o.C2596e;

/* JADX INFO: renamed from: D1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0154b {

    /* JADX INFO: renamed from: a */
    public final C2596e f418a;

    /* JADX INFO: renamed from: b */
    public final C2596e f419b;

    /* JADX INFO: renamed from: c */
    public final C2596e f420c;

    public AbstractC0154b(C2596e c2596e, C2596e c2596e2, C2596e c2596e3) {
        this.f418a = c2596e;
        this.f419b = c2596e2;
        this.f420c = c2596e3;
    }

    /* JADX INFO: renamed from: a */
    public abstract C0155c mo430a();

    /* JADX INFO: renamed from: b */
    public final Class m431b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C2596e c2596e = this.f420c;
        Class cls2 = (Class) c2596e.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c2596e.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m432c(String str) throws NoSuchMethodException {
        C2596e c2596e = this.f418a;
        Method method = (Method) c2596e.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC0154b.class.getClassLoader()).getDeclaredMethod("read", AbstractC0154b.class);
        c2596e.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m433d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C2596e c2596e = this.f419b;
        Method method = (Method) c2596e.get(name);
        if (method != null) {
            return method;
        }
        Class clsM431b = m431b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM431b.getDeclaredMethod("write", cls, AbstractC0154b.class);
        c2596e.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo434e(int i4);

    /* JADX INFO: renamed from: f */
    public final Parcelable m435f(Parcelable parcelable, int i4) {
        if (!mo434e(i4)) {
            return parcelable;
        }
        return ((C0155c) this).f422e.readParcelable(C0155c.class.getClassLoader());
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC0156d m436g() {
        String string = ((C0155c) this).f422e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (InterfaceC0156d) m432c(string).invoke(null, mo430a());
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e5);
        } catch (InvocationTargetException e6) {
            if (e6.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e6.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e6);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo437h(int i4);

    /* JADX INFO: renamed from: i */
    public final void m438i(InterfaceC0156d interfaceC0156d) {
        if (interfaceC0156d == null) {
            ((C0155c) this).f422e.writeString(null);
            return;
        }
        try {
            ((C0155c) this).f422e.writeString(m431b(interfaceC0156d.getClass()).getName());
            C0155c c0155cMo430a = mo430a();
            try {
                m433d(interfaceC0156d.getClass()).invoke(null, interfaceC0156d, c0155cMo430a);
                Parcel parcel = c0155cMo430a.f422e;
                int i4 = c0155cMo430a.f426i;
                if (i4 >= 0) {
                    int i5 = c0155cMo430a.f421d.get(i4);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i5);
                    parcel.writeInt(iDataPosition - i5);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e2);
            } catch (IllegalAccessException e4) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e4);
            } catch (NoSuchMethodException e5) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e5);
            } catch (InvocationTargetException e6) {
                if (!(e6.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e6);
                }
                throw ((RuntimeException) e6.getCause());
            }
        } catch (ClassNotFoundException e7) {
            throw new RuntimeException(interfaceC0156d.getClass().getSimpleName().concat(" does not have a Parcelizer"), e7);
        }
    }
}
