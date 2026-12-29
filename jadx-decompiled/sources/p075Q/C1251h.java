package p075Q;

import android.view.DragEvent;
import androidx.compose.p116ui.focus.C1660a;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import p002A1.C0017c;
import p003A2.C0020c;
import p029F3.InterfaceC0574W;
import p035H.C0732l0;
import p035H.InterfaceC0706a1;
import p045J0.C0911g;
import p079R.C1301s;
import p097W.C1427d;
import p103Y.C1475q;
import p107Z.C1506c;
import p110Z2.C1522a;
import p112a0.C1549H;
import p112a0.C1555N;
import p152i3.C2246m;
import p159k1.C2412i;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p183p2.AbstractC2686a;
import p185q.C2696H;
import p185q.C2709V;
import p185q.C2724o;
import p185q.EnumC2732w;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2747L;
import p186q0.EnumC2790o0;
import p186q0.InterfaceC2792p0;
import p190r.AbstractC2854d;
import p190r.C2852c;
import p190r.C2868k;
import p190r.C2872m;
import p191r0.C2974r;
import p191r0.ViewOnDragListenerC2951f0;
import p199t.C3111i0;
import p199t.C3114k;
import p199t.C3115k0;
import p199t.C3121n0;
import p211v3.InterfaceC3204c;
import p212w.C3235v;
import p212w.C3236w;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3295s;

/* JADX INFO: renamed from: Q.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1251h extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4580j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f4581k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f4582l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f4583m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1251h(C1475q c1475q, C1660a c1660a, InterfaceC3204c interfaceC3204c) {
        super(1);
        this.f4580j = 2;
        this.f4581k = c1475q;
        this.f4582l = c1660a;
        this.f4583m = (AbstractC3285i) interfaceC3204c;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r10v32, types: [v3.a, w3.i] */
    /* JADX WARN: Type inference failed for: r10v43, types: [v3.a, w3.i] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        boolean zBooleanValue;
        switch (this.f4580j) {
            case 0:
                C1249f c1249f = (C1249f) this.f4583m;
                C1252i c1252i = (C1252i) this.f4581k;
                LinkedHashMap linkedHashMap = c1252i.f4586b;
                Object obj2 = this.f4582l;
                if (!linkedHashMap.containsKey(obj2)) {
                    c1252i.f4585a.remove(obj2);
                    linkedHashMap.put(obj2, c1249f);
                    return new C1250g(c1249f, c1252i, obj2);
                }
                throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
            case 1:
                InterfaceC2792p0 interfaceC2792p0 = (InterfaceC2792p0) obj;
                C1427d c1427d = (C1427d) interfaceC2792p0;
                if (((ViewOnDragListenerC2951f0) ((C2974r) AbstractC2739D.m5297u((C1427d) this.f4582l)).getDragAndDropManager()).f10105b.contains(c1427d)) {
                    DragEvent dragEvent = (DragEvent) ((C0020c) this.f4583m).f43j;
                    if (AbstractC2686a.m5195g(c1427d, AbstractC2686a.m5193e(dragEvent.getX(), dragEvent.getY()))) {
                        ((C3295s) this.f4581k).f11164i = interfaceC2792p0;
                        return EnumC2790o0.f9559k;
                    }
                }
                return EnumC2790o0.f9557i;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1475q c1475q = (C1475q) obj;
                if (AbstractC3284h.m5894a(c1475q, (C1475q) this.f4581k)) {
                    zBooleanValue = false;
                } else {
                    if (AbstractC3284h.m5894a(c1475q, ((C1660a) this.f4582l).f5815d)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((AbstractC3285i) this.f4583m).mo64h(c1475q)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C1250g((C1301s) this.f4581k, this.f4582l, (C2724o) this.f4583m);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C1549H c1549h = (C1549H) obj;
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) this.f4582l;
                InterfaceC0706a1 interfaceC0706a2 = (InterfaceC0706a1) this.f4581k;
                c1549h.m2858b(interfaceC0706a2 != null ? ((Number) interfaceC0706a2.getValue()).floatValue() : 1.0f);
                c1549h.m2861f(interfaceC0706a1 != null ? ((Number) interfaceC0706a1.getValue()).floatValue() : 1.0f);
                c1549h.m2862h(interfaceC0706a1 != null ? ((Number) interfaceC0706a1.getValue()).floatValue() : 1.0f);
                InterfaceC0706a1 interfaceC0706a3 = (InterfaceC0706a1) this.f4583m;
                c1549h.m2863i(interfaceC0706a3 != null ? ((C1555N) interfaceC0706a3.getValue()).f5374a : C1555N.f5372b);
                return C2246m.f7694a;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C2696H c2696h = (C2696H) this.f4583m;
                int iOrdinal = ((EnumC2732w) obj).ordinal();
                C1555N c1555n = null;
                if (iOrdinal == 0) {
                    C2709V c2709v = c2696h.f9184a;
                } else if (iOrdinal == 1) {
                    c1555n = (C1555N) this.f4581k;
                } else {
                    if (iOrdinal != 2) {
                        throw new C0017c();
                    }
                    C2709V c2709v2 = c2696h.f9184a;
                }
                return new C1555N(c1555n != null ? c1555n.f5374a : C1555N.f5372b);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C2868k c2868k = (C2868k) obj;
                C2852c c2852c = (C2852c) this.f4581k;
                AbstractC2854d.m5488o(c2868k, c2852c.f9733c);
                C0732l0 c0732l0 = c2868k.f9821e;
                Object objM5467a = C2852c.m5467a(c2852c, c0732l0.getValue());
                if (!AbstractC3284h.m5894a(objM5467a, c0732l0.getValue())) {
                    c2852c.f9733c.f9832j.setValue(objM5467a);
                    ((C2872m) this.f4582l).f9832j.setValue(objM5467a);
                    c2868k.f9825i.setValue(Boolean.FALSE);
                    c2868k.f9820d.mo135a();
                    ((C3291o) this.f4583m).f11160i = true;
                }
                return C2246m.f7694a;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                float fFloatValue = ((Number) obj).floatValue();
                C3114k c3114k = (C3114k) this.f4581k;
                float f = c3114k.f10689w ? 1.0f : -1.0f;
                C3121n0 c3121n0 = c3114k.f10688v;
                C3115k0 c3115k0 = (C3115k0) this.f4583m;
                long jM5767d = c3121n0.m5767d(c3121n0.m5769f(f * fFloatValue));
                C3121n0 c3121n1 = c3115k0.f10693a;
                float fM2722d = C1506c.m2722d(c3121n0.m5767d(C3121n0.m5764a(c3121n1, c3121n1.f10722g, jM5767d, 1))) * f;
                if (Math.abs(fM2722d) < Math.abs(fFloatValue)) {
                    InterfaceC0574W interfaceC0574W = (InterfaceC0574W) this.f4582l;
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fM2722d + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    interfaceC0574W.mo1112a(cancellationException);
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C2868k c2868k2 = (C2868k) obj;
                float fFloatValue2 = ((Number) c2868k2.f9821e.getValue()).floatValue();
                C3292p c3292p = (C3292p) this.f4581k;
                float f4 = fFloatValue2 - c3292p.f11161i;
                float fMo5751a = ((C3111i0) this.f4582l).mo5751a(f4);
                c3292p.f11161i = ((Number) c2868k2.f9821e.getValue()).floatValue();
                ((C3292p) this.f4583m).f11161i = ((Number) c2868k2.f9817a.f9830b.mo64h(c2868k2.f9822f)).floatValue();
                if (Math.abs(f4 - fMo5751a) > 0.5f) {
                    c2868k2.f9825i.setValue(Boolean.FALSE);
                    c2868k2.f9820d.mo135a();
                }
                return C2246m.f7694a;
            case 9:
                AbstractC2624G abstractC2624G = (AbstractC2624G) this.f4583m;
                AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
                C3235v c3235v = (C3235v) this.f4581k;
                long j4 = ((C0911g) c3235v.f10981v.mo64h((AbstractC2747L) this.f4582l)).f3539a;
                if (c3235v.f10982w) {
                    AbstractC2623F.m5079g(abstractC2623F, abstractC2624G, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                } else {
                    AbstractC2623F.m5080h(abstractC2623F, abstractC2624G, (int) (j4 >> 32), (int) (j4 & 4294967295L), null, 12);
                }
                return C2246m.f7694a;
            default:
                AbstractC2624G abstractC2624G2 = (AbstractC2624G) this.f4582l;
                AbstractC2623F abstractC2623F2 = (AbstractC2623F) obj;
                AbstractC2747L abstractC2747L = (AbstractC2747L) this.f4583m;
                C3236w c3236w = (C3236w) this.f4581k;
                if (c3236w.f10987z) {
                    AbstractC2623F.m5078f(abstractC2623F2, abstractC2624G2, abstractC2747L.mo1702K(c3236w.f10983v), abstractC2747L.mo1702K(c3236w.f10984w));
                } else {
                    AbstractC2623F.m5076d(abstractC2623F2, abstractC2624G2, abstractC2747L.mo1702K(c3236w.f10983v), abstractC2747L.mo1702K(c3236w.f10984w));
                }
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1251h(Object obj, Object obj2, Object obj3, int i4) {
        super(1);
        this.f4580j = i4;
        this.f4581k = obj;
        this.f4582l = obj2;
        this.f4583m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1251h(C3292p c3292p, C3111i0 c3111i0, C3292p c3292p2, C1522a c1522a) {
        super(1);
        this.f4580j = 8;
        this.f4581k = c3292p;
        this.f4582l = c3111i0;
        this.f4583m = c3292p2;
    }
}
