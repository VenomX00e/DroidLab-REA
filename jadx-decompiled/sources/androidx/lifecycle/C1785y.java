package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p005B.AbstractC0025a;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p167m.C2528a;
import p172n.C2550a;
import p172n.C2551b;
import p172n.C2552c;
import p172n.C2553d;
import p216w3.AbstractC3284h;
import p229z1.C3490b;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1785y extends AbstractC1776p {

    /* JADX INFO: renamed from: b */
    public final boolean f6137b;

    /* JADX INFO: renamed from: c */
    public C2550a f6138c;

    /* JADX INFO: renamed from: d */
    public EnumC1775o f6139d;

    /* JADX INFO: renamed from: e */
    public final WeakReference f6140e;

    /* JADX INFO: renamed from: f */
    public int f6141f;

    /* JADX INFO: renamed from: g */
    public boolean f6142g;

    /* JADX INFO: renamed from: h */
    public boolean f6143h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f6144i;

    /* JADX INFO: renamed from: j */
    public final C0870Q f6145j;

    public C1785y(InterfaceC1783w interfaceC1783w) {
        this.f6129a = new AtomicReference(null);
        this.f6137b = true;
        this.f6138c = new C2550a();
        EnumC1775o enumC1775o = EnumC1775o.f6124j;
        this.f6139d = enumC1775o;
        this.f6144i = new ArrayList();
        this.f6140e = new WeakReference(interfaceC1783w);
        this.f6145j = AbstractC0860G.m1659a(enumC1775o);
    }

    @Override // androidx.lifecycle.AbstractC1776p
    /* JADX INFO: renamed from: a */
    public final void mo3597a(InterfaceC1782v interfaceC1782v) {
        InterfaceC1781u c1767g;
        Object obj;
        InterfaceC1783w interfaceC1783w;
        EnumC1774n enumC1774n;
        AbstractC3284h.m5898e(interfaceC1782v, "observer");
        m3601d("addObserver");
        EnumC1775o enumC1775o = this.f6139d;
        EnumC1775o enumC1775o2 = EnumC1775o.f6123i;
        if (enumC1775o != enumC1775o2) {
            enumC1775o2 = EnumC1775o.f6124j;
        }
        C1784x c1784x = new C1784x();
        HashMap map = AbstractC1786z.f6146a;
        boolean z4 = interfaceC1782v instanceof InterfaceC1781u;
        boolean z5 = interfaceC1782v instanceof InterfaceC1765e;
        int i4 = 1;
        if (z4 && z5) {
            c1767g = new C1767g((InterfaceC1765e) interfaceC1782v, (InterfaceC1781u) interfaceC1782v);
        } else if (z5) {
            c1767g = new C1767g((InterfaceC1765e) interfaceC1782v, (InterfaceC1781u) null);
        } else if (z4) {
            c1767g = (InterfaceC1781u) interfaceC1782v;
        } else {
            Class<?> cls = interfaceC1782v.getClass();
            if (AbstractC1786z.m3607b(cls) == 2) {
                Object obj2 = AbstractC1786z.f6147b.get(cls);
                AbstractC3284h.m5895b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC1786z.m3606a((Constructor) list.get(0), interfaceC1782v);
                    throw null;
                }
                int size = list.size();
                InterfaceC1769i[] interfaceC1769iArr = new InterfaceC1769i[size];
                if (size > 0) {
                    AbstractC1786z.m3606a((Constructor) list.get(0), interfaceC1782v);
                    throw null;
                }
                c1767g = new C3490b(i4, interfaceC1769iArr);
            } else {
                c1767g = new C1767g(interfaceC1782v);
            }
        }
        c1784x.f6136b = c1767g;
        c1784x.f6135a = enumC1775o2;
        C2550a c2550a = this.f6138c;
        C2552c c2552cMo4958b = c2550a.mo4958b(interfaceC1782v);
        if (c2552cMo4958b != null) {
            obj = c2552cMo4958b.f8789j;
        } else {
            HashMap map2 = c2550a.f8784m;
            C2552c c2552c = new C2552c(interfaceC1782v, c1784x);
            c2550a.f8798l++;
            C2552c c2552c2 = c2550a.f8796j;
            if (c2552c2 == null) {
                c2550a.f8795i = c2552c;
                c2550a.f8796j = c2552c;
            } else {
                c2552c2.f8790k = c2552c;
                c2552c.f8791l = c2552c2;
                c2550a.f8796j = c2552c;
            }
            map2.put(interfaceC1782v, c2552c);
            obj = null;
        }
        if (((C1784x) obj) == null && (interfaceC1783w = (InterfaceC1783w) this.f6140e.get()) != null) {
            boolean z6 = this.f6141f != 0 || this.f6142g;
            EnumC1775o enumC1775oM3600c = m3600c(interfaceC1782v);
            this.f6141f++;
            while (c1784x.f6135a.compareTo(enumC1775oM3600c) < 0 && this.f6138c.f8784m.containsKey(interfaceC1782v)) {
                EnumC1775o enumC1775o3 = c1784x.f6135a;
                ArrayList arrayList = this.f6144i;
                arrayList.add(enumC1775o3);
                C1772l c1772l = EnumC1774n.Companion;
                EnumC1775o enumC1775o4 = c1784x.f6135a;
                c1772l.getClass();
                AbstractC3284h.m5898e(enumC1775o4, "state");
                int iOrdinal = enumC1775o4.ordinal();
                if (iOrdinal == 1) {
                    enumC1774n = EnumC1774n.ON_CREATE;
                } else if (iOrdinal != 2) {
                    enumC1774n = iOrdinal != 3 ? null : EnumC1774n.ON_RESUME;
                } else {
                    enumC1774n = EnumC1774n.ON_START;
                }
                if (enumC1774n == null) {
                    throw new IllegalStateException("no event up from " + c1784x.f6135a);
                }
                c1784x.m3599a(interfaceC1783w, enumC1774n);
                arrayList.remove(arrayList.size() - 1);
                enumC1775oM3600c = m3600c(interfaceC1782v);
            }
            if (!z6) {
                m3605h();
            }
            this.f6141f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC1776p
    /* JADX INFO: renamed from: b */
    public final void mo3598b(InterfaceC1782v interfaceC1782v) {
        AbstractC3284h.m5898e(interfaceC1782v, "observer");
        m3601d("removeObserver");
        this.f6138c.mo4959c(interfaceC1782v);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC1775o m3600c(InterfaceC1782v interfaceC1782v) {
        C1784x c1784x;
        HashMap map = this.f6138c.f8784m;
        C2552c c2552c = map.containsKey(interfaceC1782v) ? ((C2552c) map.get(interfaceC1782v)).f8791l : null;
        EnumC1775o enumC1775o = (c2552c == null || (c1784x = (C1784x) c2552c.f8789j) == null) ? null : c1784x.f6135a;
        ArrayList arrayList = this.f6144i;
        EnumC1775o enumC1775o2 = arrayList.isEmpty() ? null : (EnumC1775o) arrayList.get(arrayList.size() - 1);
        EnumC1775o enumC1775o3 = this.f6139d;
        AbstractC3284h.m5898e(enumC1775o3, "state1");
        if (enumC1775o == null || enumC1775o.compareTo(enumC1775o3) >= 0) {
            enumC1775o = enumC1775o3;
        }
        return (enumC1775o2 == null || enumC1775o2.compareTo(enumC1775o) >= 0) ? enumC1775o : enumC1775o2;
    }

    /* JADX INFO: renamed from: d */
    public final void m3601d(String str) {
        if (this.f6137b) {
            ((C2528a) C2528a.m4946o().f8744a).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC0025a.m48j("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3602e(EnumC1774n enumC1774n) {
        AbstractC3284h.m5898e(enumC1774n, "event");
        m3601d("handleLifecycleEvent");
        m3603f(enumC1774n.m3596a());
    }

    /* JADX INFO: renamed from: f */
    public final void m3603f(EnumC1775o enumC1775o) {
        EnumC1775o enumC1775o2 = this.f6139d;
        if (enumC1775o2 == enumC1775o) {
            return;
        }
        EnumC1775o enumC1775o3 = EnumC1775o.f6124j;
        EnumC1775o enumC1775o4 = EnumC1775o.f6123i;
        if (enumC1775o2 == enumC1775o3 && enumC1775o == enumC1775o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC1775o + ", but was " + this.f6139d + " in component " + this.f6140e.get()).toString());
        }
        this.f6139d = enumC1775o;
        if (this.f6142g || this.f6141f != 0) {
            this.f6143h = true;
            return;
        }
        this.f6142g = true;
        m3605h();
        this.f6142g = false;
        if (this.f6139d == enumC1775o4) {
            this.f6138c = new C2550a();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3604g(EnumC1775o enumC1775o) {
        m3601d("setCurrentState");
        m3603f(enumC1775o);
    }

    /* JADX INFO: renamed from: h */
    public final void m3605h() {
        EnumC1774n enumC1774n;
        EnumC1774n enumC1774n2;
        InterfaceC1783w interfaceC1783w = (InterfaceC1783w) this.f6140e.get();
        if (interfaceC1783w == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C2550a c2550a = this.f6138c;
            if (c2550a.f8798l != 0) {
                C2552c c2552c = c2550a.f8795i;
                AbstractC3284h.m5895b(c2552c);
                EnumC1775o enumC1775o = ((C1784x) c2552c.f8789j).f6135a;
                C2552c c2552c2 = this.f6138c.f8796j;
                AbstractC3284h.m5895b(c2552c2);
                EnumC1775o enumC1775o2 = ((C1784x) c2552c2.f8789j).f6135a;
                if (enumC1775o == enumC1775o2 && this.f6139d == enumC1775o2) {
                    break;
                }
                this.f6143h = false;
                EnumC1775o enumC1775o3 = this.f6139d;
                C2552c c2552c3 = this.f6138c.f8795i;
                AbstractC3284h.m5895b(c2552c3);
                if (enumC1775o3.compareTo(((C1784x) c2552c3.f8789j).f6135a) < 0) {
                    C2550a c2550a2 = this.f6138c;
                    C2551b c2551b = new C2551b(c2550a2.f8796j, c2550a2.f8795i, 1);
                    c2550a2.f8797k.put(c2551b, Boolean.FALSE);
                    while (c2551b.hasNext() && !this.f6143h) {
                        Map.Entry entry = (Map.Entry) c2551b.next();
                        AbstractC3284h.m5897d(entry, "next()");
                        InterfaceC1782v interfaceC1782v = (InterfaceC1782v) entry.getKey();
                        C1784x c1784x = (C1784x) entry.getValue();
                        while (c1784x.f6135a.compareTo(this.f6139d) > 0 && !this.f6143h && this.f6138c.f8784m.containsKey(interfaceC1782v)) {
                            C1772l c1772l = EnumC1774n.Companion;
                            EnumC1775o enumC1775o4 = c1784x.f6135a;
                            c1772l.getClass();
                            AbstractC3284h.m5898e(enumC1775o4, "state");
                            int iOrdinal = enumC1775o4.ordinal();
                            if (iOrdinal == 2) {
                                enumC1774n2 = EnumC1774n.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                enumC1774n2 = iOrdinal != 4 ? null : EnumC1774n.ON_PAUSE;
                            } else {
                                enumC1774n2 = EnumC1774n.ON_STOP;
                            }
                            if (enumC1774n2 == null) {
                                throw new IllegalStateException("no event down from " + c1784x.f6135a);
                            }
                            this.f6144i.add(enumC1774n2.m3596a());
                            c1784x.m3599a(interfaceC1783w, enumC1774n2);
                            ArrayList arrayList = this.f6144i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C2552c c2552c4 = this.f6138c.f8796j;
                if (!this.f6143h && c2552c4 != null && this.f6139d.compareTo(((C1784x) c2552c4.f8789j).f6135a) > 0) {
                    C2550a c2550a3 = this.f6138c;
                    c2550a3.getClass();
                    C2553d c2553d = new C2553d(c2550a3);
                    c2550a3.f8797k.put(c2553d, Boolean.FALSE);
                    while (c2553d.hasNext() && !this.f6143h) {
                        Map.Entry entry2 = (Map.Entry) c2553d.next();
                        InterfaceC1782v interfaceC1782v2 = (InterfaceC1782v) entry2.getKey();
                        C1784x c1784x2 = (C1784x) entry2.getValue();
                        while (c1784x2.f6135a.compareTo(this.f6139d) < 0 && !this.f6143h && this.f6138c.f8784m.containsKey(interfaceC1782v2)) {
                            this.f6144i.add(c1784x2.f6135a);
                            C1772l c1772l2 = EnumC1774n.Companion;
                            EnumC1775o enumC1775o5 = c1784x2.f6135a;
                            c1772l2.getClass();
                            AbstractC3284h.m5898e(enumC1775o5, "state");
                            int iOrdinal2 = enumC1775o5.ordinal();
                            if (iOrdinal2 == 1) {
                                enumC1774n = EnumC1774n.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                enumC1774n = iOrdinal2 != 3 ? null : EnumC1774n.ON_RESUME;
                            } else {
                                enumC1774n = EnumC1774n.ON_START;
                            }
                            if (enumC1774n == null) {
                                throw new IllegalStateException("no event up from " + c1784x2.f6135a);
                            }
                            c1784x2.m3599a(interfaceC1783w, enumC1774n);
                            ArrayList arrayList2 = this.f6144i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f6143h = false;
        this.f6145j.m1670f(this.f6139d);
    }
}
