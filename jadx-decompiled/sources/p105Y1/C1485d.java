package p105Y1;

import android.os.SystemClock;
import android.util.Base64;
import androidx.lifecycle.AbstractC1755T;
import androidx.lifecycle.InterfaceC1757V;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p008B2.C0039g;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p077Q1.EnumC1266c;
import p078Q2.C1268b;
import p095V1.InterfaceC1421b;
import p106Y2.C1497l;
import p109Z1.C1511a;
import p109Z1.C1512b;
import p109Z1.EnumC1514d;
import p110Z2.C1522a;
import p110Z2.C1530i;
import p110Z2.C1539r;
import p110Z2.InterfaceC1535n;
import p112a0.AbstractC1545D;
import p112a0.AbstractC1570n;
import p112a0.C1543B;
import p112a0.C1547F;
import p112a0.C1574r;
import p112a0.C1582z;
import p112a0.InterfaceC1552K;
import p118b0.C1810d;
import p118b0.C1823q;
import p137f3.C2098M;
import p139g0.InterfaceC2127a;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p201t1.C3156b;
import p216w3.AbstractC3284h;
import p216w3.C3280d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Y1.d */
/* JADX INFO: loaded from: classes.dex */
public class C1485d implements InterfaceC1421b, InterfaceC1535n, InterfaceC1552K, InterfaceC1757V, InterfaceC2127a {

    /* JADX INFO: renamed from: j */
    public static C1485d f5171j;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5172i;

    public /* synthetic */ C1485d(int i4) {
        this.f5172i = i4;
    }

    /* JADX INFO: renamed from: i */
    public static long m2638i(float f, float f4) {
        int i4 = C1574r.f5404h;
        C1823q c1823q = C1810d.f6329c;
        if (0.0f <= f && f <= 360.0f && 0.0f <= f4 && f4 <= 1.0f) {
            return AbstractC1570n.m2961a(m2639j(5, f, f4), m2639j(3, f, f4), m2639j(1, f, f4), 1.0f, c1823q);
        }
        throw new IllegalArgumentException("HSV (" + f + ", " + f4 + ", 1.0) must be in range (0..360, 0..1, 0..1)");
    }

    /* JADX INFO: renamed from: j */
    public static float m2639j(int i4, float f, float f4) {
        float f5 = ((f / 60.0f) + i4) % 6.0f;
        return 1.0f - (Math.max(0.0f, Math.min(f5, Math.min(4 - f5, 1.0f))) * (f4 * 1.0f));
    }

    /* JADX INFO: renamed from: k */
    private final void m2640k(C1522a c1522a, C1497l c1497l) {
    }

    /* JADX INFO: renamed from: l */
    public static C1547F m2641l(List list, long j4, float f, int i4) {
        if ((i4 & 2) != 0) {
            j4 = 9205357640488583168L;
        }
        if ((i4 & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        return new C1547F(list, j4, f);
    }

    /* JADX INFO: renamed from: m */
    public static C1582z m2642m(List list, float f, float f4, int i4) {
        if ((i4 & 2) != 0) {
            f = 0.0f;
        }
        if ((i4 & 4) != 0) {
            f4 = Float.POSITIVE_INFINITY;
        }
        return new C1582z(list, AbstractC2686a.m5193e(0.0f, f), AbstractC2686a.m5193e(0.0f, f4));
    }

    @Override // androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: a */
    public AbstractC1755T mo2643a(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            AbstractC3284h.m5897d(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (AbstractC1755T) objNewInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: b */
    public AbstractC1755T mo2644b(C3280d c3280d, C3156b c3156b) {
        return mo2645c(AbstractC2360w.m4608g(c3280d), c3156b);
    }

    @Override // androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: c */
    public AbstractC1755T mo2645c(Class cls, C3156b c3156b) {
        return mo2643a(cls);
    }

    @Override // p112a0.InterfaceC1552K
    /* JADX INFO: renamed from: d */
    public AbstractC1545D mo1d(long j4, EnumC0914j enumC0914j, InterfaceC0906b interfaceC0906b) {
        return new C1543B(AbstractC3457a.m6046h(0L, j4));
    }

    /* JADX INFO: renamed from: e */
    public List m2646e(String str) throws ClassNotFoundException, IOException {
        switch (this.f5172i) {
            case 24:
                try {
                    return (List) new C2098M(new ByteArrayInputStream(Base64.decode(str, 0))).readObject();
                } catch (IOException | ClassNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            default:
                AbstractC3284h.m5898e(str, "listString");
                Object object = new C2098M(new ByteArrayInputStream(Base64.decode(str, 0))).readObject();
                AbstractC3284h.m5896c(object, "null cannot be cast to non-null type kotlin.collections.List<*>");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (List) object) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
        }
    }

    @Override // p110Z2.InterfaceC1535n
    /* JADX INFO: renamed from: f */
    public void mo18f(C1522a c1522a, C1497l c1497l) {
        switch (this.f5172i) {
            case 1:
                c1497l.m2709d(null);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            default:
                c1497l.m2709d(null);
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public String m2647g(List list) throws IOException {
        switch (this.f5172i) {
            case 24:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(list);
                    objectOutputStream.flush();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            default:
                AbstractC3284h.m5898e(list, "list");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream2);
                objectOutputStream2.writeObject(list);
                objectOutputStream2.flush();
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                AbstractC3284h.m5897d(strEncodeToString, "encodeToString(...)");
                return strEncodeToString;
        }
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        C1485d c1485d = new C1485d(14);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(EnumC1266c.f4598i, new C1512b(30000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(EnumC1266c.f4600k, new C1512b(1000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC1514d.f5278j)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(EnumC1266c.f4599j, new C1512b(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < EnumC1266c.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C1511a(c1485d, map);
    }

    /* JADX INFO: renamed from: h */
    public long m2648h() {
        switch (this.f5172i) {
            case 13:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    public String toString() {
        switch (this.f5172i) {
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public C1485d(C1485d c1485d) {
        this.f5172i = 2;
    }

    public C1485d(C1268b c1268b) {
        this.f5172i = 3;
        new C1530i(c1268b, "flutter/deferredcomponent", C1539r.f5329a).m2772c(new C1485d(this));
        C0039g.m82H().getClass();
        new HashMap();
    }
}
