package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import p106Y2.C1497l;
import p159k1.C2412i;

/* JADX INFO: renamed from: C2.G */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0081G implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f226i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f227j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1497l f228k;

    public /* synthetic */ RunnableC0081G(boolean z4, C1497l c1497l, int i4) {
        this.f226i = i4;
        this.f227j = z4;
        this.f228k = c1497l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f226i;
        C1497l c1497l = this.f228k;
        boolean z4 = this.f227j;
        switch (i4) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                if (!z4) {
                    c1497l.m2707a("IMAGE_IMPORT_FAILED", "DroidLab could not decode that image.", null);
                } else {
                    c1497l.m2709d(Boolean.TRUE);
                }
                break;
            case 1:
                MainActivity mainActivity2 = MainActivity.f6823T;
                if (!z4) {
                    c1497l.m2707a("IMAGE_IMPORT_FAILED", "DroidLab could not decode that image.", null);
                } else {
                    c1497l.m2709d(Boolean.TRUE);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                MainActivity mainActivity3 = MainActivity.f6823T;
                if (!z4) {
                    c1497l.m2707a("IMAGE_IMPORT_FAILED", "DroidLab could not decode that image.", null);
                } else {
                    c1497l.m2709d(Boolean.TRUE);
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                MainActivity mainActivity4 = MainActivity.f6823T;
                if (!z4) {
                    c1497l.m2707a("IMAGE_IMPORT_FAILED", "DroidLab could not decode that image.", null);
                } else {
                    c1497l.m2709d(Boolean.TRUE);
                }
                break;
            default:
                MainActivity mainActivity5 = MainActivity.f6823T;
                if (!z4) {
                    c1497l.m2707a("IMAGE_IMPORT_FAILED", "DroidLab could not decode that image.", null);
                } else {
                    c1497l.m2709d(Boolean.TRUE);
                }
                break;
        }
    }
}
