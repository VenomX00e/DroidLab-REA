package p162l;

import android.util.Property;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: renamed from: l.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2478e0 extends Property {
    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((SwitchCompat) obj).f5660F);
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
    }
}
