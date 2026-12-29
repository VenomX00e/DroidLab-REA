package p113a1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: renamed from: a1.O */
/* JADX INFO: loaded from: classes.dex */
public class C1597O extends C1596N {
    public C1597O(C1603V c1603v, WindowInsets windowInsets) {
        super(c1603v, windowInsets);
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: a */
    public C1603V mo3033a() {
        return C1603V.m3069a(this.f5435c.consumeDisplayCutout(), null);
    }

    @Override // p113a1.C1601T
    /* JADX INFO: renamed from: e */
    public C1611e mo3034e() {
        DisplayCutout displayCutout = this.f5435c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1611e(displayCutout);
    }

    @Override // p113a1.AbstractC1595M, p113a1.C1601T
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1597O)) {
            return false;
        }
        C1597O c1597o = (C1597O) obj;
        return Objects.equals(this.f5435c, c1597o.f5435c) && Objects.equals(this.f5439g, c1597o.f5439g);
    }

    @Override // p113a1.C1601T
    public int hashCode() {
        return this.f5435c.hashCode();
    }
}
