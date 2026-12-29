package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final C2269a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private AbstractC2279k rootView;
    private boolean startFocused;
    private final C2282n state;
    private int viewId;

    public SingleViewPresentation(Context context, Display display, InterfaceC2273e interfaceC2273e, C2269a c2269a, int i4, View.OnFocusChangeListener onFocusChangeListener) {
        super(new C2280l(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c2269a;
        this.viewId = i4;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        this.state = new C2282n();
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    public C2282n detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        return this.state;
    }

    public InterfaceC2273e getView() {
        this.state.getClass();
        return null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C2282n c2282n = this.state;
        if (c2282n.f7849b == null) {
            c2282n.f7849b = new C2278j(getContext());
        }
        if (this.state.f7848a == null) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            C2282n c2282n2 = this.state;
            c2282n2.f7848a = new WindowManagerC2285q(windowManager, c2282n2.f7849b);
        }
        this.container = new FrameLayout(getContext());
        new C2281m(getContext(), this.state.f7848a, this.outerContext);
        this.state.getClass();
        throw null;
    }

    public SingleViewPresentation(Context context, Display display, C2269a c2269a, C2282n c2282n, View.OnFocusChangeListener onFocusChangeListener, boolean z4) {
        super(new C2280l(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c2269a;
        this.state = c2282n;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z4;
    }
}
