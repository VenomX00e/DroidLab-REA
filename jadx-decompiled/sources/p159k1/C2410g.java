package p159k1;

import androidx.datastore.preferences.protobuf.AbstractC1693b;
import androidx.datastore.preferences.protobuf.AbstractC1729t;
import androidx.datastore.preferences.protobuf.AbstractC1732v;
import androidx.datastore.preferences.protobuf.AbstractC1734x;
import androidx.datastore.preferences.protobuf.C1686V;
import androidx.datastore.preferences.protobuf.C1687W;
import androidx.datastore.preferences.protobuf.C1703g;
import androidx.datastore.preferences.protobuf.C1731u;
import androidx.datastore.preferences.protobuf.InterfaceC1667B;
import androidx.datastore.preferences.protobuf.InterfaceC1683S;
import androidx.datastore.preferences.protobuf.InterfaceC1684T;
import androidx.datastore.preferences.protobuf.InterfaceC1733w;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: k1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2410g extends AbstractC1732v {
    private static final C2410g DEFAULT_INSTANCE;
    private static volatile InterfaceC1683S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC1733w strings_ = C1686V.f5938l;

    static {
        C2410g c2410g = new C2410g();
        DEFAULT_INSTANCE = c2410g;
        AbstractC1732v.m3553j(C2410g.class, c2410g);
    }

    /* JADX INFO: renamed from: l */
    public static void m4735l(C2410g c2410g, Iterable iterable) {
        InterfaceC1733w interfaceC1733w = c2410g.strings_;
        if (!((AbstractC1693b) interfaceC1733w).f5957i) {
            C1686V c1686v = (C1686V) interfaceC1733w;
            int i4 = c1686v.f5940k;
            c2410g.strings_ = c1686v.m3379d(i4 == 0 ? 10 : i4 * 2);
        }
        RandomAccess randomAccess = c2410g.strings_;
        Charset charset = AbstractC1734x.f6052a;
        iterable.getClass();
        if (iterable instanceof InterfaceC1667B) {
            List listM3326e = ((InterfaceC1667B) iterable).m3326e();
            if (randomAccess != null) {
                throw new ClassCastException();
            }
            ((C1686V) randomAccess).getClass();
            Iterator it = listM3326e.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof C1703g) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                C1703g.m3431d(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof InterfaceC1684T) {
            ((AbstractC1693b) randomAccess).addAll((Collection) iterable);
            return;
        }
        if ((randomAccess instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) randomAccess).ensureCapacity(((Collection) iterable).size() + ((C1686V) randomAccess).f5940k);
        }
        C1686V c1686v2 = (C1686V) randomAccess;
        int i5 = c1686v2.f5940k;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (c1686v2.f5940k - i5) + " is null.";
                for (int i6 = c1686v2.f5940k - 1; i6 >= i5; i6--) {
                    c1686v2.remove(i6);
                }
                throw new NullPointerException(str);
            }
            c1686v2.add(obj);
        }
    }

    /* JADX INFO: renamed from: m */
    public static C2410g m4736m() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: o */
    public static C2409f m4737o() {
        return (C2409f) ((AbstractC1729t) DEFAULT_INSTANCE.mo3554c(5));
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
                return new C1687W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C2410g();
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return new C2409f(DEFAULT_INSTANCE);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1683S interfaceC1683S = PARSER;
                if (interfaceC1683S != null) {
                    return interfaceC1683S;
                }
                synchronized (C2410g.class) {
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

    /* JADX INFO: renamed from: n */
    public final InterfaceC1733w m4738n() {
        return this.strings_;
    }
}
