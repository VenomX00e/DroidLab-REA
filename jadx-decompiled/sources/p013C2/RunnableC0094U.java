package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import java.util.ArrayList;
import p106Y2.C1497l;

/* JADX INFO: renamed from: C2.U */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0094U implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f271i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1497l f272j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList f273k;

    public /* synthetic */ RunnableC0094U(C1497l c1497l, ArrayList arrayList, int i4) {
        this.f271i = i4;
        this.f272j = c1497l;
        this.f273k = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f271i;
        ArrayList arrayList = this.f273k;
        C1497l c1497l = this.f272j;
        switch (i4) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                c1497l.m2709d(arrayList);
                break;
            case 1:
                MainActivity mainActivity2 = MainActivity.f6823T;
                c1497l.m2709d(arrayList);
                break;
            default:
                MainActivity mainActivity3 = MainActivity.f6823T;
                c1497l.m2709d(arrayList);
                break;
        }
    }
}
