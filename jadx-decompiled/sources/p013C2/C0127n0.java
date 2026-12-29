package p013C2;

import android.util.Log;
import java.util.ArrayList;
import p005B.AbstractC0025a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0127n0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f374a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f375b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f376c;

    /* JADX INFO: renamed from: d */
    public long f377d;

    /* JADX INFO: renamed from: e */
    public boolean f378e;

    /* JADX INFO: renamed from: f */
    public String f379f;

    /* JADX INFO: renamed from: a */
    public final void m362a(int i4, int i5, String str) {
        int i6;
        if (!this.f376c && (i6 = this.f375b) >= 0) {
            ArrayList arrayList = this.f374a;
            if (i6 < arrayList.size()) {
                Object obj = arrayList.get(this.f375b);
                AbstractC3284h.m5897d(obj, "get(...)");
                C0125m0 c0125m0 = (C0125m0) obj;
                if (AbstractC3284h.m5894a(c0125m0.f369a, str)) {
                    if (c0125m0.f370b == i4 && c0125m0.f371c == i5) {
                        return;
                    }
                    arrayList.set(this.f375b, new C0125m0(i4, i5, str));
                    this.f378e = true;
                    Log.d("DroidLab.TextUndoManager", "Selection/Cursor changed to " + i4 + "-" + i5 + ", forcing new state on next change");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m363b(int i4, int i5, String str) {
        int i6;
        AbstractC3284h.m5898e(str, "newText");
        if (this.f376c) {
            return;
        }
        String str2 = this.f379f;
        if (str2 != null && str.equals(str2)) {
            this.f379f = null;
            AbstractC0025a.m55q("Ignored text change matching pending ignore text: '", str, "'", "DroidLab.TextUndoManager");
            return;
        }
        this.f379f = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0125m0 c0125m0 = new C0125m0(i4, i5, str);
        ArrayList arrayList = this.f374a;
        if (arrayList.isEmpty()) {
            arrayList.add(c0125m0);
            this.f375b = 0;
            this.f377d = jCurrentTimeMillis;
            this.f378e = false;
            AbstractC0025a.m55q("Initial history state recorded: '", str, "'", "DroidLab.TextUndoManager");
            return;
        }
        Object obj = arrayList.get(this.f375b);
        AbstractC3284h.m5897d(obj, "get(...)");
        String str3 = ((C0125m0) obj).f369a;
        if (AbstractC3284h.m5894a(str3, str)) {
            arrayList.set(this.f375b, c0125m0);
            return;
        }
        long j4 = jCurrentTimeMillis - this.f377d;
        boolean z4 = str.endsWith(" ") || str.endsWith("\n") || str.endsWith("\t");
        boolean z5 = Math.abs(str.length() - str3.length()) > 5;
        if (!this.f378e && (i6 = this.f375b) != 0 && !z4 && !z5 && j4 <= 1000) {
            arrayList.set(i6, c0125m0);
            return;
        }
        while (arrayList.size() > this.f375b + 1) {
            arrayList.remove(arrayList.size() - 1);
        }
        arrayList.add(c0125m0);
        int size = arrayList.size() - 1;
        this.f375b = size;
        this.f377d = jCurrentTimeMillis;
        this.f378e = false;
        Log.d("DroidLab.TextUndoManager", "New history checkpoint recorded at index " + size + ": '" + str + "' (WordBoundary: " + z4 + ", BigChange: " + z5 + ", Timeout: " + (j4 > 1000) + ")");
    }

    /* JADX INFO: renamed from: c */
    public final C0125m0 m364c() {
        int i4 = this.f375b;
        ArrayList arrayList = this.f374a;
        if (i4 >= arrayList.size() - 1) {
            return null;
        }
        int i5 = this.f375b + 1;
        this.f375b = i5;
        Object obj = arrayList.get(i5);
        AbstractC3284h.m5897d(obj, "get(...)");
        C0125m0 c0125m0 = (C0125m0) obj;
        this.f378e = true;
        String str = c0125m0.f369a;
        this.f379f = str;
        Log.d("DroidLab.TextUndoManager", "Performing redo, new index: " + this.f375b + ", text: '" + str + "'");
        return c0125m0;
    }

    /* JADX INFO: renamed from: d */
    public final C0125m0 m365d(String str) {
        ArrayList arrayList = this.f374a;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!AbstractC3284h.m5894a(((C0125m0) arrayList.get(this.f375b)).f369a, str)) {
            while (arrayList.size() > this.f375b + 1) {
                arrayList.remove(arrayList.size() - 1);
            }
            arrayList.add(new C0125m0(-1, -1, str));
            this.f375b = arrayList.size() - 1;
        }
        int i4 = this.f375b;
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        this.f375b = i5;
        Object obj = arrayList.get(i5);
        AbstractC3284h.m5897d(obj, "get(...)");
        C0125m0 c0125m0 = (C0125m0) obj;
        this.f378e = true;
        String str2 = c0125m0.f369a;
        this.f379f = str2;
        Log.d("DroidLab.TextUndoManager", "Performing undo, new index: " + this.f375b + ", text: '" + str2 + "'");
        return c0125m0;
    }
}
