package p035H;

import android.os.Parcel;
import android.os.Parcelable;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1308z;
import p079R.InterfaceC1299q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0732l0 extends AbstractC1308z implements Parcelable, InterfaceC1299q {
    public static final Parcelable.Creator<C0732l0> CREATOR = new C0730k0();

    /* JADX INFO: renamed from: j */
    public final InterfaceC0687R0 f2957j;

    /* JADX INFO: renamed from: k */
    public C0686Q0 f2958k;

    public C0732l0(Object obj, InterfaceC0687R0 interfaceC0687R0) {
        this.f2957j = interfaceC0687R0;
        C0686Q0 c0686q0 = new C0686Q0(obj);
        if (AbstractC1298p.f4704a.get() != null) {
            C0686Q0 c0686q1 = new C0686Q0(obj);
            c0686q1.f4639a = 1;
            c0686q0.f4640b = c0686q1;
        }
        this.f2958k = c0686q0;
    }

    @Override // p079R.InterfaceC1299q
    /* JADX INFO: renamed from: a */
    public final InterfaceC0687R0 mo1408a() {
        return this.f2957j;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f2958k;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f2958k = (C0686Q0) abstractC1278A;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: d */
    public final AbstractC1278A mo1409d(AbstractC1278A abstractC1278A, AbstractC1278A abstractC1278A2, AbstractC1278A abstractC1278A3) {
        if (this.f2957j.mo1360a(((C0686Q0) abstractC1278A2).f2864c, ((C0686Q0) abstractC1278A3).f2864c)) {
            return abstractC1278A2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p035H.InterfaceC0706a1
    public final Object getValue() {
        return ((C0686Q0) AbstractC1298p.m2321t(this.f2958k, this)).f2864c;
    }

    @Override // p035H.InterfaceC0717e0
    public final void setValue(Object obj) {
        AbstractC1290h abstractC1290hM2312k;
        C0686Q0 c0686q0 = (C0686Q0) AbstractC1298p.m2310i(this.f2958k);
        if (this.f2957j.mo1360a(c0686q0.f2864c, obj)) {
            return;
        }
        C0686Q0 c0686q1 = this.f2958k;
        synchronized (AbstractC1298p.f4705b) {
            abstractC1290hM2312k = AbstractC1298p.m2312k();
            ((C0686Q0) AbstractC1298p.m2316o(c0686q1, this, abstractC1290hM2312k, c0686q0)).f2864c = obj;
        }
        AbstractC1298p.m2315n(abstractC1290hM2312k, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C0686Q0) AbstractC1298p.m2310i(this.f2958k)).f2864c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int i5;
        parcel.writeValue(getValue());
        C0702Z c0702z = C0702Z.f2911k;
        InterfaceC0687R0 interfaceC0687R0 = this.f2957j;
        if (AbstractC3284h.m5894a(interfaceC0687R0, c0702z)) {
            i5 = 0;
        } else if (AbstractC3284h.m5894a(interfaceC0687R0, C0702Z.f2914n)) {
            i5 = 1;
        } else {
            if (!AbstractC3284h.m5894a(interfaceC0687R0, C0702Z.f2912l)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i5 = 2;
        }
        parcel.writeInt(i5);
    }
}
