package p057M;

import java.util.NoSuchElementException;
import p071P.C1194d;

/* JADX INFO: renamed from: M.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1035b extends C1034a {

    /* JADX INFO: renamed from: k */
    public final C1040g f3884k;

    /* JADX INFO: renamed from: l */
    public Object f3885l;

    public C1035b(C1040g c1040g, Object obj, Object obj2) {
        super(obj, obj2);
        this.f3884k = c1040g;
        this.f3885l = obj2;
    }

    @Override // p057M.C1034a, java.util.Map.Entry
    public final Object getValue() {
        return this.f3885l;
    }

    @Override // p057M.C1034a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f3885l;
        this.f3885l = obj;
        C1038e c1038e = this.f3884k.f3898i;
        C1194d c1194d = c1038e.f3892l;
        Object obj3 = this.f3882i;
        if (!c1194d.containsKey(obj3)) {
            return obj2;
        }
        boolean z4 = c1038e.f3891k;
        if (!z4) {
            c1194d.put(obj3, obj);
        } else {
            if (!z4) {
                throw new NoSuchElementException();
            }
            AbstractC1047n abstractC1047n = c1038e.f3889i[c1038e.f3890j];
            Object obj4 = abstractC1047n.f3908i[abstractC1047n.f3910k];
            c1194d.put(obj3, obj);
            c1038e.m1906c(obj4 != null ? obj4.hashCode() : 0, c1194d.f4444j, obj4, 0);
        }
        c1038e.f3895o = c1194d.f4446l;
        return obj2;
    }
}
