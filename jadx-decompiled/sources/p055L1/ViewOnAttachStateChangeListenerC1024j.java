package p055L1;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import p035H.C0662E0;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: L1.j */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1024j implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3850i = 0;

    /* JADX INFO: renamed from: j */
    public final Object f3851j;

    /* JADX INFO: renamed from: k */
    public final Object f3852k;

    public ViewOnAttachStateChangeListenerC1024j(C1025k c1025k, Activity activity) {
        AbstractC3284h.m5898e(c1025k, "sidecarCompat");
        this.f3851j = c1025k;
        this.f3852k = new WeakReference(activity);
    }

    /* JADX INFO: renamed from: a */
    private final void m1889a(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f3850i) {
            case 0:
                AbstractC3284h.m5898e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f3852k).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((C1025k) this.f3851j).m1892c(iBinder, activity);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws IllegalAccessException, InvocationTargetException {
        switch (this.f3850i) {
            case 0:
                AbstractC3284h.m5898e(view, "view");
                break;
            default:
                ((View) this.f3851j).removeOnAttachStateChangeListener(this);
                ((C0662E0) this.f3852k).m1278s();
                break;
        }
    }

    public ViewOnAttachStateChangeListenerC1024j(View view, C0662E0 c0662e0) {
        this.f3851j = view;
        this.f3852k = c0662e0;
    }
}
