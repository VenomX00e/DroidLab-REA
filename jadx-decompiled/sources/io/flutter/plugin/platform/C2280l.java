package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: io.flutter.plugin.platform.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2280l extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public final InputMethodManager f7844a;

    public C2280l(Context context, InputMethodManager inputMethodManager) {
        super(context);
        this.f7844a = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        return new C2280l(super.createDisplayContext(display), this.f7844a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return "input_method".equals(str) ? this.f7844a : super.getSystemService(str);
    }
}
