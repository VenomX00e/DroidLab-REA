package p069O2;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p074P2.C1234c;
import p106Y2.C1486a;

/* JADX INFO: renamed from: O2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1165b implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractActivityC1166c f4340a;

    public C1165b(AbstractActivityC1166c abstractActivityC1166c) {
        this.f4340a = abstractActivityC1166c;
    }

    public final void onBackCancelled() {
        AbstractActivityC1166c abstractActivityC1166c = this.f4340a;
        if (abstractActivityC1166c.m2103j("cancelBackGesture")) {
            C1169f c1169f = abstractActivityC1166c.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                c1234c.f4519j.f5173a.m2770a("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC1166c abstractActivityC1166c = this.f4340a;
        if (abstractActivityC1166c.m2103j("commitBackGesture")) {
            C1169f c1169f = abstractActivityC1166c.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                c1234c.f4519j.f5173a.m2770a("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC1166c abstractActivityC1166c = this.f4340a;
        if (abstractActivityC1166c.m2103j("updateBackGestureProgress")) {
            C1169f c1169f = abstractActivityC1166c.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                c1234c.f4519j.f5173a.m2770a("updateBackGestureProgress", C1486a.m2649a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC1166c abstractActivityC1166c = this.f4340a;
        if (abstractActivityC1166c.m2103j("startBackGesture")) {
            C1169f c1169f = abstractActivityC1166c.f4343j;
            c1169f.m2108c();
            C1234c c1234c = c1169f.f4349b;
            if (c1234c != null) {
                c1234c.f4519j.f5173a.m2770a("startBackGesture", C1486a.m2649a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }
}
