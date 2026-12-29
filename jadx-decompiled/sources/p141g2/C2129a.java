package p141g2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p017D1.C0153a;
import p156j3.AbstractC2360w;
import p165l2.AbstractC2526a;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2129a extends AbstractC2526a {
    public static final Parcelable.Creator<C2129a> CREATOR = new C0153a(6);

    /* JADX INFO: renamed from: i */
    public final ArrayList f7384i;

    /* JADX INFO: renamed from: j */
    public final boolean f7385j;

    public C2129a(List list, boolean z4) {
        if (z4) {
            boolean z5 = true;
            if (list != null && !list.isEmpty()) {
                z5 = false;
            }
            if (!z5) {
                throw new IllegalStateException("retrieveAll was set to true but other constraint(s) was also provided: keys");
            }
        }
        this.f7385j = z4;
        this.f7384i = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("Element in keys cannot be null or empty");
                }
                this.f7384i.add(str);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iM4625x = AbstractC2360w.m4625x(parcel, 20293);
        List<String> listUnmodifiableList = Collections.unmodifiableList(this.f7384i);
        if (listUnmodifiableList != null) {
            int iM4625x2 = AbstractC2360w.m4625x(parcel, 1);
            parcel.writeStringList(listUnmodifiableList);
            AbstractC2360w.m4626y(parcel, iM4625x2);
        }
        AbstractC2360w.m4627z(parcel, 2, 4);
        parcel.writeInt(this.f7385j ? 1 : 0);
        AbstractC2360w.m4626y(parcel, iM4625x);
    }
}
