package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: io.flutter.plugin.platform.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2281m extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public final WindowManagerC2285q f7845a;

    /* JADX INFO: renamed from: b */
    public WindowManagerC2285q f7846b;

    /* JADX INFO: renamed from: c */
    public final Context f7847c;

    public C2281m(Context context, WindowManagerC2285q windowManagerC2285q, Context context2) {
        super(context);
        this.f7845a = windowManagerC2285q;
        this.f7847c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i4 = 0; i4 < stackTrace.length && i4 < 11; i4++) {
            if (stackTrace[i4].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i4].getMethodName().equals("<init>")) {
                return this.f7847c.getSystemService(str);
            }
        }
        if (this.f7846b == null) {
            this.f7846b = this.f7845a;
        }
        return this.f7846b;
    }
}
