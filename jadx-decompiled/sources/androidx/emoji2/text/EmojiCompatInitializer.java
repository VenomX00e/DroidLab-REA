package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC1776p;
import androidx.lifecycle.InterfaceC1783w;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p002A1.C0015a;
import p002A1.InterfaceC0016b;
import p089T1.C1386j;
import p173n1.C2564i;
import p173n1.C2565j;
import p173n1.C2570o;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC0016b {
    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: a */
    public final List mo9a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p002A1.InterfaceC0016b
    /* JADX INFO: renamed from: b */
    public final Object mo10b(Context context) {
        Object objM8b;
        C2570o c2570o = new C2570o(new C1386j(context, 1));
        c2570o.f8830b = 1;
        if (C2564i.f8807k == null) {
            synchronized (C2564i.f8806j) {
                try {
                    if (C2564i.f8807k == null) {
                        C2564i.f8807k = new C2564i(c2570o);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0015a c0015aM6c = C0015a.m6c(context);
        c0015aM6c.getClass();
        synchronized (C0015a.f36e) {
            try {
                objM8b = c0015aM6c.f37a.get(ProcessLifecycleInitializer.class);
                if (objM8b == null) {
                    objM8b = c0015aM6c.m8b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AbstractC1776p lifecycle = ((InterfaceC1783w) objM8b).getLifecycle();
        lifecycle.mo3597a(new C2565j(this, lifecycle));
        return Boolean.TRUE;
    }
}
