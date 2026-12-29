package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1727s implements InterfaceC1677L {

    /* JADX INFO: renamed from: b */
    public static final C1727s f6031b = new C1727s(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6032a;

    public /* synthetic */ C1727s(int i4) {
        this.f6032a = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1677L
    /* JADX INFO: renamed from: a */
    public final C1687W mo3328a(Class cls) {
        switch (this.f6032a) {
            case 0:
                if (!AbstractC1732v.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1687W) AbstractC1732v.m3550d(cls.asSubclass(AbstractC1732v.class)).mo3554c(3);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1677L
    /* JADX INFO: renamed from: b */
    public final boolean mo3329b(Class cls) {
        switch (this.f6032a) {
            case 0:
                return AbstractC1732v.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
