package p173n1;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import p155j2.C2316a;

/* JADX INFO: renamed from: n1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2558c extends C2316a {
    @Override // p155j2.C2316a
    /* JADX INFO: renamed from: a */
    public final Signature[] mo4487a(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
