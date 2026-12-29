package p036H0;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p008B2.C0039g;
import p010C.C0051g;
import p026F0.AbstractC0456k;
import p035H.AbstractC0689S0;
import p035H.C0669I;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p107Z.C1509f;
import p112a0.AbstractC1550I;

/* JADX INFO: renamed from: H0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0762b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: i */
    public final AbstractC1550I f3098i;

    /* JADX INFO: renamed from: j */
    public final float f3099j;

    /* JADX INFO: renamed from: k */
    public final C0732l0 f3100k = C0713d.m1369G(new C1509f(9205357640488583168L), C0702Z.f2914n);

    /* JADX INFO: renamed from: l */
    public final C0669I f3101l;

    public C0762b(AbstractC1550I abstractC1550I, float f) {
        this.f3098i = abstractC1550I;
        this.f3099j = f;
        C0051g c0051g = new C0051g(8, this);
        C0039g c0039g = AbstractC0689S0.f2868a;
        this.f3101l = new C0669I(c0051g, null);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC0456k.m1049a(textPaint, this.f3099j);
        textPaint.setShader((Shader) this.f3101l.getValue());
    }
}
