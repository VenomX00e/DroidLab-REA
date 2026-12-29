package p191r0;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.LinkedHashMap;
import p094V.ViewOnAttachStateChangeListenerC1419c;
import p176o.C2610s;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3247h;
import p213w0.C3240a;
import p213w0.C3255p;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r0.E */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC2899E implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a */
    public static final ViewTranslationCallbackC2899E f9941a = new ViewTranslationCallbackC2899E();

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[LOOP:0: B:5:0x001d->B:27:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[EDGE_INSN: B:30:0x0080->B:28:0x0080 BREAK  A[LOOP:0: B:5:0x001d->B:27:0x007d], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        InterfaceC3202a interfaceC3202a;
        AbstractC3284h.m5896c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1419c contentCaptureManager$ui_release = ((C2974r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5035o = 1;
        C2610s c2610sM2515f = contentCaptureManager$ui_release.m2515f();
        Object[] objArr = c2610sM2515f.f8940c;
        long[] jArr = c2610sM2515f.f8938a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            LinkedHashMap linkedHashMap = ((C2987x0) objArr[(i4 << 3) + i6]).f10286a.f11039d.f11031i;
                            Object obj = linkedHashMap.get(C3255p.f11083v);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                Object obj2 = linkedHashMap.get(AbstractC3247h.f11016l);
                                C3240a c3240a = (C3240a) (obj2 != null ? obj2 : null);
                                if (c3240a != null && (interfaceC3202a = (InterfaceC3202a) c3240a.f10995b) != null) {
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[LOOP:0: B:5:0x001d->B:28:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[EDGE_INSN: B:31:0x0088->B:29:0x0088 BREAK  A[LOOP:0: B:5:0x001d->B:28:0x0085], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        InterfaceC3204c interfaceC3204c;
        AbstractC3284h.m5896c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1419c contentCaptureManager$ui_release = ((C2974r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5035o = 1;
        C2610s c2610sM2515f = contentCaptureManager$ui_release.m2515f();
        Object[] objArr = c2610sM2515f.f8940c;
        long[] jArr = c2610sM2515f.f8938a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            LinkedHashMap linkedHashMap = ((C2987x0) objArr[(i4 << 3) + i6]).f10286a.f11039d.f11031i;
                            Object obj = linkedHashMap.get(C3255p.f11083v);
                            if (obj == null) {
                                obj = null;
                            }
                            if (AbstractC3284h.m5894a(obj, Boolean.TRUE)) {
                                Object obj2 = linkedHashMap.get(AbstractC3247h.f11015k);
                                C3240a c3240a = (C3240a) (obj2 != null ? obj2 : null);
                                if (c3240a != null && (interfaceC3204c = (InterfaceC3204c) c3240a.f10995b) != null) {
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        InterfaceC3204c interfaceC3204c;
        AbstractC3284h.m5896c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1419c contentCaptureManager$ui_release = ((C2974r) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5035o = 2;
        C2610s c2610sM2515f = contentCaptureManager$ui_release.m2515f();
        Object[] objArr = c2610sM2515f.f8940c;
        long[] jArr = c2610sM2515f.f8938a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        LinkedHashMap linkedHashMap = ((C2987x0) objArr[(i4 << 3) + i6]).f10286a.f11039d.f11031i;
                        Object obj = linkedHashMap.get(C3255p.f11083v);
                        if (obj == null) {
                            obj = null;
                        }
                        if (AbstractC3284h.m5894a(obj, Boolean.FALSE)) {
                            Object obj2 = linkedHashMap.get(AbstractC3247h.f11015k);
                            C3240a c3240a = (C3240a) (obj2 != null ? obj2 : null);
                            if (c3240a != null && (interfaceC3204c = (InterfaceC3204c) c3240a.f10995b) != null) {
                            }
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }
}
