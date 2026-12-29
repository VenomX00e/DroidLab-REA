package p028F2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import p029F3.AbstractC0557E;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p034G3.C0651d;
import p035H.InterfaceC0717e0;
import p053K3.AbstractC0994n;
import p061M3.C1090e;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.A0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0468A0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2197m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Context f2198n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0497W f2199o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f2200p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f2201q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0717e0 f2202r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0468A0(Context context, C0497W c0497w, int i4, int i5, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2198n = context;
        this.f2199o = c0497w;
        this.f2200p = i4;
        this.f2201q = i5;
        this.f2202r = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0468A0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0468A0(this.f2198n, this.f2199o, this.f2200p, this.f2201q, this.f2202r, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        Bitmap bitmapDecodeFile;
        boolean z4 = this.f2199o.f2329f;
        int i4 = this.f2197m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            Context context = this.f2198n;
            if (AbstractC2686a.m5171A(context, z4, true)) {
                File fileM5184P = AbstractC2686a.m5184P(context, z4, true);
                if (fileM5184P.isFile()) {
                    int iMax = Math.max(this.f2200p, this.f2201q);
                    if (iMax < 720) {
                        iMax = 720;
                    }
                    if (iMax > 2560) {
                        iMax = 2560;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(fileM5184P.getAbsolutePath(), options);
                    if (options.outWidth <= 0 || options.outHeight <= 0) {
                        bitmapDecodeFile = null;
                    } else {
                        int i5 = 1;
                        while (true) {
                            int i6 = i5 * 2;
                            if (Math.max(options.outWidth, options.outHeight) / i6 < iMax) {
                                break;
                            }
                            i5 = i6;
                        }
                        String absolutePath = fileM5184P.getAbsolutePath();
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i5;
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
                    }
                } else {
                    bitmapDecodeFile = null;
                }
                C1090e c1090e = AbstractC0557E.f2515a;
                C0651d c0651d = AbstractC0994n.f3799a;
                C0552z0 c0552z0 = new C0552z0(bitmapDecodeFile, this.f2202r, null);
                this.f2197m = 1;
                Object objM1196A = AbstractC0624y.m1196A(c0651d, c0552z0, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1196A == enumC2577a) {
                    return enumC2577a;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
