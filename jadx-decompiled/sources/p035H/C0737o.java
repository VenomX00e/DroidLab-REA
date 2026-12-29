package p035H;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p071P.C1192b;
import p071P.C1195e;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: H.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0737o extends AbstractC0747t {

    /* JADX INFO: renamed from: a */
    public final int f2969a;

    /* JADX INFO: renamed from: b */
    public final boolean f2970b;

    /* JADX INFO: renamed from: c */
    public final boolean f2971c;

    /* JADX INFO: renamed from: d */
    public HashSet f2972d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f2973e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final C0732l0 f2974f = C0713d.m1369G(C1195e.f4449l, C0702Z.f2912l);

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0741q f2975g;

    public C0737o(C0741q c0741q, int i4, boolean z4, boolean z5, C0702Z c0702z) {
        this.f2975g = c0741q;
        this.f2969a = i4;
        this.f2970b = z4;
        this.f2971c = z5;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: a */
    public final void mo1268a(C0753w c0753w, C1192b c1192b) {
        this.f2975g.f3001b.mo1268a(c0753w, c1192b);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: b */
    public final void mo1419b() {
        this.f2975g.f3025z--;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: c */
    public final boolean mo1269c() {
        return this.f2975g.f3001b.mo1269c();
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: d */
    public final boolean mo1270d() {
        return this.f2970b;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: e */
    public final boolean mo1271e() {
        return this.f2971c;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: f */
    public final InterfaceC0740p0 mo1420f() {
        return (InterfaceC0740p0) this.f2974f.getValue();
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: g */
    public final int mo1272g() {
        return this.f2969a;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: h */
    public final InterfaceC2547h mo1273h() {
        return this.f2975g.f3001b.mo1273h();
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: i */
    public final void mo1274i(C0753w c0753w) {
        C0741q c0741q = this.f2975g;
        c0741q.f3001b.mo1274i(c0741q.f3006g);
        c0741q.f3001b.mo1274i(c0753w);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: j */
    public final void mo1275j(Set set) {
        HashSet hashSet = this.f2972d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f2972d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: k */
    public final void mo1421k(C0741q c0741q) {
        this.f2973e.add(c0741q);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: l */
    public final void mo1276l(C0753w c0753w) {
        this.f2975g.f3001b.mo1276l(c0753w);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: m */
    public final void mo1422m() {
        this.f2975g.f3025z++;
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: n */
    public final void mo1423n(C0741q c0741q) {
        HashSet<Set> hashSet = this.f2972d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                AbstractC3284h.m5896c(c0741q, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(c0741q.f3002c);
            }
        }
        LinkedHashSet linkedHashSet = this.f2973e;
        AbstractC3298v.m5907a(linkedHashSet);
        linkedHashSet.remove(c0741q);
    }

    @Override // p035H.AbstractC0747t
    /* JADX INFO: renamed from: o */
    public final void mo1277o(C0753w c0753w) {
        this.f2975g.f3001b.mo1277o(c0753w);
    }

    /* JADX INFO: renamed from: p */
    public final void m1424p() {
        LinkedHashSet<C0741q> linkedHashSet = this.f2973e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f2972d;
        if (hashSet != null) {
            for (C0741q c0741q : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c0741q.f3002c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
