package p223y0;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import p001A0.C0007c;
import p001A0.C0012h;
import p002A1.C0017c;
import p026F0.AbstractC0447b;
import p026F0.C0446a;
import p026F0.C0449d;
import p026F0.C0451f;
import p036H0.C0762b;
import p045J0.C0905a;
import p045J0.C0916l;
import p080R0.AbstractC1312d;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1561e;
import p112a0.InterfaceC1571o;
import p156j3.C2357t;
import p190r.AbstractC2864i;
import p216w3.AbstractC3284h;
import p228z0.AbstractC3488x;
import p228z0.C3475k;
import p228z0.C3486v;
import p228z0.C3487w;

/* JADX INFO: renamed from: y0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3385a {

    /* JADX INFO: renamed from: a */
    public final C0449d f11448a;

    /* JADX INFO: renamed from: b */
    public final int f11449b;

    /* JADX INFO: renamed from: c */
    public final long f11450c;

    /* JADX INFO: renamed from: d */
    public final C3487w f11451d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f11452e;

    /* JADX INFO: renamed from: f */
    public final Object f11453f;

    /* JADX WARN: Code duplicated, block: B:102:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x012f  */
    public C3385a(C0449d c0449d, int i4, boolean z4, long j4) {
        int i5;
        int i6;
        TextUtils.TruncateAt truncateAt;
        C0762b[] c0762bArr;
        Object obj;
        C1507d c1507d;
        float fM6114g;
        this.f11448a = c0449d;
        this.f11449b = i4;
        this.f11450c = j4;
        if (C0905a.m1698i(j4) != 0 || C0905a.m1699j(j4) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i4 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        C3382A c3382a = c0449d.f2143j;
        CharSequence charSequence = c0449d.f2149p;
        CharSequence charSequence2 = charSequence;
        if (z4) {
            charSequence2 = charSequence;
            if (!C0916l.m1722a(c3382a.f11443a.f11574h, AbstractC1312d.m2390v(0))) {
                charSequence2 = charSequence;
                if (!C0916l.m1722a(c3382a.f11443a.f11574h, C0916l.f3551c)) {
                    int i7 = c3382a.f11444b.f11487a;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    if (i7 != Integer.MIN_VALUE && i7 != 5 && i7 != 4) {
                        int length = charSequence.length();
                        charSequence2 = charSequence;
                        if (length != 0) {
                            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                            spannableString.setSpan(new C0007c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                            charSequence2 = spannableString;
                        }
                    }
                }
            }
        }
        this.f11452e = charSequence2;
        C3397m c3397m = c3382a.f11444b;
        C3405u c3405u = c3382a.f11443a;
        int i8 = c3397m.f11487a;
        int i9 = 3;
        int i10 = i8 == 1 ? 3 : i8 == 2 ? 4 : i8 == 3 ? 2 : (i8 != 5 && i8 == 6) ? 1 : 0;
        int i11 = i8 == 4 ? 1 : 0;
        int i12 = c3397m.f11494h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i13 = c3397m.f11493g;
        int i14 = i13 & 255;
        if (i14 == 1) {
            i5 = 0;
        } else if (i14 == 2) {
            i5 = 1;
        } else if (i14 == 3) {
            i5 = 2;
        } else {
            i5 = 0;
        }
        int i15 = (i13 >> 8) & 255;
        if (i15 == 1) {
            i9 = 0;
        } else if (i15 == 2) {
            i9 = 1;
        } else if (i15 == 3) {
            i9 = 2;
        } else if (i15 != 4) {
            i9 = 0;
        }
        int i16 = (i13 >> 16) & 255;
        int i17 = (i16 != 1 && i16 == 2) ? 1 : 0;
        if (z4) {
            truncateAt = TextUtils.TruncateAt.END;
            i6 = i12;
        } else {
            i6 = i12;
            truncateAt = null;
        }
        C3487w c3487wM5957a = m5957a(i10, i11, truncateAt, i4, i6, i5, i9, i17);
        int i18 = c3487wM5957a.f11795e;
        if (z4) {
            int i19 = i10;
            if (c3487wM5957a.m6108a() <= C0905a.m1696g(j4) || i4 <= 1) {
                this.f11451d = c3487wM5957a;
            } else {
                int iM1696g = C0905a.m1696g(j4);
                for (int i20 = 0; i20 < i18; i20++) {
                    if (c3487wM5957a.m6111d(i20) > iM1696g) {
                        i18 = i20;
                        break;
                    }
                }
                if (i18 >= 0 && i18 != this.f11449b) {
                    c3487wM5957a = m5957a(i19, i11, truncateAt, i18 < 1 ? 1 : i18, i6, i5, i9, i17);
                }
                this.f11451d = c3487wM5957a;
            }
        } else {
            this.f11451d = c3487wM5957a;
        }
        this.f11448a.f2148o.m1044c(c3405u.f11567a.mo1616c(), AbstractC1541a.m2831k(m5959c(), m5958b()), c3405u.f11567a.mo1614a());
        Layout layout = this.f11451d.f11794d;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            AbstractC3284h.m5896c(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), C0762b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                AbstractC3284h.m5896c(text2, "null cannot be cast to non-null type android.text.Spanned");
                c0762bArr = (C0762b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), C0762b.class);
            } else {
                c0762bArr = null;
            }
        } else {
            c0762bArr = null;
        }
        if (c0762bArr != null) {
            int i21 = 0;
            while (true) {
                if (!(i21 < c0762bArr.length)) {
                    break;
                }
                int i22 = i21 + 1;
                try {
                    c0762bArr[i21].f3100k.setValue(new C1509f(AbstractC1541a.m2831k(m5959c(), m5958b())));
                    i21 = i22;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            }
        }
        CharSequence charSequence3 = this.f11452e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), C0012h.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                C0012h c0012h = (C0012h) obj2;
                int spanStart = spanned2.getSpanStart(c0012h);
                int spanEnd = spanned2.getSpanEnd(c0012h);
                int lineForOffset = this.f11451d.f11794d.getLineForOffset(spanStart);
                boolean z5 = lineForOffset >= this.f11449b;
                boolean z6 = this.f11451d.f11794d.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f11451d.f11794d.getEllipsisStart(lineForOffset);
                boolean z7 = spanEnd > this.f11451d.m6112e(lineForOffset);
                if (z6 || z7 || z5) {
                    c1507d = null;
                } else {
                    int iM5506d = AbstractC2864i.m5506d(this.f11451d.f11794d.isRtlCharAt(spanStart) ? 2 : 1);
                    if (iM5506d == 0) {
                        fM6114g = this.f11451d.m6114g(spanStart, false);
                    } else {
                        if (iM5506d != 1) {
                            throw new C0017c();
                        }
                        float fM6114g2 = this.f11451d.m6114g(spanStart, false);
                        if (!c0012h.f28l) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fM6114g = fM6114g2 - c0012h.f26j;
                    }
                    if (!c0012h.f28l) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f = c0012h.f26j + fM6114g;
                    float fM6110c = this.f11451d.m6110c(lineForOffset) - c0012h.m5b();
                    c1507d = new C1507d(fM6114g, fM6110c, f, c0012h.m5b() + fM6110c);
                }
                arrayList.add(c1507d);
            }
            obj = arrayList;
        } else {
            obj = C2357t.f8136i;
        }
        this.f11453f = obj;
    }

    /* JADX INFO: renamed from: a */
    public final C3487w m5957a(int i4, int i5, TextUtils.TruncateAt truncateAt, int i6, int i7, int i8, int i9, int i10) {
        float fM5959c = m5959c();
        C0449d c0449d = this.f11448a;
        C0451f c0451f = c0449d.f2148o;
        int i11 = c0449d.f2153t;
        C3475k c3475k = c0449d.f2150q;
        C3382A c3382a = c0449d.f2143j;
        C0446a c0446a = AbstractC0447b.f2140a;
        C3400p c3400p = c3382a.f11445c;
        return new C3487w(this.f11452e, fM5959c, c0451f, i4, truncateAt, i11, false, i6, i8, i9, i10, i7, i5, c3475k);
    }

    /* JADX INFO: renamed from: b */
    public final float m5958b() {
        return this.f11451d.m6108a();
    }

    /* JADX INFO: renamed from: c */
    public final float m5959c() {
        return C0905a.m1697h(this.f11450c);
    }

    /* JADX INFO: renamed from: d */
    public final void m5960d(InterfaceC1571o interfaceC1571o) {
        Canvas canvasM2948a = AbstractC1561e.m2948a(interfaceC1571o);
        C3487w c3487w = this.f11451d;
        if (c3487w.f11793c) {
            canvasM2948a.save();
            canvasM2948a.clipRect(0.0f, 0.0f, m5959c(), m5958b());
        }
        int i4 = c3487w.f11796f;
        if (canvasM2948a.getClipBounds(c3487w.f11804n)) {
            if (i4 != 0) {
                canvasM2948a.translate(0.0f, i4);
            }
            C3486v c3486v = AbstractC3488x.f11806a;
            c3486v.f11790a = canvasM2948a;
            c3487w.f11794d.draw(c3486v);
            if (i4 != 0) {
                canvasM2948a.translate(0.0f, (-1) * i4);
            }
        }
        if (c3487w.f11793c) {
            canvasM2948a.restore();
        }
    }
}
