package p040I0;

import p112a0.AbstractC1570n;
import p112a0.C1574r;

/* JADX INFO: renamed from: I0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0822c implements InterfaceC0829j {

    /* JADX INFO: renamed from: a */
    public final long f3232a;

    public C0822c(long j4) {
        this.f3232a = j4;
        if (j4 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: a */
    public final float mo1614a() {
        return C1574r.m2988d(this.f3232a);
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: b */
    public final long mo1615b() {
        return this.f3232a;
    }

    @Override // p040I0.InterfaceC0829j
    /* JADX INFO: renamed from: c */
    public final AbstractC1570n mo1616c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0822c) && C1574r.m2987c(this.f3232a, ((C0822c) obj).f3232a);
    }

    public final int hashCode() {
        int i4 = C1574r.f5404h;
        return Long.hashCode(this.f3232a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C1574r.m2993i(this.f3232a)) + ')';
    }
}
