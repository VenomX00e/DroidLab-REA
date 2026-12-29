package p191r0;

import androidx.lifecycle.EnumC1774n;

/* JADX INFO: renamed from: r0.M0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2916M0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f9995a;

    static {
        int[] iArr = new int[EnumC1774n.values().length];
        try {
            iArr[EnumC1774n.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1774n.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC1774n.ON_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC1774n.ON_DESTROY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC1774n.ON_PAUSE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC1774n.ON_RESUME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EnumC1774n.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f9995a = iArr;
    }
}
