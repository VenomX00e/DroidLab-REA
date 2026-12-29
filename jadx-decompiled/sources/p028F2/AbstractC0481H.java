package p028F2;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.ambient.StandByActivity;
import java.util.List;
import p005B.AbstractC0025a;
import p018D2.C0197K;
import p018D2.RunnableC0193J;
import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0481H {

    /* JADX INFO: renamed from: a */
    public static final C0870Q f2246a;

    /* JADX INFO: renamed from: b */
    public static final C0870Q f2247b;

    /* JADX INFO: renamed from: c */
    public static MediaController f2248c;

    /* JADX INFO: renamed from: d */
    public static final Handler f2249d;

    /* JADX INFO: renamed from: e */
    public static boolean f2250e;

    /* JADX INFO: renamed from: f */
    public static final C0197K f2251f;

    /* JADX INFO: renamed from: g */
    public static final RunnableC0193J f2252g;

    static {
        C0870Q c0870qM1659a = AbstractC0860G.m1659a(null);
        f2246a = c0870qM1659a;
        f2247b = c0870qM1659a;
        f2249d = new Handler(Looper.getMainLooper());
        f2251f = new C0197K(1);
        f2252g = new RunnableC0193J(2);
    }

    /* JADX INFO: renamed from: a */
    public static void m1070a(StandByActivity standByActivity) {
        String message;
        String str;
        if (SidetapNotificationListener.f6865k == null) {
            return;
        }
        Object systemService = standByActivity.getSystemService("media_session");
        Object obj = null;
        MediaController mediaController = null;
        MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
        if (mediaSessionManager == null) {
            return;
        }
        try {
            List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(new ComponentName(standByActivity, (Class<?>) SidetapNotificationListener.class));
            AbstractC3284h.m5897d(activeSessions, "getActiveSessions(...)");
            if (!activeSessions.isEmpty()) {
                for (Object obj2 : activeSessions) {
                    PlaybackState playbackState = ((MediaController) obj2).getPlaybackState();
                    if (playbackState != null && playbackState.getState() == 3) {
                        obj = obj2;
                        break;
                    }
                }
                mediaController = (MediaController) obj;
                if (mediaController == null) {
                    mediaController = activeSessions.get(0);
                }
            }
            if (!AbstractC3284h.m5894a(mediaController, f2248c)) {
                m1071b();
                f2248c = mediaController;
                try {
                    MediaController mediaController2 = f2248c;
                    if (mediaController2 != null) {
                        mediaController2.registerCallback(f2251f);
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to register callback: ", e2.getMessage(), "MediaMonitor");
                }
            }
            m1072c();
        } catch (SecurityException e4) {
            message = e4.getMessage();
            str = "No permission to get active sessions: ";
            AbstractC0025a.m60v(str, message, "MediaMonitor");
        } catch (Exception e5) {
            message = e5.getMessage();
            str = "Error refreshing controller: ";
            AbstractC0025a.m60v(str, message, "MediaMonitor");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1071b() {
        try {
            MediaController mediaController = f2248c;
            if (mediaController != null) {
                mediaController.unregisterCallback(f2251f);
            }
        } catch (Exception e2) {
            AbstractC0025a.m60v("Failed to unregister callback: ", e2.getMessage(), "MediaMonitor");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1072c() {
        String string;
        String string2;
        Bitmap bitmap;
        MediaController mediaController = f2248c;
        C0870Q c0870q = f2246a;
        if (mediaController == null) {
            c0870q.m1670f(null);
            return;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        Integer numValueOf = playbackState != null ? Integer.valueOf(playbackState.getState()) : null;
        if (playbackState == null || ((numValueOf == null || numValueOf.intValue() != 3) && (numValueOf == null || numValueOf.intValue() != 2))) {
            c0870q.m1670f(null);
            return;
        }
        boolean z4 = numValueOf != null && numValueOf.intValue() == 3;
        MediaMetadata metadata = mediaController.getMetadata();
        if (metadata == null || (string = metadata.getString("android.media.metadata.TITLE")) == null) {
            string = "Unknown Track";
        }
        String str = string;
        if (metadata == null || (string2 = metadata.getString("android.media.metadata.ARTIST")) == null) {
            string2 = "Unknown Artist";
        }
        String str2 = string2;
        if (metadata != null && (bitmap = metadata.getBitmap("android.media.metadata.ALBUM_ART")) != null) {
            bitmap = bitmap;
        } else if (metadata != null) {
            Bitmap bitmap2 = metadata.getBitmap("android.media.metadata.ART");
            bitmap = bitmap2;
        } else {
            bitmap = null;
        }
        C0483I c0483i = new C0483I(z4, str, str2, bitmap, playbackState.getPosition(), metadata != null ? metadata.getLong("android.media.metadata.DURATION") : -1L);
        c0870q.getClass();
        c0870q.m1671g(null, c0483i);
    }
}
