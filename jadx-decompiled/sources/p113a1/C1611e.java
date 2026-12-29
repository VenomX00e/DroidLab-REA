package p113a1;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: a1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1611e {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f5464a;

    public C1611e(DisplayCutout displayCutout) {
        this.f5464a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1611e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f5464a, ((C1611e) obj).f5464a);
    }

    public final int hashCode() {
        return this.f5464a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f5464a + "}";
    }
}
