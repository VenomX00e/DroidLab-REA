package p057M;

import java.util.Iterator;
import java.util.Map;
import p156j3.AbstractC2345h;

/* JADX INFO: renamed from: M.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1043j extends AbstractC2345h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3900i;

    /* JADX INFO: renamed from: j */
    public final C1036c f3901j;

    public /* synthetic */ C1043j(C1036c c1036c, int i4) {
        this.f3900i = i4;
        this.f3901j = c1036c;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        switch (this.f3900i) {
            case 0:
                C1036c c1036c = this.f3901j;
                c1036c.getClass();
                return c1036c.f3888j;
            default:
                C1036c c1036c2 = this.f3901j;
                c1036c2.getClass();
                return c1036c2.f3888j;
        }
    }

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        switch (this.f3900i) {
            case 0:
                if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
                    return false;
                }
                Object key = entry.getKey();
                C1036c c1036c = this.f3901j;
                Object obj2 = c1036c.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && c1036c.containsKey(entry.getKey());
            default:
                return this.f3901j.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3900i) {
            case 0:
                C1046m c1046m = this.f3901j.f3887i;
                AbstractC1047n[] abstractC1047nArr = new AbstractC1047n[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    abstractC1047nArr[i4] = new C1048o(0);
                }
                return new C1044k(c1046m, abstractC1047nArr);
            default:
                C1046m c1046m2 = this.f3901j.f3887i;
                AbstractC1047n[] abstractC1047nArr2 = new AbstractC1047n[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    abstractC1047nArr2[i5] = new C1048o(1);
                }
                return new C1044k(c1046m2, abstractC1047nArr2);
        }
    }
}
