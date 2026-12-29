package p130e;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2018a implements Parcelable {
    public static final Parcelable.Creator<C2018a> CREATOR = new C0153a(1);

    /* JADX INFO: renamed from: i */
    public final int f7011i;

    /* JADX INFO: renamed from: j */
    public final Intent f7012j;

    public C2018a(Intent intent, int i4) {
        this.f7011i = i4;
        this.f7012j = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i4 = this.f7011i;
        if (i4 != -1) {
            strValueOf = i4 != 0 ? String.valueOf(i4) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb.append(strValueOf);
        sb.append(", data=");
        sb.append(this.f7012j);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        AbstractC3284h.m5898e(parcel, "dest");
        parcel.writeInt(this.f7011i);
        Intent intent = this.f7012j;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i4);
        }
    }
}
