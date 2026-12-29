package p018D2;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Trace;
import android.text.format.DateFormat;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p028F2.AbstractC0481H;
import p098W0.AbstractC1435h;
import p159k1.C2412i;
import p173n1.C2564i;

/* JADX INFO: renamed from: D2.J */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0193J implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f570i;

    @Override // java.lang.Runnable
    public final void run() {
        PlaybackState playbackState;
        switch (this.f570i) {
            case 0:
                Context context = C0205M.f659c;
                if (context == null) {
                    return;
                }
                Date date = new Date();
                TextView textView = C0205M.f663g;
                if (textView != null) {
                    textView.setText(DateFormat.getTimeFormat(context).format(date));
                }
                Locale locale = Locale.getDefault();
                String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, "EEE MMM d");
                TextView textView2 = C0205M.f664h;
                if (textView2 != null) {
                    textView2.setText(new SimpleDateFormat(bestDateTimePattern, locale).format(date));
                }
                C0205M.f658b.postDelayed(this, 1000L);
                return;
            case 1:
                if (C0205M.f661e == null) {
                    return;
                }
                if (!C0205M.f676t) {
                    int i4 = C0205M.f657a;
                    C0205M.m520n();
                }
                C0205M.f658b.postDelayed(this, 500L);
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                if (AbstractC0481H.f2250e) {
                    MediaController mediaController = AbstractC0481H.f2248c;
                    if (mediaController != null && (playbackState = mediaController.getPlaybackState()) != null && playbackState.getState() == 3) {
                        AbstractC0481H.m1072c();
                    }
                    AbstractC0481H.f2249d.postDelayed(this, 1000L);
                    return;
                }
                return;
            default:
                try {
                    int i5 = AbstractC1435h.f5056a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C2564i.f8807k != null) {
                        C2564i.m4963a().m4965c();
                        break;
                    }
                    return;
                } finally {
                    int i6 = AbstractC1435h.f5056a;
                    Trace.endSection();
                }
        }
    }
}
