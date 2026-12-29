package p035H;

import android.os.Parcel;
import android.os.Parcelable;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1308z;
import p079R.InterfaceC1299q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0724h0 extends AbstractC1308z implements Parcelable, InterfaceC1299q, InterfaceC0717e0, InterfaceC0706a1 {
    public static final Parcelable.Creator<C0724h0> CREATOR = new C0722g0(0);

    /* JADX INFO: renamed from: j */
    public C0680N0 f2948j;

    public C0724h0(float f) {
        C0680N0 c0680n0 = new C0680N0(f);
        if (AbstractC1298p.f4704a.get() != null) {
            C0680N0 c0680n1 = new C0680N0(f);
            c0680n1.f4639a = 1;
            c0680n0.f4640b = c0680n1;
        }
        this.f2948j = c0680n0;
    }

    @Override // p079R.InterfaceC1299q
    /* JADX INFO: renamed from: a */
    public final InterfaceC0687R0 mo1408a() {
        return C0702Z.f2914n;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f2948j;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f2948j = (C0680N0) abstractC1278A;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: d */
    public final AbstractC1278A mo1409d(AbstractC1278A abstractC1278A, AbstractC1278A abstractC1278A2, AbstractC1278A abstractC1278A3) {
        if (((C0680N0) abstractC1278A2).f2853c == ((C0680N0) abstractC1278A3).f2853c) {
            return abstractC1278A2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final float m1410g() {
        return ((C0680N0) AbstractC1298p.m2321t(this.f2948j, this)).f2853c;
    }

    @Override // p035H.InterfaceC0706a1
    public Object getValue() {
        return Float.valueOf(m1410g());
    }

    /* JADX INFO: renamed from: h */
    public final void m1411h(float f) {
        AbstractC1290h abstractC1290hM2312k;
        C0680N0 c0680n0 = (C0680N0) AbstractC1298p.m2310i(this.f2948j);
        if (c0680n0.f2853c == f) {
            return;
        }
        C0680N0 c0680n1 = this.f2948j;
        synchronized (AbstractC1298p.f4705b) {
            abstractC1290hM2312k = AbstractC1298p.m2312k();
            ((C0680N0) AbstractC1298p.m2316o(c0680n1, this, abstractC1290hM2312k, c0680n0)).f2853c = f;
        }
        AbstractC1298p.m2315n(abstractC1290hM2312k, this);
    }

    @Override // p035H.InterfaceC0717e0
    public void setValue(Object obj) {
        m1411h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C0680N0) AbstractC1298p.m2310i(this.f2948j)).f2853c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeFloat(m1410g());
    }
}
