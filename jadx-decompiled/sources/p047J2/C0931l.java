package p047J2;

import android.telephony.PhoneStateListener;
import android.util.Log;

/* JADX INFO: renamed from: J2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0931l extends PhoneStateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0932m f3606a;

    public C0931l(C0932m c0932m) {
        this.f3606a = c0932m;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i4, String str) {
        Log.d("DroidLab.SmartEar", "PhoneStateListener onCallStateChanged: state=" + i4);
        this.f3606a.m1745a();
    }
}
