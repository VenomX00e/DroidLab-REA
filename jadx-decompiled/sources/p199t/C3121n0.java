package p199t;

import androidx.compose.foundation.gestures.AbstractC1653a;
import p008B2.C0039g;
import p011C0.C0058e;
import p045J0.C0918n;
import p107Z.C1506c;
import p152i3.C2246m;
import p154j0.C2315f;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p195s.EnumC3025T;
import p195s.InterfaceC3035b0;
import p211v3.InterfaceC3206e;
import p216w3.C3294r;
import p222y.AbstractC3348D;
import p222y.C3359d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3121n0 {

    /* JADX INFO: renamed from: a */
    public C3359d f10716a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3035b0 f10717b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3077I f10718c;

    /* JADX INFO: renamed from: d */
    public boolean f10719d;

    /* JADX INFO: renamed from: e */
    public C0039g f10720e;

    /* JADX INFO: renamed from: f */
    public int f10721f = 1;

    /* JADX INFO: renamed from: g */
    public InterfaceC3084P f10722g = AbstractC1653a.f5769a;

    /* JADX INFO: renamed from: h */
    public final C3115k0 f10723h = new C3115k0(this);

    /* JADX INFO: renamed from: i */
    public final C0058e f10724i = new C0058e(28, this);

    public C3121n0(C3359d c3359d, InterfaceC3035b0 interfaceC3035b0, InterfaceC3077I interfaceC3077I, boolean z4, C0039g c0039g) {
        this.f10716a = c3359d;
        this.f10717b = interfaceC3035b0;
        this.f10718c = interfaceC3077I;
        this.f10719d = z4;
        this.f10720e = c0039g;
    }

    /* JADX INFO: renamed from: a */
    public static final long m5764a(C3121n0 c3121n0, InterfaceC3084P interfaceC3084P, long j4, int i4) {
        C2315f c2315f = (C2315f) c3121n0.f10720e.f98j;
        C2315f c2315f2 = null;
        C2315f c2315f3 = (c2315f == null || !c2315f.f4914u) ? null : (C2315f) AbstractC2739D.m5287k(c2315f);
        long jMo4483j = c2315f3 != null ? c2315f3.mo4483j(j4, i4) : 0L;
        long jM2725g = C1506c.m2725g(j4, jMo4483j);
        long jM5767d = c3121n0.m5767d(c3121n0.m5769f(interfaceC3084P.mo5751a(C1506c.m2722d(c3121n0.m5767d(C1506c.m2719a(jM2725g, 1))))));
        long jM2725g2 = C1506c.m2725g(jM2725g, jM5767d);
        C2315f c2315f4 = (C2315f) c3121n0.f10720e.f98j;
        if (c2315f4 != null && c2315f4.f4914u) {
            c2315f2 = (C2315f) AbstractC2739D.m5287k(c2315f4);
        }
        C2315f c2315f5 = c2315f2;
        return C1506c.m2726h(C1506c.m2726h(jMo4483j, jM5767d), c2315f5 != null ? c2315f5.mo1239W(jM5767d, jM2725g2, i4) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5765b(long j4, AbstractC2666c abstractC2666c) {
        C3109h0 c3109h0;
        C3294r c3294r;
        if (abstractC2666c instanceof C3109h0) {
            c3109h0 = (C3109h0) abstractC2666c;
            int i4 = c3109h0.f10662o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3109h0.f10662o = i4 - Integer.MIN_VALUE;
            } else {
                c3109h0 = new C3109h0(this, abstractC2666c);
            }
        } else {
            c3109h0 = new C3109h0(this, abstractC2666c);
        }
        Object obj = c3109h0.f10660m;
        int i5 = c3109h0.f10662o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            C3294r c3294r2 = new C3294r();
            c3294r2.f11163i = j4;
            InterfaceC3206e c3113j0 = new C3113j0(this, c3294r2, j4, null);
            c3109h0.f10659l = c3294r2;
            c3109h0.f10662o = 1;
            Object objM5768e = m5768e(EnumC3025T.f10377i, c3113j0, c3109h0);
            Object obj2 = EnumC2577a.f8847i;
            if (objM5768e == obj2) {
                return obj2;
            }
            c3294r = c3294r2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3294r = c3109h0.f10659l;
            AbstractC3457a.m6026U(obj);
        }
        return new C0918n(c3294r.f11163i);
    }

    /* JADX INFO: renamed from: c */
    public final float m5766c(float f) {
        return this.f10719d ? f * (-1) : f;
    }

    /* JADX INFO: renamed from: d */
    public final long m5767d(long j4) {
        return this.f10719d ? C1506c.m2727i(-1.0f, j4) : j4;
    }

    /* JADX INFO: renamed from: e */
    public final Object m5768e(EnumC3025T enumC3025T, InterfaceC3206e interfaceC3206e, AbstractC2666c abstractC2666c) {
        Object objM5932p = AbstractC3348D.m5932p(this.f10716a, enumC3025T, new C3119m0(this, interfaceC3206e, null), abstractC2666c);
        return objM5932p == EnumC2577a.f8847i ? objM5932p : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: f */
    public final long m5769f(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return AbstractC2686a.m5193e(f, 0.0f);
    }
}
