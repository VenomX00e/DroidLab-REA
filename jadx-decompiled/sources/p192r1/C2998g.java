package p192r1;

import java.util.ArrayList;
import java.util.List;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p161k3.C2443b;
import p167m.C2528a;
import p176o.C2598g;

/* JADX INFO: renamed from: r1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2998g {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10316a;

    /* JADX INFO: renamed from: b */
    public final float f10317b;

    /* JADX INFO: renamed from: c */
    public final float f10318c;

    /* JADX INFO: renamed from: d */
    public final C2443b f10319d;

    /* JADX WARN: Multi-variable type inference failed */
    public C2998g(ArrayList arrayList, float f, float f4) {
        char c2;
        char c4;
        ArrayList arrayListM4593v;
        ArrayList arrayListM4593v2;
        char c5;
        float f5;
        C2993b c2993b;
        List list;
        this.f10316a = arrayList;
        this.f10317b = f;
        this.f10318c = f4;
        C2443b c2443b = new C2443b(10);
        char c6 = 3;
        C2993b c2993b2 = null;
        if (arrayList.size() <= 0 || ((AbstractC2996e) arrayList.get(0)).f10306a.size() != 3) {
            c2 = 4;
            c4 = 5;
            arrayListM4593v = null;
            arrayListM4593v2 = null;
        } else {
            C2993b c2993b3 = (C2993b) ((AbstractC2996e) arrayList.get(0)).f10306a.get(1);
            float f6 = 1 - 0.5f;
            float[] fArr = c2993b3.f10302a;
            float f7 = f6 * f6;
            float f8 = f7 * f6;
            c4 = 5;
            float f9 = 3 * 0.5f;
            float f10 = f9 * f6 * f6;
            float f11 = f9 * 0.5f * f6;
            long jM5017a = C2598g.m5017a((c2993b3.m5690a() * 0.125f) + (fArr[4] * f11) + (fArr[2] * f10) + (fArr[0] * f8), (c2993b3.m5691b() * 0.125f) + (fArr[5] * f11) + (fArr[3] * f10) + (fArr[1] * f8));
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            c2 = 4;
            float f16 = 2 * f6 * 0.5f;
            C2993b c2993bM4631b = AbstractC2362y.m4631b(f12, f13, (f14 * 0.5f) + (f12 * f6), (f15 * 0.5f) + (f13 * f6), (fArr[4] * 0.25f) + (f14 * f16) + (f12 * f7), (fArr[5] * 0.25f) + (f15 * f16) + (f13 * f7), C2528a.m4948q(jM5017a), C2528a.m4949r(jM5017a));
            C2993b c2993bM4631b2 = AbstractC2362y.m4631b(C2528a.m4948q(jM5017a), C2528a.m4949r(jM5017a), (c2993b3.m5690a() * 0.25f) + (fArr[4] * f16) + (fArr[2] * f7), (c2993b3.m5691b() * 0.25f) + (fArr[5] * f16) + (fArr[3] * f7), (c2993b3.m5690a() * 0.5f) + (fArr[4] * f6), (c2993b3.m5691b() * 0.5f) + (fArr[5] * f6), c2993b3.m5690a(), c2993b3.m5691b());
            arrayListM4593v2 = AbstractC2350m.m4593v(((AbstractC2996e) arrayList.get(0)).f10306a.get(0), c2993bM4631b);
            arrayListM4593v = AbstractC2350m.m4593v(c2993bM4631b2, ((AbstractC2996e) arrayList.get(0)).f10306a.get(2));
        }
        int size = arrayList.size();
        if (size >= 0) {
            int i4 = 0;
            C2993b c2993b4 = null;
            while (true) {
                if (i4 == 0 && arrayListM4593v != null) {
                    list = arrayListM4593v;
                } else if (i4 != this.f10316a.size()) {
                    list = ((AbstractC2996e) this.f10316a.get(i4)).f10306a;
                } else {
                    if (arrayListM4593v2 == null) {
                        c5 = c6;
                        c2993b = c2993b2;
                        c2993b2 = c2993b4;
                        f5 = 1.0E-4f;
                        break;
                    }
                    list = arrayListM4593v2;
                }
                int size2 = list.size();
                int i5 = 0;
                while (i5 < size2) {
                    C2993b c2993b5 = (C2993b) list.get(i5);
                    char c7 = c6;
                    float[] fArr2 = c2993b5.f10302a;
                    if (Math.abs(fArr2[0] - c2993b5.m5690a()) >= 1.0E-4f || Math.abs(fArr2[1] - c2993b5.m5691b()) >= 1.0E-4f) {
                        if (c2993b4 != null) {
                            c2443b.add(c2993b4);
                        }
                        if (c2993b2 == null) {
                            c2993b2 = c2993b5;
                            c2993b4 = c2993b2;
                        } else {
                            c2993b4 = c2993b5;
                        }
                    } else if (c2993b4 != null) {
                        float[] fArr3 = c2993b4.f10302a;
                        fArr3[6] = c2993b5.m5690a();
                        fArr3[7] = c2993b5.m5691b();
                    }
                    i5++;
                    c6 = c7;
                }
                c5 = c6;
                f5 = 1.0E-4f;
                if (i4 == size) {
                    c2993b = c2993b2;
                    c2993b2 = c2993b4;
                    break;
                } else {
                    i4++;
                    c6 = c5;
                }
            }
        } else {
            c5 = 3;
            f5 = 1.0E-4f;
            c2993b = null;
        }
        if (c2993b2 != null && c2993b != null) {
            float[] fArr4 = c2993b2.f10302a;
            float f17 = fArr4[0];
            float f18 = fArr4[1];
            float f19 = fArr4[2];
            float f20 = fArr4[c5];
            float f21 = fArr4[c2];
            float f22 = fArr4[c4];
            float[] fArr5 = c2993b.f10302a;
            c2443b.add(AbstractC2362y.m4631b(f17, f18, f19, f20, f21, f22, fArr5[0], fArr5[1]));
        }
        C2443b c2443bM4577f = AbstractC2350m.m4577f(c2443b);
        this.f10319d = c2443bM4577f;
        Object obj = c2443bM4577f.get(c2443bM4577f.mo1846b() - 1);
        int iMo1846b = c2443bM4577f.mo1846b();
        int i6 = 0;
        while (i6 < iMo1846b) {
            C2993b c2993b6 = (C2993b) this.f10319d.get(i6);
            C2993b c2993b7 = (C2993b) obj;
            if (Math.abs(c2993b6.f10302a[0] - c2993b7.m5690a()) > f5 || Math.abs(c2993b6.f10302a[1] - c2993b7.m5691b()) > f5) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i6++;
            obj = c2993b6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2998g)) {
            return false;
        }
        return this.f10316a.equals(((C2998g) obj).f10316a);
    }

    public final int hashCode() {
        return this.f10316a.hashCode();
    }

    public final String toString() {
        return "[RoundedPolygon. Cubics = " + AbstractC2349l.m4551W(this.f10319d, null, null, null, null, 63) + " || Features = " + AbstractC2349l.m4551W(this.f10316a, null, null, null, null, 63) + " || Center = (" + this.f10317b + ", " + this.f10318c + ")]";
    }
}
