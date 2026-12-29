package p185q;

import androidx.compose.animation.AbstractC1648a;
import androidx.compose.p116ui.layout.AbstractC1665a;
import p011C0.C0058e;
import p035H.C0654A0;
import p035H.C0702Z;
import p035H.C0732l0;
import p035H.C0733m;
import p035H.C0741q;
import p071P.AbstractC1197g;
import p071P.C1192b;
import p079R.C1301s;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p190r.C2861g0;
import p190r.InterfaceC2849a0;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2716g extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2861g0 f9238j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9239k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3204c f9240l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2724o f9241m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C1301s f9242n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C1192b f9243o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2716g(C2861g0 c2861g0, Object obj, InterfaceC3204c interfaceC3204c, C2724o c2724o, C1301s c1301s, C1192b c1192b) {
        super(2);
        this.f9238j = c2861g0;
        this.f9239k = obj;
        this.f9240l = interfaceC3204c;
        this.f9241m = c2724o;
        this.f9242n = c1301s;
        this.f9243o = c1192b;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0741q c0741q = (C0741q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Object objM1438J = c0741q.m1438J();
            InterfaceC3204c interfaceC3204c = this.f9240l;
            C2724o c2724o = this.f9241m;
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = (C2731v) interfaceC3204c.mo64h(c2724o);
                c0741q.m1457b0(objM1438J);
            }
            C2731v c2731v = (C2731v) objM1438J;
            C2861g0 c2861g0 = this.f9238j;
            InterfaceC2849a0 interfaceC2849a0M5495e = c2861g0.m5495e();
            C0732l0 c0732l0 = c2861g0.f9784d;
            Object objMo5221c = interfaceC2849a0M5495e.mo5221c();
            Object obj3 = this.f9239k;
            boolean zM1466h = c0741q.m1466h(AbstractC3284h.m5894a(objMo5221c, obj3));
            Object objM1438J2 = c0741q.m1438J();
            if (zM1466h || objM1438J2 == c0702z) {
                objM1438J2 = AbstractC3284h.m5894a(c2861g0.m5495e().mo5221c(), obj3) ? C2696H.f9182b : ((C2731v) interfaceC3204c.mo64h(c2724o)).f9287b;
                c0741q.m1457b0(objM1438J2);
            }
            C2696H c2696h = (C2696H) objM1438J2;
            Object objM1438J3 = c0741q.m1438J();
            if (objM1438J3 == c0702z) {
                objM1438J3 = new C2722m(AbstractC3284h.m5894a(obj3, c0732l0.getValue()));
                c0741q.m1457b0(objM1438J3);
            }
            C2722m c2722m = (C2722m) objM1438J3;
            C2695G c2695g = c2731v.f9286a;
            boolean zM1467i = c0741q.m1467i(c2731v);
            Object objM1438J4 = c0741q.m1438J();
            if (zM1467i || objM1438J4 == c0702z) {
                objM1438J4 = new C2714e(0, c2731v);
                c0741q.m1457b0(objM1438J4);
            }
            InterfaceC1364l interfaceC1364lM3302a = AbstractC1665a.m3302a((InterfaceC3207f) objM1438J4);
            c2722m.f9258a.setValue(Boolean.valueOf(AbstractC3284h.m5894a(obj3, c0732l0.getValue())));
            InterfaceC1364l interfaceC1364lMo2415d = interfaceC1364lM3302a.mo2415d(c2722m);
            boolean zM1467i2 = c0741q.m1467i(obj3);
            Object objM1438J5 = c0741q.m1438J();
            if (zM1467i2 || objM1438J5 == c0702z) {
                objM1438J5 = new C0058e(13, obj3);
                c0741q.m1457b0(objM1438J5);
            }
            InterfaceC3204c interfaceC3204c2 = (InterfaceC3204c) objM1438J5;
            boolean zM1465g = c0741q.m1465g(c2696h);
            Object objM1438J6 = c0741q.m1438J();
            if (zM1465g || objM1438J6 == c0702z) {
                objM1438J6 = new C0654A0(6, c2696h);
                c0741q.m1457b0(objM1438J6);
            }
            AbstractC1648a.m3270a(c2861g0, interfaceC3204c2, interfaceC1364lMo2415d, c2695g, c2696h, (InterfaceC3206e) objM1438J6, AbstractC1197g.m2143b(-616195562, new C2715f(this.f9242n, obj3, c2724o, this.f9243o), c0741q), c0741q, 12582912);
        }
        return C2246m.f7694a;
    }
}
