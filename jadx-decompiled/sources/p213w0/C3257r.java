package p213w0;

import java.util.List;
import p035H.C0724h0;
import p058M0.C1053d;
import p068O1.C1142f;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p186q0.C2736A;
import p186q0.EnumC2790o0;
import p186q0.InterfaceC2792p0;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3295s;
import p217x.C3307I;
import p217x.C3320m;
import p217x.C3327t;
import p217x.C3330w;
import p217x.C3332y;
import p222y.AbstractC3348D;
import p222y.C3355K;
import p222y.C3359d;
import p222y.C3366k;
import p222y.C3378w;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: w0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3257r extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11089j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f11090k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3257r(int i4, Object obj) {
        super(1);
        this.f11089j = i4;
        this.f11090k = obj;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        float f;
        Number numberValueOf;
        int i4;
        boolean z4;
        switch (this.f11089j) {
            case 0:
                ((List) obj).add((Float) ((C3332y) this.f11090k).mo135a());
                return true;
            case 1:
                return new C1053d(3, (C3320m) this.f11090k);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C1053d(5, (C3327t) this.f11090k);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                InterfaceC2792p0 interfaceC2792p0 = (InterfaceC2792p0) obj;
                AbstractC3284h.m5896c(interfaceC2792p0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C3330w c3330w = ((C3307I) interfaceC2792p0).f11192v;
                C3295s c3295s = (C3295s) this.f11090k;
                List listM4593v = (List) c3295s.f11164i;
                if (listM4593v != null) {
                    listM4593v.add(c3330w);
                } else {
                    listM4593v = AbstractC2350m.m4593v(c3330w);
                }
                c3295s.f11164i = listM4593v;
                return EnumC2790o0.f9558j;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                float fFloatValue = ((Number) obj).floatValue();
                AbstractC3348D abstractC3348D = (AbstractC3348D) this.f11090k;
                long jM5938g = ((long) abstractC3348D.m5938g()) * ((long) abstractC3348D.m5942k());
                C1142f c1142f = abstractC3348D.f11290c;
                long jM6022Q = AbstractC3457a.m6022Q(((C0724h0) c1142f.f4259d).m1410g() * abstractC3348D.m5942k()) + jM5938g;
                float f4 = abstractC3348D.f11295h + fFloatValue;
                long jM6022Q2 = AbstractC3457a.m6022Q(f4);
                abstractC3348D.f11295h = f4 - jM6022Q2;
                if (Math.abs(fFloatValue) >= 1.0E-4f) {
                    long j4 = jM6022Q + jM6022Q2;
                    long jM6060q = AbstractC3457a.m6060q(j4, abstractC3348D.f11294g, abstractC3348D.f11293f);
                    boolean z5 = j4 != jM6060q;
                    long j5 = jM6060q - jM6022Q;
                    float f5 = j5;
                    abstractC3348D.f11296i = f5;
                    if (Math.abs(j5) != 0) {
                        abstractC3348D.f11286E.setValue(Boolean.valueOf(f5 > 0.0f));
                        abstractC3348D.f11287F.setValue(Boolean.valueOf(f5 < 0.0f));
                    }
                    C3378w c3378w = (C3378w) abstractC3348D.f11302o.getValue();
                    int i5 = (int) j5;
                    int i6 = -i5;
                    int i7 = c3378w.f11424g;
                    int i8 = c3378w.f11423f;
                    ?? r15 = c3378w.f11418a;
                    int i9 = c3378w.f11419b + c3378w.f11420c;
                    if (c3378w.f11431n || r15.isEmpty() || c3378w.f11425h == null || (i4 = c3378w.f11428k - i6) < 0 || i4 >= i9) {
                        f = fFloatValue;
                    } else {
                        float f6 = i9 != 0 ? i6 / i9 : 0.0f;
                        float f7 = c3378w.f11427j - f6;
                        f = fFloatValue;
                        if (c3378w.f11426i != null && f7 < 0.5f && f7 > -0.5f) {
                            C3366k c3366k = (C3366k) AbstractC2349l.m4547S(r15);
                            C3366k c3366k2 = (C3366k) AbstractC2349l.m4552X(r15);
                            if (i6 >= 0 ? Math.min(i8 - c3366k.f11378l, i7 - c3366k2.f11378l) > i6 : Math.min((c3366k.f11378l + i9) - i8, (c3366k2.f11378l + i9) - i7) > (-i6)) {
                                c3378w.f11427j -= f6;
                                c3378w.f11428k -= i6;
                                int size = r15.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    ((C3366k) r15.get(i10)).m5948a(i6);
                                }
                                List list = c3378w.f11432o;
                                int size2 = list.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    ((C3366k) list.get(i11)).m5948a(i6);
                                }
                                List list2 = c3378w.f11433p;
                                int size3 = list2.size();
                                for (int i12 = 0; i12 < size3; i12++) {
                                    ((C3366k) list2.get(i12)).m5948a(i6);
                                }
                                if (c3378w.f11429l || i6 <= 0) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                    c3378w.f11429l = true;
                                }
                                abstractC3348D.m5934c(c3378w, z4);
                                abstractC3348D.f11282A.setValue(C2246m.f7694a);
                            }
                        }
                        if (z5) {
                            numberValueOf = Long.valueOf(j5);
                        } else {
                            numberValueOf = Float.valueOf(f);
                        }
                        fFloatValue = numberValueOf.floatValue();
                    }
                    AbstractC3348D abstractC3348D2 = (AbstractC3348D) c1142f.f4257b;
                    C0724h0 c0724h0 = (C0724h0) c1142f.f4259d;
                    c0724h0.m1411h(c0724h0.m1410g() + (abstractC3348D2.m5942k() == 0 ? 0.0f : i5 / abstractC3348D2.m5942k()));
                    C2736A c2736a = (C2736A) abstractC3348D.f11310w.getValue();
                    if (c2736a != null) {
                        c2736a.m5251k();
                    }
                    if (z5) {
                        numberValueOf = Long.valueOf(j5);
                    } else {
                        numberValueOf = Float.valueOf(f);
                    }
                    fFloatValue = numberValueOf.floatValue();
                }
                return Float.valueOf(fFloatValue);
            default:
                float fFloatValue2 = ((Number) obj).floatValue();
                C3359d c3359d = ((C3355K) this.f11090k).f11330j;
                c3359d.f11305r.m1413h(c3359d.m5935d(c3359d.m5938g() + AbstractC3457a.m6021P(c3359d.m5942k() != 0 ? fFloatValue2 / c3359d.m5942k() : 0.0f)));
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3257r(C3355K c3355k, InterfaceC3084P interfaceC3084P) {
        super(1);
        this.f11089j = 5;
        this.f11090k = c3355k;
    }
}
