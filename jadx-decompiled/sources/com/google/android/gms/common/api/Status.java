package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p017D1.C0153a;
import p106Y2.AbstractC1489d;
import p110Z2.C1522a;
import p146h2.C2142a;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p160k2.AbstractC2433r;
import p165l2.AbstractC2526a;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC2526a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C0153a(12);

    /* JADX INFO: renamed from: i */
    public final int f6468i;

    /* JADX INFO: renamed from: j */
    public final String f6469j;

    /* JADX INFO: renamed from: k */
    public final PendingIntent f6470k;

    /* JADX INFO: renamed from: l */
    public final C2142a f6471l;

    public Status(int i4, String str, PendingIntent pendingIntent, C2142a c2142a) {
        this.f6468i = i4;
        this.f6469j = str;
        this.f6470k = pendingIntent;
        this.f6471l = c2142a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f6468i == status.f6468i && AbstractC2433r.m4775d(this.f6469j, status.f6469j) && AbstractC2433r.m4775d(this.f6470k, status.f6470k) && AbstractC2433r.m4775d(this.f6471l, status.f6471l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6468i), this.f6469j, this.f6470k, this.f6471l});
    }

    public final String toString() {
        C1522a c1522a = new C1522a(13, this);
        String strM2665o = this.f6469j;
        if (strM2665o == null) {
            int i4 = this.f6468i;
            switch (i4) {
                case -1:
                    strM2665o = "SUCCESS_CACHE";
                    break;
                case 0:
                    strM2665o = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strM2665o = AbstractC1489d.m2665o(i4, "unknown status code: ");
                    break;
                case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                    strM2665o = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                    strM2665o = "SERVICE_DISABLED";
                    break;
                case C2412i.LONG_FIELD_NUMBER /* 4 */:
                    strM2665o = "SIGN_IN_REQUIRED";
                    break;
                case C2412i.STRING_FIELD_NUMBER /* 5 */:
                    strM2665o = "INVALID_ACCOUNT";
                    break;
                case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                    strM2665o = "RESOLUTION_REQUIRED";
                    break;
                case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                    strM2665o = "NETWORK_ERROR";
                    break;
                case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                    strM2665o = "INTERNAL_ERROR";
                    break;
                case 10:
                    strM2665o = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strM2665o = "ERROR";
                    break;
                case 14:
                    strM2665o = "INTERRUPTED";
                    break;
                case 15:
                    strM2665o = "TIMEOUT";
                    break;
                case 16:
                    strM2665o = "CANCELED";
                    break;
                case 17:
                    strM2665o = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strM2665o = "DEAD_CLIENT";
                    break;
                case 19:
                    strM2665o = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strM2665o = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strM2665o = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strM2665o = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        c1522a.m2765w(strM2665o, "statusCode");
        c1522a.m2765w(this.f6470k, "resolution");
        return c1522a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f6468i);
        AbstractC2360w.m4622u(parcel, 2, this.f6469j);
        AbstractC2360w.m4621t(parcel, 3, this.f6470k, i4);
        AbstractC2360w.m4621t(parcel, 4, this.f6471l, i4);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
