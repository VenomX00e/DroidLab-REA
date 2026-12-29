package p001A0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: A0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0014j extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final boolean f33a;

    /* JADX INFO: renamed from: b */
    public final boolean f34b;

    public C0014j(boolean z4, boolean z5) {
        this.f33a = z4;
        this.f34b = z5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f33a);
        textPaint.setStrikeThruText(this.f34b);
    }
}
