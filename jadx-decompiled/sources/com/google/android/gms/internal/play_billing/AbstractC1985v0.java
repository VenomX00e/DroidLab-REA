package com.google.android.gms.internal.play_billing;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1985v0 extends AbstractC1943h0 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C1912V0 zzc;
    private int zzd;

    public AbstractC1985v0() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = C1912V0.f6620f;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4051c(AbstractC1985v0 abstractC1985v0, boolean z4) {
        byte bByteValue = ((Byte) abstractC1985v0.mo3806d(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo3856h = C1899O0.f6595c.m3872a(abstractC1985v0.getClass()).mo3856h(abstractC1985v0);
        if (z4) {
            abstractC1985v0.mo3806d(2);
        }
        return zMo3856h;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC1985v0 m4052h(Class cls) {
        Map map = zzb;
        AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) map.get(cls);
        if (abstractC1985v0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1985v0 = (AbstractC1985v0) map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC1985v0 != null) {
            return abstractC1985v0;
        }
        AbstractC1985v0 abstractC1985v1 = (AbstractC1985v0) ((AbstractC1985v0) AbstractC1923a1.m3942g(cls)).mo3806d(6);
        if (abstractC1985v1 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC1985v1);
        return abstractC1985v1;
    }

    /* JADX INFO: renamed from: i */
    public static Object m4053i(Method method, AbstractC1985v0 abstractC1985v0, Object... objArr) {
        try {
            return method.invoke(abstractC1985v0, objArr);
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

    /* JADX INFO: renamed from: k */
    public static void m4054k(Class cls, AbstractC1985v0 abstractC1985v0) {
        abstractC1985v0.m4058j();
        zzb.put(cls, abstractC1985v0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1943h0
    /* JADX INFO: renamed from: b */
    public final int mo3987b(InterfaceC1904R0 interfaceC1904R0) {
        if (m4060m()) {
            int iMo3854f = interfaceC1904R0.mo3854f(this);
            if (iMo3854f >= 0) {
                return iMo3854f;
            }
            throw new IllegalStateException(AbstractC1489d.m2665o(iMo3854f, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iMo3854f2 = interfaceC1904R0.mo3854f(this);
        if (iMo3854f2 < 0) {
            throw new IllegalStateException(AbstractC1489d.m2665o(iMo3854f2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo3854f2;
        return iMo3854f2;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo3806d(int i4);

    /* JADX INFO: renamed from: e */
    public final int m4055e() {
        if (m4060m()) {
            int iMo3854f = C1899O0.f6595c.m3872a(getClass()).mo3854f(this);
            if (iMo3854f >= 0) {
                return iMo3854f;
            }
            throw new IllegalStateException(AbstractC1489d.m2665o(iMo3854f, "serialized size must be non-negative, was "));
        }
        int i4 = this.zzd & Integer.MAX_VALUE;
        if (i4 != Integer.MAX_VALUE) {
            return i4;
        }
        int iMo3854f2 = C1899O0.f6595c.m3872a(getClass()).mo3854f(this);
        if (iMo3854f2 < 0) {
            throw new IllegalStateException(AbstractC1489d.m2665o(iMo3854f2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo3854f2;
        return iMo3854f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1899O0.f6595c.m3872a(getClass()).mo3857i(this, (AbstractC1985v0) obj);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1982u0 m4056f() {
        return (AbstractC1982u0) mo3806d(5);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1982u0 m4057g() {
        AbstractC1982u0 abstractC1982u0 = (AbstractC1982u0) mo3806d(5);
        if (!abstractC1982u0.f6718i.equals(this)) {
            if (!abstractC1982u0.f6719j.m4060m()) {
                AbstractC1985v0 abstractC1985v0 = (AbstractC1985v0) abstractC1982u0.f6718i.mo3806d(4);
                C1899O0.f6595c.m3872a(abstractC1985v0.getClass()).mo3850b(abstractC1985v0, abstractC1982u0.f6719j);
                abstractC1982u0.f6719j = abstractC1985v0;
            }
            AbstractC1985v0 abstractC1985v1 = abstractC1982u0.f6719j;
            C1899O0.f6595c.m3872a(abstractC1985v1.getClass()).mo3850b(abstractC1985v1, this);
        }
        return abstractC1982u0;
    }

    public final int hashCode() {
        if (m4060m()) {
            return C1899O0.f6595c.m3872a(getClass()).mo3852d(this);
        }
        int i4 = this.zza;
        if (i4 != 0) {
            return i4;
        }
        int iMo3852d = C1899O0.f6595c.m3872a(getClass()).mo3852d(this);
        this.zza = iMo3852d;
        return iMo3852d;
    }

    /* JADX INFO: renamed from: j */
    public final void m4058j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    public final void m4059l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4060m() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC1891K0.f6564a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC1891K0.m3838c(this, sb, 0);
        return sb.toString();
    }
}
