package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1923a1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f6630a;

    /* JADX INFO: renamed from: b */
    public static final Class f6631b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1920Z0 f6632c;

    /* JADX INFO: renamed from: d */
    public static final boolean f6633d;

    /* JADX INFO: renamed from: e */
    public static final boolean f6634e;

    /* JADX INFO: renamed from: f */
    public static final long f6635f;

    /* JADX INFO: renamed from: g */
    public static final boolean f6636g;

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    static {
        boolean z4;
        boolean z5;
        AbstractC1920Z0 abstractC1920Z0;
        Unsafe unsafeM3944i = m3944i();
        f6630a = unsafeM3944i;
        int i4 = AbstractC1949j0.f6656a;
        f6631b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM3950o = m3950o(cls);
        Class cls2 = Integer.TYPE;
        boolean zM3950o2 = m3950o(cls2);
        AbstractC1920Z0 c1916x0 = null;
        if (unsafeM3944i != null) {
            if (zM3950o) {
                c1916x0 = new C1918Y0(unsafeM3944i);
            } else if (zM3950o2) {
                c1916x0 = new C1916X0(unsafeM3944i);
            }
        }
        f6632c = c1916x0;
        if (c1916x0 == null) {
            z4 = false;
        } else {
            try {
                Class<?> cls3 = c1916x0.f6629a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m3937b() == null) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(AbstractC1923a1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        f6633d = z4;
        AbstractC1920Z0 abstractC1920Z1 = f6632c;
        if (abstractC1920Z1 == null) {
            z5 = false;
        } else {
            try {
                Class<?> cls4 = abstractC1920Z1.f6629a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z5 = true;
            } catch (Throwable th2) {
                Logger.getLogger(AbstractC1923a1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z5 = false;
            }
        }
        f6634e = z5;
        f6635f = m3951p(byte[].class);
        m3951p(boolean[].class);
        m3936a(boolean[].class);
        m3951p(int[].class);
        m3936a(int[].class);
        m3951p(long[].class);
        m3936a(long[].class);
        m3951p(float[].class);
        m3936a(float[].class);
        m3951p(double[].class);
        m3936a(double[].class);
        m3951p(Object[].class);
        m3936a(Object[].class);
        Field fieldM3937b = m3937b();
        if (fieldM3937b != null && (abstractC1920Z0 = f6632c) != null) {
            abstractC1920Z0.f6629a.objectFieldOffset(fieldM3937b);
        }
        f6636g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m3936a(Class cls) {
        if (f6634e) {
            f6632c.f6629a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Field m3937b() {
        Field declaredField;
        Field declaredField2;
        int i4 = AbstractC1949j0.f6656a;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }

    /* JADX INFO: renamed from: c */
    public static void m3938c(Object obj, long j4, byte b4) {
        Unsafe unsafe = f6632c.f6629a;
        long j5 = (-4) & j4;
        int i4 = unsafe.getInt(obj, j5);
        int i5 = ((~((int) j4)) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b4) << i5) | (i4 & (~(255 << i5))));
    }

    /* JADX INFO: renamed from: d */
    public static void m3939d(Object obj, long j4, byte b4) {
        Unsafe unsafe = f6632c.f6629a;
        long j5 = (-4) & j4;
        int i4 = (((int) j4) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b4) << i4) | (unsafe.getInt(obj, j5) & (~(255 << i4))));
    }

    /* JADX INFO: renamed from: e */
    public static int m3940e(long j4, Object obj) {
        return f6632c.f6629a.getInt(obj, j4);
    }

    /* JADX INFO: renamed from: f */
    public static long m3941f(long j4, Object obj) {
        return f6632c.f6629a.getLong(obj, j4);
    }

    /* JADX INFO: renamed from: g */
    public static Object m3942g(Class cls) {
        try {
            return f6630a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Object m3943h(long j4, Object obj) {
        return f6632c.f6629a.getObject(obj, j4);
    }

    /* JADX INFO: renamed from: i */
    public static Unsafe m3944i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1914W0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m3945j(Object obj, long j4, int i4) {
        f6632c.f6629a.putInt(obj, j4, i4);
    }

    /* JADX INFO: renamed from: k */
    public static void m3946k(Object obj, long j4, long j5) {
        f6632c.f6629a.putLong(obj, j4, j5);
    }

    /* JADX INFO: renamed from: l */
    public static void m3947l(long j4, Object obj, Object obj2) {
        f6632c.f6629a.putObject(obj, j4, obj2);
    }

    /* JADX INFO: renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m3948m(long j4, Object obj) {
        return ((byte) ((f6632c.f6629a.getInt(obj, (-4) & j4) >>> ((int) (((~j4) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ boolean m3949n(long j4, Object obj) {
        return ((byte) ((f6632c.f6629a.getInt(obj, (-4) & j4) >>> ((int) ((j4 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m3950o(Class cls) {
        int i4 = AbstractC1949j0.f6656a;
        try {
            Class cls2 = f6631b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m3951p(Class cls) {
        if (f6634e) {
            return f6632c.f6629a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
