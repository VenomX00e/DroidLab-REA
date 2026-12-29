package p035H;

import android.content.Context;
import android.view.KeyEvent;
import java.io.File;
import p009B3.C0044d;
import p038H3.InterfaceC0774g;
import p041I1.C0834b;
import p041I1.C0841i;
import p044J.C0902d;
import p045J0.C0911g;
import p046J1.InterfaceC0919a;
import p079R.C1305w;
import p087T.AbstractC1363k;
import p101X.C1446b;
import p101X.C1447c;
import p103Y.C1475q;
import p119b1.C1833h;
import p152i3.C2246m;
import p159k1.C2405b;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p176o.AbstractC2586E;
import p176o.C2585D;
import p176o.C2615x;
import p177o0.AbstractC2622E;
import p177o0.AbstractC2623F;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2747L;
import p186q0.AbstractC2760Z;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2743H;
import p186q0.C2744I;
import p186q0.C2746K;
import p186q0.C2780j0;
import p186q0.C2788n0;
import p186q0.InterfaceC2786m0;
import p191r0.C2893B;
import p191r0.C2974r;
import p191r0.C2983v0;
import p191r0.C2987x0;
import p195s.C3016J;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p213w0.C3246g;
import p213w0.C3248i;
import p213w0.C3252m;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3295s;
import p217x.C3313f;
import p217x.C3315h;
import p217x.C3326s;
import p222y.C3359d;
import p222y.C3375t;
import p222y.C3376u;

/* JADX INFO: renamed from: H.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0758y0 extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3089j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3090k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3091l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0758y0(Object obj, int i4, Object obj2) {
        super(0);
        this.f3089j = i4;
        this.f3090k = obj;
        this.f3091l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0381 A[LOOP:5: B:140:0x034c->B:150:0x0381, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [T.k] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v14 */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        AbstractC2623F placementScope;
        C3252m c3252m;
        C2736A c2736a;
        int i4;
        Object c3313f;
        switch (this.f3089j) {
            case 0:
                C2585D c2585d = (C2585D) this.f3090k;
                C0753w c0753w = (C0753w) this.f3091l;
                Object[] objArr = c2585d.f8878b;
                long[] jArr = c2585d.f8877a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j4) < 128) {
                                    c0753w.m1527w(objArr[(i5 << 3) + i7]);
                                }
                                j4 >>= 8;
                            }
                            if (i6 == 8) {
                                if (i5 != length) {
                                    i5++;
                                }
                            }
                        } else if (i5 != length) {
                            i5++;
                        }
                    }
                }
                return C2246m.f7694a;
            case 1:
                ((InterfaceC0919a) ((C0834b) this.f3090k).f3264j).mo1734b((C0841i) this.f3091l);
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((C1446b) this.f3090k).f5083x.mo64h((C1447c) this.f3091l);
                return C2246m.f7694a;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C3295s) this.f3090k).f11164i = ((C1475q) this.f3091l).m2600C0();
                return C2246m.f7694a;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Context context = (Context) this.f3090k;
                ((C2405b) this.f3091l).getClass();
                String strConcat = "FlutterSharedPreferences".concat(".preferences_pb");
                AbstractC3284h.m5898e(strConcat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C0751v c0751v = ((C2736A) this.f3090k).f9309C;
                C3295s c3295s = (C3295s) this.f3091l;
                if ((((AbstractC1363k) c0751v.f3046f).f4905l & 8) != 0) {
                    for (AbstractC1363k abstractC1363k = (C2788n0) c0751v.f3045e; abstractC1363k != null; abstractC1363k = abstractC1363k.f4906m) {
                        if ((abstractC1363k.f4904k & 8) != 0) {
                            ?? M5282f = abstractC1363k;
                            ?? c0902d = 0;
                            while (M5282f != 0) {
                                if (M5282f instanceof InterfaceC2786m0) {
                                    InterfaceC2786m0 interfaceC2786m0 = (InterfaceC2786m0) M5282f;
                                    if (interfaceC2786m0.mo5424b0()) {
                                        C3248i c3248i = new C3248i();
                                        c3295s.f11164i = c3248i;
                                        c3248i.f11033k = true;
                                    }
                                    if (interfaceC2786m0.mo5425c0()) {
                                        ((C3248i) c3295s.f11164i).f11032j = true;
                                    }
                                    interfaceC2786m0.mo136C((C3248i) c3295s.f11164i);
                                } else if ((M5282f.f4904k & 8) != 0 && (M5282f instanceof AbstractC2779j)) {
                                    AbstractC1363k abstractC1363k2 = ((AbstractC2779j) M5282f).f9542w;
                                    int i8 = 0;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                    while (abstractC1363k2 != null) {
                                        if ((abstractC1363k2.f4904k & 8) != 0) {
                                            i8++;
                                            c0902d = c0902d;
                                            if (i8 == 1) {
                                                M5282f = abstractC1363k2;
                                            } else {
                                                if (c0902d == 0) {
                                                    c0902d = new C0902d(new AbstractC1363k[16]);
                                                }
                                                if (M5282f != 0) {
                                                    c0902d.m1675c(M5282f);
                                                    M5282f = 0;
                                                }
                                                c0902d.m1675c(abstractC1363k2);
                                            }
                                        }
                                        abstractC1363k2 = abstractC1363k2.f4907n;
                                        M5282f = M5282f;
                                        c0902d = c0902d;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                M5282f = AbstractC2739D.m5282f(c0902d);
                            }
                        }
                    }
                }
                return C2246m.f7694a;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C2744I c2744i = (C2744I) this.f3090k;
                AbstractC2760Z abstractC2760Z = c2744i.m5321a().f9493u;
                if (abstractC2760Z == null || (placementScope = abstractC2760Z.f9429p) == null) {
                    placementScope = ((C2974r) AbstractC2739D.m5298v(c2744i.f9400a)).getPlacementScope();
                }
                C2743H c2743h = (C2743H) this.f3091l;
                InterfaceC3204c interfaceC3204c = c2743h.f9381H;
                if (interfaceC3204c == null) {
                    AbstractC2760Z abstractC2760ZM5321a = c2744i.m5321a();
                    long j5 = c2743h.f9382I;
                    float f = c2743h.f9383J;
                    placementScope.getClass();
                    AbstractC2623F.m5075a(placementScope, abstractC2760ZM5321a);
                    abstractC2760ZM5321a.mo5085T(C0911g.m1716c(j5, abstractC2760ZM5321a.f8989m), f, null);
                } else {
                    AbstractC2760Z abstractC2760ZM5321a2 = c2744i.m5321a();
                    long j6 = c2743h.f9382I;
                    float f4 = c2743h.f9383J;
                    placementScope.getClass();
                    AbstractC2623F.m5075a(placementScope, abstractC2760ZM5321a2);
                    abstractC2760ZM5321a2.mo5085T(C0911g.m1716c(j6, abstractC2760ZM5321a2.f8989m), f4, interfaceC3204c);
                }
                return C2246m.f7694a;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                InterfaceC3204c interfaceC3204cMo5114d = ((C2780j0) this.f3090k).f9543i.mo5114d();
                if (interfaceC3204cMo5114d != null) {
                    interfaceC3204cMo5114d.mo64h(new C2746K((AbstractC2747L) this.f3091l));
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                ((InterfaceC0774g) this.f3090k).mo1552q(this.f3091l);
                return C2246m.f7694a;
            case 9:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.f3091l));
            case 10:
                C2893B c2893b = (C2893B) this.f3091l;
                C2983v0 c2983v0 = (C2983v0) this.f3090k;
                C3246g c3246g = c2983v0.f10277m;
                C3246g c3246g2 = c2983v0.f10278n;
                Float f5 = c2983v0.f10275k;
                Float f6 = c2983v0.f10276l;
                float fFloatValue = (c3246g == null || f5 == null) ? 0.0f : ((Number) c3246g.f11003a.mo135a()).floatValue() - f5.floatValue();
                float fFloatValue2 = (c3246g2 == null || f6 == null) ? 0.0f : ((Number) c3246g2.f11003a.mo135a()).floatValue() - f6.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iM5550y = c2893b.m5550y(c2983v0.f10273i);
                    C2987x0 c2987x0 = (C2987x0) c2893b.m5545o().m5044e(c2893b.f9906n);
                    if (c2987x0 != null) {
                        try {
                            C1833h c1833h = c2893b.f9907o;
                            if (c1833h != null) {
                                c1833h.f6412a.setBoundsInScreen(c2893b.m5536f(c2987x0));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    c2893b.f9896d.invalidate();
                    C2987x0 c2987x1 = (C2987x0) c2893b.m5545o().m5044e(iM5550y);
                    if (c2987x1 != null && (c3252m = c2987x1.f10286a) != null && (c2736a = c3252m.f11038c) != null) {
                        if (c3246g != null) {
                            c2893b.f9909q.m5047h(iM5550y, c3246g);
                        }
                        if (c3246g2 != null) {
                            c2893b.f9910r.m5047h(iM5550y, c3246g2);
                        }
                        c2893b.m5549u(c2736a);
                    }
                }
                if (c3246g != null) {
                    c2983v0.f10275k = (Float) c3246g.f11003a.mo135a();
                }
                if (c3246g2 != null) {
                    c2983v0.f10276l = (Float) c3246g2.f11003a.mo135a();
                }
                return C2246m.f7694a;
            case 11:
                ((C3295s) this.f3090k).f11164i = AbstractC2739D.m5285i((C3016J) this.f3091l, AbstractC2622E.f8984a);
                return C2246m.f7694a;
            default:
                C3375t c3375t = (C3375t) ((C0669I) this.f3090k).getValue();
                C3359d c3359d = (C3359d) this.f3091l;
                C0044d c0044d = (C0044d) ((C3326s) c3359d.f11290c.f4261f).getValue();
                C1305w c1305w = new C1305w();
                C1305w c1305w2 = c3375t.f11406a;
                int i9 = c0044d.f107i;
                if (i9 < 0) {
                    throw new IllegalStateException("negative nearestRange.first");
                }
                int iMin = Math.min(c0044d.f108j, c1305w2.f4741a - 1);
                if (iMin < i9) {
                    C2615x c2615x = AbstractC2586E.f8882a;
                    AbstractC3284h.m5896c(c2615x, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                    c1305w.f4742b = c2615x;
                    c1305w.f4743c = new Object[0];
                    c1305w.f4741a = 0;
                } else {
                    int i10 = (iMin - i9) + 1;
                    c1305w.f4743c = new Object[i10];
                    c1305w.f4741a = i9;
                    C2615x c2615x2 = new C2615x(i10);
                    C0902d c0902d2 = (C0902d) c1305w2.f4742b;
                    c1305w2.m2344a(i9);
                    c1305w2.m2344a(iMin);
                    if (iMin < i9) {
                        throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i9 + ')').toString());
                    }
                    int iM4916i = AbstractC2517d.m4916i(i9, c0902d2);
                    int i11 = ((C3315h) c0902d2.f3517i[iM4916i]).f11209a;
                    while (i11 <= iMin) {
                        C3315h c3315h = (C3315h) c0902d2.f3517i[iM4916i];
                        InterfaceC3204c interfaceC3204c2 = (InterfaceC3204c) c3315h.f11211c.f5312j;
                        int i12 = c3315h.f11209a;
                        int iMax = Math.max(i9, i12);
                        int iMin2 = Math.min(iMin, (c3315h.f11210b + i12) - 1);
                        if (iMax <= iMin2) {
                            while (true) {
                                if (interfaceC3204c2 == null) {
                                    c3313f = new C3313f(iMax);
                                } else {
                                    c3313f = interfaceC3204c2.mo64h(Integer.valueOf(iMax - i12));
                                    if (c3313f == null) {
                                        c3313f = new C3313f(iMax);
                                    }
                                }
                                c2615x2.m5070f(iMax, c3313f);
                                i4 = iM4916i;
                                ((Object[]) c1305w.f4743c)[iMax - c1305w.f4741a] = c3313f;
                                if (iMax != iMin2) {
                                    iMax++;
                                    iM4916i = i4;
                                }
                            }
                        } else {
                            i4 = iM4916i;
                        }
                        i11 += c3315h.f11210b;
                        iM4916i = i4 + 1;
                    }
                    c1305w.f4742b = c2615x2;
                }
                return new C3376u(c3359d, c3375t, c1305w);
        }
    }
}
