package p018D2;

import android.media.session.MediaController;
import android.widget.SeekBar;
import android.widget.TextView;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0189I implements SeekBar.OnSeekBarChangeListener {
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i4, boolean z4) {
        TextView textView;
        AbstractC3284h.m5898e(seekBar, "seekBar");
        if (!z4 || C0205M.f677u <= 0 || (textView = C0205M.f669m) == null) {
            return;
        }
        int i5 = C0205M.f657a;
        long j4 = C0205M.f677u;
        textView.setText(C0205M.m510d((((long) i4) * j4) / ((long) 1000), j4));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        AbstractC3284h.m5898e(seekBar, "seekBar");
        C0205M.f676t = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        MediaController mediaController;
        MediaController.TransportControls transportControls;
        AbstractC3284h.m5898e(seekBar, "seekBar");
        if (C0205M.f678v && C0205M.f677u > 0 && (mediaController = C0205M.f674r) != null && (transportControls = mediaController.getTransportControls()) != null) {
            transportControls.seekTo((C0205M.f677u * ((long) seekBar.getProgress())) / ((long) 1000));
        }
        C0205M.f676t = false;
        int i4 = C0205M.f657a;
        C0205M.m520n();
    }
}
