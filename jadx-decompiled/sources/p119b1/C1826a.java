package p119b1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: b1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1826a extends ClickableSpan {

    /* JADX INFO: renamed from: i */
    public final int f6398i;

    /* JADX INFO: renamed from: j */
    public final C1833h f6399j;

    /* JADX INFO: renamed from: k */
    public final int f6400k;

    public C1826a(int i4, C1833h c1833h, int i5) {
        this.f6398i = i4;
        this.f6399j = c1833h;
        this.f6400k = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f6398i);
        this.f6399j.f6412a.performAction(this.f6400k, bundle);
    }
}
