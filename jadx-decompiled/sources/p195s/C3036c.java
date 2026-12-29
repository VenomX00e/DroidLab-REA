package p195s;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.C0751v;
import p044J.C0902d;
import p087T.AbstractC1363k;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2779j;
import p186q0.C2736A;
import p186q0.C2788n0;
import p186q0.InterfaceC2792p0;
import p199t.C3085Q;
import p207v.C3182g;
import p207v.C3184i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3036c extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3184i f10405m;

    /* JADX INFO: renamed from: n */
    public int f10406n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3055v f10407o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f10408p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C3182g f10409q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3036c(C3055v c3055v, long j4, C3182g c3182g, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10407o = c3055v;
        this.f10408p = j4;
        this.f10409q = c3182g;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3036c) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3036c(this.f10407o, this.f10408p, this.f10409q, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x00fb  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0118, code lost:
    
        if (r14.f10409q.m5808a(r0, r14) == r4) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [T.k] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [T.k] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        boolean z4;
        boolean z5;
        C0751v c0751v;
        boolean z6;
        C3184i c3184i;
        int i4 = this.f10406n;
        C3055v c3055v = this.f10407o;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 != 0) {
            if (i4 == 1) {
                AbstractC3457a.m6026U(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3184i = this.f10405m;
                AbstractC3457a.m6026U(obj);
            }
            c3055v.f10490F = c3184i;
            return C2246m.f7694a;
        }
        AbstractC3457a.m6026U(obj);
        AbstractC1363k abstractC1363k = c3055v.f4902i;
        if (!abstractC1363k.f4914u) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1363k abstractC1363k2 = abstractC1363k.f4906m;
        C2736A c2736aM5296t = AbstractC2739D.m5296t(c3055v);
        boolean z7 = false;
        loop0: while (c2736aM5296t != null) {
            if ((((AbstractC1363k) c2736aM5296t.f9309C.f3046f).f4905l & 262144) != 0) {
                while (abstractC1363k2 != null) {
                    if ((abstractC1363k2.f4904k & 262144) != 0) {
                        ?? M5282f = abstractC1363k2;
                        ?? c0902d = 0;
                        while (M5282f != 0) {
                            if (M5282f instanceof InterfaceC2792p0) {
                                InterfaceC2792p0 interfaceC2792p0 = (InterfaceC2792p0) M5282f;
                                if (C3085Q.f10586w.equals(interfaceC2792p0.mo2529l())) {
                                    z7 = z7 || ((C3085Q) interfaceC2792p0).f10587v;
                                    z6 = !z7;
                                } else {
                                    z6 = true;
                                }
                                if (!z6) {
                                    break loop0;
                                }
                            } else if ((M5282f.f4904k & 262144) != 0 && (M5282f instanceof AbstractC2779j)) {
                                AbstractC1363k abstractC1363k3 = ((AbstractC2779j) M5282f).f9542w;
                                int i5 = 0;
                                M5282f = M5282f;
                                c0902d = c0902d;
                                while (abstractC1363k3 != null) {
                                    if ((abstractC1363k3.f4904k & 262144) != 0) {
                                        i5++;
                                        c0902d = c0902d;
                                        if (i5 == 1) {
                                            M5282f = abstractC1363k3;
                                        } else {
                                            if (c0902d == 0) {
                                                c0902d = new C0902d(new AbstractC1363k[16]);
                                            }
                                            if (M5282f != 0) {
                                                c0902d.m1675c(M5282f);
                                                M5282f = 0;
                                            }
                                            c0902d.m1675c(abstractC1363k3);
                                        }
                                    }
                                    abstractC1363k3 = abstractC1363k3.f4907n;
                                    M5282f = M5282f;
                                    c0902d = c0902d;
                                }
                                if (i5 == 1) {
                                }
                            }
                            M5282f = AbstractC2739D.m5282f(c0902d);
                        }
                    }
                    abstractC1363k2 = abstractC1363k2.f4906m;
                }
            }
            c2736aM5296t = c2736aM5296t.m5257q();
            abstractC1363k2 = (c2736aM5296t == null || (c0751v = c2736aM5296t.f9309C) == null) ? null : (C2788n0) c0751v.f3045e;
        }
        if (!z7) {
            int i6 = AbstractC3056w.f10500b;
            if (!c3055v.f4902i.f4914u) {
                AbstractC2350m.m4566D("Cannot get View because the Modifier node is not currently attached.");
                throw null;
            }
            ViewParent parent = ((View) AbstractC2739D.m5298v(AbstractC2739D.m5296t(c3055v))).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z5 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z5 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            z4 = z5;
        }
        if (z4) {
            long j4 = AbstractC3056w.f10499a;
            this.f10406n = 1;
            if (AbstractC0624y.m1204g(j4, this) != enumC2577a) {
            }
        }
        return enumC2577a;
        c3184i = new C3184i();
        this.f10405m = c3184i;
        this.f10406n = 2;
    }
}
