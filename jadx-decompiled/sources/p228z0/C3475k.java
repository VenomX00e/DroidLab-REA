package p228z0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import p001A0.C0009e;
import p001A0.C0010f;

/* JADX INFO: renamed from: z0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3475k {

    /* JADX INFO: renamed from: a */
    public final CharSequence f11765a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f11766b;

    /* JADX INFO: renamed from: c */
    public final int f11767c;

    /* JADX INFO: renamed from: d */
    public float f11768d = Float.NaN;

    /* JADX INFO: renamed from: e */
    public float f11769e = Float.NaN;

    /* JADX INFO: renamed from: f */
    public BoringLayout.Metrics f11770f;

    /* JADX INFO: renamed from: g */
    public boolean f11771g;

    public C3475k(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f11765a = charSequence;
        this.f11766b = textPaint;
        this.f11767c = i4;
    }

    /* JADX INFO: renamed from: a */
    public final BoringLayout.Metrics m6097a() {
        if (!this.f11771g) {
            TextDirectionHeuristic textDirectionHeuristicM6116a = AbstractC3488x.m6116a(this.f11767c);
            int i4 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f11765a;
            TextPaint textPaint = this.f11766b;
            this.f11770f = i4 >= 33 ? AbstractC3465a.m6071b(charSequence, textPaint, textDirectionHeuristicM6116a) : AbstractC3466b.m6074b(charSequence, textPaint, textDirectionHeuristicM6116a);
            this.f11771g = true;
        }
        return this.f11770f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX INFO: renamed from: b */
    public final float m6098b() {
        if (!Float.isNaN(this.f11768d)) {
            return this.f11768d;
        }
        BoringLayout.Metrics metricsM6097a = m6097a();
        float fCeil = metricsM6097a != null ? metricsM6097a.width : -1;
        TextPaint textPaint = this.f11766b;
        CharSequence charSequence = this.f11765a;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), C0010f.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), C0009e.class) != spanned.length()) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f11768d = fCeil;
        return fCeil;
    }
}
