package p191r0;

import android.view.View;
import com.lightsourcelabs.droidlab.R;
import java.util.Set;
import p035H.C0674K0;
import p035H.C0678M0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p071P.AbstractC1197g;
import p083S.AbstractC1318b;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p221x3.InterfaceC3340a;
import p221x3.InterfaceC3344e;

/* JADX INFO: renamed from: r0.U0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2931U0 extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10041j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2933V0 f10042k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3206e f10043l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2931U0(C2933V0 c2933v0, InterfaceC3206e interfaceC3206e, int i4) {
        super(2);
        this.f10041j = i4;
        this.f10042k = c2933v0;
        this.f10043l = interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f10041j) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    AbstractC2915M.m5579a(this.f10042k.f10044i, this.f10043l, c0741q, 0);
                }
                break;
            default:
                C0741q c0741q2 = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q2.m1429A()) {
                    c0741q2.m1442O();
                } else {
                    C2933V0 c2933v0 = this.f10042k;
                    C2974r c2974r = c2933v0.f10044i;
                    Object tag = c2974r.getTag(R.id.inspection_slot_table_set);
                    Set set = (!(tag instanceof Set) || ((tag instanceof InterfaceC3340a) && !(tag instanceof InterfaceC3344e))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = c2974r.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof InterfaceC3340a) && !(tag2 instanceof InterfaceC3344e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c0741q2.f3002c);
                        c0741q2.f3015p = true;
                        c0741q2.f2985B = true;
                        c0741q2.f3002c.m1310c();
                        c0741q2.f2990G.m1310c();
                        C0678M0 c0678m0 = c0741q2.f2991H;
                        C0674K0 c0674k0 = c0678m0.f2826a;
                        c0678m0.f2830e = c0674k0.f2820q;
                        c0678m0.f2831f = c0674k0.f2821r;
                    }
                    boolean zM1467i = c0741q2.m1467i(c2933v0);
                    Object objM1438J = c0741q2.m1438J();
                    C0702Z c0702z = C0733m.f2959a;
                    if (zM1467i || objM1438J == c0702z) {
                        objM1438J = new C2927S0(c2933v0, null);
                        c0741q2.m1457b0(objM1438J);
                    }
                    C0713d.m1384d(c0741q2, c2974r, (InterfaceC3206e) objM1438J);
                    boolean zM1467i2 = c0741q2.m1467i(c2933v0);
                    Object objM1438J2 = c0741q2.m1438J();
                    if (zM1467i2 || objM1438J2 == c0702z) {
                        objM1438J2 = new C2929T0(c2933v0, null);
                        c0741q2.m1457b0(objM1438J2);
                    }
                    C0713d.m1384d(c0741q2, c2974r, (InterfaceC3206e) objM1438J2);
                    C0713d.m1381a(AbstractC1318b.f4779a.mo1258a(set), AbstractC1197g.m2143b(-1193460702, new C2931U0(c2933v0, this.f10043l, 0), c0741q2), c0741q2, 56);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
