package p072P0;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.lightsourcelabs.droidlab.R;
import p092U0.AbstractC1405b;

/* JADX INFO: renamed from: P0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1209e {

    /* JADX INFO: renamed from: a */
    public final Bundle f4463a;

    /* JADX INFO: renamed from: b */
    public IconCompat f4464b;

    /* JADX INFO: renamed from: c */
    public final boolean f4465c;

    /* JADX INFO: renamed from: d */
    public final boolean f4466d;

    /* JADX INFO: renamed from: e */
    public final int f4467e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f4468f;

    /* JADX INFO: renamed from: g */
    public final PendingIntent f4469g;

    public C1209e(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatM3305a = IconCompat.m3305a(R.drawable.common_full_open_on_phone, "");
        Bundle bundle = new Bundle();
        this.f4466d = true;
        this.f4464b = iconCompatM3305a;
        int i4 = iconCompatM3305a.f5848a;
        if ((i4 == -1 ? AbstractC1405b.m2497c(iconCompatM3305a.f5849b) : i4) == 2) {
            this.f4467e = iconCompatM3305a.m3306b();
        }
        this.f4468f = C1215k.m2173b(str);
        this.f4469g = pendingIntent;
        this.f4463a = bundle;
        this.f4465c = true;
        this.f4466d = true;
    }
}
