package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1708i0 extends AbstractC1710j0 {
    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: c */
    public final boolean mo3464c(long j4, Object obj) {
        return this.f6001a.getBoolean(obj, j4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: d */
    public final double mo3465d(long j4, Object obj) {
        return this.f6001a.getDouble(obj, j4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: e */
    public final float mo3466e(long j4, Object obj) {
        return this.f6001a.getFloat(obj, j4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: j */
    public final void mo3467j(Object obj, long j4, boolean z4) {
        this.f6001a.putBoolean(obj, j4, z4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: k */
    public final void mo3468k(Object obj, long j4, byte b4) {
        this.f6001a.putByte(obj, j4, b4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: l */
    public final void mo3469l(Object obj, long j4, double d3) {
        this.f6001a.putDouble(obj, j4, d3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: m */
    public final void mo3470m(Object obj, long j4, float f) {
        this.f6001a.putFloat(obj, j4, f);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: q */
    public final boolean mo3484q() {
        if (!super.mo3484q()) {
            return false;
        }
        try {
            Class<?> cls = this.f6001a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            AbstractC1712k0.m3495a(th);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1710j0
    /* JADX INFO: renamed from: r */
    public final boolean mo3471r() {
        Unsafe unsafe = this.f6001a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC1712k0.m3501g() != null) {
                    try {
                        Class<?> cls3 = this.f6001a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        AbstractC1712k0.m3495a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC1712k0.m3495a(th2);
            }
        }
        return false;
    }
}
