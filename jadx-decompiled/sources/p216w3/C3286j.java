package p216w3;

import p014C3.InterfaceC0140a;
import p014C3.InterfaceC0143d;
import p014C3.InterfaceC0144e;
import p029F3.C0623x;
import p213w0.AbstractC3258s;

/* JADX INFO: renamed from: w3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3286j extends AbstractC3287k implements InterfaceC0143d, InterfaceC0144e {
    public C3286j(String str, String str2) {
        super(C3277a.f11145i, AbstractC3258s.class, str, str2, 1);
    }

    @Override // p216w3.AbstractC3278b
    /* JADX INFO: renamed from: d */
    public final InterfaceC0140a mo1797d() {
        AbstractC3296t.f11165a.getClass();
        return this;
    }

    @Override // p014C3.InterfaceC0143d
    /* JADX INFO: renamed from: g */
    public final void mo428g() {
        if (this.f11159o) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        InterfaceC0140a interfaceC0140aM5904i = m5904i();
        if (interfaceC0140aM5904i == this) {
            throw new C0623x("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((C3286j) ((InterfaceC0144e) interfaceC0140aM5904i)).mo428g();
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        mo428g();
        throw null;
    }
}
