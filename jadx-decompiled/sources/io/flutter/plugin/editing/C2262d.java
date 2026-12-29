package io.flutter.plugin.editing;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: renamed from: io.flutter.plugin.editing.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2262d extends BaseInputConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2264f f7757a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2262d(View view, C2264f c2264f) {
        super(view, true);
        this.f7757a = c2264f;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f7757a;
    }
}
