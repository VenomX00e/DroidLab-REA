package p000A;

import p045J0.InterfaceC0906b;
import p107Z.C1509f;

/* JADX INFO: renamed from: A.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0002c implements InterfaceC0000a {

    /* JADX INFO: renamed from: a */
    public final float f1a;

    public C0002c(float f) {
        this.f1a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p000A.InterfaceC0000a
    /* JADX INFO: renamed from: a */
    public final float mo0a(long j4, InterfaceC0906b interfaceC0906b) {
        return (this.f1a / 100.0f) * C1509f.m2738c(j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0002c) && Float.compare(this.f1a, ((C0002c) obj).f1a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f1a + "%)";
    }
}
