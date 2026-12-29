package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1732v extends AbstractC1691a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1732v> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C1700e0 unknownFields;

    public AbstractC1732v() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C1700e0.f5971f;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1732v m3550d(Class cls) {
        AbstractC1732v abstractC1732v = defaultInstanceMap.get(cls);
        if (abstractC1732v == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1732v = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC1732v != null) {
            return abstractC1732v;
        }
        AbstractC1732v abstractC1732v2 = (AbstractC1732v) ((AbstractC1732v) AbstractC1712k0.m3498d(cls)).mo3554c(6);
        if (abstractC1732v2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1732v2);
        return abstractC1732v2;
    }

    /* JADX INFO: renamed from: e */
    public static Object m3551e(Method method, AbstractC1732v abstractC1732v, Object... objArr) {
        try {
            return method.invoke(abstractC1732v, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m3552f(AbstractC1732v abstractC1732v, boolean z4) {
        byte bByteValue = ((Byte) abstractC1732v.mo3554c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C1685U c1685u = C1685U.f5935c;
        c1685u.getClass();
        boolean zMo3360e = c1685u.m3377a(abstractC1732v.getClass()).mo3360e(abstractC1732v);
        if (z4) {
            abstractC1732v.mo3554c(2);
        }
        return zMo3360e;
    }

    /* JADX INFO: renamed from: j */
    public static void m3553j(Class cls, AbstractC1732v abstractC1732v) {
        abstractC1732v.m3556h();
        defaultInstanceMap.put(cls, abstractC1732v);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1691a
    /* JADX INFO: renamed from: a */
    public final int mo3415a(InterfaceC1688X interfaceC1688X) {
        int iMo3362g;
        int iMo3362g2;
        if (m3555g()) {
            if (interfaceC1688X == null) {
                C1685U c1685u = C1685U.f5935c;
                c1685u.getClass();
                iMo3362g2 = c1685u.m3377a(getClass()).mo3362g(this);
            } else {
                iMo3362g2 = interfaceC1688X.mo3362g(this);
            }
            if (iMo3362g2 >= 0) {
                return iMo3362g2;
            }
            throw new IllegalStateException(AbstractC1489d.m2665o(iMo3362g2, "serialized size must be non-negative, was "));
        }
        int i4 = this.memoizedSerializedSize;
        if ((i4 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i4 & Integer.MAX_VALUE;
        }
        if (interfaceC1688X == null) {
            C1685U c1685u2 = C1685U.f5935c;
            c1685u2.getClass();
            iMo3362g = c1685u2.m3377a(getClass()).mo3362g(this);
        } else {
            iMo3362g = interfaceC1688X.mo3362g(this);
        }
        m3558k(iMo3362g);
        return iMo3362g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1691a
    /* JADX INFO: renamed from: b */
    public final void mo3416b(C1713l c1713l) {
        C1685U c1685u = C1685U.f5935c;
        c1685u.getClass();
        InterfaceC1688X interfaceC1688XM3377a = c1685u.m3377a(getClass());
        C1671F c1671f = c1713l.f6011b;
        if (c1671f == null) {
            c1671f = new C1671F(c1713l);
        }
        interfaceC1688XM3377a.mo3357b(this, c1671f);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo3554c(int i4);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1685U c1685u = C1685U.f5935c;
        c1685u.getClass();
        return c1685u.m3377a(getClass()).mo3361f(this, (AbstractC1732v) obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3555g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m3556h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m3555g()) {
            C1685U c1685u = C1685U.f5935c;
            c1685u.getClass();
            return c1685u.m3377a(getClass()).mo3358c(this);
        }
        if (this.memoizedHashCode == 0) {
            C1685U c1685u2 = C1685U.f5935c;
            c1685u2.getClass();
            this.memoizedHashCode = c1685u2.m3377a(getClass()).mo3358c(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC1732v m3557i() {
        return (AbstractC1732v) mo3554c(4);
    }

    /* JADX INFO: renamed from: k */
    public final void m3558k(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException(AbstractC1489d.m2665o(i4, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i4 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC1678M.f5914a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC1678M.m3337c(this, sb, UNINITIALIZED_HASH_CODE);
        return sb.toString();
    }
}
