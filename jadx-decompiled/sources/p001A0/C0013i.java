package p001A0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: A0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0013i extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final int f29a;

    /* JADX INFO: renamed from: b */
    public final float f30b;

    /* JADX INFO: renamed from: c */
    public final float f31c;

    /* JADX INFO: renamed from: d */
    public final float f32d;

    public C0013i(float f, float f4, float f5, int i4) {
        this.f29a = i4;
        this.f30b = f;
        this.f31c = f4;
        this.f32d = f5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f32d, this.f30b, this.f31c, this.f29a);
    }
}
