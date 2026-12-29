package io.flutter.plugin.platform;

import android.view.View;
import p018D2.RunnableC0217P;

/* JADX INFO: renamed from: io.flutter.plugin.platform.c */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC2271c implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f7801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2272d f7802b;

    public ViewOnSystemUiVisibilityChangeListenerC2271c(C2272d c2272d, View view) {
        this.f7802b = c2272d;
        this.f7801a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i4) {
        this.f7801a.post(new RunnableC0217P(i4, 2, this));
    }
}
