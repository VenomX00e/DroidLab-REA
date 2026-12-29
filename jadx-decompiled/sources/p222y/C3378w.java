package p222y;

import java.util.List;
import java.util.Map;
import p156j3.C2357t;
import p177o0.InterfaceC2659y;
import p199t.EnumC3080L;
import p204u.C3171l;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3378w implements InterfaceC2659y {

    /* JADX INFO: renamed from: a */
    public final Object f11418a;

    /* JADX INFO: renamed from: b */
    public final int f11419b;

    /* JADX INFO: renamed from: c */
    public final int f11420c;

    /* JADX INFO: renamed from: d */
    public final int f11421d;

    /* JADX INFO: renamed from: e */
    public final EnumC3080L f11422e;

    /* JADX INFO: renamed from: f */
    public final int f11423f;

    /* JADX INFO: renamed from: g */
    public final int f11424g;

    /* JADX INFO: renamed from: h */
    public final C3366k f11425h;

    /* JADX INFO: renamed from: i */
    public final C3366k f11426i;

    /* JADX INFO: renamed from: j */
    public float f11427j;

    /* JADX INFO: renamed from: k */
    public int f11428k;

    /* JADX INFO: renamed from: l */
    public boolean f11429l;

    /* JADX INFO: renamed from: m */
    public final C3171l f11430m;

    /* JADX INFO: renamed from: n */
    public final boolean f11431n;

    /* JADX INFO: renamed from: o */
    public final List f11432o;

    /* JADX INFO: renamed from: p */
    public final List f11433p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC2659y f11434q;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C3378w(int i4, int i5, int i6, int i7, int i8, C3171l c3171l, InterfaceC2659y interfaceC2659y) {
        C2357t c2357t = C2357t.f8136i;
        this(c2357t, i4, i5, i6, i7, i8, null, null, 0.0f, 0, false, c3171l, interfaceC2659y, false, c2357t, c2357t);
    }

    /* JADX INFO: renamed from: a */
    public final long m5954a() {
        InterfaceC2659y interfaceC2659y = this.f11434q;
        return AbstractC3457a.m6040e(interfaceC2659y.getWidth(), interfaceC2659y.getHeight());
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: b */
    public final Map mo5112b() {
        return this.f11434q.mo5112b();
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: c */
    public final void mo5113c() {
        this.f11434q.mo5113c();
    }

    @Override // p177o0.InterfaceC2659y
    /* JADX INFO: renamed from: d */
    public final InterfaceC3204c mo5114d() {
        return this.f11434q.mo5114d();
    }

    @Override // p177o0.InterfaceC2659y
    public final int getHeight() {
        return this.f11434q.getHeight();
    }

    @Override // p177o0.InterfaceC2659y
    public final int getWidth() {
        return this.f11434q.getWidth();
    }

    public C3378w(List list, int i4, int i5, int i6, int i7, int i8, C3366k c3366k, C3366k c3366k2, float f, int i9, boolean z4, C3171l c3171l, InterfaceC2659y interfaceC2659y, boolean z5, List list2, List list3) {
        this.f11418a = list;
        this.f11419b = i4;
        this.f11420c = i5;
        this.f11421d = i6;
        this.f11422e = EnumC3080L.f10572j;
        this.f11423f = i7;
        this.f11424g = i8;
        this.f11425h = c3366k;
        this.f11426i = c3366k2;
        this.f11427j = f;
        this.f11428k = i9;
        this.f11429l = z4;
        this.f11430m = c3171l;
        this.f11431n = z5;
        this.f11432o = list2;
        this.f11433p = list3;
        this.f11434q = interfaceC2659y;
    }
}
