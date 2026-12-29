package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1712k0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f6002a;

    /* JADX INFO: renamed from: b */
    public static final Class f6003b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1710j0 f6004c;

    /* JADX INFO: renamed from: d */
    public static final boolean f6005d;

    /* JADX INFO: renamed from: e */
    public static final boolean f6006e;

    /* JADX INFO: renamed from: f */
    public static final long f6007f;

    /* JADX INFO: renamed from: g */
    public static final boolean f6008g;

    static {
        Unsafe unsafeM3503i = m3503i();
        f6002a = unsafeM3503i;
        f6003b = AbstractC1695c.f5962a;
        boolean zM3502h = m3502h(Long.TYPE);
        boolean zM3502h2 = m3502h(Integer.TYPE);
        AbstractC1710j0 c1708i0 = null;
        if (unsafeM3503i != null) {
            if (!AbstractC1695c.m3419a()) {
                c1708i0 = new C1708i0(unsafeM3503i);
            } else if (zM3502h) {
                c1708i0 = new C1706h0(unsafeM3503i, 1);
            } else if (zM3502h2) {
                c1708i0 = new C1706h0(unsafeM3503i, 0);
            }
        }
        f6004c = c1708i0;
        f6005d = c1708i0 == null ? false : c1708i0.mo3471r();
        f6006e = c1708i0 == null ? false : c1708i0.mo3484q();
        f6007f = m3499e(byte[].class);
        m3499e(boolean[].class);
        m3500f(boolean[].class);
        m3499e(int[].class);
        m3500f(int[].class);
        m3499e(long[].class);
        m3500f(long[].class);
        m3499e(float[].class);
        m3500f(float[].class);
        m3499e(double[].class);
        m3500f(double[].class);
        m3499e(Object[].class);
        m3500f(Object[].class);
        Field fieldM3501g = m3501g();
        if (fieldM3501g != null && c1708i0 != null) {
            c1708i0.m3491i(fieldM3501g);
        }
        f6008g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m3495a(Throwable th) {
        Logger.getLogger(AbstractC1712k0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3496b(long j4, Object obj) {
        return ((byte) ((f6004c.m3488f((-4) & j4, obj) >>> ((int) (((~j4) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3497c(long j4, Object obj) {
        return ((byte) ((f6004c.m3488f((-4) & j4, obj) >>> ((int) ((j4 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Object m3498d(Class cls) {
        try {
            return f6002a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m3499e(Class cls) {
        if (f6006e) {
            return f6004c.m3486a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m3500f(Class cls) {
        if (f6006e) {
            f6004c.m3487b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m3501g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1695c.m3419a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3502h(Class cls) {
        if (!AbstractC1695c.m3419a()) {
            return false;
        }
        try {
            Class cls2 = f6003b;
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

    /* JADX INFO: renamed from: i */
    public static Unsafe m3503i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1704g0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m3504j(byte[] bArr, long j4, byte b4) {
        f6004c.mo3468k(bArr, f6007f + j4, b4);
    }

    /* JADX INFO: renamed from: k */
    public static void m3505k(Object obj, long j4, byte b4) {
        long j5 = (-4) & j4;
        int iM3488f = f6004c.m3488f(j5, obj);
        int i4 = ((~((int) j4)) & 3) << 3;
        m3507m(obj, j5, ((255 & b4) << i4) | (iM3488f & (~(255 << i4))));
    }

    /* JADX INFO: renamed from: l */
    public static void m3506l(Object obj, long j4, byte b4) {
        long j5 = (-4) & j4;
        int i4 = (((int) j4) & 3) << 3;
        m3507m(obj, j5, ((255 & b4) << i4) | (f6004c.m3488f(j5, obj) & (~(255 << i4))));
    }

    /* JADX INFO: renamed from: m */
    public static void m3507m(Object obj, long j4, int i4) {
        f6004c.m3492n(obj, j4, i4);
    }

    /* JADX INFO: renamed from: n */
    public static void m3508n(Object obj, long j4, long j5) {
        f6004c.m3493o(obj, j4, j5);
    }

    /* JADX INFO: renamed from: o */
    public static void m3509o(long j4, Object obj, Object obj2) {
        f6004c.m3494p(j4, obj, obj2);
    }
}
