package p113a1;

import android.view.View;
import android.view.Window;
import p080R0.AbstractC1312d;
import p106Y2.C1496k;

/* JADX INFO: renamed from: a1.W */
/* JADX INFO: loaded from: classes.dex */
public final class C1604W extends AbstractC1312d {

    /* JADX INFO: renamed from: e */
    public final Window f5448e;

    /* JADX INFO: renamed from: f */
    public final C1496k f5449f;

    public C1604W(Window window, C1496k c1496k) {
        this.f5448e = window;
        this.f5449f = c1496k;
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: M */
    public final void mo2394M(boolean z4) {
        if (!z4) {
            m3071W(16);
            return;
        }
        Window window = this.f5448e;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        m3070V(16);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: N */
    public final void mo2395N(boolean z4) {
        if (!z4) {
            m3071W(8192);
            return;
        }
        Window window = this.f5448e;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        m3070V(8192);
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: Q */
    public final void mo2396Q() {
        m3071W(2048);
        m3070V(4096);
    }

    /* JADX INFO: renamed from: V */
    public final void m3070V(int i4) {
        View decorView = this.f5448e.getDecorView();
        decorView.setSystemUiVisibility(i4 | decorView.getSystemUiVisibility());
    }

    /* JADX INFO: renamed from: W */
    public final void m3071W(int i4) {
        View decorView = this.f5448e.getDecorView();
        decorView.setSystemUiVisibility((~i4) & decorView.getSystemUiVisibility());
    }

    @Override // p080R0.AbstractC1312d
    /* JADX INFO: renamed from: x */
    public final void mo2401x() {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((7 & i4) != 0) {
                if (i4 == 1) {
                    m3070V(4);
                } else if (i4 == 2) {
                    m3070V(2);
                } else if (i4 == 8) {
                    ((C1496k) this.f5449f.f5212j).mo2702v();
                }
            }
        }
    }
}
