package p018D2;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.util.Log;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import p028F2.AbstractC0481H;

/* JADX INFO: renamed from: D2.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0197K extends MediaController.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f630a;

    public /* synthetic */ C0197K(int i4) {
        this.f630a = i4;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        switch (this.f630a) {
            case 0:
                int i4 = C0205M.f657a;
                C0205M.m519m();
                break;
            default:
                AbstractC0481H.m1072c();
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        switch (this.f630a) {
            case 0:
                int i4 = C0205M.f657a;
                C0205M.m519m();
                break;
            default:
                AbstractC0481H.m1072c();
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public void onSessionDestroyed() {
        MediaSessionManager mediaSessionManager;
        switch (this.f630a) {
            case 0:
                int i4 = C0205M.f657a;
                Context context = C0205M.f659c;
                if (context != null && (mediaSessionManager = C0205M.f673q) != null) {
                    try {
                        C0205M.m507a(C0205M.m514h(mediaSessionManager.getActiveSessions(new ComponentName(context, (Class<?>) SidetapNotificationListener.class))));
                    } catch (Exception e2) {
                        Log.w("DroidLab.AudioScreen", "Unable to refresh media sessions", e2);
                        C0205M.m507a(null);
                        return;
                    }
                }
                break;
            default:
                super.onSessionDestroyed();
                break;
        }
    }
}
