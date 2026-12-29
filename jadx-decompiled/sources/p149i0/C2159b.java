package p149i0;

import android.view.KeyEvent;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2159b {

    /* JADX INFO: renamed from: a */
    public final KeyEvent f7445a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2159b) {
            return AbstractC3284h.m5894a(this.f7445a, ((C2159b) obj).f7445a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7445a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f7445a + ')';
    }
}
