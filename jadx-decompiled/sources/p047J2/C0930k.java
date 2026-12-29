package p047J2;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.util.Log;
import p013C2.RunnableC0095V;

/* JADX INFO: renamed from: J2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0930k extends AudioDeviceCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0932m f3605a;

    public C0930k(C0932m c0932m) {
        this.f3605a = c0932m;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0932m c0932m = this.f3605a;
        if (c0932m.m1746c()) {
            Log.d("DroidLab.SmartEar", "Blacklisted audio device connected; suspending Smart Ear routing.");
            c0932m.f3615p = false;
            RunnableC0095V runnableC0095V = c0932m.f3616q;
            if (runnableC0095V != null) {
                c0932m.f3614o.removeCallbacks(runnableC0095V);
            }
            c0932m.f3616q = null;
            if (c0932m.f3613n) {
                c0932m.m1749f();
            }
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
    }
}
