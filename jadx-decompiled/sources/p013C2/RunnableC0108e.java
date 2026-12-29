package p013C2;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import p005B.AbstractC0025a;
import p018D2.C0291g0;
import p018D2.C0376z;
import p018D2.ComponentCallbacks2C0314k3;
import p024E3.AbstractC0437g;
import p074P2.C1240i;
import p081R1.C1315c;
import p089T1.C1384h;
import p089T1.C1385i;
import p089T1.C1386j;
import p093U1.InterfaceC1416f;
import p105Y1.C1482a;
import p105Y1.C1483b;
import p106Y2.C1497l;
import p114a2.C1641i;
import p152i3.C2239f;
import p156j3.AbstractC2360w;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p167m.C2528a;
import p173n1.C2566k;
import p173n1.C2569n;
import p173n1.C2570o;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: C2.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0108e implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f312i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f313j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f314k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f315l;

    public /* synthetic */ RunnableC0108e(C1483b c1483b, C1385i c1385i, C1240i c1240i, C1384h c1384h) {
        this.f312i = 7;
        this.f313j = c1483b;
        this.f314k = c1385i;
        this.f315l = c1384h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String string2;
        String string3;
        String string4;
        int i4 = 0;
        switch (this.f312i) {
            case 0:
                C0112g c0112g = (C0112g) this.f313j;
                String str = (String) this.f314k;
                String str2 = (String) this.f315l;
                Toast.makeText(c0112g.f328a, str + ": " + str2, 0).show();
                return;
            case 1:
                AppWidgetManager appWidgetManager = (AppWidgetManager) this.f313j;
                ComponentName componentName = (ComponentName) this.f314k;
                PendingIntent pendingIntent = (PendingIntent) this.f315l;
                MainActivity mainActivity = MainActivity.f6823T;
                try {
                    appWidgetManager.requestPinAppWidget(componentName, null, pendingIntent);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                MainActivity mainActivity2 = (MainActivity) this.f313j;
                String str3 = (String) this.f314k;
                C1497l c1497l = (C1497l) this.f315l;
                MainActivity mainActivity3 = MainActivity.f6823T;
                mainActivity2.getClass();
                ArrayList arrayList = new ArrayList();
                if (AbstractC2686a.m5197l(mainActivity2, "android.permission.READ_CONTACTS") == 0) {
                    String string5 = AbstractC0437g.m1008E0(str3).toString();
                    try {
                        Cursor cursorQuery = mainActivity2.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"contact_id", "display_name", "data1", "lookup"}, string5.length() == 0 ? null : "display_name LIKE ? OR data1 LIKE ?", string5.length() != 0 ? new String[]{AbstractC0025a.m48j("%", string5, "%"), AbstractC0025a.m48j("%", string5, "%")} : null, "display_name ASC LIMIT 40");
                        if (cursorQuery != null) {
                            try {
                                int columnIndex = cursorQuery.getColumnIndex("contact_id");
                                int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                                int columnIndex3 = cursorQuery.getColumnIndex("data1");
                                int columnIndex4 = cursorQuery.getColumnIndex("lookup");
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (columnIndex < 0 || (string = cursorQuery.getString(columnIndex)) == null) {
                                        string = "";
                                    }
                                    if (string.length() <= 0 || !linkedHashSet.contains(string)) {
                                        if (string.length() > 0) {
                                            linkedHashSet.add(string);
                                        }
                                        if (columnIndex2 < 0 || (string2 = cursorQuery.getString(columnIndex2)) == null) {
                                            string2 = "";
                                        }
                                        if (columnIndex3 < 0 || (string3 = cursorQuery.getString(columnIndex3)) == null) {
                                            string3 = "";
                                        }
                                        if (columnIndex4 < 0 || (string4 = cursorQuery.getString(columnIndex4)) == null) {
                                            string4 = "";
                                        }
                                        if (string2.length() > 0 || string3.length() > 0) {
                                            int i5 = columnIndex;
                                            arrayList.add(AbstractC2360w.m4614m(new C2239f("id", string), new C2239f("name", string2), new C2239f("number", string3), new C2239f("lookupKey", string4)));
                                            columnIndex = i5;
                                        }
                                    }
                                    break;
                                }
                                cursorQuery.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C2528a.m4937f(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Exception e4) {
                        AbstractC0025a.m54p("Error querying contacts: ", e4.getMessage(), "DroidLab.MainActivity", e4);
                    }
                }
                mainActivity2.runOnUiThread(new RunnableC0094U(c1497l, arrayList, 1));
                return;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f313j;
                Context context = (Context) this.f314k;
                C0107d0 c0107d0 = (C0107d0) this.f315l;
                if (sharedPreferences.getBoolean("active", false)) {
                    return;
                }
                C0109e0.m243b(context, c0107d0);
                return;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((C0376z) this.f313j).m884p((String) this.f314k, (String) this.f315l, false, null);
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C0291g0 c0291g0 = (C0291g0) this.f313j;
                FrameLayout frameLayout = (FrameLayout) this.f314k;
                List list = (List) this.f315l;
                if (c0291g0.f1178i == frameLayout) {
                    c0291g0.m666d(list);
                    return;
                }
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                WindowManager windowManager = (WindowManager) this.f313j;
                FrameLayout frameLayout2 = (FrameLayout) this.f314k;
                ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = (ComponentCallbacks2C0314k3) this.f315l;
                try {
                    try {
                        windowManager.removeViewImmediate(frameLayout2);
                        break;
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    windowManager.removeView(frameLayout2);
                    break;
                }
                if (AbstractC3284h.m5894a(componentCallbacks2C0314k3.f1372Q, frameLayout2)) {
                    componentCallbacks2C0314k3.f1372Q = null;
                }
                componentCallbacks2C0314k3.f1371P = false;
                componentCallbacks2C0314k3.f1373R = true;
                componentCallbacks2C0314k3.m684g(true);
                return;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C1483b c1483b = (C1483b) this.f313j;
                C1385i c1385i = (C1385i) this.f314k;
                String str4 = c1385i.f4965a;
                C1384h c1384h = (C1384h) this.f315l;
                c1483b.getClass();
                Logger logger = C1483b.f5165f;
                try {
                    InterfaceC1416f interfaceC1416fM2508a = c1483b.f5168c.m2508a(str4);
                    if (interfaceC1416fM2508a == null) {
                        String str5 = "Transport backend '" + str4 + "' is not registered";
                        logger.warning(str5);
                        new IllegalArgumentException(str5);
                    } else {
                        ((C1641i) c1483b.f5170e).m3209f(new C1482a(c1483b, c1385i, ((C1315c) interfaceC1416fM2508a).m2404a(c1384h), i4));
                    }
                    return;
                } catch (Exception e5) {
                    logger.warning("Error scheduling event " + e5.getMessage());
                    return;
                }
            default:
                C1386j c1386j = (C1386j) this.f313j;
                AbstractC2362y abstractC2362y = (AbstractC2362y) this.f314k;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f315l;
                try {
                    C2570o c2570oM4606e = AbstractC2360w.m4606e(c1386j.f4968a);
                    if (c2570oM4606e == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C2569n c2569n = (C2569n) c2570oM4606e.f8829a;
                    synchronized (c2569n.f8823d) {
                        c2569n.f8825f = threadPoolExecutor;
                        break;
                    }
                    c2570oM4606e.f8829a.mo2455a(new C2566k(abstractC2362y, threadPoolExecutor));
                    return;
                } catch (Throwable th3) {
                    abstractC2362y.mo4642l(th3);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0108e(Object obj, Object obj2, Object obj3, int i4) {
        this.f312i = i4;
        this.f313j = obj;
        this.f314k = obj2;
        this.f315l = obj3;
    }
}
