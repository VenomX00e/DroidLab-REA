package p091U;

import android.view.ViewStructure;

/* JADX INFO: renamed from: U.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1400c {

    /* JADX INFO: renamed from: a */
    public static final C1400c f5007a = new C1400c();

    /* JADX INFO: renamed from: a */
    public final int m2471a(ViewStructure viewStructure, int i4) {
        return viewStructure.addChildCount(i4);
    }

    /* JADX INFO: renamed from: b */
    public final ViewStructure m2472b(ViewStructure viewStructure, int i4) {
        return viewStructure.newChild(i4);
    }

    /* JADX INFO: renamed from: c */
    public final void m2473c(ViewStructure viewStructure, int i4, int i5, int i6, int i7, int i8, int i9) {
        viewStructure.setDimens(i4, i5, i6, i7, i8, i9);
    }

    /* JADX INFO: renamed from: d */
    public final void m2474d(ViewStructure viewStructure, int i4, String str, String str2, String str3) {
        viewStructure.setId(i4, str, str2, str3);
    }
}
