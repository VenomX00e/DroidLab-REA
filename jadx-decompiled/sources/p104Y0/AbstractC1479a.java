package p104Y0;

import android.app.ActivityManager;
import android.text.PrecomputedText;
import android.text.TextPaint;

/* JADX INFO: renamed from: Y0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1479a {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ActivityManager.TaskDescription m2614c(int i4, String str) {
        return new ActivityManager.TaskDescription(str, 0, i4);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ PrecomputedText.Params.Builder m2619h(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* JADX INFO: renamed from: v */
    public static /* bridge */ /* synthetic */ boolean m2633v(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
