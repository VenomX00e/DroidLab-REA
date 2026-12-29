package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p017D1.AbstractC0154b;
import p017D1.C0155c;
import p017D1.InterfaceC0156d;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0154b abstractC0154b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC0156d interfaceC0156dM436g = remoteActionCompat.f5841a;
        boolean z4 = true;
        if (abstractC0154b.mo434e(1)) {
            interfaceC0156dM436g = abstractC0154b.m436g();
        }
        remoteActionCompat.f5841a = (IconCompat) interfaceC0156dM436g;
        CharSequence charSequence = remoteActionCompat.f5842b;
        if (abstractC0154b.mo434e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0155c) abstractC0154b).f422e);
        }
        remoteActionCompat.f5842b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f5843c;
        if (abstractC0154b.mo434e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0155c) abstractC0154b).f422e);
        }
        remoteActionCompat.f5843c = charSequence2;
        remoteActionCompat.f5844d = (PendingIntent) abstractC0154b.m435f(remoteActionCompat.f5844d, 4);
        boolean z5 = remoteActionCompat.f5845e;
        if (abstractC0154b.mo434e(5)) {
            z5 = ((C0155c) abstractC0154b).f422e.readInt() != 0;
        }
        remoteActionCompat.f5845e = z5;
        boolean z6 = remoteActionCompat.f5846f;
        if (!abstractC0154b.mo434e(6)) {
            z4 = z6;
        } else if (((C0155c) abstractC0154b).f422e.readInt() == 0) {
            z4 = false;
        }
        remoteActionCompat.f5846f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0154b abstractC0154b) {
        abstractC0154b.getClass();
        IconCompat iconCompat = remoteActionCompat.f5841a;
        abstractC0154b.mo437h(1);
        abstractC0154b.m438i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f5842b;
        abstractC0154b.mo437h(2);
        Parcel parcel = ((C0155c) abstractC0154b).f422e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f5843c;
        abstractC0154b.mo437h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f5844d;
        abstractC0154b.mo437h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z4 = remoteActionCompat.f5845e;
        abstractC0154b.mo437h(5);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = remoteActionCompat.f5846f;
        abstractC0154b.mo437h(6);
        parcel.writeInt(z5 ? 1 : 0);
    }
}
