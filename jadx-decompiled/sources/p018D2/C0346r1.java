package p018D2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import p005B.AbstractC0025a;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0444n;
import p084S0.AbstractC1324f;
import p084S0.AbstractC1325g;
import p146h2.C2148g;
import p152i3.C2239f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0346r1 {

    /* JADX INFO: renamed from: d */
    public static final C2148g f1742d = new C2148g(9);

    /* JADX INFO: renamed from: e */
    public static volatile C0346r1 f1743e;

    /* JADX INFO: renamed from: f */
    public static final List f1744f;

    /* JADX INFO: renamed from: a */
    public final Context f1745a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f1746b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final C0342q1 f1747c = new C0342q1(100);

    static {
        Intent intent = new Intent("org.adw.launcher.THEMES");
        Intent intent2 = new Intent("com.novalauncher.THEME");
        Intent intent3 = new Intent("com.teslacoilsw.launcher.THEME");
        Intent intent4 = new Intent("com.gau.go.launcherex.theme");
        Intent intent5 = new Intent("com.fede.launcher.THEME_ICONPACK");
        Intent intent6 = new Intent("com.anddoes.launcher.THEME");
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("com.anddoes.launcher.THEME");
        AbstractC3284h.m5897d(intentAddCategory, "addCategory(...)");
        Intent intentAddCategory2 = new Intent("android.intent.action.MAIN").addCategory("com.teslacoilsw.launcher.THEME");
        AbstractC3284h.m5897d(intentAddCategory2, "addCategory(...)");
        Intent intentAddCategory3 = new Intent("android.intent.action.MAIN").addCategory("org.adw.launcher.THEMES");
        AbstractC3284h.m5897d(intentAddCategory3, "addCategory(...)");
        f1744f = AbstractC2350m.m4592u(intent, intent2, intent3, intent4, intent5, intent6, intentAddCategory, intentAddCategory2, intentAddCategory3);
    }

    public C0346r1(Context context) {
        this.f1745a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m836a() {
        this.f1747c.evictAll();
        this.f1746b.clear();
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m837b(int i4, String str, String str2) {
        String str3 = (str2.length() == 0 ? "default" : str2) + ":" + str + ":" + i4;
        C0342q1 c0342q1 = this.f1747c;
        Bitmap bitmap = (Bitmap) c0342q1.get(str3);
        if (bitmap != null) {
            return bitmap;
        }
        Drawable drawableM838c = m838c(str, str2);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
            AbstractC3284h.m5897d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableM838c.setBounds(0, 0, i4, i4);
            drawableM838c.draw(canvas);
            c0342q1.put(str3, bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            Log.e("DroidLab.IconPack", "Failed to rasterize icon drawable to bitmap", e2);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX INFO: renamed from: c */
    public final Drawable m838c(String str, String str2) {
        String str3;
        ?? drawable;
        AbstractC3284h.m5898e(str, "targetPackage");
        Context context = this.f1745a;
        PackageManager packageManager = context.getPackageManager();
        if (str2 == 0 || str2.length() == 0 || str2.equals("default")) {
            try {
                Drawable applicationIcon = packageManager.getApplicationIcon(str);
                AbstractC3284h.m5895b(applicationIcon);
                return applicationIcon;
            } catch (Exception unused) {
                Drawable defaultActivityIcon = context.getPackageManager().getDefaultActivityIcon();
                AbstractC3284h.m5895b(defaultActivityIcon);
                return defaultActivityIcon;
            }
        }
        try {
            Map mapM840e = m840e(str2);
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            ComponentName component = launchIntentForPackage != null ? launchIntentForPackage.getComponent() : null;
            if (component != null) {
                str3 = (String) mapM840e.get("ComponentInfo{" + component.flattenToString() + "}");
                if (str3 == null) {
                    str3 = (String) mapM840e.get(component.flattenToString());
                }
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = (String) mapM840e.get(str);
            }
            if (str3 != null && str3.length() != 0) {
                Resources resourcesForApplication = packageManager.getResourcesForApplication((String) str2);
                AbstractC3284h.m5897d(resourcesForApplication, "getResourcesForApplication(...)");
                int identifier = resourcesForApplication.getIdentifier(str3, "drawable", str2);
                if (identifier == 0) {
                    identifier = resourcesForApplication.getIdentifier(str3, "mipmap", str2);
                }
                if (identifier == 0) {
                    identifier = resourcesForApplication.getIdentifier(str3, null, str2);
                }
                if (identifier > 0) {
                    try {
                        Object obj = AbstractC1325g.f4791a;
                        str2 = AbstractC1324f.m2407a(resourcesForApplication, identifier, null);
                        drawable = str2;
                    } catch (Exception unused2) {
                        drawable = resourcesForApplication.getDrawable(identifier, null);
                    }
                    if (drawable != 0) {
                        return drawable;
                    }
                }
            }
        } catch (Exception e2) {
            String message = e2.getMessage();
            StringBuilder sbM52n = AbstractC0025a.m52n("Failed to load themed icon from ", str2, " for ", str, ": ");
            sbM52n.append(message);
            Log.w("DroidLab.IconPack", sbM52n.toString());
        }
        try {
            Drawable applicationIcon2 = packageManager.getApplicationIcon(str);
            AbstractC3284h.m5895b(applicationIcon2);
            return applicationIcon2;
        } catch (Exception unused3) {
            Drawable defaultActivityIcon2 = context.getPackageManager().getDefaultActivityIcon();
            AbstractC3284h.m5895b(defaultActivityIcon2);
            return defaultActivityIcon2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Drawable m839d(String str) {
        Drawable drawable;
        if (str.length() != 0 && !str.equals("default")) {
            List<String> listM4531m0 = AbstractC2348k.m4531m0(new String[]{"icon_folder", "folder", "ic_folder", "folder_icon", "folder_closed", "folder_bg", "folder_normal", "folder_back", "folder_front", "com_google_android_apps_nexuslauncher_folder", "nova_folder", "system_folder"});
            try {
                Resources resourcesForApplication = this.f1745a.getPackageManager().getResourcesForApplication(str);
                AbstractC3284h.m5897d(resourcesForApplication, "getResourcesForApplication(...)");
                for (String str2 : listM4531m0) {
                    int identifier = resourcesForApplication.getIdentifier(str2, "drawable", str);
                    if (identifier == 0) {
                        identifier = resourcesForApplication.getIdentifier(str2, "mipmap", str);
                    }
                    if (identifier > 0) {
                        try {
                            Object obj = AbstractC1325g.f4791a;
                            drawable = AbstractC1324f.m2407a(resourcesForApplication, identifier, null);
                        } catch (Exception unused) {
                            drawable = resourcesForApplication.getDrawable(identifier, null);
                        }
                        if (drawable != null) {
                            return drawable;
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Map m840e(String str) {
        Context contextCreatePackageContext;
        Iterator it;
        InputStream inputStreamOpenRawResource;
        XmlPullParser xmlPullParserNewPullParser;
        Map map = (Map) this.f1746b.get(str);
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PackageManager packageManager = this.f1745a.getPackageManager();
        try {
            try {
                contextCreatePackageContext = this.f1745a.createPackageContext(str, 2);
                while (true) {
                    if (!it.hasNext()) {
                        inputStreamOpenRawResource = null;
                        xmlPullParserNewPullParser = null;
                        break;
                    }
                    try {
                        inputStreamOpenRawResource = contextCreatePackageContext.getAssets().open((String) it.next());
                        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                        xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                        xmlPullParserNewPullParser.setInput(inputStreamOpenRawResource, "utf-8");
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e2) {
                Log.e("DroidLab.IconPack", "Failed to parse appfilter.xml for " + str + ": " + e2.getMessage());
            }
        } catch (Exception unused2) {
            contextCreatePackageContext = this.f1745a.createPackageContext(str, 0);
        }
        Resources resourcesForApplication = packageManager.getResourcesForApplication(str);
        AbstractC3284h.m5897d(resourcesForApplication, "getResourcesForApplication(...)");
        it = AbstractC2348k.m4531m0(new String[]{"appfilter.xml", "app_filter.xml", "theme_resources.xml"}).iterator();
        if (xmlPullParserNewPullParser == null) {
            for (C2239f c2239f : AbstractC2348k.m4531m0(new C2239f[]{new C2239f("appfilter", "xml"), new C2239f("appfilter", "raw"), new C2239f("app_filter", "xml"), new C2239f("theme_resources", "xml")})) {
                int identifier = resourcesForApplication.getIdentifier((String) c2239f.f7683i, (String) c2239f.f7684j, str);
                if (identifier > 0) {
                    try {
                        try {
                            xmlPullParserNewPullParser = resourcesForApplication.getXml(identifier);
                            break;
                        } catch (Exception unused3) {
                            inputStreamOpenRawResource = null;
                            xmlPullParserNewPullParser = null;
                        }
                    } catch (Exception unused4) {
                        inputStreamOpenRawResource = resourcesForApplication.openRawResource(identifier);
                        XmlPullParserFactory xmlPullParserFactoryNewInstance2 = XmlPullParserFactory.newInstance();
                        xmlPullParserFactoryNewInstance2.setNamespaceAware(true);
                        xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance2.newPullParser();
                        xmlPullParserNewPullParser.setInput(inputStreamOpenRawResource, "utf-8");
                        break;
                    }
                }
            }
        }
        if (xmlPullParserNewPullParser != null) {
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2 && AbstractC0444n.m1031Y(xmlPullParserNewPullParser.getName(), "item")) {
                    String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "component");
                    String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "package");
                    String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "drawable");
                    if (attributeValue3 == null) {
                        attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "icon");
                    }
                    if (attributeValue3 != null && attributeValue3.length() != 0) {
                        if (attributeValue != null && attributeValue.length() != 0) {
                            linkedHashMap.put(attributeValue, attributeValue3);
                            String strM1035c0 = AbstractC0444n.m1035c0(AbstractC0444n.m1035c0(attributeValue, "ComponentInfo{", ""), "}", "");
                            linkedHashMap.put(strM1035c0, attributeValue3);
                            int iM1016o0 = AbstractC0437g.m1016o0(strM1035c0, '/', 0, 6);
                            if (iM1016o0 != -1) {
                                String strSubstring = strM1035c0.substring(0, iM1016o0);
                                AbstractC3284h.m5897d(strSubstring, "substring(...)");
                                if (!linkedHashMap.containsKey(strSubstring)) {
                                    linkedHashMap.put(strSubstring, attributeValue3);
                                }
                            }
                        }
                        if (attributeValue2 != null && attributeValue2.length() != 0 && !linkedHashMap.containsKey(attributeValue2)) {
                            linkedHashMap.put(attributeValue2, attributeValue3);
                        }
                    }
                }
            }
        }
        if (inputStreamOpenRawResource != null) {
            inputStreamOpenRawResource.close();
        }
        this.f1746b.put(str, linkedHashMap);
        return linkedHashMap;
    }
}
