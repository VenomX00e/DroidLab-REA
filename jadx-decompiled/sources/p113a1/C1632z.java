package p113a1;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.lightsourcelabs.droidlab.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: a1.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1632z {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f5480d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public WeakHashMap f5481a;

    /* JADX INFO: renamed from: b */
    public SparseArray f5482b;

    /* JADX INFO: renamed from: c */
    public WeakReference f5483c;

    /* JADX INFO: renamed from: a */
    public final View m3201a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f5481a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewM3201a = m3201a(viewGroup.getChildAt(childCount));
                if (viewM3201a != null) {
                    return viewM3201a;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return null;
        }
        throw AbstractC1489d.m2664n(size, arrayList);
    }
}
