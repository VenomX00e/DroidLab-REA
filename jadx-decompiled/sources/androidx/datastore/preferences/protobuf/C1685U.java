package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.U */
/* JADX INFO: loaded from: classes.dex */
public final class C1685U {

    /* JADX INFO: renamed from: c */
    public static final C1685U f5935c = new C1685U();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f5937b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C1671F f5936a = new C1671F();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1688X m3377a(Class cls) {
        InterfaceC1688X interfaceC1688XM3341w;
        Class cls2;
        AbstractC1734x.m3559a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f5937b;
        InterfaceC1688X interfaceC1688X = (InterfaceC1688X) concurrentHashMap.get(cls);
        if (interfaceC1688X != null) {
            return interfaceC1688X;
        }
        C1671F c1671f = this.f5936a;
        c1671f.getClass();
        Class cls3 = AbstractC1689Y.f5945a;
        if (!AbstractC1732v.class.isAssignableFrom(cls) && (cls2 = AbstractC1689Y.f5945a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C1687W c1687wMo3328a = ((C1670E) c1671f.f5904a).mo3328a(cls);
        int i4 = c1687wMo3328a.f5944d;
        AbstractC1691a abstractC1691a = c1687wMo3328a.f5941a;
        if ((i4 & 2) == 2) {
            if (AbstractC1732v.class.isAssignableFrom(cls)) {
                interfaceC1688XM3341w = new C1680O(AbstractC1689Y.f5947c, AbstractC1721p.f6021a, abstractC1691a);
            } else {
                C1702f0 c1702f0 = AbstractC1689Y.f5946b;
                C1719o c1719o = AbstractC1721p.f6022b;
                if (c1719o == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC1688XM3341w = new C1680O(c1702f0, c1719o, abstractC1691a);
            }
        } else if (AbstractC1732v.class.isAssignableFrom(cls)) {
            C1719o c1719o2 = null;
            C1681P c1681p = AbstractC1682Q.f5934b;
            C1668C c1668c = AbstractC1669D.f5901b;
            C1702f0 c1702f1 = AbstractC1689Y.f5947c;
            if (AbstractC2864i.m5506d(c1687wMo3328a.m3380a()) != 1) {
                c1719o2 = AbstractC1721p.f6021a;
            }
            C1719o c1719o3 = c1719o2;
            C1675J c1675j = AbstractC1676K.f5913b;
            int[] iArr = C1679N.f5915n;
            if (!(c1687wMo3328a instanceof C1687W)) {
                c1687wMo3328a.getClass();
                throw new ClassCastException();
            }
            interfaceC1688XM3341w = C1679N.m3341w(c1687wMo3328a, c1681p, c1668c, c1702f1, c1719o3, c1675j);
        } else {
            C1719o c1719o4 = null;
            C1681P c1681p2 = AbstractC1682Q.f5933a;
            C1668C c1668c2 = AbstractC1669D.f5900a;
            C1702f0 c1702f2 = AbstractC1689Y.f5946b;
            if (AbstractC2864i.m5506d(c1687wMo3328a.m3380a()) != 1 && (c1719o4 = AbstractC1721p.f6022b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C1719o c1719o5 = c1719o4;
            C1675J c1675j2 = AbstractC1676K.f5912a;
            int[] iArr2 = C1679N.f5915n;
            if (!(c1687wMo3328a instanceof C1687W)) {
                c1687wMo3328a.getClass();
                throw new ClassCastException();
            }
            interfaceC1688XM3341w = C1679N.m3341w(c1687wMo3328a, c1681p2, c1668c2, c1702f2, c1719o5, c1675j2);
        }
        InterfaceC1688X interfaceC1688X2 = (InterfaceC1688X) concurrentHashMap.putIfAbsent(cls, interfaceC1688XM3341w);
        return interfaceC1688X2 != null ? interfaceC1688X2 : interfaceC1688XM3341w;
    }
}
