package p146h2;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractBinderC1933e;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p160k2.InterfaceC2431p;
import p188q2.BinderC2821a;
import p202t2.AbstractC3157a;

/* JADX INFO: renamed from: h2.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2152k extends AbstractBinderC1933e implements InterfaceC2431p {

    /* JADX INFO: renamed from: b */
    public final int f7424b;

    public AbstractBinderC2152k(byte[] bArr) {
        super(2, "com.google.android.gms.common.internal.ICertData");
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f7424b = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m4373h(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC2431p)) {
            try {
                InterfaceC2431p interfaceC2431p = (InterfaceC2431p) obj;
                if (((AbstractBinderC2152k) interfaceC2431p).f7424b == this.f7424b) {
                    return Arrays.equals(mo4372i(), (byte[]) new BinderC2821a(((AbstractBinderC2152k) interfaceC2431p).mo4372i()).f9624b);
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1933e
    /* JADX INFO: renamed from: f */
    public final boolean mo3964f(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f7424b);
            return true;
        }
        BinderC2821a binderC2821a = new BinderC2821a(mo4372i());
        parcel2.writeNoException();
        int i5 = AbstractC3157a.f10817a;
        parcel2.writeStrongBinder(binderC2821a);
        return true;
    }

    public final int hashCode() {
        return this.f7424b;
    }

    /* JADX INFO: renamed from: i */
    public abstract byte[] mo4372i();
}
