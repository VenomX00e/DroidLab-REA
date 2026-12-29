package io.flutter.plugin.platform;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import p011C0.C0072s;
import p069O2.AbstractActivityC1166c;
import p069O2.InterfaceC1168e;
import p080R0.AbstractC1312d;
import p106Y2.C1491f;
import p106Y2.C1496k;
import p113a1.C1604W;
import p113a1.C1606Y;
import p190r.AbstractC2864i;

/* JADX INFO: renamed from: io.flutter.plugin.platform.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2272d {

    /* JADX INFO: renamed from: a */
    public final Activity f7803a;

    /* JADX INFO: renamed from: b */
    public final C0072s f7804b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1168e f7805c;

    /* JADX INFO: renamed from: d */
    public C1491f f7806d;

    /* JADX INFO: renamed from: e */
    public int f7807e;

    public C2272d(AbstractActivityC1166c abstractActivityC1166c, C0072s c0072s, AbstractActivityC1166c abstractActivityC1166c2) {
        C1496k c1496k = new C1496k(25, this);
        this.f7803a = abstractActivityC1166c;
        this.f7804b = c0072s;
        c0072s.f201k = c1496k;
        this.f7805c = abstractActivityC1166c2;
        this.f7807e = 1280;
    }

    /* JADX INFO: renamed from: a */
    public final void m4429a(C1491f c1491f) {
        Window window = this.f7803a.getWindow();
        C1496k c1496k = new C1496k(window.getDecorView());
        AbstractC1312d c1606y = Build.VERSION.SDK_INT >= 30 ? new C1606Y(window, c1496k) : new C1604W(window, c1496k);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i5 = c1491f.f5182b;
        if (i5 != 0) {
            int iM5506d = AbstractC2864i.m5506d(i5);
            if (iM5506d == 0) {
                c1606y.mo2395N(false);
            } else if (iM5506d == 1) {
                c1606y.mo2395N(true);
            }
        }
        Integer num = c1491f.f5181a;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = c1491f.f5183c;
        if (bool != null && i4 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        int i6 = c1491f.f5185e;
        if (i6 != 0) {
            int iM5506d2 = AbstractC2864i.m5506d(i6);
            if (iM5506d2 == 0) {
                c1606y.mo2394M(false);
            } else if (iM5506d2 == 1) {
                c1606y.mo2394M(true);
            }
        }
        Integer num2 = c1491f.f5184d;
        if (num2 != null) {
            window.setNavigationBarColor(num2.intValue());
        }
        Integer num3 = c1491f.f5186f;
        if (num3 != null && i4 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = c1491f.f5187g;
        if (bool2 != null && i4 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f7806d = c1491f;
    }

    /* JADX INFO: renamed from: b */
    public final void m4430b() {
        this.f7803a.getWindow().getDecorView().setSystemUiVisibility(this.f7807e);
        C1491f c1491f = this.f7806d;
        if (c1491f != null) {
            m4429a(c1491f);
        }
    }
}
