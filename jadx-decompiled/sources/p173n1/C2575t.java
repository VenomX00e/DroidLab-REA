package p173n1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p155j2.C2316a;

/* JADX INFO: renamed from: n1.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2575t implements Spannable {

    /* JADX INFO: renamed from: i */
    public boolean f8843i = false;

    /* JADX INFO: renamed from: j */
    public Spannable f8844j;

    public C2575t(Spannable spannable) {
        this.f8844j = spannable;
    }

    /* JADX INFO: renamed from: a */
    public final void m4973a() {
        Spannable spannable = this.f8844j;
        if (!this.f8843i) {
            if ((Build.VERSION.SDK_INT < 28 ? new C2316a(5) : new C2574s(5)).mo4489c(spannable)) {
                this.f8844j = new SpannableString(spannable);
            }
        }
        this.f8843i = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f8844j.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f8844j.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f8844j.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f8844j.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f8844j.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f8844j.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i4, int i5, Class cls) {
        return this.f8844j.getSpans(i4, i5, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f8844j.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i4, int i5, Class cls) {
        return this.f8844j.nextSpanTransition(i4, i5, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m4973a();
        this.f8844j.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        m4973a();
        this.f8844j.setSpan(obj, i4, i5, i6);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i5) {
        return this.f8844j.subSequence(i4, i5);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f8844j.toString();
    }
}
