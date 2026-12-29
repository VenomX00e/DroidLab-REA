package p068O1;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import com.google.android.gms.internal.play_billing.AbstractC1936f;
import com.google.android.gms.internal.play_billing.C1880G1;

/* JADX INFO: renamed from: O1.E */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1126E extends AbstractBinderC1933e {

    /* JADX INFO: renamed from: b */
    public final C1880G1 f4150b;

    public BinderC1126E(C1880G1 c1880g1) {
        super(0, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.f4150b = c1880g1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: g */
    public final boolean mo2019g(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        int i5 = parcel.readInt();
        AbstractC1936f.m3977b(parcel);
        this.f4150b.m3832a(Integer.valueOf(i5));
        return true;
    }
}
