package p013C2;

import android.content.ClipboardManager;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import p018D2.C0291g0;
import p146h2.C2148g;

/* JADX INFO: renamed from: C2.i0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardManagerOnPrimaryClipChangedListenerC0117i0 implements ClipboardManager.OnPrimaryClipChangedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f345a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f346b;

    public /* synthetic */ ClipboardManagerOnPrimaryClipChangedListenerC0117i0(int i4, Object obj) {
        this.f345a = i4;
        this.f346b = obj;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        int i4 = this.f345a;
        Object obj = this.f346b;
        switch (i4) {
            case 0:
                TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
                Object obj2 = C0291g0.f1161p;
                C2148g.m4351e((TapAccessibilityService) obj, null, 6);
                break;
            default:
                C0291g0 c0291g0 = (C0291g0) obj;
                Object obj3 = C0291g0.f1161p;
                C2148g.m4351e(c0291g0.f1170a, new C0126n(3, c0291g0), 2);
                break;
        }
    }
}
