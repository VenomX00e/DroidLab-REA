package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
import p159k1.C2412i;
import p216w3.AbstractC3284h;
import p229z1.C3493e;

/* JADX INFO: renamed from: androidx.lifecycle.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1767g implements InterfaceC1781u {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f6119i = 0;

    /* JADX INFO: renamed from: j */
    public final Object f6120j;

    /* JADX INFO: renamed from: k */
    public final Object f6121k;

    public C1767g(InterfaceC1765e interfaceC1765e, InterfaceC1781u interfaceC1781u) {
        AbstractC3284h.m5898e(interfaceC1765e, "defaultLifecycleObserver");
        this.f6120j = interfaceC1765e;
        this.f6121k = interfaceC1781u;
    }

    @Override // androidx.lifecycle.InterfaceC1781u
    /* JADX INFO: renamed from: b */
    public final void mo3574b(InterfaceC1783w interfaceC1783w, EnumC1774n enumC1774n) {
        switch (this.f6119i) {
            case 0:
                InterfaceC1765e interfaceC1765e = (InterfaceC1765e) this.f6120j;
                switch (AbstractC1766f.f6118a[enumC1774n.ordinal()]) {
                    case 1:
                        interfaceC1765e.getClass();
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        interfaceC1765e.mo2512c(interfaceC1783w);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        interfaceC1765e.mo3594a(interfaceC1783w);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        interfaceC1765e.getClass();
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        interfaceC1765e.mo2513d(interfaceC1783w);
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        interfaceC1765e.getClass();
                        break;
                    case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC1781u interfaceC1781u = (InterfaceC1781u) this.f6121k;
                if (interfaceC1781u != null) {
                    interfaceC1781u.mo3574b(interfaceC1783w, enumC1774n);
                    return;
                }
                return;
            case 1:
                if (enumC1774n == EnumC1774n.ON_START) {
                    ((AbstractC1776p) this.f6120j).mo3598b(this);
                    ((C3493e) this.f6121k).m6120d();
                    return;
                }
                return;
            default:
                HashMap map = ((C1762b) this.f6121k).f6111a;
                List list = (List) map.get(enumC1774n);
                Object obj = this.f6120j;
                C1762b.m3591a(list, interfaceC1783w, enumC1774n, obj);
                C1762b.m3591a((List) map.get(EnumC1774n.ON_ANY), interfaceC1783w, enumC1774n, obj);
                return;
        }
    }

    public C1767g(InterfaceC1782v interfaceC1782v) {
        this.f6120j = interfaceC1782v;
        C1764d c1764d = C1764d.f6115c;
        Class<?> cls = interfaceC1782v.getClass();
        C1762b c1762b = (C1762b) c1764d.f6116a.get(cls);
        this.f6121k = c1762b == null ? c1764d.m3593a(cls, null) : c1762b;
    }

    public C1767g(AbstractC1776p abstractC1776p, C3493e c3493e) {
        this.f6120j = abstractC1776p;
        this.f6121k = c3493e;
    }
}
