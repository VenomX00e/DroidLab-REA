package p130e;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p017D1.C0153a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: e.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2023f implements Parcelable {
    public static final Parcelable.Creator<C2023f> CREATOR = new C0153a(2);

    /* JADX INFO: renamed from: i */
    public final IntentSender f7021i;

    /* JADX INFO: renamed from: j */
    public final Intent f7022j;

    /* JADX INFO: renamed from: k */
    public final int f7023k;

    /* JADX INFO: renamed from: l */
    public final int f7024l;

    public C2023f(IntentSender intentSender, Intent intent, int i4, int i5) {
        AbstractC3284h.m5898e(intentSender, "intentSender");
        this.f7021i = intentSender;
        this.f7022j = intent;
        this.f7023k = i4;
        this.f7024l = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        AbstractC3284h.m5898e(parcel, "dest");
        parcel.writeParcelable(this.f7021i, i4);
        parcel.writeParcelable(this.f7022j, i4);
        parcel.writeInt(this.f7023k);
        parcel.writeInt(this.f7024l);
    }
}
