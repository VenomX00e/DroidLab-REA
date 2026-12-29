package p228z0;

import android.text.Layout;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: z0.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3485u {

    /* JADX INFO: renamed from: a */
    public static final Layout.Alignment f11788a;

    /* JADX INFO: renamed from: b */
    public static final Layout.Alignment f11789b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (AbstractC3284h.m5894a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (AbstractC3284h.m5894a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f11788a = alignment;
        f11789b = alignment2;
    }
}
