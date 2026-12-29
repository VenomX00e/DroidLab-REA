package p179o3;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p162l.C2465W;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: o3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2664a implements InterfaceC2542c, InterfaceC2667d, Serializable {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2542c f9067i;

    public AbstractC2664a(InterfaceC2542c interfaceC2542c) {
        this.f9067i = interfaceC2542c;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC2667d mo1174d() {
        InterfaceC2542c interfaceC2542c = this.f9067i;
        if (interfaceC2542c instanceof InterfaceC2667d) {
            return (InterfaceC2667d) interfaceC2542c;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* JADX INFO: renamed from: m */
    public StackTraceElement mo1763m() {
        int iIntValue;
        String strM5126c;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        InterfaceC2668e interfaceC2668e = (InterfaceC2668e) getClass().getAnnotation(InterfaceC2668e.class);
        String str = null;
        if (interfaceC2668e == null || interfaceC2668e.m5130v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i4 = iIntValue >= 0 ? interfaceC2668e.m5128l()[iIntValue] : -1;
        C2465W c2465w = AbstractC2669f.f9072b;
        C2465W c2465w2 = AbstractC2669f.f9071a;
        if (c2465w == null) {
            try {
                C2465W c2465w3 = new C2465W(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC2669f.f9072b = c2465w3;
                c2465w = c2465w3;
            } catch (Exception unused2) {
                AbstractC2669f.f9072b = c2465w2;
                c2465w = c2465w2;
            }
        }
        if (c2465w != c2465w2 && (method = c2465w.f8548a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = c2465w.f8549b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = c2465w.f8550c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strM5126c = interfaceC2668e.m5126c();
        } else {
            strM5126c = str + '/' + interfaceC2668e.m5126c();
        }
        return new StackTraceElement(strM5126c, interfaceC2668e.m5129m(), interfaceC2668e.m5127f(), i4);
    }

    /* JADX INFO: renamed from: n */
    public abstract Object mo585n(Object obj);

    /* JADX INFO: renamed from: o */
    public void mo5125o() {
    }

    @Override // p171m3.InterfaceC2542c
    public final void resumeWith(Object obj) {
        InterfaceC2542c interfaceC2542c = this;
        while (true) {
            AbstractC2664a abstractC2664a = (AbstractC2664a) interfaceC2542c;
            InterfaceC2542c interfaceC2542c2 = abstractC2664a.f9067i;
            AbstractC3284h.m5895b(interfaceC2542c2);
            try {
                obj = abstractC2664a.mo585n(obj);
                if (obj == EnumC2577a.f8847i) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC3457a.m6062s(th);
            }
            abstractC2664a.mo5125o();
            if (!(interfaceC2542c2 instanceof AbstractC2664a)) {
                interfaceC2542c2.resumeWith(obj);
                return;
            }
            interfaceC2542c = interfaceC2542c2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objMo1763m = mo1763m();
        if (objMo1763m == null) {
            objMo1763m = getClass().getName();
        }
        sb.append(objMo1763m);
        return sb.toString();
    }
}
