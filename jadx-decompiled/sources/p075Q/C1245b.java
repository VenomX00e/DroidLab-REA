package p075Q;

import p008B2.C0039g;
import p010C.C0051g;
import p019D3.AbstractC0388i;
import p035H.C0702Z;
import p035H.InterfaceC0664F0;
import p079R.InterfaceC1299q;

/* JADX INFO: renamed from: Q.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1245b implements InterfaceC0664F0 {

    /* JADX INFO: renamed from: i */
    public InterfaceC1257n f4560i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1254k f4561j;

    /* JADX INFO: renamed from: k */
    public String f4562k;

    /* JADX INFO: renamed from: l */
    public Object f4563l;

    /* JADX INFO: renamed from: m */
    public Object[] f4564m;

    /* JADX INFO: renamed from: n */
    public C0039g f4565n;

    /* JADX INFO: renamed from: o */
    public final C0051g f4566o = new C0051g(10, this);

    public C1245b(InterfaceC1257n interfaceC1257n, InterfaceC1254k interfaceC1254k, String str, Object obj, Object[] objArr) {
        this.f4560i = interfaceC1257n;
        this.f4561j = interfaceC1254k;
        this.f4562k = str;
        this.f4563l = obj;
        this.f4564m = objArr;
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: a */
    public final void mo1255a() throws NoSuchMethodException, ClassNotFoundException {
        m2246d();
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: b */
    public final void mo1256b() {
        C0039g c0039g = this.f4565n;
        if (c0039g != null) {
            c0039g.m102U();
        }
    }

    @Override // p035H.InterfaceC0664F0
    /* JADX INFO: renamed from: c */
    public final void mo1257c() {
        C0039g c0039g = this.f4565n;
        if (c0039g != null) {
            c0039g.m102U();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2246d() throws NoSuchMethodException, ClassNotFoundException {
        String strM952x;
        InterfaceC1254k interfaceC1254k = this.f4561j;
        if (this.f4565n != null) {
            throw new IllegalArgumentException(("entry(" + this.f4565n + ") is not null").toString());
        }
        if (interfaceC1254k != null) {
            C0051g c0051g = this.f4566o;
            Object objMo135a = c0051g.mo135a();
            if (objMo135a == null || interfaceC1254k.mo2249a(objMo135a)) {
                this.f4565n = interfaceC1254k.mo2251e(this.f4562k, c0051g);
                return;
            }
            if (objMo135a instanceof InterfaceC1299q) {
                InterfaceC1299q interfaceC1299q = (InterfaceC1299q) objMo135a;
                if (interfaceC1299q.mo1408a() == C0702Z.f2911k || interfaceC1299q.mo1408a() == C0702Z.f2914n || interfaceC1299q.mo1408a() == C0702Z.f2912l) {
                    strM952x = "MutableState containing " + interfaceC1299q.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strM952x = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strM952x = AbstractC0388i.m952x(objMo135a);
            }
            throw new IllegalArgumentException(strM952x);
        }
    }
}
