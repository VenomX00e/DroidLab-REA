package p113a1;

import android.view.View;
import com.lightsourcelabs.droidlab.R;
import java.util.Objects;
import p124c1.AbstractC1854a;
import p176o.C2590I;

/* JADX INFO: renamed from: a1.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1628v {
    /* JADX INFO: renamed from: a */
    public static void m3180a(View view, InterfaceC1631y interfaceC1631y) {
        C2590I c2590i = (C2590I) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c2590i == null) {
            c2590i = new C2590I(0);
            view.setTag(R.id.tag_unhandled_key_listeners, c2590i);
        }
        Objects.requireNonNull(interfaceC1631y);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC1627u = new ViewOnUnhandledKeyEventListenerC1627u();
        c2590i.put(interfaceC1631y, viewOnUnhandledKeyEventListenerC1627u);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC1627u);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3181b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3182c(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3183d(View view) {
        return view.isScreenReaderFocusable();
    }

    /* JADX INFO: renamed from: e */
    public static void m3184e(View view, InterfaceC1631y interfaceC1631y) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C2590I c2590i = (C2590I) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c2590i == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c2590i.get(interfaceC1631y)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m3185f(View view, int i4) {
        return (T) view.requireViewById(i4);
    }

    /* JADX INFO: renamed from: g */
    public static void m3186g(View view, boolean z4) {
        view.setAccessibilityHeading(z4);
    }

    /* JADX INFO: renamed from: h */
    public static void m3187h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public static void m3188i(View view, AbstractC1854a abstractC1854a) {
        view.setAutofillId(null);
    }

    /* JADX INFO: renamed from: j */
    public static void m3189j(View view, boolean z4) {
        view.setScreenReaderFocusable(z4);
    }
}
