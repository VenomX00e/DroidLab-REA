package p047J2;

import android.telephony.TelephonyCallback;
import android.util.Log;

/* JADX INFO: renamed from: J2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0929j extends TelephonyCallback implements TelephonyCallback.CallStateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0932m f3604a;

    public C0929j(C0932m c0932m) {
        this.f3604a = c0932m;
    }

    public final void onCallStateChanged(int i4) {
        Log.d("DroidLab.SmartEar", "TelephonyCallback onCallStateChanged: state=" + i4);
        this.f3604a.m1745a();
    }
}
