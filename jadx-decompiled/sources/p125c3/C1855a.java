package p125c3;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import p011C0.C0072s;
import p074P2.C1235d;
import p096V2.C1422a;
import p096V2.InterfaceC1423b;
import p100W2.InterfaceC1443a;
import p100W2.InterfaceC1444b;
import p106Y2.C1497l;

/* JADX INFO: renamed from: c3.a */
/* JADX INFO: loaded from: classes.dex */
public class C1855a implements InterfaceC1423b, InterfaceC1443a {

    /* JADX INFO: renamed from: i */
    public final PackageManager f6429i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1444b f6430j;

    /* JADX INFO: renamed from: k */
    public HashMap f6431k;

    /* JADX INFO: renamed from: l */
    public final HashMap f6432l = new HashMap();

    public C1855a(C0072s c0072s) {
        this.f6429i = (PackageManager) c0072s.f200j;
        c0072s.f201k = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m3768a(String str, String str2, boolean z4, C1497l c1497l) {
        if (this.f6430j == null) {
            c1497l.m2707a("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap map = this.f6431k;
        if (map == null) {
            c1497l.m2707a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            c1497l.m2707a("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = c1497l.hashCode();
        this.f6432l.put(Integer.valueOf(iHashCode), c1497l);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z4);
        ((Activity) ((C1235d) this.f6430j).f4534a).startActivityForResult(intent, iHashCode);
    }

    /* JADX INFO: renamed from: b */
    public final HashMap m3769b() {
        HashMap map = this.f6431k;
        PackageManager packageManager = this.f6429i;
        if (map == null) {
            this.f6431k = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f6431k.put(str, resolveInfo);
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : this.f6431k.keySet()) {
            map2.put(str2, ((ResolveInfo) this.f6431k.get(str2)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // p100W2.InterfaceC1443a
    public final void onAttachedToActivity(InterfaceC1444b interfaceC1444b) {
        this.f6430j = interfaceC1444b;
        ((HashSet) ((C1235d) interfaceC1444b).f4536c).add(this);
    }

    @Override // p096V2.InterfaceC1423b
    public final void onAttachedToEngine(C1422a c1422a) {
    }

    @Override // p100W2.InterfaceC1443a
    public final void onDetachedFromActivity() {
        ((HashSet) ((C1235d) this.f6430j).f4536c).remove(this);
        this.f6430j = null;
    }

    @Override // p100W2.InterfaceC1443a
    public final void onDetachedFromActivityForConfigChanges() {
        ((HashSet) ((C1235d) this.f6430j).f4536c).remove(this);
        this.f6430j = null;
    }

    @Override // p096V2.InterfaceC1423b
    public final void onDetachedFromEngine(C1422a c1422a) {
    }

    @Override // p100W2.InterfaceC1443a
    public final void onReattachedToActivityForConfigChanges(InterfaceC1444b interfaceC1444b) {
        this.f6430j = interfaceC1444b;
        ((HashSet) ((C1235d) interfaceC1444b).f4536c).add(this);
    }
}
