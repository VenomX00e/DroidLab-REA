package p057M;

import java.util.Iterator;
import p156j3.AbstractC2338a;

/* JADX INFO: renamed from: M.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1045l extends AbstractC2338a {

    /* JADX INFO: renamed from: i */
    public final C1036c f3902i;

    public C1045l(C1036c c1036c) {
        this.f3902i = c1036c;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        C1036c c1036c = this.f3902i;
        c1036c.getClass();
        return c1036c.f3888j;
    }

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3902i.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C1046m c1046m = this.f3902i.f3887i;
        AbstractC1047n[] abstractC1047nArr = new AbstractC1047n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            abstractC1047nArr[i4] = new C1048o(2);
        }
        return new C1044k(c1046m, abstractC1047nArr);
    }
}
