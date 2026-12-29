package p041I1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p156j3.AbstractC2360w;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p216w3.AbstractC3296t;

/* JADX INFO: renamed from: I1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0836d extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3268j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0837e f3269k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0836d(C0837e c0837e, int i4) {
        super(0);
        this.f3268j = i4;
        this.f3269k = c0837e;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x017b  */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() throws NoSuchMethodException, ClassNotFoundException {
        boolean z4;
        Class clsM960b;
        boolean z5;
        boolean z6;
        switch (this.f3268j) {
            case 0:
                Class<?> clsLoadClass = this.f3269k.f3270a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                AbstractC3284h.m5897d(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                AbstractC3284h.m5897d(method, "getBoundsMethod");
                if (method.getReturnType().equals(AbstractC2360w.m4608g(AbstractC3296t.m5905a(Rect.class))) && Modifier.isPublic(method.getModifiers())) {
                    AbstractC3284h.m5897d(method2, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (method2.getReturnType().equals(AbstractC2360w.m4608g(AbstractC3296t.m5905a(cls))) && Modifier.isPublic(method2.getModifiers())) {
                        AbstractC3284h.m5897d(method3, "getStateMethod");
                        if (method3.getReturnType().equals(AbstractC2360w.m4608g(AbstractC3296t.m5905a(cls))) && Modifier.isPublic(method3.getModifiers())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                C0837e c0837e = this.f3269k;
                try {
                    clsM960b = c0837e.f3271b.m960b();
                    break;
                } catch (ClassNotFoundException unused) {
                    clsM960b = null;
                }
                if (clsM960b == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = c0837e.f3270a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC3284h.m5897d(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method4 = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsM960b);
                Method method5 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsM960b);
                AbstractC3284h.m5897d(method4, "addListenerMethod");
                if (Modifier.isPublic(method4.getModifiers())) {
                    AbstractC3284h.m5897d(method5, "removeListenerMethod");
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                Class<?> clsLoadClass3 = this.f3269k.f3270a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC3284h.m5897d(clsLoadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method6 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                AbstractC3284h.m5897d(method6, "addListenerMethod");
                if (Modifier.isPublic(method6.getModifiers())) {
                    AbstractC3284h.m5897d(method7, "removeListenerMethod");
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            default:
                C0837e c0837e2 = this.f3269k;
                Class<?> clsLoadClass4 = c0837e2.f3272c.f1969a.loadClass("androidx.window.extensions.WindowExtensions");
                AbstractC3284h.m5897d(clsLoadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method method8 = clsLoadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass5 = c0837e2.f3270a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC3284h.m5897d(clsLoadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                AbstractC3284h.m5897d(method8, "getWindowLayoutComponentMethod");
                return Boolean.valueOf(Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(clsLoadClass5));
        }
    }
}
