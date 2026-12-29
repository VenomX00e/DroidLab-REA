package p107Z;

import p019D3.AbstractC0388i;

/* JADX INFO: renamed from: Z.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1505b {

    /* JADX INFO: renamed from: a */
    public float f5250a;

    /* JADX INFO: renamed from: b */
    public float f5251b;

    /* JADX INFO: renamed from: c */
    public float f5252c;

    /* JADX INFO: renamed from: d */
    public float f5253d;

    /* JADX INFO: renamed from: a */
    public final void m2717a(float f, float f4, float f5, float f6) {
        this.f5250a = Math.max(f, this.f5250a);
        this.f5251b = Math.max(f4, this.f5251b);
        this.f5252c = Math.min(f5, this.f5252c);
        this.f5253d = Math.min(f6, this.f5253d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2718b() {
        return this.f5250a >= this.f5252c || this.f5251b >= this.f5253d;
    }

    public final String toString() {
        return "MutableRect(" + AbstractC0388i.m924W(this.f5250a) + ", " + AbstractC0388i.m924W(this.f5251b) + ", " + AbstractC0388i.m924W(this.f5252c) + ", " + AbstractC0388i.m924W(this.f5253d) + ')';
    }
}
