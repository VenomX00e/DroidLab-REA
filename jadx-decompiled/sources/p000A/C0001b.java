package p000A;

import p045J0.C0909e;
import p045J0.InterfaceC0906b;

/* JADX INFO: renamed from: A.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0001b implements InterfaceC0000a {

    /* JADX INFO: renamed from: a */
    public final float f0a;

    public C0001b(float f) {
        this.f0a = f;
    }

    @Override // p000A.InterfaceC0000a
    /* JADX INFO: renamed from: a */
    public final float mo0a(long j4, InterfaceC0906b interfaceC0906b) {
        return interfaceC0906b.mo1711r(this.f0a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0001b) && C0909e.m1712a(this.f0a, ((C0001b) obj).f0a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f0a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f0a + ".dp)";
    }
}
