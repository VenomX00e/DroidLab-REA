package p172n;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: n.f */
/* JADX INFO: loaded from: classes.dex */
public class C2555f implements Iterable {

    /* JADX INFO: renamed from: i */
    public C2552c f8795i;

    /* JADX INFO: renamed from: j */
    public C2552c f8796j;

    /* JADX INFO: renamed from: k */
    public final WeakHashMap f8797k = new WeakHashMap();

    /* JADX INFO: renamed from: l */
    public int f8798l = 0;

    /* JADX INFO: renamed from: b */
    public C2552c mo4958b(Object obj) {
        C2552c c2552c = this.f8795i;
        while (c2552c != null && !c2552c.f8788i.equals(obj)) {
            c2552c = c2552c.f8790k;
        }
        return c2552c;
    }

    /* JADX INFO: renamed from: c */
    public Object mo4959c(Object obj) {
        C2552c c2552cMo4958b = mo4958b(obj);
        if (c2552cMo4958b == null) {
            return null;
        }
        this.f8798l--;
        WeakHashMap weakHashMap = this.f8797k;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC2554e) it.next()).mo4960a(c2552cMo4958b);
            }
        }
        C2552c c2552c = c2552cMo4958b.f8791l;
        if (c2552c != null) {
            c2552c.f8790k = c2552cMo4958b.f8790k;
        } else {
            this.f8795i = c2552cMo4958b.f8790k;
        }
        C2552c c2552c2 = c2552cMo4958b.f8790k;
        if (c2552c2 != null) {
            c2552c2.f8791l = c2552c;
        } else {
            this.f8796j = c2552c;
        }
        c2552cMo4958b.f8790k = null;
        c2552cMo4958b.f8791l = null;
        return c2552cMo4958b.f8789j;
    }

    public final boolean equals(Object obj) {
        C2551b c2551b;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2555f)) {
            return false;
        }
        C2555f c2555f = (C2555f) obj;
        if (this.f8798l != c2555f.f8798l) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c2555f.iterator();
        while (true) {
            c2551b = (C2551b) it;
            if (!c2551b.hasNext()) {
                break;
            }
            C2551b c2551b2 = (C2551b) it2;
            if (!c2551b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c2551b.next();
            Object next = c2551b2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (c2551b.hasNext() || ((C2551b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C2551b c2551b = (C2551b) it;
            if (!c2551b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c2551b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C2551b c2551b = new C2551b(this.f8795i, this.f8796j, 0);
        this.f8797k.put(c2551b, Boolean.FALSE);
        return c2551b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C2551b c2551b = (C2551b) it;
            if (!c2551b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c2551b.next()).toString());
            if (c2551b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
