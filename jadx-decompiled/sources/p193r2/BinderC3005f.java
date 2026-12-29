package p193r2;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import p019D3.AbstractC0388i;
import p141g2.C2131c;
import p220x2.C3337b;

/* JADX INFO: renamed from: r2.f */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC3005f extends AbstractBinderC1933e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f10329b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3337b f10330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC3005f(C3337b c3337b, int i4) {
        super(1, "com.google.android.gms.auth.blockstore.internal.IStoreBytesCallback");
        this.f10329b = i4;
        switch (i4) {
            case 1:
                this.f10330c = c3337b;
                super(1, "com.google.android.gms.auth.blockstore.internal.IRetrieveBytesCallback");
                break;
            default:
                this.f10330c = c3337b;
                break;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: d */
    public final boolean mo3963d(Parcel parcel, int i4) {
        switch (this.f10329b) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                Status status = (Status) AbstractC3002c.m5700a(parcel, Status.CREATOR);
                int i5 = parcel.readInt();
                AbstractBinderC1933e.m3962e(parcel);
                AbstractC0388i.m920S(status, Integer.valueOf(i5), this.f10330c);
                return true;
            default:
                if (i4 == 1) {
                    parcel.createByteArray();
                    AbstractBinderC1933e.m3962e(parcel);
                    throw new UnsupportedOperationException();
                }
                if (i4 != 2) {
                    return false;
                }
                Status status2 = (Status) AbstractC3002c.m5700a(parcel, Status.CREATOR);
                C2131c c2131c = (C2131c) AbstractC3002c.m5700a(parcel, C2131c.CREATOR);
                AbstractBinderC1933e.m3962e(parcel);
                AbstractC0388i.m920S(status2, c2131c, this.f10330c);
                return true;
        }
    }
}
