package p018D2;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import p028F2.AbstractC0481H;
import p037H2.C0763a;
import p037H2.C0764b;
import p037H2.C0765c;
import p037H2.C0766d;
import p037H2.C0767e;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.C */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0165C implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f444i;

    public /* synthetic */ C0165C(int i4) {
        this.f444i = i4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        MediaController.TransportControls transportControls3;
        MediaController.TransportControls transportControls4;
        switch (this.f444i) {
            case 0:
                MediaController mediaController = C0205M.f674r;
                if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                    transportControls.skipToPrevious();
                }
                return C2246m.f7694a;
            case 1:
                MediaController mediaController2 = C0205M.f674r;
                if (mediaController2 != null) {
                    PlaybackState playbackState = mediaController2.getPlaybackState();
                    if (playbackState == null || playbackState.getState() != 3) {
                        mediaController2.getTransportControls().play();
                    } else {
                        mediaController2.getTransportControls().pause();
                    }
                }
                return C2246m.f7694a;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                MediaController mediaController3 = C0205M.f674r;
                if (mediaController3 != null && (transportControls2 = mediaController3.getTransportControls()) != null) {
                    transportControls2.skipToNext();
                }
                return C2246m.f7694a;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC0363v2.m852b();
                return C2246m.f7694a;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return 24;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                MediaController mediaController4 = AbstractC0481H.f2248c;
                if (mediaController4 != null && (transportControls3 = mediaController4.getTransportControls()) != null) {
                    transportControls3.skipToPrevious();
                }
                return C2246m.f7694a;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                MediaController mediaController5 = AbstractC0481H.f2248c;
                if (mediaController5 != null) {
                    PlaybackState playbackState2 = mediaController5.getPlaybackState();
                    Integer numValueOf = playbackState2 != null ? Integer.valueOf(playbackState2.getState()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 3) {
                        mediaController5.getTransportControls().pause();
                    } else {
                        mediaController5.getTransportControls().play();
                    }
                }
                return C2246m.f7694a;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                MediaController mediaController6 = AbstractC0481H.f2248c;
                if (mediaController6 != null && (transportControls4 = mediaController6.getTransportControls()) != null) {
                    transportControls4.skipToNext();
                }
                return C2246m.f7694a;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return new C0763a(1);
            case 9:
                return new C0765c(3);
            case 10:
                return new C0765c(1);
            case 11:
                return new C0767e(1);
            case 12:
                return new C0766d(4);
            case 13:
                return new C0764b(1);
            case 14:
                return new C0764b(3);
            case 15:
                return new C0766d(5);
            case 16:
                return new C0764b(5);
            case 17:
                return new C0766d(2);
            case 18:
                return new C0765c(7);
            case 19:
                return new C0766d(0);
            case 20:
                return new C0766d(3);
            case 21:
                return new C0764b(4);
            case 22:
                return new C0763a(0);
            case 23:
                return new C0763a(2);
            case 24:
                return new C0767e(0);
            case 25:
                return new C0764b(2);
            case 26:
                return new C0764b(0);
            case 27:
                return new C0765c(8);
            case 28:
                return new C0766d(1);
            default:
                return new C0765c(4);
        }
    }
}
