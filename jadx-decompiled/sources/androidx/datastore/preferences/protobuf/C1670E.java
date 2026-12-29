package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1670E implements InterfaceC1677L {

    /* JADX INFO: renamed from: a */
    public InterfaceC1677L[] f5902a;

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1677L
    /* JADX INFO: renamed from: a */
    public final C1687W mo3328a(Class cls) {
        for (InterfaceC1677L interfaceC1677L : this.f5902a) {
            if (interfaceC1677L.mo3329b(cls)) {
                return interfaceC1677L.mo3328a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1677L
    /* JADX INFO: renamed from: b */
    public final boolean mo3329b(Class cls) {
        for (InterfaceC1677L interfaceC1677L : this.f5902a) {
            if (interfaceC1677L.mo3329b(cls)) {
                return true;
            }
        }
        return false;
    }
}
