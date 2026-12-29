package p093U1;

import android.content.Context;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;

/* JADX INFO: renamed from: U1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1412b extends AbstractC1413c {

    /* JADX INFO: renamed from: a */
    public final Context f5013a;

    /* JADX INFO: renamed from: b */
    public final C1485d f5014b;

    /* JADX INFO: renamed from: c */
    public final C1485d f5015c;

    /* JADX INFO: renamed from: d */
    public final String f5016d;

    public C1412b(Context context, C1485d c1485d, C1485d c1485d2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f5013a = context;
        if (c1485d == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f5014b = c1485d;
        if (c1485d2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f5015c = c1485d2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f5016d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1413c) {
            AbstractC1413c abstractC1413c = (AbstractC1413c) obj;
            if (this.f5013a.equals(((C1412b) abstractC1413c).f5013a)) {
                C1412b c1412b = (C1412b) abstractC1413c;
                if (this.f5014b.equals(c1412b.f5014b) && this.f5015c.equals(c1412b.f5015c) && this.f5016d.equals(c1412b.f5016d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f5013a.hashCode() ^ 1000003) * 1000003) ^ this.f5014b.hashCode()) * 1000003) ^ this.f5015c.hashCode()) * 1000003) ^ this.f5016d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f5013a);
        sb.append(", wallClock=");
        sb.append(this.f5014b);
        sb.append(", monotonicClock=");
        sb.append(this.f5015c);
        sb.append(", backendName=");
        return AbstractC1489d.m2667q(sb, this.f5016d, "}");
    }
}
