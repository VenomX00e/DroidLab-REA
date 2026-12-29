package p228z0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import p013C2.AbstractC0133t;

/* JADX INFO: renamed from: z0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3465a {
    /* JADX INFO: renamed from: a */
    public static final BoringLayout m6070a(CharSequence charSequence, TextPaint textPaint, int i4, Layout.Alignment alignment, float f, float f4, BoringLayout.Metrics metrics, boolean z4, boolean z5, TextUtils.TruncateAt truncateAt, int i5) {
        return AbstractC0133t.m379j(charSequence, textPaint, i4, alignment, f, f4, metrics, z4, z5, truncateAt, i5);
    }

    /* JADX INFO: renamed from: b */
    public static final BoringLayout.Metrics m6071b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6072c(BoringLayout boringLayout) {
        return boringLayout.isFallbackLineSpacingEnabled();
    }
}
