package p160k2;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: k2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2428m extends AbstractC2526a {
    public static final Parcelable.Creator<C2428m> CREATOR = new C0153a(15);

    /* JADX INFO: renamed from: i */
    public final int f8420i;

    /* JADX INFO: renamed from: j */
    public final Account f8421j;

    /* JADX INFO: renamed from: k */
    public final int f8422k;

    /* JADX INFO: renamed from: l */
    public final GoogleSignInAccount f8423l;

    public C2428m(int i4, Account account, int i5, GoogleSignInAccount googleSignInAccount) {
        this.f8420i = i4;
        this.f8421j = account;
        this.f8422k = i5;
        this.f8423l = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f8420i);
        AbstractC2360w.m4621t(parcel, 2, this.f8421j, i4);
        AbstractC2360w.m4627z(parcel, 3, 4);
        parcel.writeInt(this.f8422k);
        AbstractC2360w.m4621t(parcel, 4, this.f8423l, i4);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
