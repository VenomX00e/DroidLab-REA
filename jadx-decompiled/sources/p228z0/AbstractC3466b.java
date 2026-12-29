package p228z0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: z0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3466b {
    /* JADX INFO: renamed from: a */
    public static final BoringLayout m6073a(CharSequence charSequence, TextPaint textPaint, int i4, Layout.Alignment alignment, float f, float f4, BoringLayout.Metrics metrics, boolean z4, TextUtils.TruncateAt truncateAt, int i5) {
        return new BoringLayout(charSequence, textPaint, i4, alignment, f, f4, metrics, z4, truncateAt, i5);
    }

    /* JADX INFO: renamed from: b */
    public static final BoringLayout.Metrics m6074b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }
}
