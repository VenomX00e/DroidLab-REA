package p132e1;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* JADX INFO: renamed from: e1.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2039n {
    /* JADX INFO: renamed from: a */
    public static CharSequence m4292a(PrecomputedText precomputedText) {
        return precomputedText;
    }

    /* JADX INFO: renamed from: b */
    public static String[] m4293b(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* JADX INFO: renamed from: c */
    public static PrecomputedText.Params m4294c(TextView textView) {
        return textView.getTextMetricsParams();
    }

    /* JADX INFO: renamed from: d */
    public static void m4295d(TextView textView, int i4) {
        textView.setFirstBaselineToTopHeight(i4);
    }
}
