package androidx.profileinstaller;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p002A1.InterfaceC0016b;
import p018D2.RunnableC0185H;
import p155j2.C2316a;
import p214w1.AbstractC3266g;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC0016b {
    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: a */
    public final List mo9a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: b */
    public final Object mo10b(Context context) {
        AbstractC3266g.m5880a(new RunnableC0185H(this, context.getApplicationContext()));
        return new C2316a(15);
    }
}
