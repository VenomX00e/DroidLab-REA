package p228z0;

import android.text.StaticLayout;
import p013C2.AbstractC0133t;

/* JADX INFO: renamed from: z0.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3481q {
    /* JADX INFO: renamed from: a */
    public static final boolean m6105a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    /* JADX INFO: renamed from: b */
    public static final void m6106b(StaticLayout.Builder builder, int i4, int i5) {
        builder.setLineBreakConfig(AbstractC0133t.m373d().setLineBreakStyle(i4).setLineBreakWordStyle(i5).build());
    }
}
