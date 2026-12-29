package p132e1;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p005B.AbstractC0025a;
import p017D1.C0153a;

/* JADX INFO: renamed from: e1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2035j extends View.BaseSavedState {
    public static final Parcelable.Creator<C2035j> CREATOR = new C0153a(3);

    /* JADX INFO: renamed from: i */
    public int f7053i;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return AbstractC0025a.m50l(sb, this.f7053i, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeInt(this.f7053i);
    }
}
