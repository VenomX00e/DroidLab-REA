package androidx.datastore.preferences.protobuf;

import p039I.C0792D;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.O */
/* JADX INFO: loaded from: classes.dex */
public final class C1680O implements InterfaceC1688X {

    /* JADX INFO: renamed from: a */
    public final AbstractC1691a f5930a;

    /* JADX INFO: renamed from: b */
    public final C1702f0 f5931b;

    /* JADX INFO: renamed from: c */
    public final C1719o f5932c;

    public C1680O(C1702f0 c1702f0, C1719o c1719o, AbstractC1691a abstractC1691a) {
        this.f5931b = c1702f0;
        c1719o.getClass();
        this.f5932c = c1719o;
        this.f5930a = abstractC1691a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: a */
    public final void mo3356a(Object obj, Object obj2) {
        AbstractC1689Y.m3391k(this.f5931b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: b */
    public final void mo3357b(Object obj, C1671F c1671f) {
        this.f5932c.getClass();
        AbstractC1489d.m2671u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: c */
    public final int mo3358c(AbstractC1732v abstractC1732v) {
        this.f5931b.getClass();
        return abstractC1732v.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: d */
    public final void mo3359d(Object obj) {
        this.f5931b.getClass();
        C1700e0 c1700e0 = ((AbstractC1732v) obj).unknownFields;
        if (c1700e0.f5976e) {
            c1700e0.f5976e = false;
        }
        this.f5932c.getClass();
        AbstractC1489d.m2671u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: e */
    public final boolean mo3360e(Object obj) {
        this.f5932c.getClass();
        AbstractC1489d.m2671u(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: f */
    public final boolean mo3361f(AbstractC1732v abstractC1732v, AbstractC1732v abstractC1732v2) {
        this.f5931b.getClass();
        return abstractC1732v.unknownFields.equals(abstractC1732v2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: g */
    public final int mo3362g(AbstractC1732v abstractC1732v) {
        this.f5931b.getClass();
        C1700e0 c1700e0 = abstractC1732v.unknownFields;
        int i4 = c1700e0.f5975d;
        if (i4 != -1) {
            return i4;
        }
        int iM3510o0 = 0;
        for (int i5 = 0; i5 < c1700e0.f5972a; i5++) {
            int i6 = c1700e0.f5973b[i5] >>> 3;
            iM3510o0 += C1713l.m3510o0(3, (C1703g) c1700e0.f5974c[i5]) + C1713l.m3513r0(i6) + C1713l.m3512q0(2) + (C1713l.m3512q0(1) * 2);
        }
        c1700e0.f5975d = iM3510o0;
        return iM3510o0;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: h */
    public final AbstractC1732v mo3363h() {
        AbstractC1691a abstractC1691a = this.f5930a;
        return abstractC1691a instanceof AbstractC1732v ? ((AbstractC1732v) abstractC1691a).m3557i() : ((AbstractC1729t) ((AbstractC1732v) abstractC1691a).mo3554c(5)).m3548b();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1688X
    /* JADX INFO: renamed from: i */
    public final void mo3364i(Object obj, C0792D c0792d, C1717n c1717n) {
        this.f5931b.getClass();
        C1702f0.m3428a(obj);
        this.f5932c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
