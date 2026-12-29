package p200t0;

import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: renamed from: t0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3153h {
    /* JADX INFO: renamed from: a */
    public static Bundle m5791a(ViewStructure viewStructure) {
        return viewStructure.getExtras();
    }

    /* JADX INFO: renamed from: b */
    public static void m5792b(ViewStructure viewStructure, String str) {
        viewStructure.setClassName(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m5793c(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: d */
    public static void m5794d(ViewStructure viewStructure, int i4, int i5, int i6, int i7, int i8, int i9) {
        viewStructure.setDimens(i4, i5, i6, i7, i8, i9);
    }

    /* JADX INFO: renamed from: e */
    public static void m5795e(ViewStructure viewStructure, CharSequence charSequence) {
        viewStructure.setText(charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static void m5796f(ViewStructure viewStructure, float f, int i4, int i5, int i6) {
        viewStructure.setTextStyle(f, i4, i5, i6);
    }
}
