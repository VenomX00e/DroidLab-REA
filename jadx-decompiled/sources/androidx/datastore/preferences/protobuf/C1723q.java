package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p159k1.C2412i;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1723q {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f6023c = 0;

    /* JADX INFO: renamed from: a */
    public final C1690Z f6024a = C1690Z.m3407f();

    /* JADX INFO: renamed from: b */
    public boolean f6025b;

    static {
        new C1723q(0);
    }

    public C1723q() {
    }

    /* JADX INFO: renamed from: b */
    public static void m3545b(C1713l c1713l, EnumC1728s0 enumC1728s0, int i4, Object obj) {
        if (enumC1728s0 == EnumC1728s0.f6034l) {
            c1713l.m3524J0(i4, 3);
            ((AbstractC1691a) obj).mo3416b(c1713l);
            c1713l.m3524J0(i4, 4);
        }
        c1713l.m3524J0(i4, enumC1728s0.f6038j);
        switch (enumC1728s0.ordinal()) {
            case 0:
                c1713l.m3518D0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c1713l.m3516B0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                c1713l.m3528N0(((Long) obj).longValue());
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                c1713l.m3528N0(((Long) obj).longValue());
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                c1713l.m3520F0(((Integer) obj).intValue());
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                c1713l.m3518D0(((Long) obj).longValue());
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                c1713l.m3516B0(((Integer) obj).intValue());
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                c1713l.m3536v0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof C1703g)) {
                    c1713l.m3523I0((String) obj);
                } else {
                    c1713l.m3540z0((C1703g) obj);
                }
                break;
            case 9:
                ((AbstractC1691a) obj).mo3416b(c1713l);
                break;
            case 10:
                AbstractC1691a abstractC1691a = (AbstractC1691a) obj;
                c1713l.getClass();
                c1713l.m3526L0(((AbstractC1732v) abstractC1691a).mo3415a(null));
                abstractC1691a.mo3416b(c1713l);
                break;
            case 11:
                if (!(obj instanceof C1703g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c1713l.m3526L0(length);
                    c1713l.m3537w0(bArr, 0, length);
                } else {
                    c1713l.m3540z0((C1703g) obj);
                }
                break;
            case 12:
                c1713l.m3526L0(((Integer) obj).intValue());
                break;
            case 13:
                c1713l.m3520F0(((Integer) obj).intValue());
                break;
            case 14:
                c1713l.m3516B0(((Integer) obj).intValue());
                break;
            case 15:
                c1713l.m3518D0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c1713l.m3526L0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c1713l.m3528N0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3546a() {
        if (this.f6025b) {
            return;
        }
        C1690Z c1690z = this.f6024a;
        int size = c1690z.f5949i.size();
        for (int i4 = 0; i4 < size; i4++) {
            Map.Entry entryM3410c = c1690z.m3410c(i4);
            if (entryM3410c.getValue() instanceof AbstractC1732v) {
                AbstractC1732v abstractC1732v = (AbstractC1732v) entryM3410c.getValue();
                abstractC1732v.getClass();
                C1685U c1685u = C1685U.f5935c;
                c1685u.getClass();
                c1685u.m3377a(abstractC1732v.getClass()).mo3359d(abstractC1732v);
                abstractC1732v.m3556h();
            }
        }
        if (!c1690z.f5951k) {
            if (c1690z.f5949i.size() > 0) {
                c1690z.m3410c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c1690z.m3411d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c1690z.f5951k) {
            c1690z.f5950j = c1690z.f5950j.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c1690z.f5950j);
            c1690z.f5953m = c1690z.f5953m.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c1690z.f5953m);
            c1690z.f5951k = true;
        }
        this.f6025b = true;
    }

    public final Object clone() {
        C1723q c1723q = new C1723q();
        C1690Z c1690z = this.f6024a;
        if (c1690z.f5949i.size() > 0) {
            Map.Entry entryM3410c = c1690z.m3410c(0);
            if (entryM3410c.getKey() != null) {
                throw new ClassCastException();
            }
            entryM3410c.getValue();
            throw null;
        }
        Iterator it = c1690z.m3411d().iterator();
        if (!it.hasNext()) {
            return c1723q;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1723q) {
            return this.f6024a.equals(((C1723q) obj).f6024a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6024a.hashCode();
    }

    public C1723q(int i4) {
        m3546a();
        m3546a();
    }
}
