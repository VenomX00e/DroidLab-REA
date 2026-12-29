package p035H;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p176o.C2610s;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: H.K0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0674K0 implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: j */
    public int f2813j;

    /* JADX INFO: renamed from: l */
    public int f2815l;

    /* JADX INFO: renamed from: m */
    public int f2816m;

    /* JADX INFO: renamed from: n */
    public boolean f2817n;

    /* JADX INFO: renamed from: o */
    public int f2818o;

    /* JADX INFO: renamed from: q */
    public HashMap f2820q;

    /* JADX INFO: renamed from: r */
    public C2610s f2821r;

    /* JADX INFO: renamed from: i */
    public int[] f2812i = new int[0];

    /* JADX INFO: renamed from: k */
    public Object[] f2814k = new Object[0];

    /* JADX INFO: renamed from: p */
    public ArrayList f2819p = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final int m1309b(C0710c c0710c) {
        if (this.f2817n) {
            C0713d.m1401u("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0710c.m1362a()) {
            return c0710c.f2924a;
        }
        C0713d.m1377O("Anchor refers to a group that was removed");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m1310c() {
        this.f2820q = new HashMap();
    }

    /* JADX INFO: renamed from: d */
    public final C0672J0 m1311d() {
        if (this.f2817n) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f2816m++;
        return new C0672J0(this);
    }

    /* JADX INFO: renamed from: f */
    public final C0678M0 m1312f() {
        if (this.f2817n) {
            C0713d.m1401u("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f2816m > 0) {
            C0713d.m1401u("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f2817n = true;
        this.f2818o++;
        return new C0678M0(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0681O(this, 0, this.f2813j);
    }
}
