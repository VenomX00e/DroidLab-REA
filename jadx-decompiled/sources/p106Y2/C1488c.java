package p106Y2;

import java.util.Locale;
import p023E2.C0417j;
import p078Q2.C1268b;
import p110Z2.C1540s;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: Y2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1488c {

    /* JADX INFO: renamed from: a */
    public int f5175a;

    /* JADX INFO: renamed from: b */
    public int f5176b;

    /* JADX INFO: renamed from: c */
    public boolean f5177c;

    /* JADX INFO: renamed from: d */
    public final C0417j f5178d;

    public C1488c(C1268b c1268b) {
        C0417j c0417j = new C0417j(c1268b, "flutter/lifecycle", C1540s.f5331b, null);
        this.f5175a = 0;
        this.f5176b = 0;
        this.f5177c = true;
        this.f5178d = c0417j;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029  */
    /* JADX INFO: renamed from: a */
    public final void m2650a(int i4, boolean z4) {
        int i5;
        String str;
        int i6 = this.f5175a;
        if (i6 == i4 && z4 == this.f5177c) {
            return;
        }
        if (i4 == 0 && i6 == 0) {
            this.f5177c = z4;
            return;
        }
        int iM5506d = AbstractC2864i.m5506d(i4);
        if (iM5506d != 0) {
            if (iM5506d == 1) {
                i5 = z4 ? 2 : 3;
            } else if (iM5506d == 2 || iM5506d == 3 || iM5506d == 4) {
                i5 = i4;
            } else {
                i5 = 0;
            }
        } else {
            i5 = i4;
        }
        this.f5175a = i4;
        this.f5177c = z4;
        if (i5 == this.f5176b) {
            return;
        }
        StringBuilder sb = new StringBuilder("AppLifecycleState.");
        if (i5 == 1) {
            str = "DETACHED";
        } else if (i5 == 2) {
            str = "RESUMED";
        } else if (i5 == 3) {
            str = "INACTIVE";
        } else if (i5 == 4) {
            str = "HIDDEN";
        } else {
            if (i5 != 5) {
                throw null;
            }
            str = "PAUSED";
        }
        sb.append(str.toLowerCase(Locale.ROOT));
        this.f5178d.m982n(sb.toString(), null);
        this.f5176b = i5;
    }
}
