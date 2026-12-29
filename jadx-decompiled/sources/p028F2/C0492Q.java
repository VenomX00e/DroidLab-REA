package p028F2;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.lightsourcelabs.droidlab.SidetapNotificationListener;
import java.util.ArrayList;
import java.util.List;
import p018D2.C0281e0;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p043I3.C0870Q;
import p053K3.C0983c;
import p152i3.C2246m;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C0492Q extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2304m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Context f2305n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0492Q(Context context, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2305n = context;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0492Q) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0492Q(this.f2305n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        StatusBarNotification[] activeNotifications;
        int i4;
        ArrayList arrayList;
        int length;
        Context context;
        int i5 = this.f2304m;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f2304m = 1;
            Object objM1204g = AbstractC0624y.m1204g(150L, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1204g == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        C0983c c0983c = C0493S.f2306a;
        try {
            SidetapNotificationListener sidetapNotificationListener = SidetapNotificationListener.f6865k;
            if (sidetapNotificationListener != null) {
                try {
                    activeNotifications = sidetapNotificationListener.getActiveNotifications();
                    while (true) {
                        context = this.f2305n;
                        if (i4 >= length) {
                            break;
                        }
                        StatusBarNotification statusBarNotification = activeNotifications[i4];
                        AbstractC3284h.m5895b(statusBarNotification);
                        if (!C0493S.m1077b(statusBarNotification, context)) {
                            arrayList.add(statusBarNotification);
                        }
                        i4++;
                    }
                } catch (Throwable unused) {
                    activeNotifications = null;
                }
                i4 = 0;
                if (activeNotifications == null) {
                    activeNotifications = new StatusBarNotification[0];
                }
                arrayList = new ArrayList();
                length = activeNotifications.length;
                List<StatusBarNotification> listM4557c0 = AbstractC2349l.m4557c0(arrayList, new C0281e0(3));
                ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM4557c0));
                for (StatusBarNotification statusBarNotification2 : listM4557c0) {
                    AbstractC3284h.m5895b(statusBarNotification2);
                    arrayList2.add(C0493S.m1078c(statusBarNotification2, context));
                }
                C0870Q c0870q = C0493S.f2310e;
                c0870q.getClass();
                c0870q.m1671g(null, arrayList2);
            }
        } catch (Throwable unused2) {
        }
        return C2246m.f7694a;
    }
}
