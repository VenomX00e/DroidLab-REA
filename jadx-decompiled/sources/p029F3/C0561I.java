package p029F3;

/* JADX INFO: renamed from: F3.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0561I implements InterfaceC0571T {

    /* JADX INFO: renamed from: i */
    public final boolean f2519i;

    public C0561I(boolean z4) {
        this.f2519i = z4;
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: b */
    public final boolean mo1095b() {
        return this.f2519i;
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: d */
    public final C0591g0 mo1096d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f2519i ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
