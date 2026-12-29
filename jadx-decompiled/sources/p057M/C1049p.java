package p057M;

/* JADX INFO: renamed from: M.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1049p extends AbstractC1047n {

    /* JADX INFO: renamed from: l */
    public final C1040g f3912l;

    public C1049p(C1040g c1040g) {
        this.f3912l = c1040g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f3910k;
        this.f3910k = i4 + 2;
        Object[] objArr = this.f3908i;
        return new C1035b(this.f3912l, objArr[i4], objArr[i4 + 1]);
    }
}
