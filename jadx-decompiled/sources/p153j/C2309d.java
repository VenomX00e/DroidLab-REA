package p153j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p138g.AbstractC2126a;
import p143h.AbstractC2135a;
import p157k.MenuC2371i;
import p162l.AbstractC2511x;

/* JADX INFO: renamed from: j.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2309d extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class[] f8021e;

    /* JADX INFO: renamed from: f */
    public static final Class[] f8022f;

    /* JADX INFO: renamed from: a */
    public final Object[] f8023a;

    /* JADX INFO: renamed from: b */
    public final Object[] f8024b;

    /* JADX INFO: renamed from: c */
    public final Context f8025c;

    /* JADX INFO: renamed from: d */
    public Object f8026d;

    static {
        Class[] clsArr = {Context.class};
        f8021e = clsArr;
        f8022f = clsArr;
    }

    public C2309d(Context context) {
        super(context);
        this.f8025c = context;
        Object[] objArr = {context};
        this.f8023a = objArr;
        this.f8024b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m4480a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m4480a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x020b  */
    /* JADX INFO: renamed from: b */
    public final void m4481b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i4;
        ColorStateList colorStateList;
        int resourceId;
        C2308c c2308c = new C2308c(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i4 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z4 = false;
        boolean z5 = false;
        String str = null;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = c2308c.f7995a;
            if (eventType == i4) {
                if (!z5) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f8025c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7372l);
                        c2308c.f7996b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        c2308c.f7997c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c2308c.f7998d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c2308c.f7999e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c2308c.f8000f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        c2308c.f8001g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7373m);
                        c2308c.f8003i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        c2308c.f8004j = (typedArrayObtainStyledAttributes2.getInt(5, c2308c.f7997c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, c2308c.f7998d) & 65535);
                        c2308c.f8005k = typedArrayObtainStyledAttributes2.getText(7);
                        c2308c.f8006l = typedArrayObtainStyledAttributes2.getText(8);
                        c2308c.f8007m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        c2308c.f8008n = string == null ? (char) 0 : string.charAt(0);
                        c2308c.f8009o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        c2308c.f8010p = string2 == null ? (char) 0 : string2.charAt(0);
                        c2308c.f8011q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            c2308c.f8012r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            c2308c.f8012r = c2308c.f7999e;
                        }
                        c2308c.f8013s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        c2308c.f8014t = typedArrayObtainStyledAttributes2.getBoolean(4, c2308c.f8000f);
                        c2308c.f8015u = typedArrayObtainStyledAttributes2.getBoolean(1, c2308c.f8001g);
                        c2308c.f8016v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        c2308c.f8019y = typedArrayObtainStyledAttributes2.getString(12);
                        c2308c.f8017w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        c2308c.f8018x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z6 = string3 != null;
                        if (z6 && c2308c.f8017w == 0 && c2308c.f8018x == null) {
                            if (c2308c.m4478a(string3, f8022f, this.f8024b) != null) {
                                throw new ClassCastException();
                            }
                        } else if (z6) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        c2308c.f8020z = typedArrayObtainStyledAttributes2.getText(17);
                        c2308c.f7991A = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            c2308c.f7993C = AbstractC2511x.m4897c(typedArrayObtainStyledAttributes2.getInt(19, -1), c2308c.f7993C);
                        } else {
                            c2308c.f7993C = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            } else {
                                Object obj = AbstractC2135a.f7394a;
                                colorStateList = context.getColorStateList(resourceId);
                                if (colorStateList == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                            }
                            c2308c.f7992B = colorStateList;
                        } else {
                            c2308c.f7992B = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        c2308c.f8002h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        c2308c.f8002h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(c2308c.f7996b, c2308c.f8003i, c2308c.f8004j, c2308c.f8005k);
                        c2308c.m4479b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        m4481b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z5 = true;
                    }
                }
                z4 = z4;
            } else if (eventType != 3) {
                z4 = z4;
            } else {
                String name3 = xmlPullParser.getName();
                if (z5 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z5 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        c2308c.f7996b = 0;
                        c2308c.f7997c = 0;
                        c2308c.f7998d = 0;
                        c2308c.f7999e = 0;
                        c2308c.f8000f = true;
                        c2308c.f8001g = true;
                    } else if (name3.equals("item")) {
                        if (!c2308c.f8002h) {
                            c2308c.f8002h = true;
                            c2308c.m4479b(menu2.add(c2308c.f7996b, c2308c.f8003i, c2308c.f8004j, c2308c.f8005k));
                        }
                    } else if (name3.equals("menu")) {
                        z4 = true;
                    }
                    z4 = z4;
                }
            }
            eventType = xmlPullParser.next();
            i4 = 2;
            z4 = z4;
            z5 = z5;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i4, Menu menu) {
        if (!(menu instanceof MenuC2371i)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f8025c.getResources().getLayout(i4);
                    m4481b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e4) {
                throw new InflateException("Error inflating menu XML", e4);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
