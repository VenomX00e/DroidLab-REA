package p035H;

import java.util.Iterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: H.Z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0703Z0 implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final C0674K0 f2916i;

    /* JADX INFO: renamed from: j */
    public final int f2917j;

    /* JADX INFO: renamed from: k */
    public final C0713d f2918k;

    public C0703Z0(C0674K0 c0674k0, int i4, AbstractC0683P abstractC0683P, C0713d c0713d) {
        this.f2916i = c0674k0;
        this.f2917j = i4;
        this.f2918k = c0713d;
        abstractC0683P.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0681O(this.f2916i, this.f2917j, null, this.f2918k);
    }
}
