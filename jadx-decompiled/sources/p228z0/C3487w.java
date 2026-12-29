package p228z0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;
import p001A0.C0005a;
import p001A0.C0011g;
import p018D2.C0321m0;
import p080R0.AbstractC1312d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: z0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3487w {

    /* JADX INFO: renamed from: a */
    public final TextPaint f11791a;

    /* JADX INFO: renamed from: b */
    public final boolean f11792b;

    /* JADX INFO: renamed from: c */
    public final boolean f11793c;

    /* JADX INFO: renamed from: d */
    public final Layout f11794d;

    /* JADX INFO: renamed from: e */
    public final int f11795e;

    /* JADX INFO: renamed from: f */
    public final int f11796f;

    /* JADX INFO: renamed from: g */
    public final int f11797g;

    /* JADX INFO: renamed from: h */
    public final float f11798h;

    /* JADX INFO: renamed from: i */
    public final float f11799i;

    /* JADX INFO: renamed from: j */
    public final boolean f11800j;

    /* JADX INFO: renamed from: k */
    public final Paint.FontMetricsInt f11801k;

    /* JADX INFO: renamed from: l */
    public final int f11802l;

    /* JADX INFO: renamed from: m */
    public final C0011g[] f11803m;

    /* JADX INFO: renamed from: n */
    public final Rect f11804n = new Rect();

    /* JADX INFO: renamed from: o */
    public C0321m0 f11805o;

    /* JADX WARN: Code duplicated, block: B:100:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:104:0x0214  */
    /* JADX WARN: Code duplicated, block: B:106:0x021a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0220  */
    /* JADX WARN: Code duplicated, block: B:111:0x022c  */
    /* JADX WARN: Code duplicated, block: B:116:0x023e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0300  */
    /* JADX WARN: Code duplicated, block: B:136:0x0304  */
    /* JADX WARN: Code duplicated, block: B:144:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0139 A[PHI: r14
      0x0139: PHI (r14v10 int) = (r14v9 int), (r14v12 int) binds: [B:67:0x014b, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v35 */
    public C3487w(CharSequence charSequence, float f, TextPaint textPaint, int i4, TextUtils.TruncateAt truncateAt, int i5, boolean z4, int i6, int i7, int i8, int i9, int i10, int i11, C3475k c3475k) {
        Layout.Alignment alignment;
        int i12;
        int i13;
        TextDirectionHeuristic textDirectionHeuristic;
        C3477m c3477m;
        Layout layoutMo6100a;
        char c2;
        long j4;
        int i14;
        int i15;
        long j5;
        C0011g[] c0011gArr;
        int i16;
        Layout layout;
        Paint.FontMetricsInt fontMetricsInt;
        int length;
        int i17;
        int iMax;
        int iMax2;
        int i18;
        Spanned spanned;
        int i19;
        ?? M6105a;
        BoringLayout boringLayoutM6073a;
        this.f11791a = textPaint;
        this.f11792b = z4;
        int length2 = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM6116a = AbstractC3488x.m6116a(i5);
        Layout.Alignment alignment2 = AbstractC3485u.f11788a;
        if (i4 == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i4 == 1) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i4 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i4 != 3) {
            alignment = i4 != 4 ? Layout.Alignment.ALIGN_NORMAL : AbstractC3485u.f11789b;
        } else {
            alignment = AbstractC3485u.f11788a;
        }
        Layout.Alignment alignment3 = alignment;
        boolean z5 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length2, C0005a.class) < length2;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsM6097a = c3475k.m6097a();
            double d3 = f;
            int iCeil = (int) Math.ceil(d3);
            boolean z6 = true;
            C3477m c3477m2 = AbstractC3482r.f11772a;
            if (metricsM6097a == null || c3475k.m6098b() > f || z5) {
                z6 = true;
                i12 = 0;
                this.f11800j = false;
                i13 = i6;
                textDirectionHeuristic = textDirectionHeuristicM6116a;
                c3477m = c3477m2;
                layoutMo6100a = c3477m.mo6100a(new C3484t(charSequence, charSequence.length(), textPaint, iCeil, textDirectionHeuristic, alignment3, i13, truncateAt, (int) Math.ceil(d3), i11, z4, i7, i8, i9, i10));
            } else {
                this.f11800j = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    i12 = 0;
                    boringLayoutM6073a = AbstractC3465a.m6070a(charSequence, textPaint, iCeil, alignment3, 1.0f, 0.0f, metricsM6097a, z4, true, truncateAt, iCeil);
                } else {
                    i12 = 0;
                    boringLayoutM6073a = AbstractC3466b.m6073a(charSequence, textPaint, iCeil, alignment3, 1.0f, 0.0f, metricsM6097a, z4, truncateAt, iCeil);
                }
                i13 = i6;
                layoutMo6100a = boringLayoutM6073a;
                textDirectionHeuristic = textDirectionHeuristicM6116a;
                c3477m = c3477m2;
            }
            this.f11794d = layoutMo6100a;
            Trace.endSection();
            int iMin = Math.min(layoutMo6100a.getLineCount(), i13);
            this.f11795e = iMin;
            int i20 = iMin - 1;
            this.f11793c = (iMin >= i13 && (layoutMo6100a.getEllipsisCount(i20) > 0 || layoutMo6100a.getLineEnd(i20) != charSequence.length())) ? 1 : i12;
            long j6 = AbstractC3488x.f11807b;
            if (!z4) {
                if (this.f11800j) {
                    BoringLayout boringLayout = (BoringLayout) layoutMo6100a;
                    i14 = 33;
                    if (Build.VERSION.SDK_INT >= 33) {
                        M6105a = AbstractC3465a.m6072c(boringLayout);
                    } else {
                        M6105a = i12;
                    }
                } else {
                    i14 = 33;
                    StaticLayout staticLayout = (StaticLayout) layoutMo6100a;
                    int i21 = Build.VERSION.SDK_INT;
                    if (i21 >= 33) {
                        M6105a = AbstractC3481q.m6105a(staticLayout);
                    } else if (i21 >= 28) {
                        M6105a = z6;
                    } else {
                        M6105a = i12;
                    }
                }
                if (M6105a != 0) {
                    c2 = ' ';
                    j4 = 4294967295L;
                } else {
                    TextPaint paint = layoutMo6100a.getPaint();
                    CharSequence text = layoutMo6100a.getText();
                    c2 = ' ';
                    Rect rectM6107a = AbstractC3482r.m6107a(paint, text, layoutMo6100a.getLineStart(i12), layoutMo6100a.getLineEnd(i12));
                    int lineAscent = layoutMo6100a.getLineAscent(i12);
                    j4 = 4294967295L;
                    int i22 = rectM6107a.top;
                    int topPadding = i22 < lineAscent ? lineAscent - i22 : layoutMo6100a.getTopPadding();
                    rectM6107a = iMin != 1 ? AbstractC3482r.m6107a(paint, text, layoutMo6100a.getLineStart(i20), layoutMo6100a.getLineEnd(i20)) : rectM6107a;
                    int lineDescent = layoutMo6100a.getLineDescent(i20);
                    int i23 = rectM6107a.bottom;
                    int bottomPadding = i23 > lineDescent ? i23 - lineDescent : layoutMo6100a.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        i15 = 1;
                        j5 = j6;
                    } else {
                        i15 = 1;
                        j5 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
                if (layoutMo6100a.getText() instanceof Spanned) {
                    CharSequence text2 = layoutMo6100a.getText();
                    AbstractC3284h.m5896c(text2, "null cannot be cast to non-null type android.text.Spanned");
                    spanned = (Spanned) text2;
                    if (spanned.nextSpanTransition(-1, spanned.length(), C0011g.class) != spanned.length()) {
                        i19 = i15;
                    } else {
                        i19 = i12;
                    }
                    if (i19 == 0 || layoutMo6100a.getText().length() <= 0) {
                        CharSequence text3 = layoutMo6100a.getText();
                        AbstractC3284h.m5896c(text3, "null cannot be cast to non-null type android.text.Spanned");
                        c0011gArr = (C0011g[]) ((Spanned) text3).getSpans(i12, layoutMo6100a.getText().length(), C0011g.class);
                    } else {
                        c0011gArr = null;
                    }
                } else {
                    c0011gArr = null;
                }
                this.f11803m = c0011gArr;
                if (c0011gArr != null) {
                    length = c0011gArr.length;
                    i17 = i12;
                    iMax = i17;
                    iMax2 = iMax;
                    while (i17 < length) {
                        C0011g c0011g = c0011gArr[i17];
                        int i24 = c0011g.f23r;
                        iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                        i18 = c0011g.f24s;
                        if (i18 < 0) {
                            iMax2 = Math.max(iMax, Math.abs(i18));
                        }
                        i17++;
                    }
                    if (iMax == 0 || iMax2 != 0) {
                        j6 = (((long) iMax2) & j4) | (((long) iMax) << c2);
                    } else {
                        j6 = AbstractC3488x.f11807b;
                    }
                }
                this.f11796f = Math.max((int) (j5 >> c2), (int) (j6 >> c2));
                this.f11797g = Math.max((int) (j5 & j4), (int) (j6 & j4));
                TextPaint textPaint2 = this.f11791a;
                C0011g[] c0011gArr2 = this.f11803m;
                i16 = this.f11795e - 1;
                layout = this.f11794d;
                if (layout.getLineStart(i16) == layout.getLineEnd(i16) || c0011gArr2 == null || c0011gArr2.length == 0) {
                    fontMetricsInt = null;
                } else {
                    SpannableString spannableString = new SpannableString("\u200b");
                    if (c0011gArr2.length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    C0011g c0011g2 = c0011gArr2[i12];
                    spannableString.setSpan(new C0011g(c0011g2.f14i, spannableString.length(), (i16 == 0 || !c0011g2.f17l) ? c0011g2.f17l : i12, c0011g2.f17l, c0011g2.f18m), i12, spannableString.length(), i14);
                    StaticLayout staticLayoutMo6100a = c3477m.mo6100a(new C3484t(spannableString, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristic, AbstractC3473i.f11761a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f11792b, 0, 0, 0, 0));
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutMo6100a.getLineAscent(i12);
                    fontMetricsInt.descent = staticLayoutMo6100a.getLineDescent(i12);
                    fontMetricsInt.top = staticLayoutMo6100a.getLineTop(i12);
                    fontMetricsInt.bottom = staticLayoutMo6100a.getLineBottom(i12);
                }
                this.f11802l = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (m6111d(i20) - m6113f(i20))) : i12;
                this.f11801k = fontMetricsInt;
                Layout layout2 = this.f11794d;
                this.f11798h = AbstractC1312d.m2386r(layout2, i20, layout2.getPaint());
                Layout layout3 = this.f11794d;
                this.f11799i = AbstractC1312d.m2387s(layout3, i20, layout3.getPaint());
            }
            c2 = ' ';
            j4 = 4294967295L;
            i14 = 33;
            i15 = 1;
            j5 = j6;
            if (layoutMo6100a.getText() instanceof Spanned) {
                c0011gArr = null;
            } else {
                CharSequence text4 = layoutMo6100a.getText();
                AbstractC3284h.m5896c(text4, "null cannot be cast to non-null type android.text.Spanned");
                spanned = (Spanned) text4;
                if (spanned.nextSpanTransition(-1, spanned.length(), C0011g.class) != spanned.length()) {
                    i19 = i15;
                } else {
                    i19 = i12;
                }
                if (i19 == 0) {
                }
                CharSequence text5 = layoutMo6100a.getText();
                AbstractC3284h.m5896c(text5, "null cannot be cast to non-null type android.text.Spanned");
                c0011gArr = (C0011g[]) ((Spanned) text5).getSpans(i12, layoutMo6100a.getText().length(), C0011g.class);
            }
            this.f11803m = c0011gArr;
            if (c0011gArr != null) {
                length = c0011gArr.length;
                i17 = i12;
                iMax = i17;
                iMax2 = iMax;
                while (i17 < length) {
                    C0011g c0011g3 = c0011gArr[i17];
                    int i25 = c0011g3.f23r;
                    if (i25 < 0) {
                    }
                    i18 = c0011g3.f24s;
                    if (i18 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i18));
                    }
                    i17++;
                }
                if (iMax == 0) {
                    j6 = (((long) iMax2) & j4) | (((long) iMax) << c2);
                } else {
                    j6 = (((long) iMax2) & j4) | (((long) iMax) << c2);
                }
            }
            this.f11796f = Math.max((int) (j5 >> c2), (int) (j6 >> c2));
            this.f11797g = Math.max((int) (j5 & j4), (int) (j6 & j4));
            TextPaint textPaint3 = this.f11791a;
            C0011g[] c0011gArr3 = this.f11803m;
            i16 = this.f11795e - 1;
            layout = this.f11794d;
            if (layout.getLineStart(i16) == layout.getLineEnd(i16)) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = null;
            }
            this.f11802l = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (m6111d(i20) - m6113f(i20))) : i12;
            this.f11801k = fontMetricsInt;
            Layout layout4 = this.f11794d;
            this.f11798h = AbstractC1312d.m2386r(layout4, i20, layout4.getPaint());
            Layout layout5 = this.f11794d;
            this.f11799i = AbstractC1312d.m2387s(layout5, i20, layout5.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m6108a() {
        boolean z4 = this.f11793c;
        Layout layout = this.f11794d;
        return (z4 ? layout.getLineBottom(this.f11795e - 1) : layout.getHeight()) + this.f11796f + this.f11797g + this.f11802l;
    }

    /* JADX INFO: renamed from: b */
    public final C0321m0 m6109b() {
        C0321m0 c0321m0 = this.f11805o;
        if (c0321m0 != null) {
            return c0321m0;
        }
        C0321m0 c0321m1 = new C0321m0(this.f11794d);
        this.f11805o = c0321m1;
        return c0321m1;
    }

    /* JADX INFO: renamed from: c */
    public final float m6110c(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f11796f + ((i4 != this.f11795e + (-1) || (fontMetricsInt = this.f11801k) == null) ? this.f11794d.getLineBaseline(i4) : m6113f(i4) - fontMetricsInt.ascent);
    }

    /* JADX INFO: renamed from: d */
    public final float m6111d(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        int i5 = this.f11795e;
        int i6 = i5 - 1;
        Layout layout = this.f11794d;
        if (i4 != i6 || (fontMetricsInt = this.f11801k) == null) {
            return this.f11796f + layout.getLineBottom(i4) + (i4 == i5 + (-1) ? this.f11797g : 0);
        }
        return layout.getLineBottom(i4 - 1) + fontMetricsInt.bottom;
    }

    /* JADX INFO: renamed from: e */
    public final int m6112e(int i4) {
        Layout layout = this.f11794d;
        return layout.getEllipsisStart(i4) == 0 ? layout.getLineEnd(i4) : layout.getText().length();
    }

    /* JADX INFO: renamed from: f */
    public final float m6113f(int i4) {
        return this.f11794d.getLineTop(i4) + (i4 == 0 ? 0 : this.f11796f);
    }

    /* JADX INFO: renamed from: g */
    public final float m6114g(int i4, boolean z4) {
        return (this.f11794d.getLineForOffset(i4) == this.f11795e - 1 ? this.f11798h + this.f11799i : 0.0f) + m6109b().m696d(i4, true, z4);
    }

    /* JADX INFO: renamed from: h */
    public final float m6115h(int i4, boolean z4) {
        return (this.f11794d.getLineForOffset(i4) == this.f11795e + (-1) ? this.f11798h + this.f11799i : 0.0f) + m6109b().m696d(i4, false, z4);
    }
}
