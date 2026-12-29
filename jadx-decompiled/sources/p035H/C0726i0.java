package p035H;

import android.os.Parcel;
import android.os.Parcelable;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1308z;
import p079R.InterfaceC1299q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0726i0 extends AbstractC1308z implements Parcelable, InterfaceC1299q, InterfaceC0717e0, InterfaceC0706a1 {
    public static final Parcelable.Creator<C0726i0> CREATOR = new C0722g0(1);

    /* JADX INFO: renamed from: j */
    public C0682O0 f2952j;

    public C0726i0(int i4) {
        C0682O0 c0682o0 = new C0682O0(i4);
        if (AbstractC1298p.f4704a.get() != null) {
            C0682O0 c0682o1 = new C0682O0(i4);
            c0682o1.f4639a = 1;
            c0682o0.f4640b = c0682o1;
        }
        this.f2952j = c0682o0;
    }

    @Override // p079R.InterfaceC1299q
    /* JADX INFO: renamed from: a */
    public final InterfaceC0687R0 mo1408a() {
        return C0702Z.f2914n;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f2952j;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f2952j = (C0682O0) abstractC1278A;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: d */
    public final AbstractC1278A mo1409d(AbstractC1278A abstractC1278A, AbstractC1278A abstractC1278A2, AbstractC1278A abstractC1278A3) {
        if (((C0682O0) abstractC1278A2).f2859c == ((C0682O0) abstractC1278A3).f2859c) {
            return abstractC1278A2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m1412g() {
        return ((C0682O0) AbstractC1298p.m2321t(this.f2952j, this)).f2859c;
    }

    @Override // p035H.InterfaceC0706a1
    public Object getValue() {
        return Integer.valueOf(m1412g());
    }

    /* JADX INFO: renamed from: h */
    public final void m1413h(int i4) {
        AbstractC1290h abstractC1290hM2312k;
        C0682O0 c0682o0 = (C0682O0) AbstractC1298p.m2310i(this.f2952j);
        if (c0682o0.f2859c != i4) {
            C0682O0 c0682o1 = this.f2952j;
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                ((C0682O0) AbstractC1298p.m2316o(c0682o1, this, abstractC1290hM2312k, c0682o0)).f2859c = i4;
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        }
    }

    @Override // p035H.InterfaceC0717e0
    public void setValue(Object obj) {
        m1413h(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C0682O0) AbstractC1298p.m2310i(this.f2952j)).f2859c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(m1412g());
    }
}
