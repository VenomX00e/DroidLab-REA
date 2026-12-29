package p155j2;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p013C2.RunnableC0131r;
import p068O1.C1142f;
import p074P2.C1235d;
import p136f2.C2085a;
import p146h2.C2142a;
import p151i2.InterfaceC2229g;
import p151i2.InterfaceC2230h;
import p156j3.AbstractC2360w;
import p160k2.AbstractC2433r;
import p160k2.C2428m;
import p170m2.C2537b;
import p197s2.AbstractC3062a;
import p197s2.HandlerC3065d;
import p210v2.AbstractC3201b;
import p215w2.C3272a;
import p215w2.C3274c;
import p215w2.C3276e;

/* JADX INFO: renamed from: j2.s */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2334s extends AbstractBinderC1933e implements InterfaceC2229g, InterfaceC2230h {

    /* JADX INFO: renamed from: i */
    public static final C2537b f8109i = AbstractC3201b.f10924a;

    /* JADX INFO: renamed from: b */
    public final Context f8110b;

    /* JADX INFO: renamed from: c */
    public final Handler f8111c;

    /* JADX INFO: renamed from: d */
    public final C2537b f8112d;

    /* JADX INFO: renamed from: e */
    public final Set f8113e;

    /* JADX INFO: renamed from: f */
    public final C1235d f8114f;

    /* JADX INFO: renamed from: g */
    public C3272a f8115g;

    /* JADX INFO: renamed from: h */
    public C1142f f8116h;

    public BinderC2334s(Context context, HandlerC3065d handlerC3065d, C1235d c1235d) {
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f8110b = context;
        this.f8111c = handlerC3065d;
        this.f8114f = c1235d;
        this.f8113e = (Set) c1235d.f4534a;
        this.f8112d = f8109i;
    }

    @Override // p151i2.InterfaceC2229g
    /* JADX INFO: renamed from: a */
    public final void mo4400a(int i4) {
        C1142f c1142f = this.f8116h;
        C2326k c2326k = (C2326k) ((C2319d) c1142f.f4261f).f8073j.get((C2317b) c1142f.f4258c);
        if (c2326k != null) {
            if (c2326k.f8087i) {
                c2326k.m4513p(new C2142a(17));
            } else {
                c2326k.mo4400a(i4);
            }
        }
    }

    @Override // p151i2.InterfaceC2229g
    /* JADX INFO: renamed from: b */
    public final void mo4401b() {
        GoogleSignInAccount googleSignInAccountM3776a;
        C3272a c3272a = this.f8115g;
        c3272a.getClass();
        boolean z4 = false;
        try {
            c3272a.f11136z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = c3272a.f6475c;
                ReentrantLock reentrantLock = C2085a.f7230c;
                AbstractC2433r.m4773b(context);
                ReentrantLock reentrantLock2 = C2085a.f7230c;
                reentrantLock2.lock();
                try {
                    if (C2085a.f7231d == null) {
                        C2085a.f7231d = new C2085a(context.getApplicationContext());
                    }
                    C2085a c2085a = C2085a.f7231d;
                    reentrantLock2.unlock();
                    String strM4309a = c2085a.m4309a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strM4309a)) {
                        String strM4309a2 = c2085a.m4309a("googleSignInAccount:" + strM4309a);
                        if (strM4309a2 != null) {
                            try {
                                googleSignInAccountM3776a = GoogleSignInAccount.m3776a(strM4309a2);
                            } catch (JSONException unused) {
                                googleSignInAccountM3776a = null;
                            }
                        }
                    }
                    googleSignInAccountM3776a = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountM3776a = null;
            }
            Integer num = c3272a.f11134B;
            AbstractC2433r.m4773b(num);
            C2428m c2428m = new C2428m(2, account, num.intValue(), googleSignInAccountM3776a);
            C3274c c3274c = (C3274c) c3272a.m3798o();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(c3274c.f6641c);
            int i4 = AbstractC3062a.f10511a;
            parcelObtain.writeInt(1);
            int iM4625x = AbstractC2360w.m4625x(parcelObtain, 20293);
            AbstractC2360w.m4627z(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            AbstractC2360w.m4621t(parcelObtain, 2, c2428m, 0);
            AbstractC2360w.m4626y(parcelObtain, iM4625x);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                c3274c.f6640b.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e2) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f8111c.post(new RunnableC0131r(20, this, new C3276e(1, new C2142a(8, null), null), z4));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e2);
            }
        }
    }

    @Override // p151i2.InterfaceC2230h
    /* JADX INFO: renamed from: c */
    public final void mo4402c(C2142a c2142a) {
        this.f8116h.m2084b(c2142a);
    }
}
