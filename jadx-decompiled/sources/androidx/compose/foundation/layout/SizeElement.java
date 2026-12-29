package androidx.compose.foundation.layout;

import p045J0.C0909e;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p186q0.AbstractC2751P;
import p212w.C3213D;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final float f5781a;

    /* JADX INFO: renamed from: b */
    public final float f5782b;

    /* JADX INFO: renamed from: c */
    public final float f5783c;

    /* JADX INFO: renamed from: d */
    public final float f5784d;

    /* JADX INFO: renamed from: e */
    public final boolean f5785e;

    public SizeElement(float f, float f4, float f5, float f6) {
        this.f5781a = f;
        this.f5782b = f4;
        this.f5783c = f5;
        this.f5784d = f6;
        this.f5785e = true;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3213D c3213d = new C3213D();
        c3213d.f10928v = this.f5781a;
        c3213d.f10929w = this.f5782b;
        c3213d.f10930x = this.f5783c;
        c3213d.f10931y = this.f5784d;
        c3213d.f10932z = this.f5785e;
        return c3213d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return C0909e.m1712a(this.f5781a, sizeElement.f5781a) && C0909e.m1712a(this.f5782b, sizeElement.f5782b) && C0909e.m1712a(this.f5783c, sizeElement.f5783c) && C0909e.m1712a(this.f5784d, sizeElement.f5784d) && this.f5785e == sizeElement.f5785e;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3213D c3213d = (C3213D) abstractC1363k;
        c3213d.f10928v = this.f5781a;
        c3213d.f10929w = this.f5782b;
        c3213d.f10930x = this.f5783c;
        c3213d.f10931y = this.f5784d;
        c3213d.f10932z = this.f5785e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5785e) + AbstractC1489d.m2658h(this.f5784d, AbstractC1489d.m2658h(this.f5783c, AbstractC1489d.m2658h(this.f5782b, Float.hashCode(this.f5781a) * 31, 31), 31), 31);
    }

    public /* synthetic */ SizeElement(float f, float f4, float f5, float f6, int i4) {
        this((i4 & 1) != 0 ? Float.NaN : f, (i4 & 2) != 0 ? Float.NaN : f4, (i4 & 4) != 0 ? Float.NaN : f5, (i4 & 8) != 0 ? Float.NaN : f6);
    }
}
