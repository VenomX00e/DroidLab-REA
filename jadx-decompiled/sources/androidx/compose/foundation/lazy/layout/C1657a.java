package androidx.compose.foundation.lazy.layout;

import android.view.View;
import java.util.Arrays;
import p010C.C0051g;
import p035H.C0671J;
import p035H.C0702Z;
import p035H.C0733m;
import p035H.C0741q;
import p035H.InterfaceC0717e0;
import p058M0.C1062m;
import p075Q.InterfaceC1246c;
import p087T.InterfaceC1364l;
import p110Z2.C1522a;
import p152i3.C2246m;
import p177o0.AbstractC2639e;
import p177o0.C2631N;
import p190r.C2828F;
import p191r0.AbstractC2915M;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3285i;
import p217x.AbstractC3306H;
import p217x.AbstractC3331x;
import p217x.C3321n;
import p217x.C3330w;
import p217x.RunnableC3309b;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1657a extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3330w f5795j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f5796k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3206e f5797l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC0717e0 f5798m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1657a(C3330w c3330w, InterfaceC1364l interfaceC1364l, InterfaceC3206e interfaceC3206e, InterfaceC0717e0 interfaceC0717e0) {
        super(3);
        this.f5795j = c3330w;
        this.f5796k = interfaceC1364l;
        this.f5797l = interfaceC3206e;
        this.f5798m = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        InterfaceC1364l interfaceC1364lMo2415d;
        InterfaceC1246c interfaceC1246c = (InterfaceC1246c) obj;
        C0741q c0741q = (C0741q) obj2;
        ((Number) obj3).intValue();
        Object objM1438J = c0741q.m1438J();
        C0702Z c0702z = C0733m.f2959a;
        if (objM1438J == c0702z) {
            objM1438J = new C3321n(interfaceC1246c, new C0051g(28, this.f5798m));
            c0741q.m1457b0(objM1438J);
        }
        C3321n c3321n = (C3321n) objM1438J;
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == c0702z) {
            objM1438J2 = new C2631N(new C1522a(c3321n));
            c0741q.m1457b0(objM1438J2);
        }
        C2631N c2631n = (C2631N) objM1438J2;
        C3330w c3330w = this.f5795j;
        if (c3330w != null) {
            c0741q.m1446S(205264983);
            c0741q.m1446S(6622915);
            Object obj4 = AbstractC3306H.f11191a;
            if (obj4 != null) {
                c0741q.m1446S(1213893039);
                c0741q.m1476r(false);
            } else {
                c0741q.m1446S(1213931944);
                View view = (View) c0741q.m1470l(AbstractC2915M.f9994f);
                boolean zM1465g = c0741q.m1465g(view);
                Object objM1438J3 = c0741q.m1438J();
                if (zM1465g || objM1438J3 == c0702z) {
                    objM1438J3 = new RunnableC3309b(view);
                    c0741q.m1457b0(objM1438J3);
                }
                obj4 = (RunnableC3309b) objM1438J3;
                c0741q.m1476r(false);
            }
            Object obj5 = obj4;
            c0741q.m1476r(false);
            Object[] objArr = {c3330w, c3321n, c2631n, obj5};
            boolean zM1465g2 = c0741q.m1465g(c3330w) | c0741q.m1467i(c3321n) | c0741q.m1467i(c2631n) | c0741q.m1467i(obj5);
            Object objM1438J4 = c0741q.m1438J();
            if (zM1465g2 || objM1438J4 == c0702z) {
                C2828F c2828f = new C2828F(c3330w, c3321n, c2631n, obj5, 1);
                c0741q.m1457b0(c2828f);
                objM1438J4 = c2828f;
            }
            InterfaceC3204c interfaceC3204c = (InterfaceC3204c) objM1438J4;
            boolean zM1465g3 = false;
            for (Object obj6 : Arrays.copyOf(objArr, 4)) {
                zM1465g3 |= c0741q.m1465g(obj6);
            }
            Object objM1438J5 = c0741q.m1438J();
            if (zM1465g3 || objM1438J5 == c0702z) {
                c0741q.m1457b0(new C0671J(interfaceC3204c));
            }
            c0741q.m1476r(false);
        } else {
            c0741q.m1446S(205858881);
            c0741q.m1476r(false);
        }
        int i4 = AbstractC3331x.f11257a;
        InterfaceC1364l interfaceC1364l = this.f5796k;
        if (c3330w != null && (interfaceC1364lMo2415d = interfaceC1364l.mo2415d(new TraversablePrefetchStateModifierElement(c3330w))) != null) {
            interfaceC1364l = interfaceC1364lMo2415d;
        }
        boolean zM1465g4 = c0741q.m1465g(c3321n);
        InterfaceC3206e interfaceC3206e = this.f5797l;
        boolean zM1465g5 = zM1465g4 | c0741q.m1465g(interfaceC3206e);
        Object objM1438J6 = c0741q.m1438J();
        if (zM1465g5 || objM1438J6 == c0702z) {
            objM1438J6 = new C1062m(c3321n, 7, interfaceC3206e);
            c0741q.m1457b0(objM1438J6);
        }
        AbstractC2639e.m5098c(c2631n, interfaceC1364l, (InterfaceC3206e) objM1438J6, c0741q, 8);
        return C2246m.f7694a;
    }
}
