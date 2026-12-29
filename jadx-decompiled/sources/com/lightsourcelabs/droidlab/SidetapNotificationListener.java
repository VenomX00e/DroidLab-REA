package com.lightsourcelabs.droidlab;

import android.app.KeyguardManager;
import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.RunnableC0095V;
import p018D2.C0187H1;
import p018D2.C0203L1;
import p018D2.C0231S2;
import p018D2.C0321m0;
import p018D2.C0377z0;
import p024E3.AbstractC0437g;
import p024E3.AbstractC0443m;
import p024E3.AbstractC0444n;
import p028F2.C0489N;
import p028F2.C0490O;
import p028F2.C0491P;
import p028F2.C0493S;
import p029F3.AbstractC0624y;
import p029F3.C0601l0;
import p043I3.C0870Q;
import p053K3.C0983c;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.C2357t;
import p156j3.C2359v;
import p167m.C2528a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class SidetapNotificationListener extends NotificationListenerService {

    /* JADX INFO: renamed from: k */
    public static SidetapNotificationListener f6865k;

    /* JADX INFO: renamed from: i */
    public final String f6866i = "DroidLab:EdgeLighting";

    /* JADX INFO: renamed from: j */
    public C0321m0 f6867j;

    /* JADX WARN: Code duplicated, block: B:116:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00c4, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final String m4132a(Bundle bundle) {
        String string;
        CharSequence[] charSequenceArray;
        String string2;
        String string3;
        CharSequence name;
        int i4;
        CharSequence charSequence;
        String string4;
        CharSequence charSequence2;
        String string5;
        CharSequence charSequence3 = bundle.getCharSequence("android.text");
        if (charSequence3 == null || (string = charSequence3.toString()) == null) {
            string = "";
        }
        String str = string;
        ArrayList arrayList = new ArrayList();
        int i5 = Build.VERSION.SDK_INT;
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null && parcelableArray.length != 0) {
            if (i5 >= 30) {
                try {
                    List<Notification.MessagingStyle.Message> messagesFromBundleArray = Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray);
                    AbstractC3284h.m5897d(messagesFromBundleArray, "getMessagesFromBundleArray(...)");
                    if (messagesFromBundleArray.isEmpty()) {
                        for (Parcelable parcelable : parcelableArray) {
                            if (!(parcelable instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) parcelable;
                                charSequence = bundle2.getCharSequence("sender");
                                if (charSequence != null) {
                                    string4 = charSequence.toString();
                                } else {
                                    string4 = null;
                                }
                                charSequence2 = bundle2.getCharSequence("text");
                                if (charSequence2 != null) {
                                    string5 = charSequence2.toString();
                                } else {
                                    string5 = null;
                                }
                                if (string5 == null && string5.length() != 0) {
                                    if (string4 == null || string4.length() == 0) {
                                        arrayList.add(string5);
                                    } else {
                                        arrayList.add(string4 + ": " + string5);
                                    }
                                }
                            }
                        }
                    } else {
                        for (Notification.MessagingStyle.Message message : messagesFromBundleArray) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Person senderPerson = message.getSenderPerson();
                                if (senderPerson == null || (name = senderPerson.getName()) == null || (string3 = name.toString()) == null) {
                                    CharSequence sender = message.getSender();
                                    if (sender != null) {
                                        string3 = sender.toString();
                                    } else {
                                        string3 = null;
                                    }
                                }
                            } else {
                                CharSequence sender2 = message.getSender();
                                if (sender2 != null) {
                                    string3 = sender2.toString();
                                } else {
                                    string3 = null;
                                }
                            }
                            CharSequence text = message.getText();
                            String string6 = text != null ? text.toString() : null;
                            if (string6 != null && string6.length() != 0) {
                                if (string3 == null || string3.length() == 0) {
                                    arrayList.add(string6);
                                } else {
                                    arrayList.add(string3 + ": " + string6);
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to parse messages as MessagingStyle.Message: ", e2.getMessage(), this.f6866i);
                }
            } else {
                while (i4 < r0) {
                    if (!(parcelable instanceof Bundle)) {
                        Bundle bundle3 = (Bundle) parcelable;
                        charSequence = bundle3.getCharSequence("sender");
                        if (charSequence != null) {
                            string4 = charSequence.toString();
                        } else {
                            string4 = null;
                        }
                        charSequence2 = bundle3.getCharSequence("text");
                        if (charSequence2 != null) {
                            string5 = charSequence2.toString();
                        } else {
                            string5 = null;
                        }
                        if (string5 == null) {
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty() && (charSequenceArray = bundle.getCharSequenceArray("android.textLines")) != null && charSequenceArray.length != 0) {
            int length = charSequenceArray.length;
            for (int i6 = 0; i6 < length; i6++) {
                CharSequence charSequence4 = charSequenceArray[i6];
                String string7 = (charSequence4 == null || (string2 = charSequence4.toString()) == null) ? null : AbstractC0437g.m1008E0(string2).toString();
                if (string7 != null && string7.length() != 0) {
                    arrayList.add(string7);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return AbstractC2349l.m4551W(arrayList, ". ", null, null, null, 62);
        }
        CharSequence charSequence5 = bundle.getCharSequence("android.bigText");
        String string8 = charSequence5 != null ? charSequence5.toString() : null;
        return (string8 == null || string8.length() == 0) ? str : string8;
    }

    /* JADX INFO: renamed from: b */
    public final C0321m0 m4133b() {
        if (this.f6867j == null) {
            try {
                this.f6867j = new C0321m0(this);
            } catch (Throwable th) {
                AbstractC0025a.m60v("Failed to initialize EdgeLightingManager: ", th.getMessage(), this.f6866i);
            }
        }
        return this.f6867j;
    }

    /* JADX INFO: renamed from: c */
    public final Set m4134c(SharedPreferences sharedPreferences, String str) {
        String str2 = this.f6866i;
        C2359v c2359v = C2359v.f8138i;
        try {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj != null) {
                if (obj instanceof Set) {
                    Set set = obj instanceof Set ? (Set) obj : null;
                    if (set != null) {
                        return set;
                    }
                } else if (obj instanceof List) {
                    List list = obj instanceof List ? (List) obj : null;
                    if (list != null) {
                        return AbstractC2349l.m4562h0(list);
                    }
                } else if (obj instanceof String) {
                    int i4 = 0;
                    if (AbstractC0444n.m1036d0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false)) {
                        String strSubstring = ((String) obj).substring(40);
                        AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        if (AbstractC0444n.m1036d0(strSubstring, "!", false)) {
                            strSubstring = strSubstring.substring(1);
                            AbstractC3284h.m5897d(strSubstring, "substring(...)");
                        }
                        try {
                            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strSubstring, 0)));
                            try {
                                Object object = objectInputStream.readObject();
                                List list2 = object instanceof List ? (List) object : null;
                                if (list2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list2) {
                                        if (obj2 instanceof String) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    Set setM4562h0 = AbstractC2349l.m4562h0(arrayList);
                                    objectInputStream.close();
                                    return setM4562h0;
                                }
                                objectInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C2528a.m4937f(objectInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception e2) {
                            Log.e(str2, "Failed to deserialize base64 list for " + str + ", falling back to string parsing", e2);
                        }
                        Log.e(str2, "Failed to deserialize base64 list for " + str + ", falling back to string parsing", e2);
                    }
                    boolean zM1036d0 = AbstractC0444n.m1036d0((String) obj, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false);
                    Object obj3 = obj;
                    if (zM1036d0) {
                        String strSubstring2 = ((String) obj).substring(41);
                        AbstractC3284h.m5897d(strSubstring2, "substring(...)");
                        obj3 = strSubstring2;
                    }
                    boolean zM1036d1 = AbstractC0444n.m1036d0((String) obj3, "[", false);
                    Object obj4 = obj3;
                    if (zM1036d1) {
                        boolean zEndsWith = ((String) obj3).endsWith("]");
                        obj4 = obj3;
                        if (zEndsWith) {
                            String strSubstring3 = ((String) obj3).substring(1, ((String) obj3).length() - 1);
                            AbstractC3284h.m5897d(strSubstring3, "substring(...)");
                            obj4 = strSubstring3;
                        }
                    }
                    if (AbstractC0437g.m1008E0((String) obj4).toString().length() != 0) {
                        List listM1026y0 = AbstractC0437g.m1026y0((CharSequence) obj4, new String[]{","}, 6);
                        ArrayList arrayList2 = new ArrayList(AbstractC2351n.m4598J(listM1026y0));
                        Iterator it = listM1026y0.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(AbstractC0437g.m1023v0(AbstractC0437g.m1023v0(AbstractC0437g.m1008E0((String) it.next()).toString(), "\""), "'"));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayList2.size();
                        while (i4 < size) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            if (((String) obj5).length() > 0) {
                                arrayList3.add(obj5);
                            }
                        }
                        return AbstractC2349l.m4562h0(arrayList3);
                    }
                }
            }
            return c2359v;
        } catch (Exception e4) {
            AbstractC0025a.m54p("Error parsing string set ", str, str2, e4);
            return c2359v;
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f6865k = this;
        String str = this.f6866i;
        Log.d(str, "Notification Listener Created");
        try {
            this.f6867j = new C0321m0(this);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Deferred EdgeLightingManager initialization: ", th.getMessage(), str);
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        String str = this.f6866i;
        try {
            C0231S2.f852q.m4366t(this).m561a(false);
        } catch (Throwable th) {
            AbstractC0025a.m53o("Error clearing StatusProgressOverlayManager: ", th.getMessage(), str);
        }
        try {
            C0203L1.f644j.m4365s(this).m493a(false);
        } catch (Throwable th2) {
            AbstractC0025a.m53o("Error clearing NotificationTickerManager: ", th2.getMessage(), str);
        }
        if (AbstractC3284h.m5894a(f6865k, this)) {
            f6865k = null;
        }
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        super.onListenerConnected();
        C0983c c0983c = C0493S.f2306a;
        AbstractC0624y.m1215r(C0493S.f2306a, null, new C0489N(getApplicationContext(), null), 3);
        try {
            StatusBarNotification[] activeNotifications = getActiveNotifications();
            if (activeNotifications != null) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(this);
                    AbstractC3284h.m5895b(statusBarNotification);
                    c0231s2M4366t.m568i(statusBarNotification);
                }
            }
        } catch (Exception e2) {
            AbstractC0025a.m53o("Failed to retrieve active notifications on listener connected: ", e2.getMessage(), this.f6866i);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() throws IllegalAccessException, InvocationTargetException {
        C0983c c0983c = C0493S.f2306a;
        C0601l0 c0601l0 = C0493S.f2307b;
        if (c0601l0 != null) {
            c0601l0.mo1112a(null);
        }
        C0870Q c0870q = C0493S.f2310e;
        c0870q.getClass();
        c0870q.m1671g(null, C2357t.f8136i);
        C0493S.f2312g.m1670f(null);
        super.onListenerDisconnected();
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0274  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:243:0x040d A[PHI: r18 r26
      0x040d: PHI (r18v2 java.lang.String) = 
      (r18v3 java.lang.String)
      (r18v14 java.lang.String)
      (r18v14 java.lang.String)
      (r18v14 java.lang.String)
      (r18v14 java.lang.String)
      (r18v14 java.lang.String)
     binds: [B:246:0x0417, B:181:0x0341, B:186:0x0351, B:209:0x03a6, B:211:0x03ac, B:184:0x0349] A[DONT_GENERATE, DONT_INLINE]
      0x040d: PHI (r26v13 ??) = (r26v14 ??), (r26v26 ??), (r26v26 ??), (r26v26 ??), (r26v26 ??), (r26v26 ??) binds: [B:246:0x0417, B:181:0x0341, B:186:0x0351, B:209:0x03a6, B:211:0x03ac, B:184:0x0349] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:254:0x0444  */
    /* JADX WARN: Code duplicated, block: B:257:0x0449  */
    /* JADX WARN: Code duplicated, block: B:258:0x044c  */
    /* JADX WARN: Code duplicated, block: B:260:0x044f A[Catch: Exception -> 0x046a, TryCatch #5 {Exception -> 0x046a, blocks: (B:255:0x0446, B:260:0x044f, B:265:0x045b, B:267:0x0461, B:273:0x0474, B:276:0x047c, B:278:0x0483, B:263:0x0454), top: B:648:0x0446 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x0452  */
    /* JADX WARN: Code duplicated, block: B:263:0x0454 A[Catch: Exception -> 0x046a, TryCatch #5 {Exception -> 0x046a, blocks: (B:255:0x0446, B:260:0x044f, B:265:0x045b, B:267:0x0461, B:273:0x0474, B:276:0x047c, B:278:0x0483, B:263:0x0454), top: B:648:0x0446 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0471  */
    /* JADX WARN: Code duplicated, block: B:299:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:306:0x050d  */
    /* JADX WARN: Code duplicated, block: B:311:0x0522  */
    /* JADX WARN: Code duplicated, block: B:317:0x052f  */
    /* JADX WARN: Code duplicated, block: B:320:0x0537  */
    /* JADX WARN: Code duplicated, block: B:321:0x0539  */
    /* JADX WARN: Code duplicated, block: B:323:0x053c  */
    /* JADX WARN: Code duplicated, block: B:325:0x0542  */
    /* JADX WARN: Code duplicated, block: B:326:0x0544  */
    /* JADX WARN: Code duplicated, block: B:329:0x0549  */
    /* JADX WARN: Code duplicated, block: B:336:0x056c A[Catch: Exception -> 0x058f, TryCatch #2 {Exception -> 0x058f, blocks: (B:334:0x0566, B:336:0x056c, B:338:0x0572, B:340:0x0579), top: B:643:0x0566 }] */
    /* JADX WARN: Code duplicated, block: B:340:0x0579 A[Catch: Exception -> 0x058f, TRY_LEAVE, TryCatch #2 {Exception -> 0x058f, blocks: (B:334:0x0566, B:336:0x056c, B:338:0x0572, B:340:0x0579), top: B:643:0x0566 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x0598  */
    /* JADX WARN: Code duplicated, block: B:351:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:355:0x05de  */
    /* JADX WARN: Code duplicated, block: B:357:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:361:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:364:0x061c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0648  */
    /* JADX WARN: Code duplicated, block: B:384:0x066b  */
    /* JADX WARN: Code duplicated, block: B:387:0x0670  */
    /* JADX WARN: Code duplicated, block: B:391:0x0681 A[Catch: Exception -> 0x0690, TryCatch #0 {Exception -> 0x0690, blocks: (B:389:0x0676, B:391:0x0681, B:398:0x0694, B:400:0x069b), top: B:639:0x0676 }] */
    /* JADX WARN: Code duplicated, block: B:394:0x068e  */
    /* JADX WARN: Code duplicated, block: B:398:0x0694 A[Catch: Exception -> 0x0690, TryCatch #0 {Exception -> 0x0690, blocks: (B:389:0x0676, B:391:0x0681, B:398:0x0694, B:400:0x069b), top: B:639:0x0676 }] */
    /* JADX WARN: Code duplicated, block: B:405:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:407:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:408:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:410:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:411:0x0703  */
    /* JADX WARN: Code duplicated, block: B:413:0x0706  */
    /* JADX WARN: Code duplicated, block: B:414:0x0710  */
    /* JADX WARN: Code duplicated, block: B:417:0x0718  */
    /* JADX WARN: Code duplicated, block: B:420:0x0720  */
    /* JADX WARN: Code duplicated, block: B:422:0x0723  */
    /* JADX WARN: Code duplicated, block: B:423:0x072f  */
    /* JADX WARN: Code duplicated, block: B:426:0x0735  */
    /* JADX WARN: Code duplicated, block: B:428:0x073e  */
    /* JADX WARN: Code duplicated, block: B:430:0x0742  */
    /* JADX WARN: Code duplicated, block: B:432:0x0747  */
    /* JADX WARN: Code duplicated, block: B:433:0x074c  */
    /* JADX WARN: Code duplicated, block: B:436:0x0755  */
    /* JADX WARN: Code duplicated, block: B:439:0x075e  */
    /* JADX WARN: Code duplicated, block: B:441:0x0761  */
    /* JADX WARN: Code duplicated, block: B:443:0x0768  */
    /* JADX WARN: Code duplicated, block: B:445:0x0774  */
    /* JADX WARN: Code duplicated, block: B:446:0x077b  */
    /* JADX WARN: Code duplicated, block: B:448:0x077f  */
    /* JADX WARN: Code duplicated, block: B:453:0x0790  */
    /* JADX WARN: Code duplicated, block: B:454:0x0796  */
    /* JADX WARN: Code duplicated, block: B:456:0x079a  */
    /* JADX WARN: Code duplicated, block: B:462:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:465:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:466:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:468:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:477:0x0829  */
    /* JADX WARN: Code duplicated, block: B:479:0x0845  */
    /* JADX WARN: Code duplicated, block: B:481:0x084b  */
    /* JADX WARN: Code duplicated, block: B:487:0x085a  */
    /* JADX WARN: Code duplicated, block: B:491:0x0867 A[Catch: Exception -> 0x086f, TRY_LEAVE, TryCatch #1 {Exception -> 0x086f, blocks: (B:489:0x0863, B:491:0x0867), top: B:641:0x0863 }] */
    /* JADX WARN: Code duplicated, block: B:497:0x0886  */
    /* JADX WARN: Code duplicated, block: B:501:0x0898  */
    /* JADX WARN: Code duplicated, block: B:512:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:515:0x08db  */
    /* JADX WARN: Code duplicated, block: B:521:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:523:0x08ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:525:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:527:0x08f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:530:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:533:0x090b  */
    /* JADX WARN: Code duplicated, block: B:534:0x0917  */
    /* JADX WARN: Code duplicated, block: B:537:0x092b  */
    /* JADX WARN: Code duplicated, block: B:539:0x092e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:541:0x0935  */
    /* JADX WARN: Code duplicated, block: B:545:0x0967  */
    /* JADX WARN: Code duplicated, block: B:550:0x099f  */
    /* JADX WARN: Code duplicated, block: B:553:0x09a4 A[LOOP:5: B:551:0x09a1->B:553:0x09a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:555:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:557:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:558:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:560:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:561:0x09dc A[PHI: r8
      0x09dc: PHI (r8v10 java.lang.String) = (r8v9 java.lang.String), (r8v14 java.lang.String) binds: [B:549:0x099d, B:559:0x09cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:564:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:569:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:571:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:576:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:579:0x0a2d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:583:0x0a3a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:586:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:588:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d A[PHI: r26
      0x017d: PHI (r26v10 ??) = (r26v9 ??), (r26v32 ??) binds: [B:54:0x016c, B:56:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:591:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:592:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:597:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:599:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:600:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:608:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:610:0x0aaf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:612:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:618:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:61:0x018f  */
    /* JADX WARN: Code duplicated, block: B:620:0x0b70 A[LOOP:3: B:619:0x0b6e->B:620:0x0b70, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:622:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:623:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:624:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:627:0x0bc2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:629:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:631:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:633:0x0bcc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:639:0x0676 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x07f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x043c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0ad0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x0b60 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x0997 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x094e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:700:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:541:0x0935, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:553:0x09a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:612:0x0ab7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:620:0x0b70, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v238, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r0v240 */
    /* JADX WARN: Type inference failed for: r0v259, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v281 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v57, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v66 */
    /* JADX WARN: Type inference failed for: r10v74 */
    /* JADX WARN: Type inference failed for: r10v76 */
    /* JADX WARN: Type inference failed for: r10v81 */
    /* JADX WARN: Type inference failed for: r10v96 */
    /* JADX WARN: Type inference failed for: r10v97 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v22 */
    /* JADX WARN: Type inference failed for: r26v23 */
    /* JADX WARN: Type inference failed for: r26v24 */
    /* JADX WARN: Type inference failed for: r26v25 */
    /* JADX WARN: Type inference failed for: r26v26 */
    /* JADX WARN: Type inference failed for: r26v29 */
    /* JADX WARN: Type inference failed for: r26v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v36 */
    /* JADX WARN: Type inference failed for: r26v37 */
    /* JADX WARN: Type inference failed for: r26v38 */
    /* JADX WARN: Type inference failed for: r26v39 */
    /* JADX WARN: Type inference failed for: r26v40 */
    /* JADX WARN: Type inference failed for: r26v41 */
    /* JADX WARN: Type inference failed for: r26v42 */
    /* JADX WARN: Type inference failed for: r26v43 */
    /* JADX WARN: Type inference failed for: r26v44 */
    /* JADX WARN: Type inference failed for: r26v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v12 */
    /* JADX WARN: Type inference failed for: r27v14 */
    /* JADX WARN: Type inference failed for: r27v15 */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v18 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v3 */
    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        boolean z4;
        String str;
        String str2;
        Object obj;
        Object obj2;
        String str3;
        Bundle bundle;
        String string;
        String string2;
        String str4;
        boolean z5;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strM4132a;
        SharedPreferences sharedPreferences;
        String str10;
        boolean z6;
        boolean z7;
        long j4;
        long j5;
        long j6;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i4;
        String str11;
        String str12;
        boolean z13;
        String string3;
        int i5;
        int size;
        String string4;
        boolean z14;
        PowerManager powerManager;
        boolean zIsInteractive;
        boolean z15;
        Object obj3;
        float fFloatValue;
        Float fM1030X;
        long j7;
        int i6;
        boolean z16;
        String string5;
        int i7;
        String string6;
        String string7;
        boolean z17;
        boolean z18;
        C0321m0 c0321m0M4133b;
        int size2;
        int i8;
        GestureDetectionService gestureDetectionService;
        CharSequence charSequence;
        String string8;
        SharedPreferences sharedPreferences2;
        String string9;
        String string10;
        boolean z19;
        int i9;
        boolean z20;
        Float fValueOf;
        int i10;
        boolean z21;
        boolean z22;
        boolean z23;
        Object obj4;
        float f;
        Float fM1030X2;
        float fFloatValue2;
        long j8;
        String string11;
        String str13;
        String strM4132a2;
        boolean z24;
        String str14;
        PowerManager powerManager2;
        C0321m0 c0321m0M4133b2;
        CharSequence charSequence2;
        NotificationListenerService.RankingMap currentRanking;
        boolean z25;
        int importance;
        CharSequence charSequence3;
        CharSequence charSequence4;
        Iterator it;
        Iterator it2;
        Set setM491l;
        Object obj5;
        Set setM491l2;
        Object obj6;
        Set setM491l3;
        ?? r26;
        boolean z26;
        Notification notification;
        boolean z27;
        String string12;
        String str15;
        String string13;
        String string14;
        String str16;
        String str17;
        ?? r10;
        ?? r11;
        ?? r27;
        String string15;
        CharSequence[] charSequenceArray;
        boolean z28;
        CharSequence charSequence5;
        String string16;
        String str18;
        String str19;
        ?? string17;
        String string18;
        String str20;
        boolean z29;
        String string19;
        PackageManager packageManager;
        Bitmap bitmap;
        int i11;
        Icon smallIcon;
        Bitmap bitmapM489b;
        Drawable drawableLoadDrawable;
        boolean z30;
        CharSequence charSequence6;
        String string20;
        String string21;
        ?? r28;
        ArrayList arrayList;
        ?? r29;
        Bundle bundle2;
        String string22;
        CharSequence charSequence7;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        String string28;
        String string29;
        String string30;
        if (statusBarNotification == null) {
            return;
        }
        String packageName = statusBarNotification.getPackageName();
        String str21 = this.f6866i;
        Log.d(str21, "Notification posted by: " + packageName);
        Bundle bundle3 = statusBarNotification.getNotification().extras;
        boolean z31 = statusBarNotification.getId() == 777 || (bundle3 != null && bundle3.getBoolean("is_test_notification", false)) || AbstractC3284h.m5894a(statusBarNotification.getNotification().getChannelId(), "sidetap_test_channel");
        if (!getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false) && !z31) {
            Log.d(str21, "Gesture Sense master engine is inactive. Skipping ambient notification handling.");
            return;
        }
        C0983c c0983c = C0493S.f2306a;
        AbstractC0624y.m1215r(C0493S.f2306a, null, new C0490O(statusBarNotification, getApplicationContext(), null), 3);
        C0231S2.f852q.m4366t(this).m568i(statusBarNotification);
        C0203L1 c0203l1M4365s = C0203L1.f644j.m4365s(this);
        Context context = c0203l1M4365s.f646a;
        if (c0203l1M4365s.m495d().contains("service_active")) {
            z4 = c0203l1M4365s.m495d().getBoolean("service_active", false);
        } else if (c0203l1M4365s.m494c().contains("flutter.service_active")) {
            z4 = c0203l1M4365s.m494c().getBoolean("flutter.service_active", false);
        } else {
            z4 = c0203l1M4365s.m494c().contains("flutter.master_active") ? c0203l1M4365s.m494c().getBoolean("flutter.master_active", false) : false;
        }
        boolean z32 = z31;
        if (z4) {
            str = packageName;
            if (c0203l1M4365s.m497f("feature_notification_ticker", false)) {
                Object systemService = context.getSystemService("keyguard");
                AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
                if (((KeyguardManager) systemService).isKeyguardLocked()) {
                    Log.d("DroidLab:NotifTicker", "Keyguard locked. Skipping ticker.");
                } else {
                    str3 = "null cannot be cast to non-null type android.app.KeyguardManager";
                    String packageName2 = statusBarNotification.getPackageName();
                    String packageName3 = context.getPackageName();
                    AbstractC3284h.m5895b(packageName2);
                    String strM1022u0 = AbstractC0437g.m1022u0(packageName2);
                    AbstractC3284h.m5895b(packageName3);
                    str2 = "keyguard";
                    if (strM1022u0.equals(AbstractC0437g.m1022u0(packageName3)) || packageName2.equals("android") || packageName2.equals("com.android.systemui")) {
                        obj = "com.android.systemui";
                        obj2 = "android";
                    } else {
                        LinkedHashMap linkedHashMap = c0203l1M4365s.f648c;
                        Object obj7 = linkedHashMap.get("notification_ticker_excluded_packages");
                        obj = "com.android.systemui";
                        obj2 = "android";
                        ?? IsEmpty = obj7;
                        if (obj7 == null) {
                            Object obj8 = linkedHashMap.get("flutter.notification_ticker_excluded_packages");
                            IsEmpty = obj8;
                            if (obj8 == null) {
                                Object obj9 = linkedHashMap.get("feature_config_notification_ticker_excluded_packages");
                                IsEmpty = obj9;
                                if (obj9 == null) {
                                    IsEmpty = linkedHashMap.get("flutter.feature_config_notification_ticker_excluded_packages");
                                }
                            }
                        }
                        if (IsEmpty == 0) {
                            it = AbstractC2348k.m4531m0(new String[]{"flutter.feature_config_notification_ticker_excluded_packages", "flutter.notification_ticker_excluded_packages", "feature_config_notification_ticker_excluded_packages", "notification_ticker_excluded_packages"}).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    it2 = AbstractC2348k.m4531m0(new String[]{"feature_config_notification_ticker_excluded_packages", "notification_ticker_excluded_packages"}).iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            setM491l = C2359v.f8138i;
                                            r26 = IsEmpty;
                                            break;
                                        }
                                        obj5 = c0203l1M4365s.m495d().getAll().get((String) it2.next());
                                        if (obj5 != null) {
                                            setM491l2 = C0203L1.m491l(obj5);
                                            if (!setM491l2.isEmpty()) {
                                                setM491l = setM491l2;
                                                r26 = IsEmpty;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    obj6 = c0203l1M4365s.m494c().getAll().get((String) it.next());
                                    if (obj6 != null) {
                                        setM491l3 = C0203L1.m491l(obj6);
                                        if (!setM491l3.isEmpty()) {
                                            setM491l = setM491l3;
                                            r26 = IsEmpty;
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            setM491l = C0203L1.m491l(IsEmpty);
                            IsEmpty = setM491l.isEmpty();
                            r26 = IsEmpty;
                            if (IsEmpty != 0) {
                                it = AbstractC2348k.m4531m0(new String[]{"flutter.feature_config_notification_ticker_excluded_packages", "flutter.notification_ticker_excluded_packages", "feature_config_notification_ticker_excluded_packages", "notification_ticker_excluded_packages"}).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        it2 = AbstractC2348k.m4531m0(new String[]{"feature_config_notification_ticker_excluded_packages", "notification_ticker_excluded_packages"}).iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                setM491l = C2359v.f8138i;
                                                r26 = IsEmpty;
                                                break;
                                            }
                                            obj5 = c0203l1M4365s.m495d().getAll().get((String) it2.next());
                                            if (obj5 != null) {
                                                setM491l2 = C0203L1.m491l(obj5);
                                                if (!setM491l2.isEmpty()) {
                                                    setM491l = setM491l2;
                                                    r26 = IsEmpty;
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        obj6 = c0203l1M4365s.m494c().getAll().get((String) it.next());
                                        if (obj6 != null) {
                                            setM491l3 = C0203L1.m491l(obj6);
                                            if (!setM491l3.isEmpty()) {
                                                setM491l = setM491l3;
                                                r26 = IsEmpty;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (setM491l.isEmpty()) {
                            z26 = false;
                        } else {
                            String strM1022u1 = AbstractC0437g.m1022u0(packageName2);
                            Set set = setM491l;
                            if ((set instanceof Collection) && set.isEmpty()) {
                                z26 = false;
                            } else {
                                Iterator it3 = set.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        String str22 = (String) it3.next();
                                        String strM1022u2 = AbstractC0437g.m1022u0(str22);
                                        if (str22.equalsIgnoreCase(packageName2) || strM1022u2.equalsIgnoreCase(strM1022u1) || str22.equalsIgnoreCase(strM1022u1) || strM1022u2.equalsIgnoreCase(packageName2)) {
                                            z26 = true;
                                        }
                                    } else {
                                        z26 = false;
                                    }
                                }
                            }
                        }
                        if (!z26 && (notification = statusBarNotification.getNotification()) != null) {
                            Bundle bundle4 = notification.extras;
                            if (bundle4 == null) {
                                bundle4 = new Bundle();
                            }
                            Bundle bundle5 = bundle4;
                            boolean z33 = statusBarNotification.getId() == 777 || bundle5.getBoolean("is_test_notification", false);
                            if (statusBarNotification.isOngoing()) {
                                z27 = true;
                            } else {
                                int i12 = notification.flags;
                                if ((i12 & 2) == 0 && (i12 & 32) == 0 && (i12 & 64) == 0) {
                                    z27 = false;
                                } else {
                                    z27 = true;
                                }
                            }
                            if (!z27 || z33) {
                                CharSequence charSequence8 = bundle5.getCharSequence("android.title");
                                String str23 = (charSequence8 == null || (string29 = charSequence8.toString()) == null || (string30 = AbstractC0437g.m1008E0(string29).toString()) == null) ? "" : string30;
                                CharSequence charSequence9 = bundle5.getCharSequence("android.bigText");
                                if (charSequence9 == null || (string28 = charSequence9.toString()) == null || (string12 = AbstractC0437g.m1008E0(string28).toString()) == null) {
                                    CharSequence charSequence10 = bundle5.getCharSequence("android.text");
                                    if (charSequence10 == null || (string14 = charSequence10.toString()) == null) {
                                        CharSequence charSequence11 = notification.tickerText;
                                        string12 = (charSequence11 == null || (string13 = charSequence11.toString()) == null) ? null : AbstractC0437g.m1008E0(string13).toString();
                                        if (string12 == null) {
                                            str15 = "";
                                        }
                                    } else {
                                        string12 = AbstractC0437g.m1008E0(string14).toString();
                                    }
                                    str15 = string12;
                                } else {
                                    str15 = string12;
                                }
                                try {
                                    Object obj10 = bundle5.get("android.messages");
                                    str16 = str23;
                                    try {
                                        try {
                                            if (obj10 instanceof Object[]) {
                                                Object[] objArr = (Object[]) obj10;
                                                arrayList = new ArrayList();
                                                r26 = str15;
                                                int length = objArr.length;
                                                r29 = objArr;
                                                int i13 = 0;
                                                while (i13 < length) {
                                                    int i14 = i13;
                                                    ?? r4 = r29[i14];
                                                    int i15 = length;
                                                    if (r4 instanceof Bundle) {
                                                        arrayList.add(r4);
                                                    }
                                                    i13 = i14 + 1;
                                                    length = i15;
                                                }
                                            } else {
                                                r26 = str15;
                                                if (obj10 instanceof List) {
                                                    arrayList = new ArrayList();
                                                    ?? it4 = ((Iterable) obj10).iterator();
                                                    while (it4.hasNext()) {
                                                        Object next = it4.next();
                                                        r29 = it4;
                                                        if (next instanceof Bundle) {
                                                            arrayList.add(next);
                                                        }
                                                        it4 = r29;
                                                    }
                                                } else {
                                                    arrayList = null;
                                                }
                                            }
                                            if (arrayList == null || arrayList.isEmpty() || (bundle2 = (Bundle) AbstractC2349l.m4553Y(arrayList)) == null) {
                                                str17 = str16;
                                                r10 = r26;
                                            } else {
                                                CharSequence charSequence12 = bundle2.getCharSequence("text");
                                                String string31 = (charSequence12 == null || (string27 = charSequence12.toString()) == null) ? null : AbstractC0437g.m1008E0(string27).toString();
                                                CharSequence charSequence13 = bundle2.getCharSequence("sender");
                                                if (charSequence13 == null || (string25 = charSequence13.toString()) == null || (string26 = AbstractC0437g.m1008E0(string25).toString()) == null) {
                                                    Bundle bundle6 = bundle2.getBundle("sender_person");
                                                    string22 = (bundle6 == null || (charSequence7 = bundle6.getCharSequence("name")) == null || (string23 = charSequence7.toString()) == null) ? null : AbstractC0437g.m1008E0(string23).toString();
                                                } else {
                                                    string22 = string26;
                                                }
                                                if (string31 == null || string31.length() == 0) {
                                                    str17 = str16;
                                                    r10 = r26;
                                                } else {
                                                    try {
                                                        CharSequence charSequence14 = bundle5.getCharSequence("android.conversationTitle");
                                                        if (charSequence14 != null) {
                                                            try {
                                                                String string32 = charSequence14.toString();
                                                                if (string32 != null) {
                                                                    string24 = AbstractC0437g.m1008E0(string32).toString();
                                                                } else {
                                                                    string24 = null;
                                                                }
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                r11 = string31;
                                                                r26 = r11;
                                                                Log.d("DroidLab:NotifTicker", "Error parsing EXTRA_MESSAGES: " + e.getMessage());
                                                                str17 = str16;
                                                                r10 = r26;
                                                            }
                                                        } else {
                                                            string24 = null;
                                                        }
                                                        try {
                                                            if (string24 == null || string24.length() == 0 || string22 == null || string22.length() == 0) {
                                                                String str24 = string31;
                                                                if (string22 == null || string22.length() == 0) {
                                                                    str17 = str16;
                                                                    r29 = str24;
                                                                } else {
                                                                    str17 = string22;
                                                                    r29 = str24;
                                                                }
                                                            } else {
                                                                r29 = string31;
                                                                str17 = string24 + " (" + string22 + ")";
                                                            }
                                                            r10 = r29;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            r11 = r29;
                                                            r26 = r11;
                                                            Log.d("DroidLab:NotifTicker", "Error parsing EXTRA_MESSAGES: " + e.getMessage());
                                                            str17 = str16;
                                                            r10 = r26;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        r29 = string31;
                                                    }
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            r11 = r26;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        r11 = str15;
                                        r26 = r11;
                                        Log.d("DroidLab:NotifTicker", "Error parsing EXTRA_MESSAGES: " + e.getMessage());
                                        str17 = str16;
                                        r10 = r26;
                                        if (r10.length() == 0) {
                                            try {
                                                charSequenceArray = bundle5.getCharSequenceArray("android.textLines");
                                                if (charSequenceArray != null) {
                                                    string15 = str17;
                                                    try {
                                                        if (charSequenceArray.length == 0) {
                                                            z28 = true;
                                                        } else {
                                                            z28 = false;
                                                        }
                                                        if (!z28) {
                                                            if (charSequenceArray.length == 0) {
                                                                charSequence5 = null;
                                                            } else {
                                                                charSequence5 = charSequenceArray[charSequenceArray.length - 1];
                                                            }
                                                            if (charSequence5 != null) {
                                                                string16 = null;
                                                            } else {
                                                                string16 = null;
                                                            }
                                                            if (string16 == null) {
                                                            }
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                    }
                                                } else {
                                                    string15 = str17;
                                                }
                                                r28 = r10;
                                            } catch (Exception e9) {
                                                e = e9;
                                                r27 = r10;
                                            }
                                            str19 = string15;
                                            string17 = r28;
                                        } else {
                                            string15 = str17;
                                            r28 = r10;
                                            str19 = string15;
                                            string17 = r28;
                                        }
                                        if (C0203L1.m490k(str19)) {
                                            charSequence6 = bundle5.getCharSequence("android.conversationTitle");
                                            if (charSequence6 != null) {
                                                string20 = null;
                                            } else {
                                                string20 = null;
                                            }
                                            if (string20 != null) {
                                                str20 = str19;
                                            } else {
                                                str20 = str19;
                                            }
                                        } else {
                                            str20 = str19;
                                        }
                                        if (str20.length() == 0) {
                                            z29 = true;
                                        } else {
                                            z29 = false;
                                        }
                                        if (z29) {
                                            if (string17.length() == 0) {
                                                z30 = true;
                                            } else {
                                                z30 = false;
                                            }
                                            if (!z30) {
                                                PackageManager packageManager2 = context.getPackageManager();
                                                ApplicationInfo applicationInfo = packageManager2.getApplicationInfo(packageName2, 0);
                                                AbstractC3284h.m5897d(applicationInfo, "getApplicationInfo(...)");
                                                string19 = packageManager2.getApplicationLabel(applicationInfo).toString();
                                                packageManager = context.getPackageManager();
                                                smallIcon = notification.getSmallIcon();
                                                if (smallIcon != null) {
                                                    ApplicationInfo applicationInfo2 = packageManager.getApplicationInfo(packageName2, 0);
                                                    AbstractC3284h.m5897d(applicationInfo2, "getApplicationInfo(...)");
                                                    Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo2);
                                                    AbstractC3284h.m5897d(applicationIcon, "getApplicationIcon(...)");
                                                    bitmapM489b = C0203L1.m489b(applicationIcon);
                                                } else {
                                                    ApplicationInfo applicationInfo3 = packageManager.getApplicationInfo(packageName2, 0);
                                                    AbstractC3284h.m5897d(applicationInfo3, "getApplicationInfo(...)");
                                                    Drawable applicationIcon2 = packageManager.getApplicationIcon(applicationInfo3);
                                                    AbstractC3284h.m5897d(applicationIcon2, "getApplicationIcon(...)");
                                                    bitmapM489b = C0203L1.m489b(applicationIcon2);
                                                }
                                                bitmap = bitmapM489b;
                                                i11 = notification.color;
                                                if (i11 == 0) {
                                                    i11 = -5388545;
                                                }
                                                int i16 = i11;
                                                String key = statusBarNotification.getKey();
                                                AbstractC3284h.m5897d(key, "getKey(...)");
                                                AbstractC3284h.m5895b(string19);
                                                c0203l1M4365s.f647b.post(new RunnableC0095V(c0203l1M4365s, 9, new C0187H1(key, packageName2, string19, str20, string17, bitmap, i16, notification.contentIntent, false)));
                                            }
                                        } else {
                                            PackageManager packageManager3 = context.getPackageManager();
                                            try {
                                                ApplicationInfo applicationInfo4 = packageManager3.getApplicationInfo(packageName2, 0);
                                                AbstractC3284h.m5897d(applicationInfo4, "getApplicationInfo(...)");
                                                string19 = packageManager3.getApplicationLabel(applicationInfo4).toString();
                                            } catch (Exception unused) {
                                                string19 = packageName2;
                                            }
                                            packageManager = context.getPackageManager();
                                            try {
                                                smallIcon = notification.getSmallIcon();
                                                if (smallIcon != null) {
                                                    ApplicationInfo applicationInfo5 = packageManager.getApplicationInfo(packageName2, 0);
                                                    AbstractC3284h.m5897d(applicationInfo5, "getApplicationInfo(...)");
                                                    Drawable applicationIcon3 = packageManager.getApplicationIcon(applicationInfo5);
                                                    AbstractC3284h.m5897d(applicationIcon3, "getApplicationIcon(...)");
                                                    bitmapM489b = C0203L1.m489b(applicationIcon3);
                                                } else {
                                                    ApplicationInfo applicationInfo6 = packageManager.getApplicationInfo(packageName2, 0);
                                                    AbstractC3284h.m5897d(applicationInfo6, "getApplicationInfo(...)");
                                                    Drawable applicationIcon4 = packageManager.getApplicationIcon(applicationInfo6);
                                                    AbstractC3284h.m5897d(applicationIcon4, "getApplicationIcon(...)");
                                                    bitmapM489b = C0203L1.m489b(applicationIcon4);
                                                }
                                                bitmap = bitmapM489b;
                                            } catch (Exception unused2) {
                                                bitmap = null;
                                            }
                                            i11 = notification.color;
                                            if (i11 == 0) {
                                                i11 = -5388545;
                                            }
                                            int i17 = i11;
                                            String key2 = statusBarNotification.getKey();
                                            AbstractC3284h.m5897d(key2, "getKey(...)");
                                            AbstractC3284h.m5895b(string19);
                                            c0203l1M4365s.f647b.post(new RunnableC0095V(c0203l1M4365s, 9, new C0187H1(key2, packageName2, string19, str20, string17, bitmap, i17, notification.contentIntent, false)));
                                        }
                                        bundle = statusBarNotification.getNotification().extras;
                                        if (bundle != null) {
                                            string = "";
                                        } else {
                                            string = "";
                                        }
                                        if (bundle != null) {
                                            string2 = "";
                                        } else {
                                            string2 = "";
                                        }
                                        C0112g c0112g = new C0112g(this);
                                        StringBuilder sb = new StringBuilder();
                                        str4 = str;
                                        sb.append(str4);
                                        sb.append(" ");
                                        sb.append(string);
                                        sb.append(" ");
                                        sb.append(string2);
                                        c0112g.m294f("notification_received", sb.toString());
                                        if (z32) {
                                        }
                                        if (!statusBarNotification.isOngoing()) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        str5 = "Notification from ";
                                        if (z5) {
                                            AbstractC0025a.m55q("Notification from ", str4, " is ongoing/persistent. Skipping.", str21);
                                            return;
                                        }
                                        try {
                                            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
                                            currentRanking = getCurrentRanking();
                                            if (currentRanking == null) {
                                                z25 = false;
                                            } else {
                                                z25 = false;
                                            }
                                            if (z25) {
                                                Log.d(str21, "Notification from " + str4 + " has low importance (" + importance + "). Skipping.");
                                                return;
                                            }
                                        } catch (Exception e10) {
                                            Log.w(str21, "Failed to check notification ranking for " + statusBarNotification.getKey() + ": " + e10.getMessage());
                                        }
                                        str6 = "null cannot be cast to non-null type android.os.PowerManager";
                                        str7 = "power";
                                        str8 = "preset";
                                        if (z32) {
                                            sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
                                            if (bundle3 != null) {
                                                string9 = bundle3.getString("preset");
                                            } else {
                                                string9 = null;
                                            }
                                            if (bundle3 != null) {
                                                string10 = bundle3.getString("style");
                                            } else {
                                                string10 = null;
                                            }
                                            if (bundle3 != null) {
                                                z19 = true;
                                                i9 = bundle3.getInt("profile_id", 1);
                                            } else {
                                                z19 = true;
                                                i9 = 1;
                                            }
                                            if (bundle3 == null) {
                                                z20 = false;
                                            } else {
                                                z20 = false;
                                            }
                                            if (z20) {
                                                fValueOf = Float.valueOf((float) bundle3.getDouble("corner_radius"));
                                            } else {
                                                fValueOf = null;
                                            }
                                            if (bundle3 != null) {
                                                i10 = i9;
                                                z21 = bundle3.containsKey("custom_timeout_enabled");
                                                if (z21) {
                                                    z22 = bundle3.getBoolean("custom_timeout_enabled");
                                                } else {
                                                    z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
                                                }
                                                if (bundle3 == null) {
                                                    z23 = false;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
                                                } else {
                                                    obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                                                    if (obj4 instanceof Number) {
                                                        if (obj4 instanceof String) {
                                                        }
                                                        f = 10.0f;
                                                        if (z22) {
                                                            j8 = ((long) (f * 1000.0f)) + 1000;
                                                        } else {
                                                            j8 = 4500;
                                                        }
                                                        if (bundle3 != null) {
                                                            string11 = "Test Notification";
                                                        } else {
                                                            string11 = "Test Notification";
                                                        }
                                                        str13 = string11;
                                                        AbstractC3284h.m5895b(bundle3);
                                                        strM4132a2 = m4132a(bundle3);
                                                        if (strM4132a2.length() == 0) {
                                                            z24 = true;
                                                        } else {
                                                            z24 = false;
                                                        }
                                                        if (z24) {
                                                            strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                                                        }
                                                        str14 = strM4132a2;
                                                        StringBuilder sbM52n = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                                                        sbM52n.append(z22);
                                                        sbM52n.append(" (");
                                                        sbM52n.append(f);
                                                        sbM52n.append(" s)");
                                                        Log.d(str21, sbM52n.toString());
                                                        Object systemService2 = getSystemService("power");
                                                        AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                                                        powerManager2 = (PowerManager) systemService2;
                                                        if (!powerManager2.isInteractive()) {
                                                            try {
                                                                powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                                                                Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                                                            } catch (Exception e11) {
                                                                AbstractC0025a.m60v("Failed to acquire wake lock for test notif: ", e11.getMessage(), str21);
                                                            }
                                                        }
                                                        c0321m0M4133b2 = m4133b();
                                                        if (c0321m0M4133b2 != null) {
                                                            C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    fFloatValue2 = ((Number) obj4).floatValue();
                                                }
                                                f = fFloatValue2;
                                                if (z22) {
                                                    j8 = ((long) (f * 1000.0f)) + 1000;
                                                } else {
                                                    j8 = 4500;
                                                }
                                                if (bundle3 != null) {
                                                    string11 = "Test Notification";
                                                } else {
                                                    string11 = "Test Notification";
                                                }
                                                str13 = string11;
                                                AbstractC3284h.m5895b(bundle3);
                                                strM4132a2 = m4132a(bundle3);
                                                if (strM4132a2.length() == 0) {
                                                    z24 = true;
                                                } else {
                                                    z24 = false;
                                                }
                                                if (z24) {
                                                    strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                                                }
                                                str14 = strM4132a2;
                                                StringBuilder sbM52n2 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                                                sbM52n2.append(z22);
                                                sbM52n2.append(" (");
                                                sbM52n2.append(f);
                                                sbM52n2.append(" s)");
                                                Log.d(str21, sbM52n2.toString());
                                                Object systemService3 = getSystemService("power");
                                                AbstractC3284h.m5896c(systemService3, "null cannot be cast to non-null type android.os.PowerManager");
                                                powerManager2 = (PowerManager) systemService3;
                                                if (!powerManager2.isInteractive()) {
                                                    powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                                                    Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                                                }
                                                c0321m0M4133b2 = m4133b();
                                                if (c0321m0M4133b2 != null) {
                                                    C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                                                    return;
                                                }
                                                return;
                                            }
                                            i10 = i9;
                                            if (z21) {
                                                z22 = bundle3.getBoolean("custom_timeout_enabled");
                                            } else {
                                                z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
                                            }
                                            if (bundle3 == null) {
                                                z23 = false;
                                            } else {
                                                z23 = false;
                                            }
                                            if (z23) {
                                                fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
                                            } else {
                                                obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                                                if (obj4 instanceof Number) {
                                                    if (obj4 instanceof String) {
                                                    }
                                                    f = 10.0f;
                                                    if (z22) {
                                                        j8 = ((long) (f * 1000.0f)) + 1000;
                                                    } else {
                                                        j8 = 4500;
                                                    }
                                                    if (bundle3 != null) {
                                                        string11 = "Test Notification";
                                                    } else {
                                                        string11 = "Test Notification";
                                                    }
                                                    str13 = string11;
                                                    AbstractC3284h.m5895b(bundle3);
                                                    strM4132a2 = m4132a(bundle3);
                                                    if (strM4132a2.length() == 0) {
                                                        z24 = true;
                                                    } else {
                                                        z24 = false;
                                                    }
                                                    if (z24) {
                                                        strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                                                    }
                                                    str14 = strM4132a2;
                                                    StringBuilder sbM52n3 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                                                    sbM52n3.append(z22);
                                                    sbM52n3.append(" (");
                                                    sbM52n3.append(f);
                                                    sbM52n3.append(" s)");
                                                    Log.d(str21, sbM52n3.toString());
                                                    Object systemService4 = getSystemService("power");
                                                    AbstractC3284h.m5896c(systemService4, "null cannot be cast to non-null type android.os.PowerManager");
                                                    powerManager2 = (PowerManager) systemService4;
                                                    if (!powerManager2.isInteractive()) {
                                                        powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                                                        Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                                                    }
                                                    c0321m0M4133b2 = m4133b();
                                                    if (c0321m0M4133b2 != null) {
                                                        C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                fFloatValue2 = ((Number) obj4).floatValue();
                                            }
                                            f = fFloatValue2;
                                            if (z22) {
                                                j8 = ((long) (f * 1000.0f)) + 1000;
                                            } else {
                                                j8 = 4500;
                                            }
                                            if (bundle3 != null) {
                                                string11 = "Test Notification";
                                            } else {
                                                string11 = "Test Notification";
                                            }
                                            str13 = string11;
                                            AbstractC3284h.m5895b(bundle3);
                                            strM4132a2 = m4132a(bundle3);
                                            if (strM4132a2.length() == 0) {
                                                z24 = true;
                                            } else {
                                                z24 = false;
                                            }
                                            if (z24) {
                                                strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                                            }
                                            str14 = strM4132a2;
                                            StringBuilder sbM52n4 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                                            sbM52n4.append(z22);
                                            sbM52n4.append(" (");
                                            sbM52n4.append(f);
                                            sbM52n4.append(" s)");
                                            Log.d(str21, sbM52n4.toString());
                                            Object systemService5 = getSystemService("power");
                                            AbstractC3284h.m5896c(systemService5, "null cannot be cast to non-null type android.os.PowerManager");
                                            powerManager2 = (PowerManager) systemService5;
                                            if (!powerManager2.isInteractive()) {
                                                powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                                                Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                                            }
                                            c0321m0M4133b2 = m4133b();
                                            if (c0321m0M4133b2 != null) {
                                                C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                                                return;
                                            }
                                            return;
                                        }
                                        if (bundle3 != null) {
                                            str9 = "";
                                        } else {
                                            str9 = "";
                                        }
                                        AbstractC3284h.m5895b(bundle3);
                                        strM4132a = m4132a(bundle3);
                                        try {
                                            gestureDetectionService = GestureDetectionService.f6738R0;
                                            if (gestureDetectionService != null) {
                                                AbstractC3284h.m5895b(str4);
                                                gestureDetectionService.m4115v(str4, str9, strM4132a);
                                            }
                                        } catch (Exception e12) {
                                            AbstractC0025a.m60v("Failed to pass notification to GestureDetectionService: ", e12.getMessage(), str21);
                                        }
                                        sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
                                        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false)) {
                                            str10 = "droidlab_prefs";
                                            z6 = true;
                                        } else {
                                            str10 = "droidlab_prefs";
                                            z6 = true;
                                        }
                                        SharedPreferences sharedPreferences3 = getSharedPreferences(str10, 0);
                                        z7 = sharedPreferences3.getBoolean("is_trial_expired", false);
                                        j4 = sharedPreferences3.getLong("trial_start_time", 0L);
                                        try {
                                            j5 = 0;
                                            try {
                                                j6 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
                                            } catch (Exception unused3) {
                                                j6 = j5;
                                            }
                                        } catch (Exception unused4) {
                                            j5 = 0;
                                        }
                                        if (j4 <= j5) {
                                            j4 = j6;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (z7) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (z6) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z6) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        AbstractC3284h.m5895b(str4);
                                        if (sharedPreferences.getBoolean("flutter.feature_flash_notifications", false)) {
                                            z11 = sharedPreferences.getBoolean("flutter.feature_config_flash_notifications_face_down_only", false);
                                            z12 = z10;
                                            i4 = 1;
                                            while (true) {
                                                str11 = str8;
                                                str12 = str6;
                                                if (i4 >= 5) {
                                                    z13 = false;
                                                    string3 = null;
                                                    break;
                                                }
                                                if (i4 > 1) {
                                                    if (m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i4 + "_packages").contains(str4)) {
                                                        string3 = sharedPreferences.getString("flutter.flash_notification_profile_" + i4 + "_effect", "blink");
                                                        if (string3 == null) {
                                                            string3 = "blink";
                                                        }
                                                        Log.d(str21, str5 + str4 + " matched Flash Notification Profile " + i4 + " (" + string3 + ")");
                                                        z13 = true;
                                                        break;
                                                    }
                                                } else {
                                                    if (m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i4 + "_packages").contains(str4)) {
                                                        string3 = sharedPreferences.getString("flutter.flash_notification_profile_" + i4 + "_effect", "blink");
                                                        if (string3 == null) {
                                                            string3 = "blink";
                                                        }
                                                        Log.d(str21, str5 + str4 + " matched Flash Notification Profile " + i4 + " (" + string3 + ")");
                                                        z13 = true;
                                                        break;
                                                    }
                                                }
                                                i4++;
                                                str8 = str11;
                                                str6 = str12;
                                                str7 = str7;
                                                str5 = str5;
                                            }
                                            if (z13) {
                                                C0601l0 c0601l0 = C0377z0.f1888a;
                                                C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
                                            } else {
                                                size = 0;
                                                for (i5 = 1; i5 < 5; i5++) {
                                                    size += m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i5 + "_packages").size();
                                                }
                                                if (size == 0) {
                                                    string4 = sharedPreferences.getString("flutter.flash_notification_profile_1_effect", "blink");
                                                    if (string4 == null) {
                                                        string3 = "blink";
                                                    } else {
                                                        string3 = string4;
                                                    }
                                                    Log.d(str21, "No apps configured across flash profiles. Using Profile 1 defaults for ".concat(str4));
                                                    C0601l0 c0601l1 = C0377z0.f1888a;
                                                    C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
                                                } else {
                                                    AbstractC0025a.m55q("Package ", str4, " is not registered in any active flash notification profile. Skipping flash.", str21);
                                                }
                                            }
                                        } else {
                                            z12 = z10;
                                            str5 = "Notification from ";
                                            str12 = "null cannot be cast to non-null type android.os.PowerManager";
                                            str7 = "power";
                                            str11 = "preset";
                                        }
                                        if (sharedPreferences.getBoolean("flutter.feature_edge_lighting", false)) {
                                            SharedPreferences sharedPreferences4 = getSharedPreferences(str10, 0);
                                            if (sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_show_on_unlocked", false)) {
                                                z14 = true;
                                            } else {
                                                z14 = true;
                                            }
                                            Object systemService6 = getSystemService(str7);
                                            AbstractC3284h.m5896c(systemService6, str12);
                                            powerManager = (PowerManager) systemService6;
                                            zIsInteractive = powerManager.isInteractive();
                                            Object systemService7 = getSystemService(str2);
                                            AbstractC3284h.m5896c(systemService7, str3);
                                            boolean zIsKeyguardLocked = ((KeyguardManager) systemService7).isKeyguardLocked();
                                            if (!zIsInteractive) {
                                            }
                                            if (zIsInteractive) {
                                                z15 = sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_custom_timeout_enabled", false));
                                                obj3 = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                                                if (obj3 == null) {
                                                    obj3 = sharedPreferences.getAll().get("flutter.edge_lighting_profile_1_screen_timeout_seconds");
                                                }
                                                if (obj3 instanceof Number) {
                                                    fFloatValue = ((Number) obj3).floatValue();
                                                } else if (obj3 instanceof String) {
                                                    fFloatValue = 10.0f;
                                                } else {
                                                    fFloatValue = 10.0f;
                                                }
                                                if (z15) {
                                                    j7 = ((long) (fFloatValue * 1000.0f)) + 1000;
                                                } else {
                                                    j7 = 3500;
                                                }
                                                try {
                                                    powerManager.newWakeLock(268435466, "DroidLab:NotificationWakeLock").acquire(j7);
                                                    Log.d(str21, "Woke up screen for notification edge lighting");
                                                } catch (Exception e13) {
                                                    AbstractC0025a.m60v("Failed to acquire wake lock: ", e13.getMessage(), str21);
                                                }
                                            } else {
                                                z15 = sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_custom_timeout_enabled", false));
                                                obj3 = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                                                if (obj3 == null) {
                                                    obj3 = sharedPreferences.getAll().get("flutter.edge_lighting_profile_1_screen_timeout_seconds");
                                                }
                                                if (obj3 instanceof Number) {
                                                    fFloatValue = ((Number) obj3).floatValue();
                                                } else if (obj3 instanceof String) {
                                                    fFloatValue = 10.0f;
                                                } else {
                                                    fFloatValue = 10.0f;
                                                }
                                                if (z15) {
                                                    j7 = ((long) (fFloatValue * 1000.0f)) + 1000;
                                                } else {
                                                    j7 = 3500;
                                                }
                                                powerManager.newWakeLock(268435466, "DroidLab:NotificationWakeLock").acquire(j7);
                                                Log.d(str21, "Woke up screen for notification edge lighting");
                                            }
                                            i6 = 1;
                                            while (true) {
                                                if (i6 >= 5) {
                                                    z16 = false;
                                                    string5 = null;
                                                    i7 = 1;
                                                    string6 = null;
                                                    string7 = null;
                                                    z17 = true;
                                                    break;
                                                }
                                                if (i6 > 1) {
                                                    if (m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i6 + "_packages").contains(str4)) {
                                                        String string33 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_color", null);
                                                        string7 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_style", null);
                                                        String string34 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_preset", null);
                                                        z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + i6 + "_show_app_info", true);
                                                        StringBuilder sb2 = new StringBuilder(str5);
                                                        sb2.append(str4);
                                                        sb2.append(" matched Profile ");
                                                        sb2.append(i6);
                                                        sb2.append(" (");
                                                        AbstractC0025a.m57s(sb2, string33, " / ", string7, " / ");
                                                        sb2.append(string34);
                                                        sb2.append(")");
                                                        Log.d(str21, sb2.toString());
                                                        i7 = i6;
                                                        string5 = string34;
                                                        z16 = true;
                                                        string6 = string33;
                                                        break;
                                                    }
                                                } else {
                                                    if (m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i6 + "_packages").contains(str4)) {
                                                        String string35 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_color", null);
                                                        string7 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_style", null);
                                                        String string36 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_preset", null);
                                                        z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + i6 + "_show_app_info", true);
                                                        StringBuilder sb3 = new StringBuilder(str5);
                                                        sb3.append(str4);
                                                        sb3.append(" matched Profile ");
                                                        sb3.append(i6);
                                                        sb3.append(" (");
                                                        AbstractC0025a.m57s(sb3, string35, " / ", string7, " / ");
                                                        sb3.append(string36);
                                                        sb3.append(")");
                                                        Log.d(str21, sb3.toString());
                                                        i7 = i6;
                                                        string5 = string36;
                                                        z16 = true;
                                                        string6 = string35;
                                                        break;
                                                    }
                                                }
                                                i6++;
                                                str5 = str5;
                                                zIsInteractive = zIsInteractive;
                                            }
                                            if (z16) {
                                                z18 = true;
                                            } else {
                                                size2 = 0;
                                                for (i8 = 1; i8 < 5; i8++) {
                                                    size2 += m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i8 + "_packages").size();
                                                }
                                                if (size2 != 0) {
                                                    AbstractC0025a.m55q("Package ", str4, " is not registered in any active profile. Skipping.", str21);
                                                    return;
                                                }
                                                string6 = sharedPreferences.getString("flutter.edge_lighting_profile_1_color", "Neon Dream");
                                                string7 = sharedPreferences.getString("flutter.edge_lighting_profile_1_style", "Pulse");
                                                string5 = sharedPreferences.getString("flutter.edge_lighting_profile_1_preset", null);
                                                z18 = true;
                                                z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_show_app_info", true);
                                                Log.d(str21, "No apps configured across profiles. Using Profile 1 defaults for ".concat(str4));
                                            }
                                            c0321m0M4133b = m4133b();
                                            if (c0321m0M4133b != null) {
                                                if (string5 != null) {
                                                    string6 = string5;
                                                }
                                                if (string5 != null) {
                                                    string7 = str11;
                                                }
                                                if (zIsInteractive) {
                                                    z18 = false;
                                                }
                                                C0321m0.m692h(c0321m0M4133b, string6, string7, str4, str9, strM4132a, z18, Boolean.valueOf(z17), Integer.valueOf(i7), null, null, null, 1792);
                                            }
                                        }
                                        return;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    str16 = str23;
                                }
                                if (r10.length() == 0 && !C0203L1.m490k(r10)) {
                                    string15 = str17;
                                    r28 = r10;
                                    str19 = string15;
                                    string17 = r28;
                                } else {
                                    charSequenceArray = bundle5.getCharSequenceArray("android.textLines");
                                    if (charSequenceArray != null) {
                                        string15 = str17;
                                        if (charSequenceArray.length == 0) {
                                            z28 = true;
                                        } else {
                                            z28 = false;
                                        }
                                        if (!z28) {
                                            if (charSequenceArray.length == 0) {
                                                charSequence5 = null;
                                            } else {
                                                charSequence5 = charSequenceArray[charSequenceArray.length - 1];
                                            }
                                            if (charSequence5 != null || (string18 = charSequence5.toString()) == null) {
                                                string16 = null;
                                            } else {
                                                string16 = AbstractC0437g.m1008E0(string18).toString();
                                            }
                                            if (string16 == null && string16.length() != 0) {
                                                if (AbstractC0437g.m1009h0(string16, ": ", false)) {
                                                    try {
                                                        List listM1026y0 = AbstractC0437g.m1026y0(string16, new String[]{": "}, 2);
                                                        str18 = string16;
                                                        if (listM1026y0.size() == 2 && ((CharSequence) listM1026y0.get(1)).length() > 0) {
                                                            if (string15.length() == 0 || C0203L1.m490k(string15)) {
                                                                string15 = AbstractC0437g.m1008E0((String) listM1026y0.get(0)).toString();
                                                            }
                                                            string17 = AbstractC0437g.m1008E0((String) listM1026y0.get(1)).toString();
                                                            str19 = string15;
                                                        }
                                                    } catch (Exception e15) {
                                                        e = e15;
                                                        str17 = string15;
                                                        r27 = r10;
                                                        string15 = str17;
                                                        Log.d("DroidLab:NotifTicker", "Error parsing EXTRA_TEXT_LINES: " + e.getMessage());
                                                        r28 = r27;
                                                        str19 = string15;
                                                        string17 = r28;
                                                    }
                                                } else {
                                                    str18 = string16;
                                                }
                                                str19 = string15;
                                                string17 = str18;
                                            }
                                        }
                                    } else {
                                        string15 = str17;
                                    }
                                    r28 = r10;
                                    str19 = string15;
                                    string17 = r28;
                                }
                                if (C0203L1.m490k(str19)) {
                                    str20 = str19;
                                } else {
                                    charSequence6 = bundle5.getCharSequence("android.conversationTitle");
                                    if (charSequence6 != null || (string21 = charSequence6.toString()) == null) {
                                        string20 = null;
                                    } else {
                                        string20 = AbstractC0437g.m1008E0(string21).toString();
                                    }
                                    if (string20 != null || string20.length() == 0) {
                                        str20 = str19;
                                    } else {
                                        str20 = string20;
                                    }
                                }
                                if (str20.length() == 0) {
                                    z29 = true;
                                } else {
                                    z29 = false;
                                }
                                if (z29) {
                                    PackageManager packageManager4 = context.getPackageManager();
                                    ApplicationInfo applicationInfo7 = packageManager4.getApplicationInfo(packageName2, 0);
                                    AbstractC3284h.m5897d(applicationInfo7, "getApplicationInfo(...)");
                                    string19 = packageManager4.getApplicationLabel(applicationInfo7).toString();
                                    packageManager = context.getPackageManager();
                                    smallIcon = notification.getSmallIcon();
                                    if (smallIcon != null || (drawableLoadDrawable = smallIcon.loadDrawable(context)) == null) {
                                        ApplicationInfo applicationInfo8 = packageManager.getApplicationInfo(packageName2, 0);
                                        AbstractC3284h.m5897d(applicationInfo8, "getApplicationInfo(...)");
                                        Drawable applicationIcon5 = packageManager.getApplicationIcon(applicationInfo8);
                                        AbstractC3284h.m5897d(applicationIcon5, "getApplicationIcon(...)");
                                        bitmapM489b = C0203L1.m489b(applicationIcon5);
                                    } else {
                                        bitmapM489b = C0203L1.m489b(drawableLoadDrawable);
                                    }
                                    bitmap = bitmapM489b;
                                    i11 = notification.color;
                                    if (i11 == 0) {
                                        i11 = -5388545;
                                    }
                                    int i18 = i11;
                                    String key3 = statusBarNotification.getKey();
                                    AbstractC3284h.m5897d(key3, "getKey(...)");
                                    AbstractC3284h.m5895b(string19);
                                    c0203l1M4365s.f647b.post(new RunnableC0095V(c0203l1M4365s, 9, new C0187H1(key3, packageName2, string19, str20, string17, bitmap, i18, notification.contentIntent, false)));
                                } else {
                                    if (string17.length() == 0) {
                                        z30 = true;
                                    } else {
                                        z30 = false;
                                    }
                                    if (!z30) {
                                        PackageManager packageManager5 = context.getPackageManager();
                                        ApplicationInfo applicationInfo9 = packageManager5.getApplicationInfo(packageName2, 0);
                                        AbstractC3284h.m5897d(applicationInfo9, "getApplicationInfo(...)");
                                        string19 = packageManager5.getApplicationLabel(applicationInfo9).toString();
                                        packageManager = context.getPackageManager();
                                        smallIcon = notification.getSmallIcon();
                                        if (smallIcon != null) {
                                            ApplicationInfo applicationInfo10 = packageManager.getApplicationInfo(packageName2, 0);
                                            AbstractC3284h.m5897d(applicationInfo10, "getApplicationInfo(...)");
                                            Drawable applicationIcon6 = packageManager.getApplicationIcon(applicationInfo10);
                                            AbstractC3284h.m5897d(applicationIcon6, "getApplicationIcon(...)");
                                            bitmapM489b = C0203L1.m489b(applicationIcon6);
                                        } else {
                                            ApplicationInfo applicationInfo11 = packageManager.getApplicationInfo(packageName2, 0);
                                            AbstractC3284h.m5897d(applicationInfo11, "getApplicationInfo(...)");
                                            Drawable applicationIcon7 = packageManager.getApplicationIcon(applicationInfo11);
                                            AbstractC3284h.m5897d(applicationIcon7, "getApplicationIcon(...)");
                                            bitmapM489b = C0203L1.m489b(applicationIcon7);
                                        }
                                        bitmap = bitmapM489b;
                                        i11 = notification.color;
                                        if (i11 == 0) {
                                            i11 = -5388545;
                                        }
                                        int i19 = i11;
                                        String key4 = statusBarNotification.getKey();
                                        AbstractC3284h.m5897d(key4, "getKey(...)");
                                        AbstractC3284h.m5895b(string19);
                                        c0203l1M4365s.f647b.post(new RunnableC0095V(c0203l1M4365s, 9, new C0187H1(key4, packageName2, string19, str20, string17, bitmap, i19, notification.contentIntent, false)));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            bundle = statusBarNotification.getNotification().extras;
            if (bundle != null || (charSequence4 = bundle.getCharSequence("android.title")) == null || (string = charSequence4.toString()) == null) {
                string = "";
            }
            if (bundle != null || (charSequence3 = bundle.getCharSequence("android.text")) == null || (string2 = charSequence3.toString()) == null) {
                string2 = "";
            }
            C0112g c0112g2 = new C0112g(this);
            StringBuilder sb4 = new StringBuilder();
            str4 = str;
            sb4.append(str4);
            sb4.append(" ");
            sb4.append(string);
            sb4.append(" ");
            sb4.append(string2);
            c0112g2.m294f("notification_received", sb4.toString());
            if (z32 && (AbstractC3284h.m5894a(str4, getPackageName()) || AbstractC3284h.m5894a(str4, obj2) || AbstractC3284h.m5894a(str4, obj))) {
                AbstractC0025a.m55q("Notification is from own package or system (", str4, "). Skipping.", str21);
                return;
            }
            if (!statusBarNotification.isOngoing() && (statusBarNotification.getNotification().flags & 2) == 0 && (statusBarNotification.getNotification().flags & 32) == 0 && (statusBarNotification.getNotification().flags & 64) == 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            str5 = "Notification from ";
            if (z5) {
                AbstractC0025a.m55q("Notification from ", str4, " is ongoing/persistent. Skipping.", str21);
                return;
            }
            NotificationListenerService.Ranking ranking2 = new NotificationListenerService.Ranking();
            currentRanking = getCurrentRanking();
            if (currentRanking == null && currentRanking.getRanking(statusBarNotification.getKey(), ranking2)) {
                z25 = true;
            } else {
                z25 = false;
            }
            if (z25 && (importance = ranking2.getImportance()) < 3) {
                Log.d(str21, "Notification from " + str4 + " has low importance (" + importance + "). Skipping.");
                return;
            }
            str6 = "null cannot be cast to non-null type android.os.PowerManager";
            str7 = "power";
            str8 = "preset";
            if (z32) {
                sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
                if (bundle3 != null) {
                    string9 = bundle3.getString("preset");
                } else {
                    string9 = null;
                }
                if (bundle3 != null) {
                    string10 = bundle3.getString("style");
                } else {
                    string10 = null;
                }
                if (bundle3 != null) {
                    z19 = true;
                    i9 = bundle3.getInt("profile_id", 1);
                } else {
                    z19 = true;
                    i9 = 1;
                }
                if (bundle3 == null && bundle3.containsKey("corner_radius") == z19) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z20) {
                    fValueOf = Float.valueOf((float) bundle3.getDouble("corner_radius"));
                } else {
                    fValueOf = null;
                }
                if (bundle3 != null) {
                    i10 = i9;
                    if (bundle3.containsKey("custom_timeout_enabled")) {
                    }
                    if (z21) {
                        z22 = bundle3.getBoolean("custom_timeout_enabled");
                    } else {
                        z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
                    }
                    if (bundle3 == null && bundle3.containsKey("screen_timeout_seconds")) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z23) {
                        fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
                    } else {
                        obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                        if (obj4 instanceof Number) {
                            if ((obj4 instanceof String) || (fM1030X2 = AbstractC0443m.m1030X((String) obj4)) == null) {
                                f = 10.0f;
                            } else {
                                fFloatValue2 = fM1030X2.floatValue();
                            }
                            if (z22) {
                                j8 = ((long) (f * 1000.0f)) + 1000;
                            } else {
                                j8 = 4500;
                            }
                            if (bundle3 != null || (charSequence2 = bundle3.getCharSequence("android.title")) == null || (string11 = charSequence2.toString()) == null) {
                                string11 = "Test Notification";
                            }
                            str13 = string11;
                            AbstractC3284h.m5895b(bundle3);
                            strM4132a2 = m4132a(bundle3);
                            if (strM4132a2.length() == 0) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            if (z24) {
                                strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                            }
                            str14 = strM4132a2;
                            StringBuilder sbM52n5 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                            sbM52n5.append(z22);
                            sbM52n5.append(" (");
                            sbM52n5.append(f);
                            sbM52n5.append(" s)");
                            Log.d(str21, sbM52n5.toString());
                            Object systemService8 = getSystemService("power");
                            AbstractC3284h.m5896c(systemService8, "null cannot be cast to non-null type android.os.PowerManager");
                            powerManager2 = (PowerManager) systemService8;
                            if (!powerManager2.isInteractive()) {
                                powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                                Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                            }
                            c0321m0M4133b2 = m4133b();
                            if (c0321m0M4133b2 != null) {
                                C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                                return;
                            }
                            return;
                        }
                        fFloatValue2 = ((Number) obj4).floatValue();
                    }
                    f = fFloatValue2;
                    if (z22) {
                        j8 = ((long) (f * 1000.0f)) + 1000;
                    } else {
                        j8 = 4500;
                    }
                    if (bundle3 != null) {
                        string11 = "Test Notification";
                    } else {
                        string11 = "Test Notification";
                    }
                    str13 = string11;
                    AbstractC3284h.m5895b(bundle3);
                    strM4132a2 = m4132a(bundle3);
                    if (strM4132a2.length() == 0) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    if (z24) {
                        strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                    }
                    str14 = strM4132a2;
                    StringBuilder sbM52n6 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                    sbM52n6.append(z22);
                    sbM52n6.append(" (");
                    sbM52n6.append(f);
                    sbM52n6.append(" s)");
                    Log.d(str21, sbM52n6.toString());
                    Object systemService9 = getSystemService("power");
                    AbstractC3284h.m5896c(systemService9, "null cannot be cast to non-null type android.os.PowerManager");
                    powerManager2 = (PowerManager) systemService9;
                    if (!powerManager2.isInteractive()) {
                        powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                        Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                    }
                    c0321m0M4133b2 = m4133b();
                    if (c0321m0M4133b2 != null) {
                        C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                        return;
                    }
                    return;
                }
                i10 = i9;
                if (z21) {
                    z22 = bundle3.getBoolean("custom_timeout_enabled");
                } else {
                    z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
                }
                if (bundle3 == null) {
                    z23 = false;
                } else {
                    z23 = false;
                }
                if (z23) {
                    fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
                } else {
                    obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                    if (obj4 instanceof Number) {
                        if (obj4 instanceof String) {
                        }
                        f = 10.0f;
                        if (z22) {
                            j8 = ((long) (f * 1000.0f)) + 1000;
                        } else {
                            j8 = 4500;
                        }
                        if (bundle3 != null) {
                            string11 = "Test Notification";
                        } else {
                            string11 = "Test Notification";
                        }
                        str13 = string11;
                        AbstractC3284h.m5895b(bundle3);
                        strM4132a2 = m4132a(bundle3);
                        if (strM4132a2.length() == 0) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        if (z24) {
                            strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                        }
                        str14 = strM4132a2;
                        StringBuilder sbM52n7 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                        sbM52n7.append(z22);
                        sbM52n7.append(" (");
                        sbM52n7.append(f);
                        sbM52n7.append(" s)");
                        Log.d(str21, sbM52n7.toString());
                        Object systemService10 = getSystemService("power");
                        AbstractC3284h.m5896c(systemService10, "null cannot be cast to non-null type android.os.PowerManager");
                        powerManager2 = (PowerManager) systemService10;
                        if (!powerManager2.isInteractive()) {
                            powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                            Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                        }
                        c0321m0M4133b2 = m4133b();
                        if (c0321m0M4133b2 != null) {
                            C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                            return;
                        }
                        return;
                    }
                    fFloatValue2 = ((Number) obj4).floatValue();
                }
                f = fFloatValue2;
                if (z22) {
                    j8 = ((long) (f * 1000.0f)) + 1000;
                } else {
                    j8 = 4500;
                }
                if (bundle3 != null) {
                    string11 = "Test Notification";
                } else {
                    string11 = "Test Notification";
                }
                str13 = string11;
                AbstractC3284h.m5895b(bundle3);
                strM4132a2 = m4132a(bundle3);
                if (strM4132a2.length() == 0) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (z24) {
                    strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                }
                str14 = strM4132a2;
                StringBuilder sbM52n8 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                sbM52n8.append(z22);
                sbM52n8.append(" (");
                sbM52n8.append(f);
                sbM52n8.append(" s)");
                Log.d(str21, sbM52n8.toString());
                Object systemService11 = getSystemService("power");
                AbstractC3284h.m5896c(systemService11, "null cannot be cast to non-null type android.os.PowerManager");
                powerManager2 = (PowerManager) systemService11;
                if (!powerManager2.isInteractive()) {
                    powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                    Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                }
                c0321m0M4133b2 = m4133b();
                if (c0321m0M4133b2 != null) {
                    C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                    return;
                }
                return;
            }
            if (bundle3 != null || (charSequence = bundle3.getCharSequence("android.title")) == null || (string8 = charSequence.toString()) == null) {
                str9 = "";
            } else {
                str9 = string8;
            }
            AbstractC3284h.m5895b(bundle3);
            strM4132a = m4132a(bundle3);
            gestureDetectionService = GestureDetectionService.f6738R0;
            if (gestureDetectionService != null) {
                AbstractC3284h.m5895b(str4);
                gestureDetectionService.m4115v(str4, str9, strM4132a);
            }
            sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
            if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false) || sharedPreferences.getBoolean("droidlab_is_premium", false)) {
                str10 = "droidlab_prefs";
                z6 = true;
            } else {
                str10 = "droidlab_prefs";
                z6 = false;
            }
            SharedPreferences sharedPreferences5 = getSharedPreferences(str10, 0);
            z7 = sharedPreferences5.getBoolean("is_trial_expired", false);
            j4 = sharedPreferences5.getLong("trial_start_time", 0L);
            j5 = 0;
            j6 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
            if (j4 <= j5) {
                j4 = j6;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (z7 || (j4 > j5 && jCurrentTimeMillis2 > j4 + 604800000)) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z6 || z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z6 || z9) {
                z10 = true;
            } else {
                z10 = false;
            }
            AbstractC3284h.m5895b(str4);
            if (sharedPreferences.getBoolean("flutter.feature_flash_notifications", false)) {
                z12 = z10;
                str5 = "Notification from ";
                str12 = "null cannot be cast to non-null type android.os.PowerManager";
                str7 = "power";
                str11 = "preset";
            } else {
                z11 = sharedPreferences.getBoolean("flutter.feature_config_flash_notifications_face_down_only", false);
                z12 = z10;
                i4 = 1;
                while (true) {
                    str11 = str8;
                    str12 = str6;
                    if (i4 >= 5) {
                        z13 = false;
                        string3 = null;
                        break;
                    }
                    if (i4 > 1 || z12) {
                        if (m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i4 + "_packages").contains(str4)) {
                            string3 = sharedPreferences.getString("flutter.flash_notification_profile_" + i4 + "_effect", "blink");
                            if (string3 == null) {
                                string3 = "blink";
                            }
                            Log.d(str21, str5 + str4 + " matched Flash Notification Profile " + i4 + " (" + string3 + ")");
                            z13 = true;
                            break;
                        }
                    }
                    i4++;
                    str8 = str11;
                    str6 = str12;
                    str7 = str7;
                    str5 = str5;
                }
                if (z13) {
                    size = 0;
                    while (i5 < 5) {
                        size += m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i5 + "_packages").size();
                    }
                    if (size == 0) {
                        string4 = sharedPreferences.getString("flutter.flash_notification_profile_1_effect", "blink");
                        if (string4 == null) {
                            string3 = "blink";
                        } else {
                            string3 = string4;
                        }
                        Log.d(str21, "No apps configured across flash profiles. Using Profile 1 defaults for ".concat(str4));
                        C0601l0 c0601l2 = C0377z0.f1888a;
                        C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
                    } else {
                        AbstractC0025a.m55q("Package ", str4, " is not registered in any active flash notification profile. Skipping flash.", str21);
                    }
                } else {
                    C0601l0 c0601l3 = C0377z0.f1888a;
                    C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
                }
            }
            if (sharedPreferences.getBoolean("flutter.feature_edge_lighting", false)) {
                return;
            }
            SharedPreferences sharedPreferences6 = getSharedPreferences(str10, 0);
            if (sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_show_on_unlocked", false) || sharedPreferences6.getBoolean("feature_config_edge_lighting_show_on_unlocked", false)) {
                z14 = true;
            } else {
                z14 = false;
            }
            Object systemService12 = getSystemService(str7);
            AbstractC3284h.m5896c(systemService12, str12);
            powerManager = (PowerManager) systemService12;
            zIsInteractive = powerManager.isInteractive();
            Object systemService13 = getSystemService(str2);
            AbstractC3284h.m5896c(systemService13, str3);
            boolean zIsKeyguardLocked2 = ((KeyguardManager) systemService13).isKeyguardLocked();
            if (!zIsInteractive && !zIsKeyguardLocked2 && !z14) {
                Log.d(str21, "Screen is ON/unlocked and show_on_unlocked is false. Skipping notification edge lighting.");
                return;
            }
            if (zIsInteractive || zIsKeyguardLocked2) {
                z15 = sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_custom_timeout_enabled", false));
                obj3 = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                if (obj3 == null) {
                    obj3 = sharedPreferences.getAll().get("flutter.edge_lighting_profile_1_screen_timeout_seconds");
                }
                if (obj3 instanceof Number) {
                    fFloatValue = ((Number) obj3).floatValue();
                } else if ((obj3 instanceof String) || (fM1030X = AbstractC0443m.m1030X((String) obj3)) == null) {
                    fFloatValue = 10.0f;
                } else {
                    fFloatValue = fM1030X.floatValue();
                }
                if (z15) {
                    j7 = ((long) (fFloatValue * 1000.0f)) + 1000;
                } else {
                    j7 = 3500;
                }
                powerManager.newWakeLock(268435466, "DroidLab:NotificationWakeLock").acquire(j7);
                Log.d(str21, "Woke up screen for notification edge lighting");
            }
            i6 = 1;
            while (true) {
                if (i6 >= 5) {
                    z16 = false;
                    string5 = null;
                    i7 = 1;
                    string6 = null;
                    string7 = null;
                    z17 = true;
                    break;
                }
                if (i6 > 1 || z12) {
                    if (m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i6 + "_packages").contains(str4)) {
                        String string37 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_color", null);
                        string7 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_style", null);
                        String string38 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_preset", null);
                        z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + i6 + "_show_app_info", true);
                        StringBuilder sb5 = new StringBuilder(str5);
                        sb5.append(str4);
                        sb5.append(" matched Profile ");
                        sb5.append(i6);
                        sb5.append(" (");
                        AbstractC0025a.m57s(sb5, string37, " / ", string7, " / ");
                        sb5.append(string38);
                        sb5.append(")");
                        Log.d(str21, sb5.toString());
                        i7 = i6;
                        string5 = string38;
                        z16 = true;
                        string6 = string37;
                        break;
                    }
                }
                i6++;
                str5 = str5;
                zIsInteractive = zIsInteractive;
            }
            if (z16) {
                size2 = 0;
                while (i8 < 5) {
                    size2 += m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i8 + "_packages").size();
                }
                if (size2 != 0) {
                    AbstractC0025a.m55q("Package ", str4, " is not registered in any active profile. Skipping.", str21);
                    return;
                }
                string6 = sharedPreferences.getString("flutter.edge_lighting_profile_1_color", "Neon Dream");
                string7 = sharedPreferences.getString("flutter.edge_lighting_profile_1_style", "Pulse");
                string5 = sharedPreferences.getString("flutter.edge_lighting_profile_1_preset", null);
                z18 = true;
                z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_show_app_info", true);
                Log.d(str21, "No apps configured across profiles. Using Profile 1 defaults for ".concat(str4));
            } else {
                z18 = true;
            }
            c0321m0M4133b = m4133b();
            if (c0321m0M4133b != null) {
                if (string5 != null) {
                    string6 = string5;
                }
                if (string5 != null) {
                    string7 = str11;
                }
                if (zIsInteractive && !zIsKeyguardLocked2) {
                    z18 = false;
                }
                C0321m0.m692h(c0321m0M4133b, string6, string7, str4, str9, strM4132a, z18, Boolean.valueOf(z17), Integer.valueOf(i7), null, null, null, 1792);
            }
        }
        str = packageName;
        str2 = "keyguard";
        obj = "com.android.systemui";
        obj2 = "android";
        str3 = "null cannot be cast to non-null type android.app.KeyguardManager";
        bundle = statusBarNotification.getNotification().extras;
        if (bundle != null) {
            string = "";
        } else {
            string = "";
        }
        if (bundle != null) {
            string2 = "";
        } else {
            string2 = "";
        }
        C0112g c0112g3 = new C0112g(this);
        StringBuilder sb6 = new StringBuilder();
        str4 = str;
        sb6.append(str4);
        sb6.append(" ");
        sb6.append(string);
        sb6.append(" ");
        sb6.append(string2);
        c0112g3.m294f("notification_received", sb6.toString());
        if (z32) {
        }
        if (!statusBarNotification.isOngoing()) {
            z5 = true;
        } else {
            z5 = true;
        }
        str5 = "Notification from ";
        if (z5) {
            AbstractC0025a.m55q("Notification from ", str4, " is ongoing/persistent. Skipping.", str21);
            return;
        }
        NotificationListenerService.Ranking ranking3 = new NotificationListenerService.Ranking();
        currentRanking = getCurrentRanking();
        if (currentRanking == null) {
            z25 = false;
        } else {
            z25 = false;
        }
        if (z25) {
            Log.d(str21, "Notification from " + str4 + " has low importance (" + importance + "). Skipping.");
            return;
        }
        str6 = "null cannot be cast to non-null type android.os.PowerManager";
        str7 = "power";
        str8 = "preset";
        if (z32) {
            sharedPreferences2 = getSharedPreferences("FlutterSharedPreferences", 0);
            if (bundle3 != null) {
                string9 = bundle3.getString("preset");
            } else {
                string9 = null;
            }
            if (bundle3 != null) {
                string10 = bundle3.getString("style");
            } else {
                string10 = null;
            }
            if (bundle3 != null) {
                z19 = true;
                i9 = bundle3.getInt("profile_id", 1);
            } else {
                z19 = true;
                i9 = 1;
            }
            if (bundle3 == null) {
                z20 = false;
            } else {
                z20 = false;
            }
            if (z20) {
                fValueOf = Float.valueOf((float) bundle3.getDouble("corner_radius"));
            } else {
                fValueOf = null;
            }
            if (bundle3 != null) {
                i10 = i9;
                if (bundle3.containsKey("custom_timeout_enabled")) {
                }
                if (z21) {
                    z22 = bundle3.getBoolean("custom_timeout_enabled");
                } else {
                    z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
                }
                if (bundle3 == null) {
                    z23 = false;
                } else {
                    z23 = false;
                }
                if (z23) {
                    fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
                } else {
                    obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                    if (obj4 instanceof Number) {
                        if (obj4 instanceof String) {
                        }
                        f = 10.0f;
                        if (z22) {
                            j8 = ((long) (f * 1000.0f)) + 1000;
                        } else {
                            j8 = 4500;
                        }
                        if (bundle3 != null) {
                            string11 = "Test Notification";
                        } else {
                            string11 = "Test Notification";
                        }
                        str13 = string11;
                        AbstractC3284h.m5895b(bundle3);
                        strM4132a2 = m4132a(bundle3);
                        if (strM4132a2.length() == 0) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        if (z24) {
                            strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                        }
                        str14 = strM4132a2;
                        StringBuilder sbM52n9 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                        sbM52n9.append(z22);
                        sbM52n9.append(" (");
                        sbM52n9.append(f);
                        sbM52n9.append(" s)");
                        Log.d(str21, sbM52n9.toString());
                        Object systemService14 = getSystemService("power");
                        AbstractC3284h.m5896c(systemService14, "null cannot be cast to non-null type android.os.PowerManager");
                        powerManager2 = (PowerManager) systemService14;
                        if (!powerManager2.isInteractive()) {
                            powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                            Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                        }
                        c0321m0M4133b2 = m4133b();
                        if (c0321m0M4133b2 != null) {
                            C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                            return;
                        }
                        return;
                    }
                    fFloatValue2 = ((Number) obj4).floatValue();
                }
                f = fFloatValue2;
                if (z22) {
                    j8 = ((long) (f * 1000.0f)) + 1000;
                } else {
                    j8 = 4500;
                }
                if (bundle3 != null) {
                    string11 = "Test Notification";
                } else {
                    string11 = "Test Notification";
                }
                str13 = string11;
                AbstractC3284h.m5895b(bundle3);
                strM4132a2 = m4132a(bundle3);
                if (strM4132a2.length() == 0) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (z24) {
                    strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                }
                str14 = strM4132a2;
                StringBuilder sbM52n10 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                sbM52n10.append(z22);
                sbM52n10.append(" (");
                sbM52n10.append(f);
                sbM52n10.append(" s)");
                Log.d(str21, sbM52n10.toString());
                Object systemService15 = getSystemService("power");
                AbstractC3284h.m5896c(systemService15, "null cannot be cast to non-null type android.os.PowerManager");
                powerManager2 = (PowerManager) systemService15;
                if (!powerManager2.isInteractive()) {
                    powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                    Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                }
                c0321m0M4133b2 = m4133b();
                if (c0321m0M4133b2 != null) {
                    C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                    return;
                }
                return;
            }
            i10 = i9;
            if (z21) {
                z22 = bundle3.getBoolean("custom_timeout_enabled");
            } else {
                z22 = sharedPreferences2.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", false);
            }
            if (bundle3 == null) {
                z23 = false;
            } else {
                z23 = false;
            }
            if (z23) {
                fFloatValue2 = (float) bundle3.getDouble("screen_timeout_seconds");
            } else {
                obj4 = sharedPreferences2.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
                if (obj4 instanceof Number) {
                    if (obj4 instanceof String) {
                    }
                    f = 10.0f;
                    if (z22) {
                        j8 = ((long) (f * 1000.0f)) + 1000;
                    } else {
                        j8 = 4500;
                    }
                    if (bundle3 != null) {
                        string11 = "Test Notification";
                    } else {
                        string11 = "Test Notification";
                    }
                    str13 = string11;
                    AbstractC3284h.m5895b(bundle3);
                    strM4132a2 = m4132a(bundle3);
                    if (strM4132a2.length() == 0) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    if (z24) {
                        strM4132a2 = "Testing Edge Lighting lockscreen glow...";
                    }
                    str14 = strM4132a2;
                    StringBuilder sbM52n11 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
                    sbM52n11.append(z22);
                    sbM52n11.append(" (");
                    sbM52n11.append(f);
                    sbM52n11.append(" s)");
                    Log.d(str21, sbM52n11.toString());
                    Object systemService16 = getSystemService("power");
                    AbstractC3284h.m5896c(systemService16, "null cannot be cast to non-null type android.os.PowerManager");
                    powerManager2 = (PowerManager) systemService16;
                    if (!powerManager2.isInteractive()) {
                        powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                        Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
                    }
                    c0321m0M4133b2 = m4133b();
                    if (c0321m0M4133b2 != null) {
                        C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                        return;
                    }
                    return;
                }
                fFloatValue2 = ((Number) obj4).floatValue();
            }
            f = fFloatValue2;
            if (z22) {
                j8 = ((long) (f * 1000.0f)) + 1000;
            } else {
                j8 = 4500;
            }
            if (bundle3 != null) {
                string11 = "Test Notification";
            } else {
                string11 = "Test Notification";
            }
            str13 = string11;
            AbstractC3284h.m5895b(bundle3);
            strM4132a2 = m4132a(bundle3);
            if (strM4132a2.length() == 0) {
                z24 = true;
            } else {
                z24 = false;
            }
            if (z24) {
                strM4132a2 = "Testing Edge Lighting lockscreen glow...";
            }
            str14 = strM4132a2;
            StringBuilder sbM52n12 = AbstractC0025a.m52n("Test notification received! Triggering edge lighting test. preset=", string9, ", style=", string10, ", customTimeout=");
            sbM52n12.append(z22);
            sbM52n12.append(" (");
            sbM52n12.append(f);
            sbM52n12.append(" s)");
            Log.d(str21, sbM52n12.toString());
            Object systemService17 = getSystemService("power");
            AbstractC3284h.m5896c(systemService17, "null cannot be cast to non-null type android.os.PowerManager");
            powerManager2 = (PowerManager) systemService17;
            if (!powerManager2.isInteractive()) {
                powerManager2.newWakeLock(268435466, "DroidLab:TestNotifWakeLock").acquire(j8);
                Log.d(str21, "Woke screen for test notification (wakeLock=" + j8 + "ms)");
            }
            c0321m0M4133b2 = m4133b();
            if (c0321m0M4133b2 != null) {
                C0321m0.m692h(c0321m0M4133b2, string9, string10, str4, str13, str14, true, null, Integer.valueOf(i10), fValueOf, Boolean.valueOf(z22), Float.valueOf(f), 64);
                return;
            }
            return;
        }
        if (bundle3 != null) {
            str9 = "";
        } else {
            str9 = "";
        }
        AbstractC3284h.m5895b(bundle3);
        strM4132a = m4132a(bundle3);
        gestureDetectionService = GestureDetectionService.f6738R0;
        if (gestureDetectionService != null) {
            AbstractC3284h.m5895b(str4);
            gestureDetectionService.m4115v(str4, str9, strM4132a);
        }
        sharedPreferences = getSharedPreferences("FlutterSharedPreferences", 0);
        if (sharedPreferences.getBoolean("flutter.droidlab_is_premium", false)) {
            str10 = "droidlab_prefs";
            z6 = true;
        } else {
            str10 = "droidlab_prefs";
            z6 = true;
        }
        SharedPreferences sharedPreferences7 = getSharedPreferences(str10, 0);
        z7 = sharedPreferences7.getBoolean("is_trial_expired", false);
        j4 = sharedPreferences7.getLong("trial_start_time", 0L);
        j5 = 0;
        j6 = getPackageManager().getPackageInfo(getPackageName(), 0).firstInstallTime;
        if (j4 <= j5) {
            j4 = j6;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (z7) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (z6) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z6) {
            z10 = true;
        } else {
            z10 = true;
        }
        AbstractC3284h.m5895b(str4);
        if (sharedPreferences.getBoolean("flutter.feature_flash_notifications", false)) {
            z12 = z10;
            str5 = "Notification from ";
            str12 = "null cannot be cast to non-null type android.os.PowerManager";
            str7 = "power";
            str11 = "preset";
        } else {
            z11 = sharedPreferences.getBoolean("flutter.feature_config_flash_notifications_face_down_only", false);
            z12 = z10;
            i4 = 1;
            while (true) {
                str11 = str8;
                str12 = str6;
                if (i4 >= 5) {
                    z13 = false;
                    string3 = null;
                    break;
                }
                if (i4 > 1) {
                    if (m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i4 + "_packages").contains(str4)) {
                        string3 = sharedPreferences.getString("flutter.flash_notification_profile_" + i4 + "_effect", "blink");
                        if (string3 == null) {
                            string3 = "blink";
                        }
                        Log.d(str21, str5 + str4 + " matched Flash Notification Profile " + i4 + " (" + string3 + ")");
                        z13 = true;
                        break;
                    }
                } else {
                    if (m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i4 + "_packages").contains(str4)) {
                        string3 = sharedPreferences.getString("flutter.flash_notification_profile_" + i4 + "_effect", "blink");
                        if (string3 == null) {
                            string3 = "blink";
                        }
                        Log.d(str21, str5 + str4 + " matched Flash Notification Profile " + i4 + " (" + string3 + ")");
                        z13 = true;
                        break;
                    }
                }
                i4++;
                str8 = str11;
                str6 = str12;
                str7 = str7;
                str5 = str5;
            }
            if (z13) {
                size = 0;
                while (i5 < 5) {
                    size += m4134c(sharedPreferences, "flutter.flash_notification_profile_" + i5 + "_packages").size();
                }
                if (size == 0) {
                    string4 = sharedPreferences.getString("flutter.flash_notification_profile_1_effect", "blink");
                    if (string4 == null) {
                        string3 = "blink";
                    } else {
                        string3 = string4;
                    }
                    Log.d(str21, "No apps configured across flash profiles. Using Profile 1 defaults for ".concat(str4));
                    C0601l0 c0601l4 = C0377z0.f1888a;
                    C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
                } else {
                    AbstractC0025a.m55q("Package ", str4, " is not registered in any active flash notification profile. Skipping flash.", str21);
                }
            } else {
                C0601l0 c0601l5 = C0377z0.f1888a;
                C0377z0.m888b(this, string3 != null ? string3 : "blink", z11);
            }
        }
        if (sharedPreferences.getBoolean("flutter.feature_edge_lighting", false)) {
            return;
        }
        SharedPreferences sharedPreferences8 = getSharedPreferences(str10, 0);
        if (sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_show_on_unlocked", false)) {
            z14 = true;
        } else {
            z14 = true;
        }
        Object systemService18 = getSystemService(str7);
        AbstractC3284h.m5896c(systemService18, str12);
        powerManager = (PowerManager) systemService18;
        zIsInteractive = powerManager.isInteractive();
        Object systemService19 = getSystemService(str2);
        AbstractC3284h.m5896c(systemService19, str3);
        boolean zIsKeyguardLocked3 = ((KeyguardManager) systemService19).isKeyguardLocked();
        if (!zIsInteractive) {
        }
        if (zIsInteractive) {
            z15 = sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_custom_timeout_enabled", false));
            obj3 = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
            if (obj3 == null) {
                obj3 = sharedPreferences.getAll().get("flutter.edge_lighting_profile_1_screen_timeout_seconds");
            }
            if (obj3 instanceof Number) {
                fFloatValue = ((Number) obj3).floatValue();
            } else if (obj3 instanceof String) {
                fFloatValue = 10.0f;
            } else {
                fFloatValue = 10.0f;
            }
            if (z15) {
                j7 = ((long) (fFloatValue * 1000.0f)) + 1000;
            } else {
                j7 = 3500;
            }
            powerManager.newWakeLock(268435466, "DroidLab:NotificationWakeLock").acquire(j7);
            Log.d(str21, "Woke up screen for notification edge lighting");
        } else {
            z15 = sharedPreferences.getBoolean("flutter.feature_config_edge_lighting_custom_timeout_enabled", sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_custom_timeout_enabled", false));
            obj3 = sharedPreferences.getAll().get("flutter.feature_config_edge_lighting_screen_timeout_seconds");
            if (obj3 == null) {
                obj3 = sharedPreferences.getAll().get("flutter.edge_lighting_profile_1_screen_timeout_seconds");
            }
            if (obj3 instanceof Number) {
                fFloatValue = ((Number) obj3).floatValue();
            } else if (obj3 instanceof String) {
                fFloatValue = 10.0f;
            } else {
                fFloatValue = 10.0f;
            }
            if (z15) {
                j7 = ((long) (fFloatValue * 1000.0f)) + 1000;
            } else {
                j7 = 3500;
            }
            powerManager.newWakeLock(268435466, "DroidLab:NotificationWakeLock").acquire(j7);
            Log.d(str21, "Woke up screen for notification edge lighting");
        }
        i6 = 1;
        while (true) {
            if (i6 >= 5) {
                z16 = false;
                string5 = null;
                i7 = 1;
                string6 = null;
                string7 = null;
                z17 = true;
                break;
            }
            if (i6 > 1) {
                if (m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i6 + "_packages").contains(str4)) {
                    String string39 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_color", null);
                    string7 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_style", null);
                    String string310 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_preset", null);
                    z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + i6 + "_show_app_info", true);
                    StringBuilder sb7 = new StringBuilder(str5);
                    sb7.append(str4);
                    sb7.append(" matched Profile ");
                    sb7.append(i6);
                    sb7.append(" (");
                    AbstractC0025a.m57s(sb7, string39, " / ", string7, " / ");
                    sb7.append(string310);
                    sb7.append(")");
                    Log.d(str21, sb7.toString());
                    i7 = i6;
                    string5 = string310;
                    z16 = true;
                    string6 = string39;
                    break;
                }
            } else {
                if (m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i6 + "_packages").contains(str4)) {
                    String string311 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_color", null);
                    string7 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_style", null);
                    String string312 = sharedPreferences.getString("flutter.edge_lighting_profile_" + i6 + "_preset", null);
                    z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_" + i6 + "_show_app_info", true);
                    StringBuilder sb8 = new StringBuilder(str5);
                    sb8.append(str4);
                    sb8.append(" matched Profile ");
                    sb8.append(i6);
                    sb8.append(" (");
                    AbstractC0025a.m57s(sb8, string311, " / ", string7, " / ");
                    sb8.append(string312);
                    sb8.append(")");
                    Log.d(str21, sb8.toString());
                    i7 = i6;
                    string5 = string312;
                    z16 = true;
                    string6 = string311;
                    break;
                }
            }
            i6++;
            str5 = str5;
            zIsInteractive = zIsInteractive;
        }
        if (z16) {
            size2 = 0;
            while (i8 < 5) {
                size2 += m4134c(sharedPreferences, "flutter.edge_lighting_profile_" + i8 + "_packages").size();
            }
            if (size2 != 0) {
                AbstractC0025a.m55q("Package ", str4, " is not registered in any active profile. Skipping.", str21);
                return;
            }
            string6 = sharedPreferences.getString("flutter.edge_lighting_profile_1_color", "Neon Dream");
            string7 = sharedPreferences.getString("flutter.edge_lighting_profile_1_style", "Pulse");
            string5 = sharedPreferences.getString("flutter.edge_lighting_profile_1_preset", null);
            z18 = true;
            z17 = sharedPreferences.getBoolean("flutter.edge_lighting_profile_1_show_app_info", true);
            Log.d(str21, "No apps configured across profiles. Using Profile 1 defaults for ".concat(str4));
        } else {
            z18 = true;
        }
        c0321m0M4133b = m4133b();
        if (c0321m0M4133b != null) {
            if (string5 != null) {
                string6 = string5;
            }
            if (string5 != null) {
                string7 = str11;
            }
            if (zIsInteractive) {
                z18 = false;
            }
            C0321m0.m692h(c0321m0M4133b, string6, string7, str4, str9, strM4132a, z18, Boolean.valueOf(z17), Integer.valueOf(i7), null, null, null, 1792);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null) {
            C0231S2 c0231s2M4366t = C0231S2.f852q.m4366t(this);
            String key = statusBarNotification.getKey();
            AbstractC3284h.m5897d(key, "getKey(...)");
            c0231s2M4366t.m569j(key);
            C0983c c0983c = C0493S.f2306a;
            AbstractC0624y.m1215r(C0493S.f2306a, null, new C0491P(getApplicationContext(), null), 3);
        }
    }
}
