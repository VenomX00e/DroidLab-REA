package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC2526a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0153a(11);

    /* JADX INFO: renamed from: i */
    public final int f6466i;

    /* JADX INFO: renamed from: j */
    public final String f6467j;

    public Scope(int i4, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f6466i = i4;
        this.f6467j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f6467j.equals(((Scope) obj).f6467j);
    }

    public final int hashCode() {
        return this.f6467j.hashCode();
    }

    public final String toString() {
        return this.f6467j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4627z(parcel, 1, 4);
        parcel.writeInt(this.f6466i);
        AbstractC2360w.m4622u(parcel, 2, this.f6467j);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
