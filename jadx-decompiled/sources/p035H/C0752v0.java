package p035H;

import p176o.C2582A;
import p176o.C2615x;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0752v0 {

    /* JADX INFO: renamed from: a */
    public int f3050a;

    /* JADX INFO: renamed from: b */
    public C0753w f3051b;

    /* JADX INFO: renamed from: c */
    public C0710c f3052c;

    /* JADX INFO: renamed from: d */
    public InterfaceC3206e f3053d;

    /* JADX INFO: renamed from: e */
    public int f3054e;

    /* JADX INFO: renamed from: f */
    public C2615x f3055f;

    /* JADX INFO: renamed from: g */
    public C2582A f3056g;

    public C0752v0(C0753w c0753w) {
        this.f3051b = c0753w;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1500a(C0669I c0669i, C2582A c2582a) {
        AbstractC3284h.m5896c(c0669i, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC0687R0 interfaceC0687R0 = c0669i.f2793k;
        if (interfaceC0687R0 == null) {
            interfaceC0687R0 = C0702Z.f2914n;
        }
        return !interfaceC0687R0.mo1360a(c0669i.m1293h().f2781f, c2582a.m4980e(c0669i));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1501b() {
        if (this.f3051b != null) {
            C0710c c0710c = this.f3052c;
            if (c0710c != null ? c0710c.m1362a() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final int m1502c(Object obj) {
        int iM1520p;
        C0753w c0753w = this.f3051b;
        if (c0753w == null || (iM1520p = c0753w.m1520p(this, obj)) == 0) {
            return 1;
        }
        return iM1520p;
    }

    /* JADX INFO: renamed from: d */
    public final void m1503d() {
        C0753w c0753w = this.f3051b;
        if (c0753w != null) {
            c0753w.f3071w = true;
        }
        this.f3051b = null;
        this.f3055f = null;
        this.f3056g = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m1504e(boolean z4) {
        if (z4) {
            this.f3050a |= 32;
        } else {
            this.f3050a &= -33;
        }
    }
}
