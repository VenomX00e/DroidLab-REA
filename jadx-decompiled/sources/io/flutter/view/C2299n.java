package io.flutter.view;

import android.view.View;

/* JADX INFO: renamed from: io.flutter.view.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2299n {

    /* JADX INFO: renamed from: a */
    public final View f7976a;

    /* JADX INFO: renamed from: b */
    public final int f7977b;

    public C2299n(View view, int i4) {
        this.f7976a = view;
        this.f7977b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2299n)) {
            return false;
        }
        C2299n c2299n = (C2299n) obj;
        return this.f7977b == c2299n.f7977b && this.f7976a.equals(c2299n.f7976a);
    }

    public final int hashCode() {
        return ((this.f7976a.hashCode() + 31) * 31) + this.f7977b;
    }
}
