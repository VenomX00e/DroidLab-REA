package p001A0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import p080R0.AbstractC1312d;
import p216w3.AbstractC3284h;
import p228z0.AbstractC3488x;
import p228z0.C3486v;

/* JADX INFO: renamed from: A0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0007c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i4, int i5, int i6, int i7, int i8, CharSequence charSequence, int i9, int i10, boolean z4, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i9)) != layout.getLineCount() - 1) {
            return;
        }
        C3486v c3486v = AbstractC3488x.f11806a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fM2387s = AbstractC1312d.m2387s(layout, lineForOffset, paint) + AbstractC1312d.m2386r(layout, lineForOffset, paint);
            if (fM2387s == 0.0f) {
                return;
            }
            AbstractC3284h.m5895b(canvas);
            canvas.translate(fM2387s, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z4) {
        return 0;
    }
}
