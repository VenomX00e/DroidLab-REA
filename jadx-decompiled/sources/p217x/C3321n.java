package p217x;

import java.util.LinkedHashMap;
import p010C.C0051g;
import p058M0.C1062m;
import p071P.C1192b;
import p075Q.InterfaceC1246c;
import p211v3.InterfaceC3206e;
import p222y.C3376u;

/* JADX INFO: renamed from: x.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3321n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1246c f11225a;

    /* JADX INFO: renamed from: b */
    public final C0051g f11226b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f11227c = new LinkedHashMap();

    public C3321n(InterfaceC1246c interfaceC1246c, C0051g c0051g) {
        this.f11225a = interfaceC1246c;
        this.f11226b = c0051g;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3206e m5924a(int i4, Object obj) {
        LinkedHashMap linkedHashMap = this.f11227c;
        C3320m c3320m = (C3320m) linkedHashMap.get(obj);
        if (c3320m != null && c3320m.f11222b == i4) {
            C1192b c1192b = c3320m.f11223c;
            if (c1192b != null) {
                return c1192b;
            }
            C1192b c1192b2 = new C1192b(1403994769, true, new C1062m(c3320m.f11224d, 6, c3320m));
            c3320m.f11223c = c1192b2;
            return c1192b2;
        }
        C3320m c3320m2 = new C3320m(this, i4, obj);
        linkedHashMap.put(obj, c3320m2);
        C1192b c1192b3 = c3320m2.f11223c;
        if (c1192b3 != null) {
            return c1192b3;
        }
        C1192b c1192b4 = new C1192b(1403994769, true, new C1062m(this, 6, c3320m2));
        c3320m2.f11223c = c1192b4;
        return c1192b4;
    }

    /* JADX INFO: renamed from: b */
    public final Object m5925b(Object obj) {
        if (obj == null || ((C3320m) this.f11227c.get(obj)) != null) {
            return null;
        }
        ((C3376u) this.f11226b.mo135a()).m5951b(obj);
        return null;
    }
}
