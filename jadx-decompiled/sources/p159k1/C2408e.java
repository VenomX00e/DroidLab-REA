package p159k1;

import androidx.datastore.preferences.protobuf.AbstractC1729t;
import androidx.datastore.preferences.protobuf.AbstractC1732v;
import androidx.datastore.preferences.protobuf.C1674I;
import androidx.datastore.preferences.protobuf.C1685U;
import androidx.datastore.preferences.protobuf.C1687W;
import androidx.datastore.preferences.protobuf.C1698d0;
import androidx.datastore.preferences.protobuf.C1707i;
import androidx.datastore.preferences.protobuf.C1717n;
import androidx.datastore.preferences.protobuf.C1731u;
import androidx.datastore.preferences.protobuf.C1736z;
import androidx.datastore.preferences.protobuf.InterfaceC1683S;
import androidx.datastore.preferences.protobuf.InterfaceC1688X;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import p039I.C0792D;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: k1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2408e extends AbstractC1732v {
    private static final C2408e DEFAULT_INSTANCE;
    private static volatile InterfaceC1683S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C1674I preferences_ = C1674I.f5910j;

    static {
        C2408e c2408e = new C2408e();
        DEFAULT_INSTANCE = c2408e;
        AbstractC1732v.m3553j(C2408e.class, c2408e);
    }

    /* JADX INFO: renamed from: l */
    public static C1674I m4731l(C2408e c2408e) {
        C1674I c1674i = c2408e.preferences_;
        if (!c1674i.f5911i) {
            c2408e.preferences_ = c1674i.m3333b();
        }
        return c2408e.preferences_;
    }

    /* JADX INFO: renamed from: n */
    public static C2406c m4732n() {
        return (C2406c) ((AbstractC1729t) DEFAULT_INSTANCE.mo3554c(5));
    }

    /* JADX INFO: renamed from: o */
    public static C2408e m4733o(FileInputStream fileInputStream) {
        C2408e c2408e = DEFAULT_INSTANCE;
        C1707i c1707i = new C1707i(fileInputStream);
        C1717n c1717nM3543a = C1717n.m3543a();
        AbstractC1732v abstractC1732vM3557i = c2408e.m3557i();
        try {
            C1685U c1685u = C1685U.f5935c;
            c1685u.getClass();
            InterfaceC1688X interfaceC1688XM3377a = c1685u.m3377a(abstractC1732vM3557i.getClass());
            C0792D c0792d = c1707i.f6000b;
            if (c0792d == null) {
                c0792d = new C0792D(c1707i);
            }
            interfaceC1688XM3377a.mo3364i(abstractC1732vM3557i, c0792d, c1717nM3543a);
            interfaceC1688XM3377a.mo3359d(abstractC1732vM3557i);
            if (AbstractC1732v.m3552f(abstractC1732vM3557i, true)) {
                return (C2408e) abstractC1732vM3557i;
            }
            throw new C1736z(new C1698d0().getMessage());
        } catch (C1698d0 e2) {
            throw new C1736z(e2.getMessage());
        } catch (C1736z e4) {
            if (e4.f6054i) {
                throw new C1736z(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof C1736z) {
                throw ((C1736z) e5.getCause());
            }
            throw new C1736z(e5.getMessage(), e5);
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof C1736z) {
                throw ((C1736z) e6.getCause());
            }
            throw e6;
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
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C1687W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC2407d.f8360a});
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C2408e();
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return new C2406c(DEFAULT_INSTANCE);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1683S interfaceC1683S = PARSER;
                if (interfaceC1683S != null) {
                    return interfaceC1683S;
                }
                synchronized (C2408e.class) {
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

    /* JADX INFO: renamed from: m */
    public final Map m4734m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
