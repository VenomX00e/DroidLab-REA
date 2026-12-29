package p013C2;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import p018D2.AbstractC0225R0;
import p018D2.AbstractC0262a1;
import p018D2.AbstractC0363v2;
import p018D2.AbstractC0370x1;
import p018D2.C0205M;
import p018D2.C0214O0;
import p018D2.C0249X0;
import p018D2.C0307j1;
import p018D2.C0337p1;
import p018D2.C0359u2;
import p018D2.C0366w1;
import p024E3.AbstractC0437g;
import p156j3.AbstractC2349l;
import p159k1.C2412i;
import p162l.C2501q;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.I */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0083I implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f233i;

    public /* synthetic */ RunnableC0083I(int i4) {
        this.f233i = i4;
    }

    /* JADX INFO: renamed from: a */
    private final void m171a() {
    }

    /* JADX WARN: Code duplicated, block: B:103:0x015d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        String packageName;
        String string;
        WindowManager windowManager;
        int i4 = 0;
        switch (this.f233i) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
                AbstractC2686a.m5181M();
                break;
            case 1:
                TapAccessibilityService.m4139c();
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                int i5 = C0205M.f657a;
                Context context = C0205M.f659c;
                if (context != null) {
                    MediaController mediaController = C0205M.f674r;
                    if (mediaController != null) {
                        MediaMetadata metadata = mediaController.getMetadata();
                        PlaybackState playbackState = mediaController.getPlaybackState();
                        long actions = playbackState != null ? playbackState.getActions() : 0L;
                        TextView textView = C0205M.f666j;
                        if (textView != null) {
                            if (metadata == null || (string = metadata.getString("android.media.metadata.TITLE")) == null) {
                                string = context.getString(R.string.audio_screen_unknown_title);
                                AbstractC3284h.m5897d(string, "getString(...)");
                            } else {
                                if (AbstractC0437g.m1019r0(string)) {
                                    string = null;
                                }
                                if (string == null) {
                                    string = context.getString(R.string.audio_screen_unknown_title);
                                    AbstractC3284h.m5897d(string, "getString(...)");
                                }
                            }
                            textView.setText(string);
                        }
                        TextView textView2 = C0205M.f667k;
                        if (textView2 != null) {
                            if (metadata == null || (packageName = metadata.getString("android.media.metadata.ARTIST")) == null) {
                                if (metadata != null || (packageName = metadata.getString("android.media.metadata.ALBUM")) == null || AbstractC0437g.m1019r0(packageName)) {
                                    packageName = null;
                                }
                                if (packageName == null) {
                                    packageName = mediaController.getPackageName();
                                }
                            } else {
                                if (AbstractC0437g.m1019r0(packageName)) {
                                    packageName = null;
                                }
                                if (packageName == null) {
                                    if (metadata != null) {
                                        packageName = null;
                                    } else {
                                        packageName = null;
                                    }
                                    if (packageName == null) {
                                        packageName = mediaController.getPackageName();
                                    }
                                }
                            }
                            textView2.setText(packageName);
                        }
                        if (metadata == null || (bitmap = metadata.getBitmap("android.media.metadata.ALBUM_ART")) == null) {
                            bitmap = metadata != null ? metadata.getBitmap("android.media.metadata.ART") : null;
                        }
                        if (bitmap != null) {
                            ImageView imageView = C0205M.f665i;
                            if (imageView != null) {
                                imageView.setPadding(0, 0, 0, 0);
                            }
                            ImageView imageView2 = C0205M.f665i;
                            if (imageView2 != null) {
                                imageView2.setImageTintList(null);
                            }
                            ImageView imageView3 = C0205M.f665i;
                            if (imageView3 != null) {
                                imageView3.setImageBitmap(bitmap);
                            }
                        } else {
                            ImageView imageView4 = C0205M.f665i;
                            if (imageView4 != null) {
                                imageView4.setPadding(C0205M.m509c(context, 9.0f), C0205M.m509c(context, 9.0f), C0205M.m509c(context, 9.0f), C0205M.m509c(context, 9.0f));
                            }
                            ImageView imageView5 = C0205M.f665i;
                            if (imageView5 != null) {
                                imageView5.setImageResource(R.drawable.ic_play_pause);
                            }
                            ImageView imageView6 = C0205M.f665i;
                            if (imageView6 != null) {
                                imageView6.setImageTintList(ColorStateList.valueOf(C0205M.f657a));
                            }
                        }
                        long j4 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : -1L;
                        C0205M.f677u = j4;
                        C0205M.f678v = (256 & actions) != 0 && j4 > 0;
                        C0205M.m515i(C0205M.f670n, (16 & actions) != 0);
                        C0205M.m515i(C0205M.f671o, (518 & actions) != 0);
                        C0205M.m515i(C0205M.f672p, (32 & actions) != 0);
                        SeekBar seekBar = C0205M.f668l;
                        if (seekBar != null) {
                            seekBar.setEnabled(C0205M.f678v);
                        }
                        SeekBar seekBar2 = C0205M.f668l;
                        if (seekBar2 != null) {
                            seekBar2.setAlpha(C0205M.f678v ? 1.0f : 0.6f);
                        }
                        ImageButton imageButton = C0205M.f671o;
                        if (imageButton != null) {
                            imageButton.setImageResource((playbackState == null || playbackState.getState() != 3) ? R.drawable.ic_audio_screen_play : R.drawable.ic_audio_screen_pause);
                        }
                        C0205M.m520n();
                    } else {
                        C0205M.m516j();
                    }
                    break;
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ArrayList arrayList = AbstractC0225R0.f808b;
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    AbstractC0225R0.m529e((C0214O0) obj);
                }
                arrayList.clear();
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ArrayList arrayList2 = AbstractC0262a1.f1032b;
                int size2 = arrayList2.size();
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    AbstractC0262a1.m611f((C0249X0) obj2);
                }
                arrayList2.clear();
                AbstractC0262a1.m618m();
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                ArrayList arrayList3 = C0337p1.f1583c;
                AppWidgetHost appWidgetHost = C0337p1.f1581a;
                Context context2 = GestureDetectionService.f6738R0;
                if (context2 == null) {
                    context2 = TapAccessibilityService.f6868F;
                }
                if (context2 != null) {
                    WindowManager windowManager2 = (WindowManager) C0337p1.m773u(context2).f7683i;
                    FrameLayout frameLayout = C0337p1.f1588h;
                    if (frameLayout != null) {
                        try {
                            try {
                                windowManager2.removeView(frameLayout);
                            } catch (Exception unused) {
                                Object systemService = context2.getSystemService("window");
                                WindowManager windowManager3 = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                                if (windowManager3 != null) {
                                    windowManager3.removeView(frameLayout);
                                }
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                        C0337p1.f1588h = null;
                        C0337p1.f1590j = false;
                    }
                    Iterator it = AbstractC2349l.m4560f0(arrayList3).iterator();
                    while (it.hasNext()) {
                        C0337p1.m761i(context2, (C0307j1) it.next());
                    }
                }
                arrayList3.clear();
                C0337p1.m749P();
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C0366w1 c0366w1 = AbstractC0370x1.f1846b;
                if (c0366w1 != null && (windowManager = AbstractC0370x1.f1845a) != null && !AbstractC0370x1.f1848d) {
                    AbstractC0370x1.f1848d = true;
                    try {
                        ViewGroup.LayoutParams layoutParams = c0366w1.getLayoutParams();
                        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                        if (layoutParams2 != null) {
                            layoutParams2.flags |= 16;
                            windowManager.updateViewLayout(c0366w1, layoutParams2);
                        }
                    } catch (Exception e2) {
                        Log.e("DroidLab.MultiFinger", "Error setting FLAG_NOT_TOUCHABLE during dismiss", e2);
                    }
                    c0366w1.animate().alpha(0.0f).setDuration(200L).withEndAction(new RunnableC0095V(c0366w1, 7, windowManager)).start();
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C0359u2 c0359u2 = AbstractC0363v2.f1821b;
                if (c0359u2 != null) {
                    c0359u2.setVisibility(0);
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                break;
            default:
                int i6 = AlarmManagerSchedulerBroadcastReceiver.f6449a;
                break;
        }
    }

    public /* synthetic */ RunnableC0083I(TapAccessibilityService tapAccessibilityService) {
        this.f233i = 1;
    }

    public /* synthetic */ RunnableC0083I(C2501q c2501q, int i4) {
        this.f233i = 8;
    }
}
