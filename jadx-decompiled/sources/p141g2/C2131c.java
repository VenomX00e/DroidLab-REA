package p141g2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: g2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2131c extends AbstractC2526a {
    public static final Parcelable.Creator<C2131c> CREATOR = new C0153a(7);

    /* JADX INFO: renamed from: i */
    public final Bundle f7388i;

    /* JADX INFO: renamed from: j */
    public final List f7389j;

    /* JADX INFO: renamed from: k */
    public final HashMap f7390k;

    public C2131c(Bundle bundle, ArrayList arrayList) {
        this.f7388i = bundle;
        this.f7389j = arrayList;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            C2130b c2130b = (C2130b) obj;
            map.put(c2130b.f7387j, c2130b);
        }
        this.f7390k = map;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        AbstractC2360w.m4620s(parcel, 1, this.f7388i);
        AbstractC2360w.m4624w(parcel, 2, this.f7389j);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
