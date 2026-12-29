package p068O1;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import com.google.android.gms.internal.play_billing.AbstractC1987w;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import p108Z0.InterfaceC1510a;
import p112a0.AbstractC1564h;
import p112a0.AbstractC1570n;
import p112a0.C1556O;
import p112a0.C1567k;

/* JADX INFO: renamed from: O1.A */
/* JADX INFO: loaded from: classes.dex */
public final class C1122A {

    /* JADX INFO: renamed from: a */
    public int f4138a;

    /* JADX INFO: renamed from: b */
    public final Object f4139b;

    /* JADX INFO: renamed from: c */
    public Object f4140c;

    /* JADX INFO: renamed from: d */
    public Object f4141d;

    public C1122A(int i4, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f4138a = i4;
        this.f4141d = str;
        this.f4139b = arrayList;
        this.f4140c = arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public int m2004a() {
        Paint.Cap strokeCap = ((Paint) this.f4139b).getStrokeCap();
        int i4 = strokeCap == null ? -1 : AbstractC1564h.f5382a[strokeCap.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public int m2005b() {
        Paint.Join strokeJoin = ((Paint) this.f4139b).getStrokeJoin();
        int i4 = strokeJoin == null ? -1 : AbstractC1564h.f5383b[strokeJoin.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: c */
    public void m2006c(float f) {
        ((Paint) this.f4139b).setAlpha((int) Math.rint(f * 255.0f));
    }

    /* JADX INFO: renamed from: d */
    public void m2007d(int i4) {
        if (this.f4138a == i4) {
            return;
        }
        this.f4138a = i4;
        Paint paint = (Paint) this.f4139b;
        if (Build.VERSION.SDK_INT >= 29) {
            C1556O.f5375a.m2869a(paint, i4);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC1570n.m2979t(i4)));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m2008e(long j4) {
        ((Paint) this.f4139b).setColor(AbstractC1570n.m2977r(j4));
    }

    /* JADX INFO: renamed from: f */
    public void m2009f(C1567k c1567k) {
        this.f4141d = c1567k;
        ((Paint) this.f4139b).setColorFilter(c1567k != null ? c1567k.f5387a : null);
    }

    /* JADX INFO: renamed from: g */
    public void m2010g(Shader shader) {
        this.f4140c = shader;
        ((Paint) this.f4139b).setShader(shader);
    }

    /* JADX INFO: renamed from: h */
    public void m2011h(int i4) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f4139b;
        if (i4 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i4 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i4 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: i */
    public void m2012i() {
        ((Paint) this.f4139b).setStrokeJoin(Paint.Join.MITER);
    }

    /* JADX INFO: renamed from: j */
    public void m2013j(int i4) {
        ((Paint) this.f4139b).setStyle(i4 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: k */
    public void m2014k(Throwable th) {
        C1128G c1128g = (C1128G) this.f4141d;
        if (th instanceof TimeoutException) {
            c1128g.m2024P(102, 28, AbstractC1131J.f4163E);
            AbstractC1987w.m4070i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            c1128g.m2024P(95, 28, AbstractC1131J.f4163E);
            AbstractC1987w.m4070i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.f4140c).run();
    }

    public C1122A(C1128G c1128g, int i4, InterfaceC1510a interfaceC1510a, Runnable runnable) {
        this.f4138a = i4;
        this.f4139b = interfaceC1510a;
        this.f4140c = runnable;
        this.f4141d = c1128g;
    }

    public C1122A(Paint paint) {
        this.f4139b = paint;
        this.f4138a = 3;
    }
}
