package p212w;

import androidx.compose.foundation.layout.LayoutWeightElement;
import p087T.InterfaceC1364l;

/* JADX INFO: renamed from: w.C */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3212C {
    /* JADX INFO: renamed from: a */
    static InterfaceC1364l m5819a() {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(1.0f);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
