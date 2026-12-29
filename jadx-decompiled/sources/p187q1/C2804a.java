package p187q1;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import p159k1.C2412i;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2804a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9574a;

    /* JADX INFO: renamed from: b */
    public final C2815l f9575b;

    /* JADX INFO: renamed from: c */
    public boolean f9576c;

    /* JADX INFO: renamed from: d */
    public int f9577d;

    public C2804a(C2815l c2815l) {
        c2815l.getClass();
        this.f9574a = new ArrayList();
        this.f9577d = -1;
        this.f9575b = c2815l;
    }

    /* JADX INFO: renamed from: a */
    public final int m5432a(boolean z4) {
        String str;
        C2815l c2815l = this.f9575b;
        if (this.f9576c) {
            throw new IllegalStateException("commit already called");
        }
        if (C2815l.m5436j(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C2818o());
            ArrayList arrayList = this.f9574a;
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(this.f9577d);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f9576c);
            if (!arrayList.isEmpty()) {
                printWriter.print("  ");
                printWriter.println("Operations:");
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C2817n c2817n = (C2817n) arrayList.get(i4);
                    switch (c2817n.f9614a) {
                        case 0:
                            str = "NULL";
                            break;
                        case 1:
                            str = "ADD";
                            break;
                        case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                            str = "REPLACE";
                            break;
                        case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                            str = "REMOVE";
                            break;
                        case C2412i.LONG_FIELD_NUMBER /* 4 */:
                            str = "HIDE";
                            break;
                        case C2412i.STRING_FIELD_NUMBER /* 5 */:
                            str = "SHOW";
                            break;
                        case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                            str = "DETACH";
                            break;
                        case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                            str = "ATTACH";
                            break;
                        case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                            str = "SET_PRIMARY_NAV";
                            break;
                        case 9:
                            str = "UNSET_PRIMARY_NAV";
                            break;
                        case 10:
                            str = "OP_SET_MAX_LIFECYCLE";
                            break;
                        default:
                            str = "cmd=" + c2817n.f9614a;
                            break;
                    }
                    printWriter.print("  ");
                    printWriter.print("  Op #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.print(str);
                    printWriter.print(" ");
                    printWriter.println(c2817n.f9615b);
                    if (c2817n.f9616c != 0 || c2817n.f9617d != 0) {
                        printWriter.print("  ");
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c2817n.f9616c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c2817n.f9617d));
                    }
                    if (c2817n.f9618e != 0 || c2817n.f9619f != 0) {
                        printWriter.print("  ");
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c2817n.f9618e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c2817n.f9619f));
                    }
                }
            }
            printWriter.close();
        }
        this.f9576c = true;
        this.f9577d = -1;
        if (!z4) {
            c2815l.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        synchronized (c2815l.f9606a) {
            try {
                if (!z4) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f9577d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f9577d >= 0) {
            sb.append(" #");
            sb.append(this.f9577d);
        }
        sb.append("}");
        return sb.toString();
    }
}
