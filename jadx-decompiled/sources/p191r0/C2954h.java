package p191r0;

import android.content.ClipboardManager;
import android.content.Context;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2954h implements InterfaceC2936X {

    /* JADX INFO: renamed from: a */
    public final ClipboardManager f10108a;

    public C2954h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f10108a = (ClipboardManager) systemService;
    }
}
