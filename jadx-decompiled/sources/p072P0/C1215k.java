package p072P0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import p008B2.C0039g;

/* JADX INFO: renamed from: P0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1215k {

    /* JADX INFO: renamed from: a */
    public final Context f4475a;

    /* JADX INFO: renamed from: e */
    public CharSequence f4479e;

    /* JADX INFO: renamed from: f */
    public CharSequence f4480f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f4481g;

    /* JADX INFO: renamed from: h */
    public int f4482h;

    /* JADX INFO: renamed from: j */
    public AbstractC1223s f4484j;

    /* JADX INFO: renamed from: l */
    public String f4486l;

    /* JADX INFO: renamed from: m */
    public Bundle f4487m;

    /* JADX INFO: renamed from: o */
    public String f4489o;

    /* JADX INFO: renamed from: p */
    public String f4490p;

    /* JADX INFO: renamed from: q */
    public final boolean f4491q;

    /* JADX INFO: renamed from: r */
    public C1213i f4492r;

    /* JADX INFO: renamed from: s */
    public final Notification f4493s;

    /* JADX INFO: renamed from: t */
    public boolean f4494t;

    /* JADX INFO: renamed from: u */
    public final ArrayList f4495u;

    /* JADX INFO: renamed from: b */
    public final ArrayList f4476b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f4477c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f4478d = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final boolean f4483i = true;

    /* JADX INFO: renamed from: k */
    public boolean f4485k = false;

    /* JADX INFO: renamed from: n */
    public int f4488n = 0;

    public C1215k(Context context, String str) {
        Notification notification = new Notification();
        this.f4493s = notification;
        this.f4475a = context;
        this.f4489o = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f4482h = 0;
        this.f4495u = new ArrayList();
        this.f4491q = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m2173b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m2174a() {
        Bundle bundle;
        C0039g c0039g = new C0039g(this);
        C1215k c1215k = (C1215k) c0039g.f99k;
        AbstractC1223s abstractC1223s = c1215k.f4484j;
        if (abstractC1223s != null) {
            abstractC1223s.mo2165b(c0039g);
        }
        Notification notificationBuild = ((Notification.Builder) c0039g.f98j).build();
        if (abstractC1223s != null) {
            c1215k.f4484j.getClass();
        }
        if (abstractC1223s != null && (bundle = notificationBuild.extras) != null) {
            abstractC1223s.mo2164a(bundle);
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m2175c(int i4, boolean z4) {
        Notification notification = this.f4493s;
        if (z4) {
            notification.flags = i4 | notification.flags;
        } else {
            notification.flags = (~i4) & notification.flags;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2176d(AbstractC1223s abstractC1223s) {
        if (this.f4484j != abstractC1223s) {
            this.f4484j = abstractC1223s;
            if (((C1215k) abstractC1223s.f4505a) != this) {
                abstractC1223s.f4505a = this;
                m2176d(abstractC1223s);
            }
        }
    }
}
