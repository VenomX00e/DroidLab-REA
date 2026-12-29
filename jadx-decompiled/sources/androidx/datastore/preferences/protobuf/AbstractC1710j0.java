package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1710j0 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f6001a;

    public AbstractC1710j0(Unsafe unsafe) {
        this.f6001a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m3486a(Class cls) {
        return this.f6001a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m3487b(Class cls) {
        return this.f6001a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo3464c(long j4, Object obj);

    /* JADX INFO: renamed from: d */
    public abstract double mo3465d(long j4, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract float mo3466e(long j4, Object obj);

    /* JADX INFO: renamed from: f */
    public final int m3488f(long j4, Object obj) {
        return this.f6001a.getInt(obj, j4);
    }

    /* JADX INFO: renamed from: g */
    public final long m3489g(long j4, Object obj) {
        return this.f6001a.getLong(obj, j4);
    }

    /* JADX INFO: renamed from: h */
    public final Object m3490h(long j4, Object obj) {
        return this.f6001a.getObject(obj, j4);
    }

    /* JADX INFO: renamed from: i */
    public final long m3491i(Field field) {
        return this.f6001a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo3467j(Object obj, long j4, boolean z4);

    /* JADX INFO: renamed from: k */
    public abstract void mo3468k(Object obj, long j4, byte b4);

    /* JADX INFO: renamed from: l */
    public abstract void mo3469l(Object obj, long j4, double d3);

    /* JADX INFO: renamed from: m */
    public abstract void mo3470m(Object obj, long j4, float f);

    /* JADX INFO: renamed from: n */
    public final void m3492n(Object obj, long j4, int i4) {
        this.f6001a.putInt(obj, j4, i4);
    }

    /* JADX INFO: renamed from: o */
    public final void m3493o(Object obj, long j4, long j5) {
        this.f6001a.putLong(obj, j4, j5);
    }

    /* JADX INFO: renamed from: p */
    public final void m3494p(long j4, Object obj, Object obj2) {
        this.f6001a.putObject(obj, j4, obj2);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo3484q() {
        Unsafe unsafe = this.f6001a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            AbstractC1712k0.m3495a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo3471r();
}
