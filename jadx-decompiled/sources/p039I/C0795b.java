package p039I;

import java.util.ArrayList;
import p005B.AbstractC0025a;
import p035H.C0685Q;
import p035H.C0713d;
import p035H.C0741q;
import p035H.C0742q0;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0795b {

    /* JADX INFO: renamed from: a */
    public final C0741q f3188a;

    /* JADX INFO: renamed from: b */
    public C0794a f3189b;

    /* JADX INFO: renamed from: c */
    public boolean f3190c;

    /* JADX INFO: renamed from: f */
    public int f3193f;

    /* JADX INFO: renamed from: g */
    public int f3194g;

    /* JADX INFO: renamed from: l */
    public int f3199l;

    /* JADX INFO: renamed from: d */
    public final C0685Q f3191d = new C0685Q();

    /* JADX INFO: renamed from: e */
    public final boolean f3192e = true;

    /* JADX INFO: renamed from: h */
    public final C0742q0 f3195h = new C0742q0(1);

    /* JADX INFO: renamed from: i */
    public int f3196i = -1;

    /* JADX INFO: renamed from: j */
    public int f3197j = -1;

    /* JADX INFO: renamed from: k */
    public int f3198k = -1;

    public C0795b(C0741q c0741q, C0794a c0794a) {
        this.f3188a = c0741q;
        this.f3189b = c0794a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1609a() {
        m1611c();
        C0742q0 c0742q0 = this.f3195h;
        if (c0742q0.f3026i.isEmpty()) {
            this.f3194g++;
        } else {
            ArrayList arrayList = c0742q0.f3026i;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1610b() {
        Throwable th;
        int i4;
        C0795b c0795b = this;
        int i5 = c0795b.f3194g;
        int i6 = 0;
        if (i5 > 0) {
            C0793E c0793e = c0795b.f3189b.f3187e;
            C0789A c0789a = C0789A.f3171c;
            int i7 = c0789a.f3174b;
            c0793e.m1608c0(c0789a);
            AbstractC3457a.m6023R(c0793e, 0, i5);
            int i8 = c0793e.f3185k;
            th = null;
            int i9 = c0789a.f3173a;
            i4 = 1;
            if (i8 != C0793E.m1601V(c0793e, i9) || c0793e.f3186l != C0793E.m1601V(c0793e, i7)) {
                StringBuilder sb = new StringBuilder();
                int i10 = 0;
                while (i10 < i9) {
                    int i11 = i9;
                    if (((1 << i10) & c0793e.f3185k) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c0789a.mo1573b(i10));
                        i6++;
                    }
                    i10++;
                    i9 = i11;
                }
                String string = sb.toString();
                StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                int i12 = 0;
                int i13 = 0;
                while (i13 < i7) {
                    int i14 = i7;
                    if (((1 << i13) & c0793e.f3186l) != 0) {
                        if (i6 > 0) {
                            sbM51m.append(", ");
                        }
                        sbM51m.append(c0789a.mo1574c(i13));
                        i12++;
                    }
                    i13++;
                    i7 = i14;
                }
                String string2 = sbM51m.toString();
                AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c0789a);
                sb2.append(". Not all arguments were provided. Missing ");
                AbstractC0025a.m56r(sb2, i6, " int arguments (", string, ") and ");
                AbstractC0025a.m61w(sb2, i12, " object arguments (", string2, ").");
                throw null;
            }
            c0795b.f3194g = 0;
        } else {
            th = null;
            i4 = 1;
            c0795b = this;
        }
        C0742q0 c0742q0 = c0795b.f3195h;
        ArrayList arrayList = c0742q0.f3026i;
        ArrayList arrayList2 = c0742q0.f3026i;
        if (arrayList.isEmpty()) {
            return;
        }
        C0794a c0794a = c0795b.f3189b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i15 = 0; i15 < size; i15++) {
            objArr[i15] = arrayList2.get(i15);
        }
        c0794a.getClass();
        if (size != 0) {
            C0793E c0793e2 = c0794a.f3187e;
            C0800g c0800g = C0800g.f3205c;
            int i16 = c0800g.f3174b;
            int i17 = c0800g.f3173a;
            c0793e2.m1608c0(c0800g);
            AbstractC3457a.m6024S(c0793e2, 0, objArr);
            if (c0793e2.f3185k != C0793E.m1601V(c0793e2, i17) || c0793e2.f3186l != C0793E.m1601V(c0793e2, i16)) {
                StringBuilder sb3 = new StringBuilder();
                int i18 = 0;
                for (int i19 = 0; i19 < i17; i19++) {
                    if (((i4 << i19) & c0793e2.f3185k) != 0) {
                        if (i18 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(c0800g.mo1573b(i19));
                        i18++;
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
                int i20 = 0;
                int i21 = 0;
                while (i20 < i16) {
                    int i22 = i16;
                    if (((i4 << i20) & c0793e2.f3186l) != 0) {
                        if (i18 > 0) {
                            sbM51m2.append(", ");
                        }
                        sbM51m2.append(c0800g.mo1574c(i20));
                        i21++;
                    }
                    i20++;
                    i16 = i22;
                }
                String string4 = sbM51m2.toString();
                AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(c0800g);
                sb4.append(". Not all arguments were provided. Missing ");
                AbstractC0025a.m56r(sb4, i18, " int arguments (", string3, ") and ");
                AbstractC0025a.m61w(sb4, i21, " object arguments (", string4, ").");
                throw th;
            }
        }
        arrayList2.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m1611c() {
        int i4 = this.f3199l;
        if (i4 > 0) {
            int i5 = this.f3196i;
            if (i5 >= 0) {
                m1610b();
                C0793E c0793e = this.f3189b.f3187e;
                C0813t c0813t = C0813t.f3222c;
                int i6 = c0813t.f3174b;
                c0793e.m1608c0(c0813t);
                AbstractC3457a.m6023R(c0793e, 0, i5);
                AbstractC3457a.m6023R(c0793e, 1, i4);
                int i7 = c0793e.f3185k;
                int i8 = c0813t.f3173a;
                if (i7 != C0793E.m1601V(c0793e, i8) || c0793e.f3186l != C0793E.m1601V(c0793e, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < i8) {
                        int i11 = i8;
                        if (((1 << i10) & c0793e.f3185k) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0813t.mo1573b(i10));
                            i9++;
                        }
                        i10++;
                        i8 = i11;
                    }
                    String string = sb.toString();
                    StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < i6) {
                        int i14 = i6;
                        if (((1 << i13) & c0793e.f3186l) != 0) {
                            if (i9 > 0) {
                                sbM51m.append(", ");
                            }
                            sbM51m.append(c0813t.mo1574c(i13));
                            i12++;
                        }
                        i13++;
                        i6 = i14;
                    }
                    String string2 = sbM51m.toString();
                    AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0813t);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb2, i9, " int arguments (", string, ") and ");
                    AbstractC0025a.m61w(sb2, i12, " object arguments (", string2, ").");
                    throw null;
                }
                this.f3196i = -1;
            } else {
                int i15 = this.f3198k;
                int i16 = this.f3197j;
                m1610b();
                C0793E c0793e2 = this.f3189b.f3187e;
                C0810q c0810q = C0810q.f3219c;
                int i17 = c0810q.f3174b;
                c0793e2.m1608c0(c0810q);
                AbstractC3457a.m6023R(c0793e2, 1, i15);
                AbstractC3457a.m6023R(c0793e2, 0, i16);
                AbstractC3457a.m6023R(c0793e2, 2, i4);
                int i18 = c0793e2.f3185k;
                int i19 = c0810q.f3173a;
                if (i18 != C0793E.m1601V(c0793e2, i19) || c0793e2.f3186l != C0793E.m1601V(c0793e2, i17)) {
                    int i20 = 0;
                    StringBuilder sb3 = new StringBuilder();
                    for (int i21 = 0; i21 < i19; i21++) {
                        if (((1 << i21) & c0793e2.f3185k) != 0) {
                            if (i20 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(c0810q.mo1573b(i21));
                            i20++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbM51m2 = AbstractC0025a.m51m(string3, "StringBuilder().apply(builderAction).toString()");
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i17) {
                        int i24 = i17;
                        if (((1 << i22) & c0793e2.f3186l) != 0) {
                            if (i20 > 0) {
                                sbM51m2.append(", ");
                            }
                            sbM51m2.append(c0810q.mo1574c(i22));
                            i23++;
                        }
                        i22++;
                        i17 = i24;
                    }
                    String string4 = sbM51m2.toString();
                    AbstractC3284h.m5897d(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(c0810q);
                    sb4.append(". Not all arguments were provided. Missing ");
                    AbstractC0025a.m56r(sb4, i20, " int arguments (", string3, ") and ");
                    AbstractC0025a.m61w(sb4, i23, " object arguments (", string4, ").");
                    throw null;
                }
                this.f3197j = -1;
                this.f3198k = -1;
            }
            this.f3199l = 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1612d(boolean z4) {
        C0741q c0741q = this.f3188a;
        int i4 = z4 ? c0741q.f2989F.f2806i : c0741q.f2989F.f2804g;
        int i5 = i4 - this.f3193f;
        if (i5 < 0) {
            C0713d.m1401u("Tried to seek backward");
            throw null;
        }
        if (i5 > 0) {
            C0793E c0793e = this.f3189b.f3187e;
            C0797d c0797d = C0797d.f3202c;
            int i6 = c0797d.f3174b;
            c0793e.m1608c0(c0797d);
            AbstractC3457a.m6023R(c0793e, 0, i5);
            int i7 = c0793e.f3185k;
            int i8 = c0797d.f3173a;
            if (i7 == C0793E.m1601V(c0793e, i8) && c0793e.f3186l == C0793E.m1601V(c0793e, i6)) {
                this.f3193f = i4;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                if (((1 << i10) & c0793e.f3185k) != 0) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0797d.mo1573b(i10));
                    i9++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM51m = AbstractC0025a.m51m(string, "StringBuilder().apply(builderAction).toString()");
            int i11 = 0;
            for (int i12 = 0; i12 < i6; i12++) {
                if (((1 << i12) & c0793e.f3186l) != 0) {
                    if (i9 > 0) {
                        sbM51m.append(", ");
                    }
                    sbM51m.append(c0797d.mo1574c(i12));
                    i11++;
                }
            }
            String string2 = sbM51m.toString();
            AbstractC3284h.m5897d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0797d);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC0025a.m56r(sb2, i9, " int arguments (", string, ") and ");
            AbstractC0025a.m61w(sb2, i11, " object arguments (", string2, ").");
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1613e(int i4, int i5) {
        if (i5 > 0) {
            if (!(i4 >= 0)) {
                C0713d.m1401u("Invalid remove index " + i4);
                throw null;
            }
            if (this.f3196i == i4) {
                this.f3199l += i5;
                return;
            }
            m1611c();
            this.f3196i = i4;
            this.f3199l = i5;
        }
    }
}
