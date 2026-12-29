package p160k2;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1859a;
import p106Y2.AbstractC1489d;
import p146h2.C2142a;
import p151i2.InterfaceC2229g;
import p197s2.HandlerC3065d;

/* JADX INFO: renamed from: k2.s */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC2434s extends HandlerC3065d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1859a f8439a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2434s(AbstractC1859a abstractC1859a, Looper looper) {
        super(looper, 1);
        this.f8439a = abstractC1859a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f8439a.f6494v.get() != message.arg1) {
            int i4 = message.what;
            if (i4 == 2 || i4 == 1 || i4 == 7) {
                AbstractC2430o abstractC2430o = (AbstractC2430o) message.obj;
                abstractC2430o.getClass();
                abstractC2430o.m4770c();
                return;
            }
            return;
        }
        int i5 = message.what;
        if ((i5 == 1 || i5 == 7 || i5 == 4 || i5 == 5) && !this.f8439a.mo3788e()) {
            AbstractC2430o abstractC2430o2 = (AbstractC2430o) message.obj;
            abstractC2430o2.getClass();
            abstractC2430o2.m4770c();
            return;
        }
        int i6 = message.what;
        if (i6 == 4) {
            AbstractC1859a abstractC1859a = this.f8439a;
            abstractC1859a.f6491s = new C2142a(message.arg2);
            if (!abstractC1859a.f6492t && !TextUtils.isEmpty(abstractC1859a.mo3799p()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC1859a.mo3799p());
                    AbstractC1859a abstractC1859a2 = this.f8439a;
                    if (!abstractC1859a2.f6492t) {
                        abstractC1859a2.m3802t(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            AbstractC1859a abstractC1859a3 = this.f8439a;
            C2142a c2142a = abstractC1859a3.f6491s;
            if (c2142a == null) {
                c2142a = new C2142a(8);
            }
            abstractC1859a3.f6481i.mo2083a(c2142a);
            System.currentTimeMillis();
            return;
        }
        if (i6 == 5) {
            AbstractC1859a abstractC1859a4 = this.f8439a;
            C2142a c2142a2 = abstractC1859a4.f6491s;
            if (c2142a2 == null) {
                c2142a2 = new C2142a(8);
            }
            abstractC1859a4.f6481i.mo2083a(c2142a2);
            System.currentTimeMillis();
            return;
        }
        if (i6 == 3) {
            Object obj = message.obj;
            this.f8439a.f6481i.mo2083a(new C2142a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i6 == 6) {
            this.f8439a.m3802t(5, null);
            C2422g c2422g = this.f8439a.f6486n;
            if (c2422g != null) {
                ((InterfaceC2229g) c2422g.f8406a).mo4400a(message.arg2);
            }
            System.currentTimeMillis();
            AbstractC1859a.m3784s(this.f8439a, 5, 1, null);
            return;
        }
        if (i6 == 2 && !this.f8439a.isConnected()) {
            AbstractC2430o abstractC2430o3 = (AbstractC2430o) message.obj;
            abstractC2430o3.getClass();
            abstractC2430o3.m4770c();
            return;
        }
        int i7 = message.what;
        if (i7 != 2 && i7 != 1 && i7 != 7) {
            Log.wtf("GmsClient", AbstractC1489d.m2665o(i7, "Don't know how to handle message: "), new Exception());
            return;
        }
        AbstractC2430o abstractC2430o4 = (AbstractC2430o) message.obj;
        synchronized (abstractC2430o4) {
            try {
                bool = abstractC2430o4.f8429a;
                if (abstractC2430o4.f8430b) {
                    Log.w("GmsClient", "Callback proxy " + abstractC2430o4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC1859a abstractC1859a5 = abstractC2430o4.f8434f;
            int i8 = abstractC2430o4.f8432d;
            if (i8 != 0) {
                abstractC1859a5.m3802t(1, null);
                Bundle bundle = abstractC2430o4.f8433e;
                abstractC2430o4.mo4768a(new C2142a(i8, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!abstractC2430o4.mo4769b()) {
                abstractC1859a5.m3802t(1, null);
                abstractC2430o4.mo4768a(new C2142a(8, null));
            }
        }
        synchronized (abstractC2430o4) {
            abstractC2430o4.f8430b = true;
        }
        abstractC2430o4.m4770c();
    }
}
