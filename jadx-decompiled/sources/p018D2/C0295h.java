package p018D2;

import android.view.ViewGroup;
import android.view.WindowManager;
import p013C2.C0129p;
import p024E3.AbstractC0437g;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0295h implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1205i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1206j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f1207k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1208l;

    public /* synthetic */ C0295h(Object obj, Object obj2, Object obj3, int i4) {
        this.f1205i = i4;
        this.f1206j = obj;
        this.f1207k = obj2;
        this.f1208l = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bb  */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f1205i) {
            case 0:
                C0285f c0285f = (C0285f) this.f1206j;
                C0129p c0129p = ((C0340q) this.f1207k).f1651b;
                C0335p c0335p = (C0335p) this.f1208l;
                String str = c0285f.f1143a;
                String str2 = c0285f.f1144b;
                int iHashCode = str.hashCode();
                if (iHashCode != 96801) {
                    if (iHashCode != 96634189) {
                        if (iHashCode != 951526432 || !str.equals("contact")) {
                            c0129p.mo63f(str2, c0285f.f1146d);
                        } else if (AbstractC0437g.m1019r0(str2)) {
                            c0335p.m727s();
                        } else {
                            c0129p.mo63f("CALL_CONTACT", str2);
                        }
                    } else if (str.equals("empty")) {
                        c0335p.m727s();
                    } else {
                        c0129p.mo63f(str2, c0285f.f1146d);
                    }
                } else if (!str.equals("app")) {
                    c0129p.mo63f(str2, c0285f.f1146d);
                } else if (AbstractC0437g.m1019r0(str2)) {
                    c0335p.m727s();
                } else {
                    c0129p.mo63f("LAUNCH_APP", str2);
                }
                return C2246m.f7694a;
            case 1:
                C0214O0 c0214o0 = (C0214O0) this.f1206j;
                C3293q c3293q = (C3293q) this.f1207k;
                C3293q c3293q2 = (C3293q) this.f1208l;
                C0210N0 c0210n0 = c0214o0.f745l;
                ViewGroup.LayoutParams layoutParams = c0210n0 != null ? c0210n0.getLayoutParams() : null;
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    int i4 = layoutParams2.x;
                    c3293q.f11162i = i4;
                    int i5 = layoutParams2.y;
                    c3293q2.f11162i = i5;
                    c0214o0.f749p = i4;
                    c0214o0.f750q = i5;
                }
                c0214o0.f747n = true;
                break;
            default:
                C0249X0 c0249x0 = (C0249X0) this.f1206j;
                C3293q c3293q3 = (C3293q) this.f1207k;
                C3293q c3293q4 = (C3293q) this.f1208l;
                C0245W0 c0245w0 = c0249x0.f978l;
                ViewGroup.LayoutParams layoutParams3 = c0245w0 != null ? c0245w0.getLayoutParams() : null;
                WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    int i6 = layoutParams4.x;
                    c3293q3.f11162i = i6;
                    int i7 = layoutParams4.y;
                    c3293q4.f11162i = i7;
                    c0249x0.f987u = i6;
                    c0249x0.f988v = i7;
                }
                c0249x0.f985s = true;
                break;
        }
        return C2246m.f7694a;
    }
}
