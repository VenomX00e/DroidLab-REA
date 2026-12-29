package p094V;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p013C2.AbstractC0100a;
import p013C2.RunnableC0095V;
import p183p2.AbstractC2686a;
import p191r0.C2987x0;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3252m;
import p213w0.C3255p;
import p216w3.AbstractC3284h;
import p223y0.C3387c;

/* JADX INFO: renamed from: V.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1417a {

    /* JADX INFO: renamed from: a */
    public static final C1417a f5023a = new C1417a();

    /* JADX INFO: renamed from: a */
    public static void m2509a(ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C2987x0 c2987x0;
        C3252m c3252m;
        InterfaceC3204c interfaceC3204c;
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            int i5 = i4 + 1;
            long jKeyAt = longSparseArray.keyAt(i4);
            ViewTranslationResponse viewTranslationResponseM194i = AbstractC0100a.m194i(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseM194i != null && (value = viewTranslationResponseM194i.getValue("android:text")) != null && (text = value.getText()) != null && (c2987x0 = (C2987x0) viewOnAttachStateChangeListenerC1419c.m2515f().m5044e((int) jKeyAt)) != null && (c3252m = c2987x0.f10286a) != null) {
                Object obj = c3252m.f11039d.f11031i.get(AbstractC3247h.f11014j);
                if (obj == null) {
                    obj = null;
                }
                C3240a c3240a = (C3240a) obj;
                if (c3240a != null && (interfaceC3204c = (InterfaceC3204c) c3240a.f10995b) != null) {
                }
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2510b(ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C3252m c3252m;
        String strM5201p;
        for (long j4 : jArr) {
            C2987x0 c2987x0 = (C2987x0) viewOnAttachStateChangeListenerC1419c.m2515f().m5044e((int) j4);
            if (c2987x0 != null && (c3252m = c2987x0.f10286a) != null) {
                AbstractC0100a.m198m();
                ViewTranslationRequest.Builder builderM192g = AbstractC0100a.m192g(viewOnAttachStateChangeListenerC1419c.f5029i.getAutofillId(), c3252m.f11042g);
                Object obj = c3252m.f11039d.f11031i.get(C3255p.f11081t);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (strM5201p = AbstractC2686a.m5201p("\n", list)) != null) {
                    builderM192g.setValue("android:text", TranslationRequestValue.forText(new C3387c(strM5201p, null, null, null)));
                    consumer.accept(builderM192g.build());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2511c(ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (AbstractC3284h.m5894a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            m2509a(viewOnAttachStateChangeListenerC1419c, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC1419c.f5029i.post(new RunnableC0095V(viewOnAttachStateChangeListenerC1419c, 25, longSparseArray));
        }
    }
}
