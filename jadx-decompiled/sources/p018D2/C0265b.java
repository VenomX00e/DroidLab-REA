package p018D2;

import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: D2.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0265b implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1042i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0340q f1043j;

    public /* synthetic */ C0265b(C0340q c0340q, int i4) {
        this.f1042i = i4;
        this.f1043j = c0340q;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f1042i) {
            case 0:
                C0335p c0335p = this.f1043j.f1655f;
                if (c0335p != null && c0335p.isAttachedToWindow() && !c0335p.m724p()) {
                    c0335p.m733z();
                }
                break;
            case 1:
                C0340q c0340q = this.f1043j;
                SharedPreferences sharedPreferences = c0340q.f1653d;
                boolean z4 = sharedPreferences.getBoolean("service_active", false);
                boolean z5 = sharedPreferences.getBoolean("feature_action_orb", false);
                if (!z4 || !z5 || c0340q.m793e()) {
                    c0340q.m792d();
                } else if (Settings.canDrawOverlays(c0340q.f1650a)) {
                    c0340q.m798j();
                } else {
                    Log.w("DroidLab.ActionOrb", "Overlay permission not granted; Action Orb not shown");
                    c0340q.m792d();
                }
                break;
            default:
                this.f1043j.m792d();
                break;
        }
        return C2246m.f7694a;
    }
}
