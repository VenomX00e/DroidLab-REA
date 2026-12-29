package p016D0;

import android.graphics.Matrix;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.ArrayList;
import p010C.C0051g;
import p183p2.AbstractC2686a;
import p191r0.C2974r;
import p223y0.C3387c;
import p223y0.C3410z;

/* JADX INFO: renamed from: D0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0149c {

    /* JADX INFO: renamed from: a */
    public final View f409a;

    /* JADX INFO: renamed from: b */
    public final Object f410b;

    public C0149c(View view) {
        this.f409a = view;
        this.f410b = AbstractC2686a.m5178H(new C0051g(1, this));
    }

    public C0149c(View view, C2974r c2974r) {
        new C0149c(view);
        Choreographer.getInstance();
        this.f409a = view;
        new C0150d(new C3387c("", null, null, null), C3410z.f11606b);
        int i4 = C0148b.f404e;
        new ArrayList();
        this.f410b = AbstractC2686a.m5178H(new C0051g(2, this));
        new CursorAnchorInfo.Builder();
        new Matrix();
    }
}
