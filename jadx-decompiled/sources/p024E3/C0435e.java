package p024E3;

import java.util.regex.Matcher;
import p011C0.C0072s;
import p156j3.AbstractC2342e;

/* JADX INFO: renamed from: E3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0435e extends AbstractC2342e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0072s f2137i;

    public C0435e(C0072s c0072s) {
        this.f2137i = c0072s;
    }

    @Override // p156j3.AbstractC2338a
    /* JADX INFO: renamed from: b */
    public final int mo1002b() {
        return ((Matcher) this.f2137i.f200j).groupCount() + 1;
    }

    @Override // p156j3.AbstractC2338a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        String strGroup = ((Matcher) this.f2137i.f200j).group(i4);
        return strGroup == null ? "" : strGroup;
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // p156j3.AbstractC2342e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
