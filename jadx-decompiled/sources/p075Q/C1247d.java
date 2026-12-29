package p075Q;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p035H.C0724h0;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p222y.C3359d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Q.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1247d extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public static final C1247d f4567k;

    /* JADX INFO: renamed from: l */
    public static final C1247d f4568l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4569j;

    static {
        int i4 = 2;
        f4567k = new C1247d(i4, 0);
        f4568l = new C1247d(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1247d(int i4, int i5) {
        super(i4);
        this.f4569j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        InterfaceC1254k interfaceC1254k;
        switch (this.f4569j) {
            case 0:
                C1252i c1252i = (C1252i) obj2;
                LinkedHashMap linkedHashMapM4619r = AbstractC2360w.m4619r(c1252i.f4585a);
                for (C1249f c1249f : c1252i.f4586b.values()) {
                    Object obj3 = c1249f.f4573a;
                    if (c1249f.f4574b) {
                        Map mapM2252c = c1249f.f4575c.m2252c();
                        if (mapM2252c.isEmpty()) {
                            linkedHashMapM4619r.remove(obj3);
                        } else {
                            linkedHashMapM4619r.put(obj3, mapM2252c);
                        }
                    }
                }
                if (linkedHashMapM4619r.isEmpty()) {
                    return null;
                }
                return linkedHashMapM4619r;
            case 1:
                return obj2;
            default:
                C1245b c1245b = (C1245b) obj;
                C3359d c3359d = (C3359d) obj2;
                List listM4592u = AbstractC2350m.m4592u(Integer.valueOf(c3359d.m5938g()), Float.valueOf(AbstractC3457a.m6058o(((C0724h0) c3359d.f11290c.f4259d).m1410g(), -0.5f, 0.5f)), Integer.valueOf(c3359d.mo5940i()));
                int size = listM4592u.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj4 = listM4592u.get(i4);
                    if (obj4 != null && (interfaceC1254k = c1245b.f4561j) != null && !interfaceC1254k.mo2249a(obj4)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (listM4592u.isEmpty()) {
                    return null;
                }
                return new ArrayList(listM4592u);
        }
    }
}
