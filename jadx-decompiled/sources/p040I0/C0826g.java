package p040I0;

import java.util.ArrayList;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: I0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0826g {

    /* JADX INFO: renamed from: b */
    public static final C0826g f3240b = new C0826g(0);

    /* JADX INFO: renamed from: c */
    public static final C0826g f3241c = new C0826g(1);

    /* JADX INFO: renamed from: a */
    public final int f3242a;

    public C0826g(int i4) {
        this.f3242a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0826g) {
            return this.f3242a == ((C0826g) obj).f3242a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3242a;
    }

    public final String toString() {
        int i4 = this.f3242a;
        if (i4 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i4 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i4 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + AbstractC2686a.m5201p(", ", arrayList) + ']';
    }
}
