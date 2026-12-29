package p228z0;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: renamed from: z0.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3488x {

    /* JADX INFO: renamed from: a */
    public static final C3486v f11806a = new C3486v();

    /* JADX INFO: renamed from: b */
    public static final long f11807b;

    static {
        long j4 = 0;
        f11807b = (j4 & 4294967295L) | (j4 << 32);
    }

    /* JADX INFO: renamed from: a */
    public static final TextDirectionHeuristic m6116a(int i4) {
        if (i4 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i4 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i4 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i4 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i4 != 4) {
            return i4 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}
