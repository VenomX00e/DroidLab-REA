package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p068O1.BinderC1161y;
import p068O1.BinderC1162z;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1921a extends AbstractC1930d implements InterfaceC1927c {
    /* JADX INFO: renamed from: d */
    public final int m3924d(int i4, String str, String str2, Bundle bundle) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(i4);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        int i5 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 10);
        int i6 = parcelM3957b.readInt();
        parcelM3957b.recycle();
        return i6;
    }

    /* JADX INFO: renamed from: e */
    public final Bundle m3925e(String str, String str2, Bundle bundle) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(9);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m3926f(String str, String str2, Bundle bundle) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(9);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: g */
    public final Bundle m3927g(String str, String str2, String str3) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(3);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        parcelM3956a.writeString(str3);
        parcelM3956a.writeString(null);
        Parcel parcelM3957b = m3957b(parcelM3956a, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m3928h(int i4, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(i4);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        parcelM3956a.writeString(str3);
        parcelM3956a.writeString(null);
        int i5 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m3929i(String str, String str2, String str3) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(3);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        parcelM3956a.writeString(str3);
        Parcel parcelM3957b = m3957b(parcelM3956a, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public final Bundle m3930j(int i4, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(i4);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        parcelM3956a.writeString(str3);
        int i5 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: k */
    public final Bundle m3931k(int i4, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(i4);
        parcelM3956a.writeString(str);
        parcelM3956a.writeString(str2);
        int i5 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        parcelM3956a.writeInt(1);
        bundle2.writeToParcel(parcelM3956a, 0);
        Parcel parcelM3957b = m3957b(parcelM3956a, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) AbstractC1936f.m3976a(parcelM3957b);
        parcelM3957b.recycle();
        return bundle3;
    }

    /* JADX INFO: renamed from: l */
    public final void m3932l(String str, Bundle bundle, BinderC1161y binderC1161y) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(21);
        parcelM3956a.writeString(str);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        parcelM3956a.writeStrongBinder(binderC1161y);
        m3958c(parcelM3956a, 1501);
    }

    /* JADX INFO: renamed from: m */
    public final void m3933m(String str, Bundle bundle, BinderC1162z binderC1162z) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(21);
        parcelM3956a.writeString(str);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        parcelM3956a.writeStrongBinder(binderC1162z);
        m3958c(parcelM3956a, 1601);
    }

    /* JADX INFO: renamed from: n */
    public final void m3934n(String str, Bundle bundle, BinderC1161y binderC1161y) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(18);
        parcelM3956a.writeString(str);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        parcelM3956a.writeStrongBinder(binderC1161y);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f6640b.transact(1301, parcelM3956a, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelM3956a.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3935o(String str, Bundle bundle, BinderC1161y binderC1161y) {
        Parcel parcelM3956a = m3956a();
        parcelM3956a.writeInt(21);
        parcelM3956a.writeString(str);
        int i4 = AbstractC1936f.f6643a;
        parcelM3956a.writeInt(1);
        bundle.writeToParcel(parcelM3956a, 0);
        parcelM3956a.writeStrongBinder(binderC1161y);
        m3958c(parcelM3956a, 1401);
    }
}
