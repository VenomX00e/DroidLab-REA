package p098W0;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: W0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1429b {
    /* JADX INFO: renamed from: a */
    public static <T> T m2532a(Bundle bundle, String str, Class<T> cls) {
        return (T) bundle.getParcelable(str, cls);
    }

    /* JADX INFO: renamed from: b */
    public static <T> T[] m2533b(Bundle bundle, String str, Class<T> cls) {
        return (T[]) bundle.getParcelableArray(str, cls);
    }

    /* JADX INFO: renamed from: c */
    public static <T> ArrayList<T> m2534c(Bundle bundle, String str, Class<? extends T> cls) {
        return bundle.getParcelableArrayList(str, cls);
    }

    /* JADX INFO: renamed from: d */
    public static <T extends Serializable> T m2535d(Bundle bundle, String str, Class<T> cls) {
        return (T) bundle.getSerializable(str, cls);
    }

    /* JADX INFO: renamed from: e */
    public static <T> SparseArray<T> m2536e(Bundle bundle, String str, Class<? extends T> cls) {
        return bundle.getSparseParcelableArray(str, cls);
    }
}
