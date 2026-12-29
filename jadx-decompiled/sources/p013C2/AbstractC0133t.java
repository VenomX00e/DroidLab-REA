package p013C2;

import android.graphics.text.LineBreakConfig;
import android.media.ImageReader;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: C2.t */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0133t {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ LineBreakConfig.Builder m373d() {
        return new LineBreakConfig.Builder();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ImageReader.Builder m376g(int i4, int i5) {
        return new ImageReader.Builder(i4, i5);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ BoringLayout m379j(CharSequence charSequence, TextPaint textPaint, int i4, Layout.Alignment alignment, float f, float f4, BoringLayout.Metrics metrics, boolean z4, boolean z5, TextUtils.TruncateAt truncateAt, int i5) {
        return new BoringLayout(charSequence, textPaint, i4, alignment, f, f4, metrics, z4, truncateAt, i5, z5);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m385p() {
    }
}
