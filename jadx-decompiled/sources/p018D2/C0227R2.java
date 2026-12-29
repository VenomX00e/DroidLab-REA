package p018D2;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: renamed from: D2.R2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0227R2 extends MediaController.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0231S2 f812a;

    public C0227R2(C0231S2 c0231s2) {
        this.f812a = c0231s2;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        this.f812a.m579u();
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        this.f812a.m579u();
    }
}
