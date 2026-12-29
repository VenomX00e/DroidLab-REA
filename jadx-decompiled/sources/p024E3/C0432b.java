package p024E3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p009B3.C0044d;
import p152i3.C2239f;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: E3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0432b implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public int f2123i = -1;

    /* JADX INFO: renamed from: j */
    public int f2124j;

    /* JADX INFO: renamed from: k */
    public int f2125k;

    /* JADX INFO: renamed from: l */
    public C0044d f2126l;

    /* JADX INFO: renamed from: m */
    public int f2127m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0433c f2128n;

    public C0432b(C0433c c0433c) {
        this.f2128n = c0433c;
        int iM6059p = AbstractC3457a.m6059p(0, 0, c0433c.f2129a.length());
        this.f2124j = iM6059p;
        this.f2125k = iM6059p;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX INFO: renamed from: a */
    public final void m1001a() {
        C2239f c2239f;
        int i4 = this.f2125k;
        if (i4 < 0) {
            this.f2123i = 0;
            this.f2126l = null;
            return;
        }
        C0433c c0433c = this.f2128n;
        int i5 = c0433c.f2130b;
        if (i5 > 0) {
            int i6 = this.f2127m + 1;
            this.f2127m = i6;
            if (i6 >= i5) {
                this.f2126l = new C0044d(this.f2124j, AbstractC0437g.m1013l0(c0433c.f2129a), 1);
                this.f2125k = -1;
            } else if (i4 > c0433c.f2129a.length() && (c2239f = (C2239f) c0433c.f2131c.mo63f(c0433c.f2129a, Integer.valueOf(this.f2125k))) != null) {
                int iIntValue = ((Number) c2239f.f7683i).intValue();
                int iIntValue2 = ((Number) c2239f.f7684j).intValue();
                this.f2126l = AbstractC3457a.m6028W(this.f2124j, iIntValue);
                int i7 = iIntValue + iIntValue2;
                this.f2124j = i7;
                this.f2125k = i7 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f2126l = new C0044d(this.f2124j, AbstractC0437g.m1013l0(c0433c.f2129a), 1);
                this.f2125k = -1;
            }
        } else if (i4 > c0433c.f2129a.length()) {
            this.f2126l = new C0044d(this.f2124j, AbstractC0437g.m1013l0(c0433c.f2129a), 1);
            this.f2125k = -1;
        } else {
            int iIntValue3 = ((Number) c2239f.f7683i).intValue();
            int iIntValue4 = ((Number) c2239f.f7684j).intValue();
            this.f2126l = AbstractC3457a.m6028W(this.f2124j, iIntValue3);
            int i8 = iIntValue3 + iIntValue4;
            this.f2124j = i8;
            this.f2125k = i8 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f2123i = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2123i == -1) {
            m1001a();
        }
        return this.f2123i == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2123i == -1) {
            m1001a();
        }
        if (this.f2123i == 0) {
            throw new NoSuchElementException();
        }
        C0044d c0044d = this.f2126l;
        AbstractC3284h.m5896c(c0044d, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f2126l = null;
        this.f2123i = -1;
        return c0044d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
