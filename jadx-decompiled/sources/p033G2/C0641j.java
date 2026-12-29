package p033G2;

import android.view.KeyEvent;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import com.google.android.gms.internal.play_billing.C1989w1;
import p008B2.C0039g;
import p045J0.C0918n;
import p069O2.C1183t;
import p077Q1.C1264a;
import p107Z.C1506c;
import p154j0.InterfaceC2310a;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p199t.C3091X;
import p199t.C3121n0;
import p222y.C3359d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0641j implements InterfaceC2310a {

    /* JADX INFO: renamed from: i */
    public boolean f2671i;

    /* JADX INFO: renamed from: j */
    public Object f2672j;

    public /* synthetic */ C0641j(Object obj, boolean z4) {
        this.f2672j = obj;
        this.f2671i = z4;
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: W */
    public long mo1239W(long j4, long j5, int i4) {
        if (!this.f2671i) {
            return 0L;
        }
        C3121n0 c3121n0 = (C3121n0) this.f2672j;
        if (c3121n0.f10716a.f11297j.m2241g()) {
            return 0L;
        }
        C3359d c3359d = c3121n0.f10716a;
        return c3121n0.m5769f(c3121n0.m5766c(c3359d.f11297j.m2239e(c3121n0.m5766c(C1506c.m2722d(j5)))));
    }

    /* JADX INFO: renamed from: a */
    public void m1240a(boolean z4) {
        if (this.f2671i) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f2671i = true;
        C1183t c1183t = (C1183t) this.f2672j;
        int i4 = c1183t.f4422b - 1;
        c1183t.f4422b = i4;
        boolean z5 = z4 | c1183t.f4421a;
        c1183t.f4421a = z5;
        if (i4 != 0 || z5) {
            return;
        }
        ((C0039g) c1183t.f4424d).m93L((KeyEvent) c1183t.f4423c);
    }

    /* JADX INFO: renamed from: b */
    public void m1241b(C1989w1 c1989w1) {
        if (this.f2671i) {
            AbstractC1987w.m4069h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((C0039g) this.f2672j).m95N(new C1264a(c1989w1));
        } catch (Throwable unused) {
            AbstractC1987w.m4069h("BillingLogger", "logging failed.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: d */
    public Object mo1242d(long j4, long j5, InterfaceC2542c interfaceC2542c) {
        C3091X c3091x;
        long jM1730d;
        if (interfaceC2542c instanceof C3091X) {
            c3091x = (C3091X) interfaceC2542c;
            int i4 = c3091x.f10600o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3091x.f10600o = i4 - Integer.MIN_VALUE;
            } else {
                c3091x = new C3091X(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c3091x = new C3091X(this, (AbstractC2666c) interfaceC2542c);
        }
        Object objM5765b = c3091x.f10598m;
        int i5 = c3091x.f10600o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM5765b);
            if (this.f2671i) {
                C3121n0 c3121n0 = (C3121n0) this.f2672j;
                c3091x.f10597l = j5;
                c3091x.f10600o = 1;
                objM5765b = c3121n0.m5765b(j5, c3091x);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM5765b == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                jM1730d = 0;
            }
            return new C0918n(jM1730d);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j5 = c3091x.f10597l;
        AbstractC3457a.m6026U(objM5765b);
        jM1730d = C0918n.m1730d(j5, ((C0918n) objM5765b).f3554a);
        return new C0918n(jM1730d);
    }
}
