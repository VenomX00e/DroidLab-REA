package p045J0;

import p050K0.InterfaceC0966a;

/* JADX INFO: renamed from: J0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0915k implements InterfaceC0966a {

    /* JADX INFO: renamed from: a */
    public final float f3549a;

    public C0915k(float f) {
        this.f3549a = f;
    }

    @Override // p050K0.InterfaceC0966a
    /* JADX INFO: renamed from: a */
    public final float mo1720a(float f) {
        return f / this.f3549a;
    }

    @Override // p050K0.InterfaceC0966a
    /* JADX INFO: renamed from: b */
    public final float mo1721b(float f) {
        return f * this.f3549a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0915k) && Float.compare(this.f3549a, ((C0915k) obj).f3549a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3549a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f3549a + ')';
    }
}
