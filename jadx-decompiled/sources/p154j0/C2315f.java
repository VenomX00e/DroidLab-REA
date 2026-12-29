package p154j0;

import p008B2.C0039g;
import p010C.C0051g;
import p029F3.InterfaceC0620v;
import p045J0.C0918n;
import p087T.AbstractC1363k;
import p107Z.C1506c;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p186q0.AbstractC2739D;
import p186q0.InterfaceC2792p0;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: j0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2315f extends AbstractC1363k implements InterfaceC2792p0, InterfaceC2310a {

    /* JADX INFO: renamed from: v */
    public InterfaceC2310a f8044v;

    /* JADX INFO: renamed from: w */
    public C0039g f8045w;

    /* JADX INFO: renamed from: x */
    public final String f8046x;

    public C2315f(InterfaceC2310a interfaceC2310a, C0039g c0039g) {
        this.f8044v = interfaceC2310a;
        this.f8045w = c0039g == null ? new C0039g(27) : c0039g;
        this.f8046x = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: renamed from: C0 */
    public final InterfaceC0620v m4484C0() {
        C2315f c2315f = this.f4914u ? (C2315f) AbstractC2739D.m5287k(this) : null;
        if (c2315f != null) {
            return c2315f.m4484C0();
        }
        InterfaceC0620v interfaceC0620v = (InterfaceC0620v) this.f8045w.f100l;
        if (interfaceC0620v != null) {
            return interfaceC0620v;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (r13 == r5) goto L31;
     */
    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4482T(long j4, InterfaceC2542c interfaceC2542c) {
        C2314e c2314e;
        long j5;
        C2315f c2315f;
        long j6;
        if (interfaceC2542c instanceof C2314e) {
            c2314e = (C2314e) interfaceC2542c;
            int i4 = c2314e.f8043p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2314e.f8043p = i4 - Integer.MIN_VALUE;
            } else {
                c2314e = new C2314e(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c2314e = new C2314e(this, (AbstractC2666c) interfaceC2542c);
        }
        Object objMo4482T = c2314e.f8041n;
        int i5 = c2314e.f8043p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 != 0) {
            if (i5 == 1) {
                j4 = c2314e.f8040m;
                c2315f = c2314e.f8039l;
                AbstractC3457a.m6026U(objMo4482T);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = c2314e.f8040m;
                AbstractC3457a.m6026U(objMo4482T);
            }
            return new C0918n(C0918n.m1731e(j6, ((C0918n) objMo4482T).f3554a));
        }
        AbstractC3457a.m6026U(objMo4482T);
        boolean z4 = this.f4914u;
        C2315f c2315f2 = (z4 && z4) ? (C2315f) AbstractC2739D.m5287k(this) : null;
        if (c2315f2 != null) {
            c2314e.f8039l = this;
            c2314e.f8040m = j4;
            c2314e.f8043p = 1;
            objMo4482T = c2315f2.mo4482T(j4, c2314e);
            if (objMo4482T != enumC2577a) {
                c2315f = this;
            }
        } else {
            j5 = 0;
            c2315f = this;
            long j7 = j5;
            long j8 = j4;
            j6 = j7;
            InterfaceC2310a interfaceC2310a = c2315f.f8044v;
            long jM1730d = C0918n.m1730d(j8, j6);
            c2314e.f8039l = null;
            c2314e.f8040m = j6;
            c2314e.f8043p = 2;
            objMo4482T = interfaceC2310a.mo4482T(jM1730d, c2314e);
        }
        return enumC2577a;
        j5 = ((C0918n) objMo4482T).f3554a;
        long j9 = j5;
        long j10 = j4;
        j6 = j9;
        InterfaceC2310a interfaceC2310a2 = c2315f.f8044v;
        long jM1730d2 = C0918n.m1730d(j10, j6);
        c2314e.f8039l = null;
        c2314e.f8040m = j6;
        c2314e.f8043p = 2;
        objMo4482T = interfaceC2310a2.mo4482T(jM1730d2, c2314e);
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: W */
    public final long mo1239W(long j4, long j5, int i4) {
        long jMo1239W = this.f8044v.mo1239W(j4, j5, i4);
        boolean z4 = this.f4914u;
        C2315f c2315f = null;
        if (z4 && z4) {
            c2315f = (C2315f) AbstractC2739D.m5287k(this);
        }
        C2315f c2315f2 = c2315f;
        return C1506c.m2726h(jMo1239W, c2315f2 != null ? c2315f2.mo1239W(C1506c.m2726h(j4, jMo1239W), C1506c.m2725g(j5, jMo1239W), i4) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: d */
    public final Object mo1242d(long j4, long j5, InterfaceC2542c interfaceC2542c) {
        C2313d c2313d;
        C2315f c2315f;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        if (interfaceC2542c instanceof C2313d) {
            c2313d = (C2313d) interfaceC2542c;
            int i4 = c2313d.f8038q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2313d.f8038q = i4 - Integer.MIN_VALUE;
            } else {
                c2313d = new C2313d(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c2313d = new C2313d(this, (AbstractC2666c) interfaceC2542c);
        }
        C2313d c2313d2 = c2313d;
        Object objMo1242d = c2313d2.f8036o;
        int i5 = c2313d2.f8038q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 != 0) {
            if (i5 == 1) {
                j7 = c2313d2.f8035n;
                j6 = c2313d2.f8034m;
                c2315f = c2313d2.f8033l;
                AbstractC3457a.m6026U(objMo1242d);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = c2313d2.f8034m;
                AbstractC3457a.m6026U(objMo1242d);
            }
            j9 = ((C0918n) objMo1242d).f3554a;
            j8 = j10;
            return new C0918n(C0918n.m1731e(j8, j9));
        }
        AbstractC3457a.m6026U(objMo1242d);
        InterfaceC2310a interfaceC2310a = this.f8044v;
        c2313d2.f8033l = this;
        c2313d2.f8034m = j4;
        c2313d2.f8035n = j5;
        c2313d2.f8038q = 1;
        objMo1242d = interfaceC2310a.mo1242d(j4, j5, c2313d2);
        if (objMo1242d != enumC2577a) {
            c2315f = this;
            j6 = j4;
            j7 = j5;
        }
        return enumC2577a;
        j8 = ((C0918n) objMo1242d).f3554a;
        boolean z4 = c2315f.f4914u;
        C2315f c2315f2 = (z4 && z4) ? (C2315f) AbstractC2739D.m5287k(c2315f) : null;
        if (c2315f2 != null) {
            long jM1731e = C0918n.m1731e(j6, j8);
            long jM1730d = C0918n.m1730d(j7, j8);
            c2313d2.f8033l = null;
            c2313d2.f8034m = j8;
            c2313d2.f8038q = 2;
            objMo1242d = c2315f2.mo1242d(jM1731e, jM1730d, c2313d2);
            if (objMo1242d != enumC2577a) {
                j10 = j8;
                j9 = ((C0918n) objMo1242d).f3554a;
                j8 = j10;
            }
            return enumC2577a;
        }
        j9 = 0;
        return new C0918n(C0918n.m1731e(j8, j9));
    }

    @Override // p154j0.InterfaceC2310a
    /* JADX INFO: renamed from: j */
    public final long mo4483j(long j4, int i4) {
        boolean z4 = this.f4914u;
        C2315f c2315f = null;
        if (z4 && z4) {
            c2315f = (C2315f) AbstractC2739D.m5287k(this);
        }
        long jMo4483j = c2315f != null ? c2315f.mo4483j(j4, i4) : 0L;
        return C1506c.m2726h(jMo4483j, this.f8044v.mo4483j(C1506c.m2725g(j4, jMo4483j), i4));
    }

    @Override // p186q0.InterfaceC2792p0
    /* JADX INFO: renamed from: l */
    public final Object mo2529l() {
        return this.f8046x;
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        C0039g c0039g = this.f8045w;
        c0039g.f98j = this;
        c0039g.f99k = new C0051g(15, this);
        c0039g.f100l = m2418q0();
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        C0039g c0039g = this.f8045w;
        if (((C2315f) c0039g.f98j) == this) {
            c0039g.f98j = null;
        }
    }
}
