package p048J3;

import java.io.Serializable;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0574W;
import p029F3.InterfaceC0620v;
import p035H.C0700Y;
import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p186q0.AbstractC2739D;
import p195s.C3059z;
import p207v.C3177b;
import p207v.C3178c;
import p207v.C3179d;
import p207v.C3180e;
import p207v.C3183h;
import p207v.C3184i;
import p207v.C3185j;
import p207v.InterfaceC3181f;
import p216w3.C3293q;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: J3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0950m implements InterfaceC0880h {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3684i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Serializable f3685j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3686k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3687l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3688m;

    public /* synthetic */ C0950m(Serializable serializable, Object obj, Object obj2, Object obj3, int i4) {
        this.f3684i = i4;
        this.f3685j = serializable;
        this.f3686k = obj;
        this.f3687l = obj2;
        this.f3688m = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        C0949l c0949l;
        C0950m c0950m;
        switch (this.f3684i) {
            case 0:
                if (interfaceC2542c instanceof C0949l) {
                    c0949l = (C0949l) interfaceC2542c;
                    int i4 = c0949l.f3683p;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0949l.f3683p = i4 - Integer.MIN_VALUE;
                    } else {
                        c0949l = new C0949l(this, interfaceC2542c);
                    }
                } else {
                    c0949l = new C0949l(this, interfaceC2542c);
                }
                Object obj2 = c0949l.f3681n;
                int i5 = c0949l.f3683p;
                if (i5 == 0) {
                    AbstractC3457a.m6026U(obj2);
                    InterfaceC0574W interfaceC0574W = (InterfaceC0574W) ((C3295s) this.f3685j).f11164i;
                    if (interfaceC0574W != null) {
                        interfaceC0574W.mo1112a(new C0700Y(1, "Child of the scoped flow was cancelled"));
                        c0949l.f3679l = this;
                        c0949l.f3680m = obj;
                        c0949l.f3683p = 1;
                        Object objMo1118w = interfaceC0574W.mo1118w(c0949l);
                        EnumC2577a enumC2577a = EnumC2577a.f8847i;
                        if (objMo1118w == enumC2577a) {
                            return enumC2577a;
                        }
                    }
                    c0950m = this;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c0949l.f3680m;
                    c0950m = c0949l.f3679l;
                    AbstractC3457a.m6026U(obj2);
                }
                ((C3295s) c0950m.f3685j).f11164i = AbstractC0624y.m1215r((InterfaceC0620v) c0950m.f3686k, null, new C0948k((C0952o) c0950m.f3687l, (InterfaceC0880h) c0950m.f3688m, obj, null), 1);
                return C2246m.f7694a;
            default:
                InterfaceC3181f interfaceC3181f = (InterfaceC3181f) obj;
                C3293q c3293q = (C3293q) this.f3687l;
                C3293q c3293q2 = (C3293q) this.f3686k;
                C3293q c3293q3 = (C3293q) this.f3685j;
                boolean z4 = true;
                if (interfaceC3181f instanceof C3184i) {
                    c3293q3.f11162i++;
                } else if ((interfaceC3181f instanceof C3185j) || (interfaceC3181f instanceof C3183h)) {
                    c3293q3.f11162i--;
                } else if (interfaceC3181f instanceof C3179d) {
                    c3293q2.f11162i++;
                } else if (interfaceC3181f instanceof C3180e) {
                    c3293q2.f11162i--;
                } else if (interfaceC3181f instanceof C3177b) {
                    c3293q.f11162i++;
                } else if (interfaceC3181f instanceof C3178c) {
                    c3293q.f11162i--;
                }
                int i6 = c3293q3.f11162i;
                boolean z5 = false;
                boolean z6 = i6 > 0;
                boolean z7 = c3293q2.f11162i > 0;
                boolean z8 = c3293q.f11162i > 0;
                C3059z c3059z = (C3059z) this.f3688m;
                if (c3059z.f10506w != z6) {
                    c3059z.f10506w = z6;
                    z5 = true;
                }
                if (c3059z.f10507x != z7) {
                    c3059z.f10507x = z7;
                    z5 = true;
                }
                if (c3059z.f10508y != z8) {
                    c3059z.f10508y = z8;
                } else {
                    z4 = z5;
                }
                if (z4) {
                    AbstractC2739D.m5289m(c3059z);
                }
                return C2246m.f7694a;
        }
    }
}
