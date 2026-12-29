package p043I3;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.C0590g;
import p038H3.EnumC0768a;
import p048J3.AbstractC0939b;
import p048J3.AbstractC0940c;
import p048J3.AbstractC0941d;
import p048J3.C0947j;
import p048J3.InterfaceC0954q;
import p053K3.C1000t;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I3.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C0870Q extends AbstractC0939b implements InterfaceC0855B, InterfaceC0879g, InterfaceC0954q {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3418n = AtomicReferenceFieldUpdater.newUpdater(C0870Q.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: m */
    public int f3419m;

    public C0870Q(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p048J3.AbstractC0939b
    /* JADX INFO: renamed from: b */
    public final AbstractC0941d mo1644b() {
        return new C0871S();
    }

    @Override // p048J3.AbstractC0939b
    /* JADX INFO: renamed from: c */
    public final AbstractC0941d[] mo1645c() {
        return new C0871S[2];
    }

    /* JADX INFO: renamed from: f */
    public final void m1670f(Object obj) {
        if (obj == null) {
            obj = AbstractC0940c.f3660b;
        }
        m1671g(null, obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1671g(Object obj, Object obj2) {
        int i4;
        AbstractC0941d[] abstractC0941dArr;
        C1000t c1000t;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3418n;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC3284h.m5894a(obj3, obj)) {
                return false;
            }
            if (AbstractC3284h.m5894a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i5 = this.f3419m;
            if ((i5 & 1) != 0) {
                this.f3419m = i5 + 2;
                return true;
            }
            int i6 = i5 + 1;
            this.f3419m = i6;
            AbstractC0941d[] abstractC0941dArr2 = this.f3655i;
            while (true) {
                C0871S[] c0871sArr = (C0871S[]) abstractC0941dArr2;
                if (c0871sArr != null) {
                    for (C0871S c0871s : c0871sArr) {
                        if (c0871s != null) {
                            AtomicReference atomicReference = c0871s.f3420a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (c1000t = AbstractC0860G.f3395c)) {
                                    break;
                                }
                                C1000t c1000t2 = AbstractC0860G.f3394b;
                                if (obj4 != c1000t2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, c1000t2)) {
                                            ((C0590g) obj4).resumeWith(C2246m.f7694a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, c1000t)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i4 = this.f3419m;
                    if (i4 == i6) {
                        this.f3419m = i6 + 1;
                        return true;
                    }
                    abstractC0941dArr = this.f3655i;
                }
                abstractC0941dArr2 = abstractC0941dArr;
                i6 = i4;
            }
        }
    }

    @Override // p043I3.InterfaceC0868O
    public final Object getValue() {
        C1000t c1000t = AbstractC0940c.f3660b;
        Object obj = f3418n.get(this);
        if (obj == c1000t) {
            return null;
        }
        return obj;
    }

    @Override // p043I3.InterfaceC0880h
    /* JADX INFO: renamed from: i */
    public final Object mo1227i(Object obj, InterfaceC2542c interfaceC2542c) {
        m1670f(obj);
        return C2246m.f7694a;
    }

    @Override // p048J3.InterfaceC0954q
    /* JADX INFO: renamed from: j */
    public final InterfaceC0879g mo1642j(InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        return ((((i4 < 0 || i4 >= 2) && i4 != -2) || enumC0768a != EnumC0768a.f3120j) && !((i4 == 0 || i4 == -3) && enumC0768a == EnumC0768a.f3119i)) ? new C0947j(this, interfaceC2547h, i4, enumC0768a) : this;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0091, B:36:0x0094, B:46:0x00b5, B:49:0x00c5, B:50:0x00e1, B:56:0x00f1, B:53:0x00e8, B:55:0x00ee, B:38:0x009a, B:42:0x00a1, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00e1->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c4 -> B:28:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final java.lang.Object mo27q(p043I3.InterfaceC0880h r18, p171m3.InterfaceC2542c r19) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p043I3.C0870Q.mo27q(I3.h, m3.c):java.lang.Object");
    }
}
