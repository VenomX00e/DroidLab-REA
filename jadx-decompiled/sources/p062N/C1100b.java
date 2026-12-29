package p062N;

import java.util.Iterator;
import p019D3.C0384e;
import p049K.InterfaceC0965b;
import p057M.C1036c;
import p066O.C1120b;
import p156j3.AbstractC2345h;

/* JADX INFO: renamed from: N.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1100b extends AbstractC2345h implements InterfaceC0965b {

    /* JADX INFO: renamed from: l */
    public static final C1100b f4090l;

    /* JADX INFO: renamed from: i */
    public final Object f4091i;

    /* JADX INFO: renamed from: j */
    public final Object f4092j;

    /* JADX INFO: renamed from: k */
    public final C1036c f4093k;

    static {
        C1120b c1120b = C1120b.f4135a;
        f4090l = new C1100b(c1120b, c1120b, C1036c.f3886k);
    }

    public C1100b(Object obj, Object obj2, C1036c c1036c) {
        this.f4091i = obj;
        this.f4092j = obj2;
        this.f4093k = c1036c;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        C1036c c1036c = this.f4093k;
        c1036c.getClass();
        return c1036c.f3888j;
    }

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f4093k.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0384e(this.f4091i, this.f4093k);
    }
}
