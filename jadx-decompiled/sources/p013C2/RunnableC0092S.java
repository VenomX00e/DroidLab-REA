package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import p106Y2.C1497l;
import p159k1.C2412i;

/* JADX INFO: renamed from: C2.S */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0092S implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f265i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1497l f266j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte[] f267k;

    public /* synthetic */ RunnableC0092S(C1497l c1497l, byte[] bArr, int i4) {
        this.f265i = i4;
        this.f266j = c1497l;
        this.f267k = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f265i;
        byte[] bArr = this.f267k;
        C1497l c1497l = this.f266j;
        switch (i4) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            case 1:
                MainActivity mainActivity2 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                MainActivity mainActivity3 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                MainActivity mainActivity4 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                MainActivity mainActivity5 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                MainActivity mainActivity6 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
            default:
                MainActivity mainActivity7 = MainActivity.f6823T;
                c1497l.m2709d(bArr);
                break;
        }
    }
}
