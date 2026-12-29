package p018D2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.L2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0204L2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f655i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0231S2 f656j;

    public /* synthetic */ RunnableC0204L2(C0231S2 c0231s2, int i4) {
        this.f655i = i4;
        this.f656j = c0231s2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180 A[Catch: all -> 0x00d8, TryCatch #2 {all -> 0x00d8, blocks: (B:36:0x0084, B:40:0x0093, B:41:0x00a9, B:43:0x00af, B:45:0x00c0, B:47:0x00ca, B:49:0x00d4, B:52:0x00db, B:54:0x00e6, B:56:0x00f3, B:58:0x00f7, B:60:0x00fb, B:62:0x00ff, B:63:0x0103, B:75:0x0134, B:76:0x013c, B:78:0x0141, B:81:0x014b, B:83:0x0150, B:91:0x0168, B:93:0x016c, B:95:0x0170, B:97:0x0176, B:99:0x017d, B:100:0x0180, B:86:0x015a, B:101:0x0183, B:104:0x018d, B:66:0x010f, B:69:0x011a, B:70:0x011f, B:73:0x012e), top: B:158:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x0166  */
    /* JADX WARN: Code duplicated, block: B:91:0x0168 A[Catch: all -> 0x00d8, TryCatch #2 {all -> 0x00d8, blocks: (B:36:0x0084, B:40:0x0093, B:41:0x00a9, B:43:0x00af, B:45:0x00c0, B:47:0x00ca, B:49:0x00d4, B:52:0x00db, B:54:0x00e6, B:56:0x00f3, B:58:0x00f7, B:60:0x00fb, B:62:0x00ff, B:63:0x0103, B:75:0x0134, B:76:0x013c, B:78:0x0141, B:81:0x014b, B:83:0x0150, B:91:0x0168, B:93:0x016c, B:95:0x0170, B:97:0x0176, B:99:0x017d, B:100:0x0180, B:86:0x015a, B:101:0x0183, B:104:0x018d, B:66:0x010f, B:69:0x011a, B:70:0x011f, B:73:0x012e), top: B:158:0x0084 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zContainsKey;
        C0224Q2 c0224q2;
        Object next;
        C0224Q2 c0224q3;
        MediaController mediaController;
        PlaybackState playbackState;
        int i4;
        switch (this.f655i) {
            case 0:
                this.f656j.m574p();
                return;
            default:
                C0231S2 c0231s2 = this.f656j;
                C0216O2 c0216o2M571m = c0231s2.m571m();
                synchronized (c0231s2.f857c) {
                    zContainsKey = c0231s2.f857c.containsKey("__droidlab_preview__");
                }
                boolean zM566g = c0231s2.m566g(zContainsKey);
                int i5 = 0;
                boolean z4 = true;
                boolean z5 = zM566g && (c0216o2M571m.f757a.equals("battery") || c0216o2M571m.f757a.equals("auto") || c0216o2M571m.f757a.equals("both"));
                if (!zM566g || (!c0216o2M571m.f757a.equals("playback") && !c0216o2M571m.f757a.equals("auto") && !c0216o2M571m.f757a.equals("both"))) {
                    z4 = false;
                }
                c0231s2.m563d(z5);
                c0231s2.m564e(z4);
                if (z5 && c0231s2.f863i == null) {
                    try {
                        Intent intentRegisterReceiver = c0231s2.f855a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                        if (intentRegisterReceiver != null) {
                            c0231s2.m578t(intentRegisterReceiver);
                        }
                        break;
                    } catch (Exception unused) {
                    }
                }
                synchronized (c0231s2.f857c) {
                    try {
                        c0224q2 = (C0224Q2) c0231s2.f857c.get("__droidlab_preview__");
                        if (c0224q2 == null) {
                            Collection collectionValues = c0231s2.f857c.values();
                            AbstractC3284h.m5897d(collectionValues, "<get-values>(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : collectionValues) {
                                C0224Q2 c0224q4 = (C0224Q2) obj;
                                if (!AbstractC3284h.m5894a(c0224q4.f800a, "__droidlab_preview__") && !AbstractC3284h.m5894a(c0224q4.f800a, "__droidlab_battery__") && !AbstractC3284h.m5894a(c0224q4.f800a, "__droidlab_playback__")) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            while (i5 < size) {
                                Object obj2 = arrayList.get(i5);
                                i5++;
                                C0224Q2 c0224q5 = (C0224Q2) obj2;
                                if (!c0216o2M571m.f773q || c0224q5.f804e || (i4 = c0224q5.f803d) <= 0 || c0224q5.f802c < i4) {
                                    arrayList2.add(obj2);
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    long j4 = ((C0224Q2) next).f806g;
                                    do {
                                        Object next2 = it.next();
                                        long j5 = ((C0224Q2) next2).f806g;
                                        if (j4 < j5) {
                                            next = next2;
                                            j4 = j5;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            c0224q2 = (C0224Q2) next;
                            String str = c0216o2M571m.f757a;
                            switch (str.hashCode()) {
                                case -331239923:
                                    if (str.equals("battery")) {
                                        c0224q3 = c0231s2.f863i;
                                        c0224q2 = c0224q3;
                                    }
                                    break;
                                case 3005871:
                                    if (str.equals("auto")) {
                                        if (c0224q2 == null) {
                                            if (c0231s2.f867m != null || (mediaController = c0231s2.f866l) == null || (playbackState = mediaController.getPlaybackState()) == null || playbackState.getState() != 3) {
                                                c0224q3 = c0231s2.f863i;
                                            } else {
                                                c0224q3 = c0231s2.f867m;
                                            }
                                            c0224q2 = c0224q3;
                                        }
                                    }
                                    break;
                                case 3029889:
                                    if (str.equals("both")) {
                                        if (c0224q2 == null) {
                                            if (c0231s2.f867m != null) {
                                                c0224q3 = c0231s2.f863i;
                                            } else {
                                                c0224q3 = c0231s2.f863i;
                                            }
                                            c0224q2 = c0224q3;
                                        }
                                    }
                                    break;
                                case 1879168539:
                                    if (str.equals("playback")) {
                                        c0224q3 = c0231s2.f867m;
                                        c0224q2 = c0224q3;
                                    }
                                    break;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                boolean zM5894a = AbstractC3284h.m5894a(c0224q2 != null ? c0224q2.f800a : null, "__droidlab_preview__");
                if (c0224q2 == null || !c0231s2.m566g(zM5894a)) {
                    c0231s2.m574p();
                    return;
                }
                C0228S c0228s = c0231s2.f858d;
                Context context = TapAccessibilityService.f6868F;
                int i6 = context != null ? 2032 : 2038;
                if (context == null) {
                    context = c0231s2.f855a;
                }
                if (c0228s == null) {
                    C0228S c0228s2 = new C0228S(context, 1);
                    c0231s2.f858d = c0228s2;
                    c0228s2.f817m = c0224q2;
                    c0228s2.f818n = c0216o2M571m;
                    c0228s2.invalidate();
                    try {
                        c0231s2.m565f().addView(c0228s2, c0231s2.m567h(c0216o2M571m, i6));
                        c0231s2.m577s(c0228s2);
                        return;
                    } catch (Exception unused2) {
                        c0231s2.f858d = null;
                        return;
                    }
                }
                ViewGroup.LayoutParams layoutParams = c0228s.getLayoutParams();
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                if (layoutParams2 == null || layoutParams2.type == i6) {
                    c0228s.f817m = c0224q2;
                    c0228s.f818n = c0216o2M571m;
                    c0228s.invalidate();
                    try {
                        WindowManager windowManagerM565f = c0231s2.m565f();
                        if (layoutParams2 != null) {
                            i6 = layoutParams2.type;
                        }
                        windowManagerM565f.updateViewLayout(c0228s, c0231s2.m567h(c0216o2M571m, i6));
                        return;
                    } catch (Exception unused3) {
                        c0231s2.m574p();
                        return;
                    }
                }
                c0231s2.m574p();
                C0228S c0228s3 = new C0228S(context, 1);
                c0231s2.f858d = c0228s3;
                c0228s3.f817m = c0224q2;
                c0228s3.f818n = c0216o2M571m;
                c0228s3.invalidate();
                try {
                    c0231s2.m565f().addView(c0228s3, c0231s2.m567h(c0216o2M571m, i6));
                    c0231s2.m577s(c0228s3);
                    return;
                } catch (Exception unused4) {
                    c0231s2.f858d = null;
                    return;
                }
        }
    }
}
