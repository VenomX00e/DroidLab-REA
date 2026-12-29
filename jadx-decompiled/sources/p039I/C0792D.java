package p039I;

import androidx.datastore.preferences.protobuf.AbstractC1709j;
import androidx.datastore.preferences.protobuf.AbstractC1732v;
import androidx.datastore.preferences.protobuf.AbstractC1734x;
import androidx.datastore.preferences.protobuf.C1685U;
import androidx.datastore.preferences.protobuf.C1686V;
import androidx.datastore.preferences.protobuf.C1703g;
import androidx.datastore.preferences.protobuf.C1717n;
import androidx.datastore.preferences.protobuf.C1735y;
import androidx.datastore.preferences.protobuf.C1736z;
import androidx.datastore.preferences.protobuf.EnumC1728s0;
import androidx.datastore.preferences.protobuf.InterfaceC1688X;
import androidx.datastore.preferences.protobuf.InterfaceC1733w;
import java.nio.charset.Charset;
import p159k1.C2412i;

/* JADX INFO: renamed from: I.D */
/* JADX INFO: loaded from: classes.dex */
public final class C0792D {

    /* JADX INFO: renamed from: a */
    public int f3175a;

    /* JADX INFO: renamed from: b */
    public int f3176b;

    /* JADX INFO: renamed from: c */
    public int f3177c;

    /* JADX INFO: renamed from: d */
    public final Object f3178d;

    public C0792D(AbstractC1709j abstractC1709j) {
        this.f3177c = 0;
        Charset charset = AbstractC1734x.f6052a;
        this.f3178d = abstractC1709j;
        abstractC1709j.f6000b = this;
    }

    /* JADX INFO: renamed from: a */
    public int m1575a() {
        int i4 = this.f3177c;
        if (i4 != 0) {
            this.f3175a = i4;
            this.f3177c = 0;
        } else {
            this.f3175a = ((AbstractC1709j) this.f3178d).mo3459u();
        }
        int i5 = this.f3175a;
        if (i5 == 0 || i5 == this.f3176b) {
            return Integer.MAX_VALUE;
        }
        return i5 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public int m1576b(int i4) {
        return ((C0793E) this.f3178d).f3181g[this.f3176b + i4];
    }

    /* JADX INFO: renamed from: c */
    public Object m1577c(int i4) {
        return ((C0793E) this.f3178d).f3183i[this.f3177c + i4];
    }

    /* JADX INFO: renamed from: d */
    public void m1578d(Object obj, InterfaceC1688X interfaceC1688X, C1717n c1717n) {
        int i4 = this.f3176b;
        this.f3176b = ((this.f3175a >>> 3) << 3) | 4;
        try {
            interfaceC1688X.mo3364i(obj, this, c1717n);
            if (this.f3175a != this.f3176b) {
                throw new C1736z("Failed to parse the message.");
            }
            this.f3176b = i4;
        } catch (Throwable th) {
            this.f3176b = i4;
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m1579e(Object obj, InterfaceC1688X interfaceC1688X, C1717n c1717n) throws C1736z {
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int iMo3460v = abstractC1709j.mo3460v();
        if (abstractC1709j.f5999a >= 100) {
            throw new C1736z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo3443e = abstractC1709j.mo3443e(iMo3460v);
        abstractC1709j.f5999a++;
        interfaceC1688X.mo3364i(obj, this, c1717n);
        abstractC1709j.mo3439a(0);
        abstractC1709j.f5999a--;
        abstractC1709j.mo3442d(iMo3443e);
    }

    /* JADX INFO: renamed from: f */
    public void m1580f(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Boolean.valueOf(abstractC1709j.mo3444f()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Boolean.valueOf(abstractC1709j.mo3444f()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: g */
    public C1703g m1581g() throws C1735y {
        m1599y(2);
        return ((AbstractC1709j) this.f3178d).mo3445g();
    }

    /* JADX INFO: renamed from: h */
    public void m1582h(InterfaceC1733w interfaceC1733w) throws C1735y {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        if ((this.f3175a & 7) != 2) {
            throw C1736z.m3562b();
        }
        do {
            ((C1686V) interfaceC1733w).add(m1581g());
            if (abstractC1709j.mo3441c()) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == this.f3175a);
        this.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: i */
    public void m1583i(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 1) {
            do {
                ((C1686V) interfaceC1733w).add(Double.valueOf(abstractC1709j.mo3446h()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3460v = abstractC1709j.mo3460v();
        if ((iMo3460v & 7) != 0) {
            throw new C1736z("Failed to parse the message.");
        }
        int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
        do {
            ((C1686V) interfaceC1733w).add(Double.valueOf(abstractC1709j.mo3446h()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
    }

    /* JADX INFO: renamed from: j */
    public void m1584j(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3447i()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3447i()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: k */
    public Object m1585k(EnumC1728s0 enumC1728s0, Class cls, C1717n c1717n) throws C1736z {
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        switch (enumC1728s0.ordinal()) {
            case 0:
                m1599y(1);
                return Double.valueOf(abstractC1709j.mo3446h());
            case 1:
                m1599y(5);
                return Float.valueOf(abstractC1709j.mo3450l());
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                m1599y(0);
                return Long.valueOf(abstractC1709j.mo3452n());
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                m1599y(0);
                return Long.valueOf(abstractC1709j.mo3461w());
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                m1599y(0);
                return Integer.valueOf(abstractC1709j.mo3451m());
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                m1599y(1);
                return Long.valueOf(abstractC1709j.mo3449k());
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                m1599y(5);
                return Integer.valueOf(abstractC1709j.mo3448j());
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                m1599y(0);
                return Boolean.valueOf(abstractC1709j.mo3444f());
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                m1599y(2);
                return abstractC1709j.mo3458t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m1599y(2);
                InterfaceC1688X interfaceC1688XM3377a = C1685U.f5935c.m3377a(cls);
                AbstractC1732v abstractC1732vMo3363h = interfaceC1688XM3377a.mo3363h();
                m1579e(abstractC1732vMo3363h, interfaceC1688XM3377a, c1717n);
                interfaceC1688XM3377a.mo3359d(abstractC1732vMo3363h);
                return abstractC1732vMo3363h;
            case 11:
                return m1581g();
            case 12:
                m1599y(0);
                return Integer.valueOf(abstractC1709j.mo3460v());
            case 13:
                m1599y(0);
                return Integer.valueOf(abstractC1709j.mo3447i());
            case 14:
                m1599y(5);
                return Integer.valueOf(abstractC1709j.mo3453o());
            case 15:
                m1599y(1);
                return Long.valueOf(abstractC1709j.mo3454p());
            case 16:
                m1599y(0);
                return Integer.valueOf(abstractC1709j.mo3455q());
            case 17:
                m1599y(0);
                return Long.valueOf(abstractC1709j.mo3456r());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m1586l(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 2) {
            int iMo3460v = abstractC1709j.mo3460v();
            if ((iMo3460v & 3) != 0) {
                throw new C1736z("Failed to parse the message.");
            }
            int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3448j()));
            } while (abstractC1709j.mo3440b() < iMo3440b);
            return;
        }
        if (i4 != 5) {
            throw C1736z.m3562b();
        }
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3448j()));
            if (abstractC1709j.mo3441c()) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == this.f3175a);
        this.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: m */
    public void m1587m(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 1) {
            do {
                ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3449k()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3460v = abstractC1709j.mo3460v();
        if ((iMo3460v & 7) != 0) {
            throw new C1736z("Failed to parse the message.");
        }
        int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
        do {
            ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3449k()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
    }

    /* JADX INFO: renamed from: n */
    public void m1588n(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 2) {
            int iMo3460v = abstractC1709j.mo3460v();
            if ((iMo3460v & 3) != 0) {
                throw new C1736z("Failed to parse the message.");
            }
            int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
            do {
                ((C1686V) interfaceC1733w).add(Float.valueOf(abstractC1709j.mo3450l()));
            } while (abstractC1709j.mo3440b() < iMo3440b);
            return;
        }
        if (i4 != 5) {
            throw C1736z.m3562b();
        }
        do {
            ((C1686V) interfaceC1733w).add(Float.valueOf(abstractC1709j.mo3450l()));
            if (abstractC1709j.mo3441c()) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == this.f3175a);
        this.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: o */
    public void m1589o(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3451m()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3451m()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: p */
    public void m1590p(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3452n()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3452n()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: q */
    public void m1591q(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 2) {
            int iMo3460v = abstractC1709j.mo3460v();
            if ((iMo3460v & 3) != 0) {
                throw new C1736z("Failed to parse the message.");
            }
            int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3453o()));
            } while (abstractC1709j.mo3440b() < iMo3440b);
            return;
        }
        if (i4 != 5) {
            throw C1736z.m3562b();
        }
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3453o()));
            if (abstractC1709j.mo3441c()) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == this.f3175a);
        this.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: r */
    public void m1592r(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 1) {
            do {
                ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3454p()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3460v = abstractC1709j.mo3460v();
        if ((iMo3460v & 7) != 0) {
            throw new C1736z("Failed to parse the message.");
        }
        int iMo3440b = abstractC1709j.mo3440b() + iMo3460v;
        do {
            ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3454p()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
    }

    /* JADX INFO: renamed from: s */
    public void m1593s(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3455q()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3455q()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: t */
    public void m1594t(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3456r()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3456r()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: u */
    public void m1595u(InterfaceC1733w interfaceC1733w, boolean z4) throws C1735y {
        String strMo3457s;
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        if ((this.f3175a & 7) != 2) {
            throw C1736z.m3562b();
        }
        do {
            if (z4) {
                m1599y(2);
                strMo3457s = abstractC1709j.mo3458t();
            } else {
                m1599y(2);
                strMo3457s = abstractC1709j.mo3457s();
            }
            ((C1686V) interfaceC1733w).add(strMo3457s);
            if (abstractC1709j.mo3441c()) {
                return;
            } else {
                iMo3459u = abstractC1709j.mo3459u();
            }
        } while (iMo3459u == this.f3175a);
        this.f3177c = iMo3459u;
    }

    /* JADX INFO: renamed from: v */
    public void m1596v(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3460v()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Integer.valueOf(abstractC1709j.mo3460v()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: w */
    public void m1597w(InterfaceC1733w interfaceC1733w) throws C1736z {
        int iMo3459u;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        int i4 = this.f3175a & 7;
        if (i4 == 0) {
            do {
                ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3461w()));
                if (abstractC1709j.mo3441c()) {
                    return;
                } else {
                    iMo3459u = abstractC1709j.mo3459u();
                }
            } while (iMo3459u == this.f3175a);
            this.f3177c = iMo3459u;
            return;
        }
        if (i4 != 2) {
            throw C1736z.m3562b();
        }
        int iMo3440b = abstractC1709j.mo3440b() + abstractC1709j.mo3460v();
        do {
            ((C1686V) interfaceC1733w).add(Long.valueOf(abstractC1709j.mo3461w()));
        } while (abstractC1709j.mo3440b() < iMo3440b);
        m1598x(iMo3440b);
    }

    /* JADX INFO: renamed from: x */
    public void m1598x(int i4) throws C1736z {
        if (((AbstractC1709j) this.f3178d).mo3440b() != i4) {
            throw C1736z.m3565e();
        }
    }

    /* JADX INFO: renamed from: y */
    public void m1599y(int i4) throws C1735y {
        if ((this.f3175a & 7) != i4) {
            throw C1736z.m3562b();
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m1600z() {
        int i4;
        AbstractC1709j abstractC1709j = (AbstractC1709j) this.f3178d;
        if (abstractC1709j.mo3441c() || (i4 = this.f3175a) == this.f3176b) {
            return false;
        }
        return abstractC1709j.mo3462x(i4);
    }

    public C0792D(C0793E c0793e) {
        this.f3178d = c0793e;
    }
}
