package p057M;

import p062N.C1099a;
import p068O1.C1125D;
import p156j3.AbstractC2343f;

/* JADX INFO: renamed from: M.c */
/* JADX INFO: loaded from: classes.dex */
public class C1036c extends AbstractC2343f {

    /* JADX INFO: renamed from: k */
    public static final C1036c f3886k = new C1036c(C1046m.f3903e, 0);

    /* JADX INFO: renamed from: i */
    public final C1046m f3887i;

    /* JADX INFO: renamed from: j */
    public final int f3888j;

    public C1036c(C1046m c1046m, int i4) {
        this.f3887i = c1046m;
        this.f3888j = i4;
    }

    /* JADX INFO: renamed from: a */
    public final C1036c m1903a(Object obj, C1099a c1099a) {
        C1125D c1125dM1927u = this.f3887i.m1927u(obj != null ? obj.hashCode() : 0, 0, obj, c1099a);
        return c1125dM1927u == null ? this : new C1036c((C1046m) c1125dM1927u.f4149b, this.f3888j + c1125dM1927u.f4148a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3887i.m1911d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f3887i.m1914g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
