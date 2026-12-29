package p035H;

import android.os.Parcel;
import android.os.Parcelable;
import p079R.AbstractC1278A;
import p079R.AbstractC1290h;
import p079R.AbstractC1298p;
import p079R.AbstractC1308z;
import p079R.InterfaceC1299q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0728j0 extends AbstractC1308z implements Parcelable, InterfaceC1299q, InterfaceC0717e0, InterfaceC0706a1 {
    public static final Parcelable.Creator<C0728j0> CREATOR = new C0722g0(2);

    /* JADX INFO: renamed from: j */
    public C0684P0 f2955j;

    public C0728j0(long j4) {
        C0684P0 c0684p0 = new C0684P0(j4);
        if (AbstractC1298p.f4704a.get() != null) {
            C0684P0 c0684p1 = new C0684P0(j4);
            c0684p1.f4639a = 1;
            c0684p0.f4640b = c0684p1;
        }
        this.f2955j = c0684p0;
    }

    @Override // p079R.InterfaceC1299q
    /* JADX INFO: renamed from: a */
    public final InterfaceC0687R0 mo1408a() {
        return C0702Z.f2914n;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1290b() {
        return this.f2955j;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: c */
    public final void mo1291c(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f2955j = (C0684P0) abstractC1278A;
    }

    @Override // p079R.InterfaceC1307y
    /* JADX INFO: renamed from: d */
    public final AbstractC1278A mo1409d(AbstractC1278A abstractC1278A, AbstractC1278A abstractC1278A2, AbstractC1278A abstractC1278A3) {
        if (((C0684P0) abstractC1278A2).f2861c == ((C0684P0) abstractC1278A3).f2861c) {
            return abstractC1278A2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m1414g(long j4) {
        AbstractC1290h abstractC1290hM2312k;
        C0684P0 c0684p0 = (C0684P0) AbstractC1298p.m2310i(this.f2955j);
        if (c0684p0.f2861c != j4) {
            C0684P0 c0684p1 = this.f2955j;
            synchronized (AbstractC1298p.f4705b) {
                abstractC1290hM2312k = AbstractC1298p.m2312k();
                ((C0684P0) AbstractC1298p.m2316o(c0684p1, this, abstractC1290hM2312k, c0684p0)).f2861c = j4;
            }
            AbstractC1298p.m2315n(abstractC1290hM2312k, this);
        }
    }

    @Override // p035H.InterfaceC0706a1
    public Object getValue() {
        return Long.valueOf(((C0684P0) AbstractC1298p.m2321t(this.f2955j, this)).f2861c);
    }

    @Override // p035H.InterfaceC0717e0
    public void setValue(Object obj) {
        m1414g(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C0684P0) AbstractC1298p.m2310i(this.f2955j)).f2861c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(((C0684P0) AbstractC1298p.m2321t(this.f2955j, this)).f2861c);
    }
}
