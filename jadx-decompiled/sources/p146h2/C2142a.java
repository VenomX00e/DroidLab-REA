package p146h2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p005B.AbstractC0025a;
import p017D1.C0153a;
import p110Z2.C1522a;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p160k2.AbstractC2433r;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: h2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2142a extends AbstractC2526a {

    /* JADX INFO: renamed from: i */
    public final int f7401i;

    /* JADX INFO: renamed from: j */
    public final int f7402j;

    /* JADX INFO: renamed from: k */
    public final PendingIntent f7403k;

    /* JADX INFO: renamed from: l */
    public final String f7404l;

    /* JADX INFO: renamed from: m */
    public static final C2142a f7400m = new C2142a(0);
    public static final Parcelable.Creator<C2142a> CREATOR = new C0153a(9);

    public C2142a(int i4, int i5, PendingIntent pendingIntent, String str) {
        this.f7401i = i4;
        this.f7402j = i5;
        this.f7403k = pendingIntent;
        this.f7404l = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m4325a(int i4) {
        if (i4 == 99) {
            return "UNFINISHED";
        }
        if (i4 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i4) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return "SERVICE_DISABLED";
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return "SIGN_IN_REQUIRED";
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return "INVALID_ACCOUNT";
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i4) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC0025a.m46h(i4, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2142a)) {
            return false;
        }
        C2142a c2142a = (C2142a) obj;
        return this.f7402j == c2142a.f7402j && AbstractC2433r.m4775d(this.f7403k, c2142a.f7403k) && AbstractC2433r.m4775d(this.f7404l, c2142a.f7404l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7402j), this.f7403k, this.f7404l});
    }

    public final String toString() {
        C1522a c1522a = new C1522a(13, this);
        c1522a.m2765w(m4325a(this.f7402j), "statusCode");
        c1522a.m2765w(this.f7403k, "resolution");
        c1522a.m2765w(this.f7404l, "message");
        return c1522a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f7401i);
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f7402j);
        AbstractC2360w.m4621t(parcel, 3, this.f7403k, i4);
        AbstractC2360w.m4622u(parcel, 4, this.f7404l);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }

    public C2142a(int i4) {
        this(1, i4, null, null);
    }

    public C2142a(int i4, PendingIntent pendingIntent) {
        this(1, i4, pendingIntent, null);
    }
}
