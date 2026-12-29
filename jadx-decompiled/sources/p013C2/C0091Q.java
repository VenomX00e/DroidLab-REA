package p013C2;

import com.lightsourcelabs.droidlab.MainActivity;
import p005B.AbstractC0025a;
import p106Y2.C1497l;

/* JADX INFO: renamed from: C2.Q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0091Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1497l f264b;

    public /* synthetic */ C0091Q(C1497l c1497l, int i4) {
        this.f263a = i4;
        this.f264b = c1497l;
    }

    /* JADX INFO: renamed from: a */
    public final void m180a(Exception exc) {
        int i4 = this.f263a;
        C1497l c1497l = this.f264b;
        switch (i4) {
            case 0:
                MainActivity mainActivity = MainActivity.f6823T;
                AbstractC0025a.m54p("Failed to store trial time in Block Store: ", exc.getMessage(), "DroidLab.MainActivity", exc);
                c1497l.m2709d(Boolean.FALSE);
                break;
            default:
                MainActivity mainActivity2 = MainActivity.f6823T;
                AbstractC0025a.m54p("Failed to retrieve trial time from Block Store: ", exc.getMessage(), "DroidLab.MainActivity", exc);
                c1497l.m2709d(0L);
                break;
        }
    }
}
