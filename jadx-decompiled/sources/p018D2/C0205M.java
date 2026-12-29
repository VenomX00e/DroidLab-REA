package p018D2;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p005B.AbstractC0025a;
import p013C2.RunnableC0083I;
import p156j3.AbstractC2349l;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0205M {

    /* JADX INFO: renamed from: c */
    public static Context f659c;

    /* JADX INFO: renamed from: d */
    public static WindowManager f660d;

    /* JADX INFO: renamed from: e */
    public static FrameLayout f661e;

    /* JADX INFO: renamed from: f */
    public static boolean f662f;

    /* JADX INFO: renamed from: g */
    public static TextView f663g;

    /* JADX INFO: renamed from: h */
    public static TextView f664h;

    /* JADX INFO: renamed from: i */
    public static ImageView f665i;

    /* JADX INFO: renamed from: j */
    public static TextView f666j;

    /* JADX INFO: renamed from: k */
    public static TextView f667k;

    /* JADX INFO: renamed from: l */
    public static SeekBar f668l;

    /* JADX INFO: renamed from: m */
    public static TextView f669m;

    /* JADX INFO: renamed from: n */
    public static ImageButton f670n;

    /* JADX INFO: renamed from: o */
    public static ImageButton f671o;

    /* JADX INFO: renamed from: p */
    public static ImageButton f672p;

    /* JADX INFO: renamed from: q */
    public static MediaSessionManager f673q;

    /* JADX INFO: renamed from: r */
    public static MediaController f674r;

    /* JADX INFO: renamed from: s */
    public static boolean f675s;

    /* JADX INFO: renamed from: t */
    public static boolean f676t;

    /* JADX INFO: renamed from: v */
    public static boolean f678v;

    /* JADX INFO: renamed from: a */
    public static final int f657a = Color.parseColor("#ADC6FF");

    /* JADX INFO: renamed from: b */
    public static final Handler f658b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u */
    public static long f677u = -1;

    /* JADX INFO: renamed from: w */
    public static final C0197K f679w = new C0197K(0);

    /* JADX INFO: renamed from: x */
    public static final C0173E f680x = new C0173E();

    /* JADX INFO: renamed from: y */
    public static final RunnableC0193J f681y = new RunnableC0193J(0);

    /* JADX INFO: renamed from: z */
    public static final RunnableC0193J f682z = new RunnableC0193J(1);

    /* JADX INFO: renamed from: a */
    public static void m507a(MediaController mediaController) {
        C0197K c0197k = f679w;
        MediaController mediaController2 = f674r;
        if (AbstractC3284h.m5894a(mediaController2 != null ? mediaController2.getSessionToken() : null, mediaController != null ? mediaController.getSessionToken() : null)) {
            m519m();
            return;
        }
        try {
            MediaController mediaController3 = f674r;
            if (mediaController3 != null) {
                mediaController3.unregisterCallback(c0197k);
            }
        } catch (Exception unused) {
        }
        f674r = mediaController;
        if (mediaController != null) {
            try {
                mediaController.registerCallback(c0197k, f658b);
            } catch (Exception e2) {
                Log.w("DroidLab.AudioScreen", "Unable to observe active media", e2);
            }
        }
        m519m();
    }

    /* JADX INFO: renamed from: b */
    public static void m508b() {
        RunnableC0193J runnableC0193J = f681y;
        Handler handler = f658b;
        handler.removeCallbacks(runnableC0193J);
        handler.removeCallbacks(f682z);
        try {
            MediaController mediaController = f674r;
            if (mediaController != null) {
                mediaController.unregisterCallback(f679w);
            }
        } catch (Exception unused) {
        }
        if (f675s) {
            try {
                MediaSessionManager mediaSessionManager = f673q;
                if (mediaSessionManager != null) {
                    mediaSessionManager.removeOnActiveSessionsChangedListener(f680x);
                }
            } catch (Exception unused2) {
            }
        }
        f675s = false;
        f674r = null;
        f673q = null;
        f661e = null;
        f663g = null;
        f664h = null;
        f665i = null;
        f666j = null;
        f667k = null;
        f668l = null;
        f669m = null;
        f670n = null;
        f671o = null;
        f672p = null;
        f677u = -1L;
        f678v = false;
        f676t = false;
        f660d = null;
        f659c = null;
        f662f = false;
    }

    /* JADX INFO: renamed from: c */
    public static int m509c(Context context, float f) {
        return AbstractC3457a.m6021P(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    /* JADX INFO: renamed from: d */
    public static String m510d(long j4, long j5) {
        String strM511e = m511e(j4);
        return j5 > 0 ? AbstractC0025a.m59u(strM511e, " / ", m511e(j5)) : strM511e;
    }

    /* JADX INFO: renamed from: e */
    public static final String m511e(long j4) {
        long j5 = j4 / 1000;
        if (j5 < 0) {
            j5 = 0;
        }
        long j6 = j5 / 3600;
        long j7 = (j5 % 3600) / 60;
        long j8 = j5 % 60;
        return j6 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j8)}, 2));
    }

    /* JADX INFO: renamed from: f */
    public static ImageButton m512f(Context context, int i4, int i5, InterfaceC3202a interfaceC3202a) {
        ImageButton imageButton = new ImageButton(context);
        imageButton.setImageResource(i4);
        imageButton.setImageTintList(ColorStateList.valueOf(f657a));
        imageButton.setContentDescription(context.getString(i5));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(0);
        imageButton.setBackground(gradientDrawable);
        imageButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageButton.setPadding(m509c(context, 5.0f), m509c(context, 5.0f), m509c(context, 5.0f), m509c(context, 5.0f));
        imageButton.setLayoutParams(new LinearLayout.LayoutParams(m509c(context, 30.0f), m509c(context, 30.0f)));
        imageButton.setOnClickListener(new ViewOnClickListenerC0169D(0, interfaceC3202a));
        return imageButton;
    }

    /* JADX INFO: renamed from: g */
    public static void m513g(View view) {
        try {
            if (f661e != view) {
                return;
            }
            view.animate().cancel();
            WindowManager windowManager = f660d;
            if (windowManager != null) {
                windowManager.removeViewImmediate(view);
            }
        } catch (Exception e2) {
            Log.w("DroidLab.AudioScreen", "Unable to remove Audio Screen cleanly", e2);
        } finally {
            m508b();
        }
    }

    /* JADX INFO: renamed from: h */
    public static MediaController m514h(List list) {
        Object next;
        Object obj = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PlaybackState playbackState = ((MediaController) next).getPlaybackState();
            if (playbackState != null && playbackState.getState() == 3) {
                break;
            }
        }
        MediaController mediaController = (MediaController) next;
        if (mediaController != null) {
            return mediaController;
        }
        for (Object obj2 : list) {
            PlaybackState playbackState2 = ((MediaController) obj2).getPlaybackState();
            if (playbackState2 != null && playbackState2.getState() == 2) {
                obj = obj2;
                break;
            }
        }
        MediaController mediaController2 = (MediaController) obj;
        return mediaController2 == null ? (MediaController) AbstractC2349l.m4547S(list) : mediaController2;
    }

    /* JADX INFO: renamed from: i */
    public static void m515i(ImageButton imageButton, boolean z4) {
        if (imageButton != null) {
            imageButton.setEnabled(z4);
        }
        if (imageButton != null) {
            imageButton.setAlpha(z4 ? 1.0f : 0.28f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m516j() {
        Context context = f659c;
        if (context == null) {
            return;
        }
        TextView textView = f666j;
        if (textView != null) {
            textView.setText(context.getString(R.string.audio_screen_no_media));
        }
        TextView textView2 = f667k;
        if (textView2 != null) {
            textView2.setText(context.getString(R.string.audio_screen_start_playback));
        }
        ImageView imageView = f665i;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.ic_play_pause);
        }
        ImageView imageView2 = f665i;
        if (imageView2 != null) {
            imageView2.setImageTintList(ColorStateList.valueOf(f657a));
        }
        f677u = -1L;
        f678v = false;
        SeekBar seekBar = f668l;
        if (seekBar != null) {
            seekBar.setProgress(0);
        }
        SeekBar seekBar2 = f668l;
        if (seekBar2 != null) {
            seekBar2.setEnabled(false);
        }
        SeekBar seekBar3 = f668l;
        if (seekBar3 != null) {
            seekBar3.setAlpha(0.6f);
        }
        TextView textView3 = f669m;
        if (textView3 != null) {
            textView3.setText("--:--");
        }
        m515i(f670n, false);
        m515i(f671o, false);
        m515i(f672p, false);
    }

    /* JADX INFO: renamed from: k */
    public static void m517k() {
        Context context = f659c;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("media_session");
        MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
        f673q = mediaSessionManager;
        if (mediaSessionManager == null) {
            return;
        }
        ComponentName componentName = new ComponentName(context, (Class<?>) SidetapNotificationListener.class);
        try {
            mediaSessionManager.addOnActiveSessionsChangedListener(f680x, componentName, f658b);
            f675s = true;
            m507a(m514h(mediaSessionManager.getActiveSessions(componentName)));
        } catch (SecurityException e2) {
            Log.w("DroidLab.AudioScreen", "Notification access is not available", e2);
            m516j();
        } catch (Exception e4) {
            Log.e("DroidLab.AudioScreen", "Unable to monitor media sessions", e4);
            m516j();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m518l(Context context) {
        AbstractC3284h.m5898e(context, "context");
        f658b.post(new RunnableC0185H(context, 0));
    }

    /* JADX INFO: renamed from: m */
    public static void m519m() {
        f658b.post(new RunnableC0083I(2));
    }

    /* JADX INFO: renamed from: n */
    public static void m520n() {
        MediaController mediaController = f674r;
        PlaybackState playbackState = mediaController != null ? mediaController.getPlaybackState() : null;
        if (playbackState == null || f677u <= 0) {
            SeekBar seekBar = f668l;
            if (seekBar != null) {
                seekBar.setProgress(0);
            }
            TextView textView = f669m;
            if (textView != null) {
                textView.setText("--:--");
                return;
            }
            return;
        }
        long position = playbackState.getPosition();
        if (playbackState.getState() == 3 && playbackState.getLastPositionUpdateTime() > 0) {
            position += (long) (playbackState.getPlaybackSpeed() * (SystemClock.elapsedRealtime() - playbackState.getLastPositionUpdateTime()));
        }
        long jM6060q = AbstractC3457a.m6060q(position, 0L, f677u);
        SeekBar seekBar2 = f668l;
        if (seekBar2 != null) {
            seekBar2.setProgress(AbstractC3457a.m6020O((jM6060q / f677u) * ((double) 1000)));
        }
        TextView textView2 = f669m;
        if (textView2 != null) {
            textView2.setText(m510d(jM6060q, f677u));
        }
    }
}
