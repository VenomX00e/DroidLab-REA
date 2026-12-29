package p057M;

/* JADX INFO: renamed from: M.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1048o extends AbstractC1047n {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f3911l;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3911l) {
            case 0:
                int i4 = this.f3910k;
                this.f3910k = i4 + 2;
                Object[] objArr = this.f3908i;
                return new C1034a(objArr[i4], objArr[i4 + 1]);
            case 1:
                int i5 = this.f3910k;
                this.f3910k = i5 + 2;
                return this.f3908i[i5];
            default:
                int i6 = this.f3910k;
                this.f3910k = i6 + 2;
                return this.f3908i[i6 + 1];
        }
    }
}
