package p229z1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3489a implements InterfaceC3492d {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f11808a = new LinkedHashSet();

    public C3489a(C3493e c3493e) {
        c3493e.m6119c("androidx.savedstate.Restarter", this);
    }

    @Override // p229z1.InterfaceC3492d
    /* JADX INFO: renamed from: a */
    public final Bundle mo3572a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f11808a));
        return bundle;
    }
}
