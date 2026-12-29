package androidx.compose.foundation.gestures;

import p087T.InterfaceC1364l;
import p107Z.C1506c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p195s.EnumC3025T;
import p195s.InterfaceC3035b0;
import p199t.C3086S;
import p199t.C3087T;
import p199t.C3088U;
import p199t.C3089V;
import p199t.C3090W;
import p199t.C3121n0;
import p207v.C3182g;
import p216w3.C3292p;
import p222y.C3355K;
import p222y.C3359d;
import p222y.C3369n;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1653a {

    /* JADX INFO: renamed from: a */
    public static final C3087T f5769a = new C3087T();

    /* JADX INFO: renamed from: b */
    public static final C3086S f5770b = new C3086S();

    /* JADX INFO: renamed from: c */
    public static final C3088U f5771c = new C3088U();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3277a(C3121n0 c3121n0, long j4, AbstractC2666c abstractC2666c) {
        C3089V c3089v;
        C3292p c3292p;
        C3121n0 c3121n1;
        if (abstractC2666c instanceof C3089V) {
            c3089v = (C3089V) abstractC2666c;
            int i4 = c3089v.f10591o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3089v.f10591o = i4 - Integer.MIN_VALUE;
            } else {
                c3089v = new C3089V(abstractC2666c);
            }
        } else {
            c3089v = new C3089V(abstractC2666c);
        }
        Object obj = c3089v.f10590n;
        int i5 = c3089v.f10591o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            c3292p = new C3292p();
            C3090W c3090w = new C3090W(c3121n0, j4, c3292p, null);
            c3089v.f10588l = c3121n0;
            c3089v.f10589m = c3292p;
            c3089v.f10591o = 1;
            Object objM5768e = c3121n0.m5768e(EnumC3025T.f10377i, c3090w, c3089v);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5768e == enumC2577a) {
                return enumC2577a;
            }
            c3121n1 = c3121n0;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C3292p c3292p2 = c3089v.f10589m;
            C3121n0 c3121n2 = c3089v.f10588l;
            AbstractC3457a.m6026U(obj);
            c3292p = c3292p2;
            c3121n1 = c3121n2;
        }
        return new C1506c(c3121n1.m5769f(c3292p.f11161i));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1364l m3278b(InterfaceC1364l interfaceC1364l, C3359d c3359d, InterfaceC3035b0 interfaceC3035b0, boolean z4, boolean z5, C3355K c3355k, C3182g c3182g, C3369n c3369n) {
        return interfaceC1364l.mo2415d(new ScrollableElement(interfaceC3035b0, c3369n, c3355k, c3182g, c3359d, z4, z5));
    }
}
