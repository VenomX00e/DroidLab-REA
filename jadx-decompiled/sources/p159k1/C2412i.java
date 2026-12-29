package p159k1;

import androidx.datastore.preferences.protobuf.AbstractC1729t;
import androidx.datastore.preferences.protobuf.AbstractC1732v;
import androidx.datastore.preferences.protobuf.C1687W;
import androidx.datastore.preferences.protobuf.C1703g;
import androidx.datastore.preferences.protobuf.C1731u;
import androidx.datastore.preferences.protobuf.InterfaceC1683S;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: k1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2412i extends AbstractC1732v {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C2412i DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC1683S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C2412i c2412i = new C2412i();
        DEFAULT_INSTANCE = c2412i;
        AbstractC1732v.m3553j(C2412i.class, c2412i);
    }

    /* JADX INFO: renamed from: D */
    public static C2411h m4739D() {
        return (C2411h) ((AbstractC1729t) DEFAULT_INSTANCE.mo3554c(5));
    }

    /* JADX INFO: renamed from: l */
    public static void m4740l(C2412i c2412i, long j4) {
        c2412i.valueCase_ = 4;
        c2412i.value_ = Long.valueOf(j4);
    }

    /* JADX INFO: renamed from: m */
    public static void m4741m(C2412i c2412i, String str) {
        c2412i.getClass();
        str.getClass();
        c2412i.valueCase_ = 5;
        c2412i.value_ = str;
    }

    /* JADX INFO: renamed from: n */
    public static void m4742n(C2412i c2412i, C2410g c2410g) {
        c2412i.getClass();
        c2412i.value_ = c2410g;
        c2412i.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: o */
    public static void m4743o(C2412i c2412i, double d3) {
        c2412i.valueCase_ = 7;
        c2412i.value_ = Double.valueOf(d3);
    }

    /* JADX INFO: renamed from: p */
    public static void m4744p(C2412i c2412i, C1703g c1703g) {
        c2412i.getClass();
        c2412i.valueCase_ = 8;
        c2412i.value_ = c1703g;
    }

    /* JADX INFO: renamed from: q */
    public static void m4745q(C2412i c2412i, boolean z4) {
        c2412i.valueCase_ = 1;
        c2412i.value_ = Boolean.valueOf(z4);
    }

    /* JADX INFO: renamed from: r */
    public static void m4746r(C2412i c2412i, float f) {
        c2412i.valueCase_ = 2;
        c2412i.value_ = Float.valueOf(f);
    }

    /* JADX INFO: renamed from: s */
    public static void m4747s(C2412i c2412i, int i4) {
        c2412i.valueCase_ = 3;
        c2412i.value_ = Integer.valueOf(i4);
    }

    /* JADX INFO: renamed from: v */
    public static C2412i m4748v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final String m4749A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: B */
    public final C2410g m4750B() {
        return this.valueCase_ == 6 ? (C2410g) this.value_ : C2410g.m4736m();
    }

    /* JADX INFO: renamed from: C */
    public final int m4751C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return 2;
            case INTEGER_FIELD_NUMBER /* 3 */:
                return 3;
            case LONG_FIELD_NUMBER /* 4 */:
                return 4;
            case STRING_FIELD_NUMBER /* 5 */:
                return 5;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return 6;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return 7;
            case BYTES_FIELD_NUMBER /* 8 */:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1732v
    /* JADX INFO: renamed from: c */
    public final Object mo3554c(int i4) {
        InterfaceC1683S c1731u;
        switch (AbstractC2864i.m5506d(i4)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case FLOAT_FIELD_NUMBER /* 2 */:
                return new C1687W(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C2410g.class});
            case INTEGER_FIELD_NUMBER /* 3 */:
                return new C2412i();
            case LONG_FIELD_NUMBER /* 4 */:
                return new C2411h(DEFAULT_INSTANCE);
            case STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1683S interfaceC1683S = PARSER;
                if (interfaceC1683S != null) {
                    return interfaceC1683S;
                }
                synchronized (C2412i.class) {
                    try {
                        c1731u = PARSER;
                        if (c1731u == null) {
                            c1731u = new C1731u();
                            PARSER = c1731u;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return c1731u;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4752t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final C1703g m4753u() {
        return this.valueCase_ == 8 ? (C1703g) this.value_ : C1703g.f5979k;
    }

    /* JADX INFO: renamed from: w */
    public final double m4754w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final float m4755x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public final int m4756y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final long m4757z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
