package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.J */
/* JADX INFO: loaded from: classes.dex */
public final class C1675J {
    /* JADX INFO: renamed from: a */
    public static C1674I m3334a(Object obj, Object obj2) {
        C1674I c1674iM3333b = (C1674I) obj;
        C1674I c1674i = (C1674I) obj2;
        if (!c1674i.isEmpty()) {
            if (!c1674iM3333b.f5911i) {
                c1674iM3333b = c1674iM3333b.m3333b();
            }
            c1674iM3333b.m3332a();
            if (!c1674i.isEmpty()) {
                c1674iM3333b.putAll(c1674i);
            }
        }
        return c1674iM3333b;
    }
}
