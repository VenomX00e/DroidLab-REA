package p011C0;

import android.graphics.Typeface;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p003A2.C0020c;
import p006B0.C0030b;
import p026F0.AbstractC0454i;
import p029F3.AbstractC0624y;
import p029F3.C0603m0;
import p034G3.C0651d;
import p146h2.C2148g;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p171m3.C2548i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: C0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0059f implements InterfaceC0057d {

    /* JADX INFO: renamed from: a */
    public final C2148g f167a;

    /* JADX INFO: renamed from: b */
    public final C0054a f168b;

    /* JADX INFO: renamed from: c */
    public final C0072s f169c;

    /* JADX INFO: renamed from: d */
    public final C0062i f170d;

    /* JADX INFO: renamed from: e */
    public final C0020c f171e;

    public C0059f(C2148g c2148g, C0054a c0054a) {
        C0072s c0072s = AbstractC0060g.f172a;
        C0072s c0072s2 = AbstractC0060g.f172a;
        C0062i c0062i = new C0062i();
        C0061h c0061h = C0062i.f173a;
        C0651d c0651d = AbstractC0454i.f2168a;
        c0061h.getClass();
        AbstractC0624y.m1199b(AbstractC2517d.m4923p(c0061h, c0651d).mo1162o(C2548i.f8781i).mo1162o(new C0603m0(null)));
        C0020c c0020c = new C0020c(1);
        this.f167a = c2148g;
        this.f168b = c0054a;
        this.f169c = c0072s;
        this.f170d = c0062i;
        this.f171e = c0020c;
        new C0058e(0, this);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6 A[Catch: Exception -> 0x00ae, TRY_ENTER, TryCatch #1 {Exception -> 0x00ae, blocks: (B:25:0x0048, B:30:0x0061, B:31:0x0063, B:32:0x0066, B:37:0x007c, B:55:0x00a6, B:56:0x00ad, B:33:0x006c, B:34:0x0072, B:36:0x0076, B:28:0x005d), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final C0073t m140a(C0071r c0071r) {
        C0073t c0073t;
        Typeface typefaceM4364n;
        Object objRemove;
        C0072s c0072s = this.f169c;
        synchronized (((C2148g) c0072s.f200j)) {
            try {
                C0073t c0073t2 = (C0073t) ((C0030b) c0072s.f201k).m66a(c0071r);
                if (c0073t2 != null) {
                    if (c0073t2.f203j) {
                        return c0073t2;
                    }
                    C0030b c0030b = (C0030b) c0072s.f201k;
                    synchronized (((C2148g) c0030b.f75e)) {
                        objRemove = ((HashMap) c0030b.f76f).remove(c0071r);
                        ((LinkedHashSet) c0030b.f77g).remove(c0071r);
                        if (objRemove != null) {
                            c0030b.f72b = c0030b.m70e() - 1;
                        }
                    }
                }
                try {
                    this.f170d.getClass();
                    AbstractC0070q abstractC0070q = c0071r.f193a;
                    C2148g c2148g = (C2148g) this.f171e.f43j;
                    int i4 = c0071r.f195c;
                    C0065l c0065l = c0071r.f194b;
                    if (!(abstractC0070q == null ? true : abstractC0070q instanceof C0055b)) {
                        if (abstractC0070q instanceof C0067n) {
                            typefaceM4364n = c2148g.m4364n((C0067n) abstractC0070q, c0065l, i4);
                        } else {
                            c0073t = null;
                        }
                        if (c0073t != null) {
                            throw new IllegalStateException("Could not load font");
                        }
                        synchronized (((C2148g) c0072s.f200j)) {
                            if (((C0030b) c0072s.f201k).m66a(c0071r) == null && c0073t.f203j) {
                                ((C0030b) c0072s.f201k).m67b(c0071r, c0073t);
                            }
                        }
                        return c0073t;
                    }
                    switch (c2148g.f7418i) {
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            typefaceM4364n = C2148g.m4356k(null, c0065l, i4);
                            break;
                        default:
                            typefaceM4364n = C2148g.m4357l(null, c0065l, i4);
                            break;
                    }
                    c0073t = new C0073t(typefaceM4364n);
                    if (c0073t != null) {
                        throw new IllegalStateException("Could not load font");
                    }
                    synchronized (((C2148g) c0072s.f200j)) {
                        if (((C0030b) c0072s.f201k).m66a(c0071r) == null) {
                            ((C0030b) c0072s.f201k).m67b(c0071r, c0073t);
                        }
                        return c0073t;
                    }
                } catch (Exception e2) {
                    throw new IllegalStateException("Could not load font", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0073t m141b(AbstractC0070q abstractC0070q, C0065l c0065l, int i4, int i5) {
        C0054a c0054a = this.f168b;
        c0054a.getClass();
        int i6 = c0054a.f164i;
        C0065l c0065l2 = (i6 == 0 || i6 == Integer.MAX_VALUE) ? c0065l : new C0065l(AbstractC3457a.m6059p(c0065l.f185i + i6, 1, 1000));
        this.f167a.getClass();
        return m140a(new C0071r(abstractC0070q, c0065l2, i4, i5, null));
    }
}
