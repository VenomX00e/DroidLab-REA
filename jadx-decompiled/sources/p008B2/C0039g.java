package p008B2;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.internal.play_billing.C1957m;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.R;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.C2261c;
import io.flutter.plugin.editing.C2264f;
import io.flutter.plugin.editing.C2268j;
import io.flutter.view.EnumC2291f;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.C0020c;
import p010C.C0051g;
import p011C0.C0072s;
import p011C0.C0073t;
import p013C2.C0099Z;
import p013C2.C0101a0;
import p013C2.C0128o;
import p013C2.RunnableC0108e;
import p018D2.C0321m0;
import p018D2.C0357u0;
import p023E2.C0417j;
import p024E3.AbstractC0444n;
import p033G2.C0641j;
import p035H.AbstractC0707b;
import p035H.InterfaceC0706a1;
import p041I1.C0843k;
import p043I3.C0888p;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p044J.C0902d;
import p045J0.C0918n;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p052K2.C0980f;
import p055L1.C1026l;
import p055L1.C1027m;
import p064N2.ThreadFactoryC1109a;
import p069O2.C1176m;
import p069O2.C1182s;
import p069O2.C1183t;
import p069O2.InterfaceC1184u;
import p069O2.InterfaceC1185v;
import p071P.AbstractC1197g;
import p071P.C1196f;
import p072P0.AbstractC1198A;
import p072P0.AbstractC1202E;
import p072P0.AbstractC1211g;
import p072P0.AbstractC1212h;
import p072P0.AbstractC1224t;
import p072P0.AbstractC1225u;
import p072P0.AbstractC1226v;
import p072P0.AbstractC1227w;
import p072P0.AbstractC1228x;
import p072P0.AbstractC1229y;
import p072P0.AbstractC1230z;
import p072P0.C1203F;
import p072P0.C1209e;
import p072P0.C1213i;
import p072P0.C1215k;
import p074P2.C1235d;
import p074P2.C1240i;
import p075Q.C1255l;
import p077Q1.C1264a;
import p077Q1.C1265b;
import p077Q1.EnumC1266c;
import p078Q2.C1268b;
import p078Q2.C1273g;
import p087T.AbstractC1363k;
import p089T1.C1385i;
import p089T1.C1389m;
import p089T1.C1393q;
import p090T2.C1397d;
import p092U0.AbstractC1405b;
import p095V1.InterfaceC1421b;
import p099W1.C1436a;
import p105Y1.C1483b;
import p105Y1.C1485d;
import p105Y1.InterfaceC1484c;
import p106Y2.C1487b;
import p106Y2.C1496k;
import p109Z1.C1511a;
import p109Z1.C1513c;
import p109Z1.C1520j;
import p109Z1.C1521k;
import p110Z2.C1522a;
import p110Z2.C1529h;
import p110Z2.C1530i;
import p110Z2.C1538q;
import p110Z2.InterfaceC1526e;
import p110Z2.InterfaceC1528g;
import p110Z2.InterfaceC1536o;
import p112a0.AbstractC1562f;
import p112a0.C1572p;
import p112a0.InterfaceC1571o;
import p112a0.InterfaceC1579w;
import p114a2.InterfaceC1636d;
import p117b.C1796j;
import p123c0.C1848b;
import p127d0.C2003b;
import p127d0.C2006e;
import p127d0.C2008g;
import p127d0.C2010i;
import p127d0.InterfaceC2005d;
import p130e.C2023f;
import p131e0.AbstractC2024a;
import p131e0.C2025b;
import p137f3.AbstractC2096K;
import p137f3.C2095J;
import p137f3.C2099N;
import p137f3.C2104e;
import p137f3.C2106g;
import p137f3.EnumC2097L;
import p137f3.InterfaceC2105f;
import p146h2.C2148g;
import p147h3.InterfaceC2156a;
import p152i3.C2246m;
import p154j0.C2311b;
import p154j0.C2312c;
import p154j0.C2315f;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2349l;
import p158k0.C2386e;
import p158k0.C2387f;
import p159k1.C2412i;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p176o.AbstractC2588G;
import p176o.AbstractC2603l;
import p176o.C2597f;
import p176o.C2604m;
import p176o.C2612u;
import p176o.C2616y;
import p177o0.InterfaceC2644j;
import p179o3.AbstractC2666c;
import p180p.AbstractC2673a;
import p186q0.AbstractC2739D;
import p191r0.C2974r;
import p216w3.AbstractC3284h;
import p225y2.C3451b;
import p225y2.InterfaceC3453d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: B2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0039g implements InterfaceC1421b, InterfaceC1526e, InterfaceC1579w, InterfaceC2105f, InterfaceC0879g {

    /* JADX INFO: renamed from: m */
    public static C0039g f95m = null;

    /* JADX INFO: renamed from: n */
    public static boolean f96n = true;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f97i;

    /* JADX INFO: renamed from: j */
    public Object f98j;

    /* JADX INFO: renamed from: k */
    public Object f99k;

    /* JADX INFO: renamed from: l */
    public Object f100l;

    public /* synthetic */ C0039g(int i4, boolean z4) {
        this.f97i = i4;
    }

    /* JADX INFO: renamed from: H */
    public static C0039g m82H() {
        if (f95m == null) {
            C2148g c2148g = new C2148g(23);
            ThreadFactoryC1109a threadFactoryC1109a = new ThreadFactoryC1109a();
            threadFactoryC1109a.f4114a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(threadFactoryC1109a);
            FlutterJNI flutterJNI = new FlutterJNI();
            C1397d c1397d = new C1397d();
            c1397d.f4997a = false;
            c1397d.f5001e = flutterJNI;
            c1397d.f5002f = executorServiceNewCachedThreadPool;
            C0039g c0039g = new C0039g(8, false);
            c0039g.f98j = c1397d;
            c0039g.f99k = c2148g;
            c0039g.f100l = executorServiceNewCachedThreadPool;
            f95m = c0039g;
        }
        return f95m;
    }

    /* JADX INFO: renamed from: A */
    public void m83A(int i4, EnumC2291f enumC2291f) {
        ((FlutterJNI) this.f99k).dispatchSemanticsAction(i4, enumC2291f);
    }

    /* JADX INFO: renamed from: B */
    public void m84B(int i4, EnumC2291f enumC2291f, Serializable serializable) {
        ((FlutterJNI) this.f99k).dispatchSemanticsAction(i4, enumC2291f, serializable);
    }

    /* JADX INFO: renamed from: C */
    public void m85C(Canvas canvas, float f, float f4, float f5, float f6, Paint paint) {
        double radians = Math.toRadians(f6);
        float fCos = (((float) Math.cos(radians)) * f5) + f;
        float fSin = (((float) Math.sin(radians)) * f5) + f4;
        float f7 = -((float) Math.sin(radians));
        float fCos2 = (float) Math.cos(radians);
        float f8 = f5 * 0.42f;
        Path path = (Path) this.f100l;
        path.rewind();
        float f9 = f7 * f8;
        float f10 = fCos - f9;
        float f11 = fCos2 * f8;
        float f12 = f11 * 0.6f;
        float f13 = fSin - f11;
        float f14 = f9 * 0.6f;
        path.moveTo(f10 - f12, f13 + f14);
        path.lineTo(fCos, fSin);
        path.lineTo(f10 + f12, f13 - f14);
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: D */
    public void m86D(C1436a c1436a, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f98j;
        C0037e c0037e = new C0037e(byteArrayOutputStream, map, (HashMap) this.f99k, (InterfaceC3453d) this.f100l);
        InterfaceC3453d interfaceC3453d = (InterfaceC3453d) map.get(C1436a.class);
        if (interfaceC3453d != null) {
            interfaceC3453d.mo11a(c1436a, c0037e);
        } else {
            throw new C3451b("No encoder for " + C1436a.class);
        }
    }

    /* JADX INFO: renamed from: E */
    public InterfaceC1571o m87E() {
        return ((C1848b) this.f100l).f6421i.f6419c;
    }

    /* JADX INFO: renamed from: F */
    public long m88F() {
        return ((C1848b) this.f100l).f6421i.f6420d;
    }

    /* JADX INFO: renamed from: G */
    public boolean m89G(KeyEvent keyEvent) {
        InterfaceC1184u[] interfaceC1184uArr = (InterfaceC1184u[]) this.f98j;
        if (((HashSet) this.f99k).remove(keyEvent)) {
            return false;
        }
        if (interfaceC1184uArr.length <= 0) {
            m93L(keyEvent);
            return true;
        }
        C1183t c1183t = new C1183t();
        c1183t.f4424d = this;
        c1183t.f4422b = ((InterfaceC1184u[]) this.f98j).length;
        c1183t.f4421a = false;
        c1183t.f4423c = keyEvent;
        for (InterfaceC1184u interfaceC1184u : interfaceC1184uArr) {
            C0641j c0641j = new C0641j();
            c0641j.f2672j = c1183t;
            c0641j.f2671i = false;
            interfaceC1184u.mo156c(keyEvent, c0641j);
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    public boolean m90I() {
        if (((InterfaceC0706a1) this.f98j).getValue() != this.f100l) {
            return true;
        }
        C0039g c0039g = (C0039g) this.f99k;
        return c0039g != null && c0039g.m90I();
    }

    /* JADX INFO: renamed from: J */
    public void m91J(C2023f c2023f) throws Exception {
        C1796j c1796j = (C1796j) this.f98j;
        LinkedHashMap linkedHashMap = c1796j.f6270b;
        ArrayList arrayList = c1796j.f6272d;
        String str = (String) this.f99k;
        Object obj = linkedHashMap.get(str);
        C1485d c1485d = (C1485d) this.f100l;
        if (obj == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + c1485d + " and input " + c2023f + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj).intValue();
        arrayList.add(str);
        try {
            c1796j.m3675b(iIntValue, c1485d, c2023f);
        } catch (Exception e2) {
            arrayList.remove(str);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: K */
    public AbstractC2024a m92K(C2974r c2974r) {
        C2025b c2025b = (C2025b) this.f100l;
        if (c2025b != null) {
            return c2025b;
        }
        C2025b c2025b2 = new C2025b(c2974r.getContext());
        c2025b2.setClipChildren(false);
        c2025b2.setClipToPadding(false);
        c2025b2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        c2974r.addView(c2025b2, -1);
        this.f100l = c2025b2;
        return c2025b2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX INFO: renamed from: L */
    public void m93L(KeyEvent keyEvent) {
        C2261c c2261c;
        int selectionStart;
        int selectionEnd;
        int unicodeChar;
        int iMin;
        int iMax;
        HashSet hashSet = (HashSet) this.f99k;
        InterfaceC1185v interfaceC1185v = (InterfaceC1185v) this.f100l;
        if (interfaceC1185v != null) {
            C1176m c1176m = (C1176m) interfaceC1185v;
            C2268j c2268j = c1176m.f4396s;
            boolean zM4416e = false;
            if (c2268j.f7784b.isAcceptingText() && (c2261c = c2268j.f7792j) != null) {
                C2264f c2264f = c2261c.f7746d;
                if (keyEvent.getAction() == 0) {
                    if (keyEvent.getKeyCode() == 21) {
                        zM4416e = c2261c.m4415d(true, keyEvent.isShiftPressed());
                    } else if (keyEvent.getKeyCode() == 22) {
                        zM4416e = c2261c.m4415d(false, keyEvent.isShiftPressed());
                    } else if (keyEvent.getKeyCode() == 19) {
                        zM4416e = c2261c.m4416e(true, keyEvent.isShiftPressed());
                    } else if (keyEvent.getKeyCode() == 20) {
                        zM4416e = c2261c.m4416e(false, keyEvent.isShiftPressed());
                    } else if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                        EditorInfo editorInfo = c2261c.f7747e;
                        if ((editorInfo.inputType & 131072) == 0) {
                            c2261c.performEditorAction(editorInfo.imeOptions & 255);
                        } else {
                            selectionStart = Selection.getSelectionStart(c2264f);
                            selectionEnd = Selection.getSelectionEnd(c2264f);
                            unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                iMin = Math.min(selectionStart, selectionEnd);
                                iMax = Math.max(selectionStart, selectionEnd);
                                c2261c.beginBatchEdit();
                                if (iMin != iMax) {
                                    c2264f.delete(iMin, iMax);
                                }
                                c2264f.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                int i4 = iMin + 1;
                                c2261c.setSelection(i4, i4);
                                c2261c.endBatchEdit();
                            }
                        }
                        zM4416e = true;
                    } else {
                        selectionStart = Selection.getSelectionStart(c2264f);
                        selectionEnd = Selection.getSelectionEnd(c2264f);
                        unicodeChar = keyEvent.getUnicodeChar();
                        if (selectionStart >= 0) {
                            iMin = Math.min(selectionStart, selectionEnd);
                            iMax = Math.max(selectionStart, selectionEnd);
                            c2261c.beginBatchEdit();
                            if (iMin != iMax) {
                                c2264f.delete(iMin, iMax);
                            }
                            c2264f.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                            int i5 = iMin + 1;
                            c2261c.setSelection(i5, i5);
                            c2261c.endBatchEdit();
                            zM4416e = true;
                        }
                    }
                }
            }
            if (zM4416e) {
                return;
            }
            hashSet.add(keyEvent);
            c1176m.getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public void m94M(Activity activity, C0843k c0843k) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f100l;
        AbstractC3284h.m5898e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f99k;
        reentrantLock.lock();
        try {
            if (c0843k.equals((C0843k) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (C1026l c1026l : ((C1027m) ((C0020c) this.f98j).f43j).f3864b) {
                if (c1026l.f3858a.equals(activity)) {
                    c1026l.f3860c = c0843k;
                    c1026l.f3859b.accept(c0843k);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: N */
    public void m95N(C1264a c1264a) {
        C1240i c1240i = new C1240i(1);
        C1393q c1393q = (C1393q) this.f100l;
        C1385i c1385i = (C1385i) this.f98j;
        C1265b c1265b = (C1265b) this.f99k;
        InterfaceC1484c interfaceC1484c = c1393q.f4984c;
        C0039g c0039gM2454a = C1385i.m2454a();
        c0039gM2454a.m97P(c1385i.f4965a);
        c0039gM2454a.f100l = EnumC1266c.f4598i;
        c0039gM2454a.f99k = c1385i.f4966b;
        C1385i c1385iM122v = c0039gM2454a.m122v();
        C1235d c1235d = new C1235d();
        c1235d.f4539f = new HashMap();
        c1235d.f4537d = Long.valueOf(c1393q.f4982a.m2648h());
        c1235d.f4538e = Long.valueOf(c1393q.f4983b.m2648h());
        c1235d.f4534a = "PLAY_BILLING_LIBRARY";
        c1235d.f4536c = new C1389m(c1265b, c1264a.f4596a.m3986a());
        c1235d.f4535b = null;
        C1483b c1483b = (C1483b) interfaceC1484c;
        c1483b.f5167b.execute(new RunnableC0108e(c1483b, c1385iM122v, c1240i, c1235d.m2238c()));
    }

    /* JADX INFO: renamed from: O */
    public void m96O(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0707b.f2922a) {
            this.f100l = obj;
            return;
        }
        synchronized (this.f99k) {
            C1196f c1196f = (C1196f) ((AtomicReference) this.f98j).get();
            int iM2140a = c1196f.m2140a(id);
            if (iM2140a < 0) {
                ((AtomicReference) this.f98j).set(c1196f.m2141b(id, obj));
            } else {
                c1196f.f4452c[iM2140a] = obj;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public void m97P(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f98j = str;
    }

    /* JADX INFO: renamed from: Q */
    public void m98Q(InterfaceC1571o interfaceC1571o) {
        ((C1848b) this.f100l).f6421i.f6419c = interfaceC1571o;
    }

    /* JADX INFO: renamed from: R */
    public void m99R(InterfaceC0906b interfaceC0906b) {
        ((C1848b) this.f100l).f6421i.f6417a = interfaceC0906b;
    }

    /* JADX INFO: renamed from: S */
    public void m100S(EnumC0914j enumC0914j) {
        ((C1848b) this.f100l).f6421i.f6418b = enumC0914j;
    }

    /* JADX INFO: renamed from: T */
    public void m101T(long j4) {
        ((C1848b) this.f100l).f6421i.f6420d = j4;
    }

    /* JADX INFO: renamed from: U */
    public void m102U() {
        LinkedHashMap linkedHashMap = ((C1255l) this.f98j).f4593c;
        String str = (String) this.f99k;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((C0051g) this.f100l);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, list);
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: a */
    public Boolean mo103a(String str, C2106g c2106g) {
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (sharedPreferencesM123w.contains(str)) {
            return Boolean.valueOf(sharedPreferencesM123w.getBoolean(str, true));
        }
        return null;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: b */
    public void mo104b(String str, String str2, C2106g c2106g) {
        m123w(c2106g).edit().putString(str, str2).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: c */
    public String mo105c(String str, C2106g c2106g) {
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (sharedPreferencesM123w.contains(str)) {
            return sharedPreferencesM123w.getString(str, "");
        }
        return null;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: d */
    public void mo106d(String str, double d3, C2106g c2106g) {
        m123w(c2106g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d3).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: e */
    public Long mo107e(String str, C2106g c2106g) {
        long j4;
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (!sharedPreferencesM123w.contains(str)) {
            return null;
        }
        try {
            j4 = sharedPreferencesM123w.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j4 = sharedPreferencesM123w.getInt(str, 0);
        }
        return Long.valueOf(j4);
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: f */
    public C2099N mo108f(String str, C2106g c2106g) {
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (!sharedPreferencesM123w.contains(str)) {
            return null;
        }
        String string = sharedPreferencesM123w.getString(str, "");
        AbstractC3284h.m5895b(string);
        if (AbstractC0444n.m1036d0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false)) {
            return new C2099N(string, EnumC2097L.f7274l);
        }
        return AbstractC0444n.m1036d0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) ? new C2099N(null, EnumC2097L.f7273k) : new C2099N(null, EnumC2097L.f7275m);
    }

    @Override // p112a0.InterfaceC1579w
    /* JADX INFO: renamed from: g */
    public void mo109g(C2003b c2003b) {
        synchronized (this.f99k) {
            if (!c2003b.f6929q) {
                c2003b.f6929q = true;
                c2003b.m4176b();
            }
        }
    }

    @Override // p147h3.InterfaceC2156a
    public Object get() {
        switch (this.f97i) {
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                long id = Thread.currentThread().getId();
                if (id == AbstractC0707b.f2922a) {
                    return this.f100l;
                }
                C1196f c1196f = (C1196f) ((AtomicReference) this.f98j).get();
                int iM2140a = c1196f.m2140a(id);
                if (iM2140a >= 0) {
                    return c1196f.f4452c[iM2140a];
                }
                return null;
            case 16:
                return new C1393q(new C1485d(14), new C1485d(13), (InterfaceC1484c) ((C0321m0) this.f98j).get(), (C1520j) ((C0357u0) this.f99k).get(), (C1521k) ((C0417j) this.f100l).get());
            default:
                return new C1513c((Context) ((InterfaceC2156a) this.f98j).get(), (InterfaceC1636d) ((InterfaceC2156a) this.f99k).get(), (C1511a) ((C1485d) this.f100l).get());
        }
    }

    @Override // p110Z2.InterfaceC1526e
    /* JADX INFO: renamed from: h */
    public void mo110h(ByteBuffer byteBuffer, C1273g c1273g) throws Throwable {
        AtomicReference atomicReference = (AtomicReference) this.f99k;
        C0099Z c0099z = (C0099Z) this.f98j;
        C1530i c1530i = (C1530i) this.f100l;
        String str = c1530i.f5320b;
        InterfaceC1536o interfaceC1536o = c1530i.f5321c;
        String str2 = (String) interfaceC1536o.mo2779d(byteBuffer).f5312j;
        if (!str2.equals("listen")) {
            if (!str2.equals("cancel")) {
                c1273g.mo2127a(null);
                return;
            }
            if (((C1529h) atomicReference.getAndSet(null)) == null) {
                c1273g.mo2127a(interfaceC1536o.mo2778c("error", "No active stream to cancel", null));
                return;
            }
            try {
                c0099z.m181a();
                c1273g.mo2127a(interfaceC1536o.mo2776a(null));
                return;
            } catch (RuntimeException e2) {
                Log.e("EventChannel#" + str, "Failed to close event stream", e2);
                c1273g.mo2127a(interfaceC1536o.mo2778c("error", e2.getMessage(), null));
                return;
            }
        }
        C1529h c1529h = new C1529h(this);
        if (((C1529h) atomicReference.getAndSet(c1529h)) != null) {
            try {
                c0099z.m181a();
            } catch (RuntimeException e4) {
                Log.e("EventChannel#" + str, "Failed to close existing event stream", e4);
            }
        }
        try {
            switch (c0099z.f286a) {
                case 0:
                    MainActivity mainActivity = c0099z.f287b;
                    mainActivity.f6855t = c1529h;
                    GestureDetectionService.f6736P0 = new C0128o(1, mainActivity);
                    break;
                default:
                    MainActivity mainActivity2 = c0099z.f287b;
                    mainActivity2.f6856u = c1529h;
                    GestureDetectionService.f6737Q0 = new C0101a0(mainActivity2);
                    break;
            }
            c1273g.mo2127a(interfaceC1536o.mo2776a(null));
        } catch (RuntimeException e5) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str, "Failed to open event stream", e5);
            c1273g.mo2127a(interfaceC1536o.mo2778c("error", e5.getMessage(), null));
        }
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: i */
    public void mo111i(String str, long j4, C2106g c2106g) {
        m123w(c2106g).edit().putLong(str, j4).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: k */
    public void mo112k(List list, C2106g c2106g) {
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        SharedPreferences.Editor editorEdit = sharedPreferencesM123w.edit();
        AbstractC3284h.m5897d(editorEdit, "edit(...)");
        Map<String, ?> all = sharedPreferencesM123w.getAll();
        AbstractC3284h.m5897d(all, "getAll(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (AbstractC2096K.m4313b(str, all.get(str), list != null ? AbstractC2349l.m4562h0(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        AbstractC3284h.m5897d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC3284h.m5897d(next, "next(...)");
            editorEdit.remove((String) next);
        }
        editorEdit.apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: l */
    public List mo113l(List list, C2106g c2106g) {
        Map<String, ?> all = m123w(c2106g).getAll();
        AbstractC3284h.m5897d(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            AbstractC3284h.m5897d(key, "<get-key>(...)");
            if (AbstractC2096K.m4313b(key, entry.getValue(), list != null ? AbstractC2349l.m4562h0(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC2349l.m4560f0(linkedHashMap.keySet());
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: m */
    public void mo114m(String str, boolean z4, C2106g c2106g) {
        m123w(c2106g).edit().putBoolean(str, z4).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: n */
    public Double mo115n(String str, C2106g c2106g) {
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (!sharedPreferencesM123w.contains(str)) {
            return null;
        }
        Object objM4314c = AbstractC2096K.m4314c(sharedPreferencesM123w.getString(str, ""), (C1485d) this.f100l);
        AbstractC3284h.m5896c(objM4314c, "null cannot be cast to non-null type kotlin.Double");
        return (Double) objM4314c;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: o */
    public void mo116o(String str, String str2, C2106g c2106g) {
        m123w(c2106g).edit().putString(str, str2).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: p */
    public Map mo117p(List list, C2106g c2106g) {
        Object value;
        Map<String, ?> all = m123w(c2106g).getAll();
        AbstractC3284h.m5897d(all, "getAll(...)");
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (AbstractC2096K.m4313b(entry.getKey(), entry.getValue(), list != null ? AbstractC2349l.m4562h0(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object objM4314c = AbstractC2096K.m4314c(value, (C1485d) this.f100l);
                AbstractC3284h.m5896c(objM4314c, "null cannot be cast to non-null type kotlin.Any");
                map.put(key, objM4314c);
            }
        }
        return map;
    }

    @Override // p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        Object objMo27q = ((InterfaceC0879g) this.f98j).mo27q(new C0888p(interfaceC0880h, (C2521d) this.f99k, (C2095J) this.f100l), interfaceC2542c);
        return objMo27q == EnumC2577a.f8847i ? objMo27q : C2246m.f7694a;
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: r */
    public void mo118r(String str, List list, C2106g c2106g) {
        m123w(c2106g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((C1485d) this.f100l).m2647g(list))).apply();
    }

    @Override // p137f3.InterfaceC2105f
    /* JADX INFO: renamed from: s */
    public ArrayList mo119s(String str, C2106g c2106g) {
        List list;
        SharedPreferences sharedPreferencesM123w = m123w(c2106g);
        if (!sharedPreferencesM123w.contains(str)) {
            return null;
        }
        String string = sharedPreferencesM123w.getString(str, "");
        AbstractC3284h.m5895b(string);
        if (!AbstractC0444n.m1036d0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) || AbstractC0444n.m1036d0(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) || (list = (List) AbstractC2096K.m4314c(sharedPreferencesM123w.getString(str, ""), (C1485d) this.f100l)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p112a0.InterfaceC1579w
    /* JADX INFO: renamed from: t */
    public C2003b mo120t() {
        InterfaceC2005d c2010i;
        C2003b c2003b;
        synchronized (this.f99k) {
            try {
                C2974r c2974r = (C2974r) this.f98j;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                    AbstractC1562f.m2949a(c2974r);
                }
                if (i4 >= 29) {
                    c2010i = new C2008g();
                } else if (f96n) {
                    try {
                        c2010i = new C2006e((C2974r) this.f98j, new C1572p(), new C1848b());
                    } catch (Throwable unused) {
                        f96n = false;
                        c2010i = new C2010i(m92K((C2974r) this.f98j));
                    }
                } else {
                    c2010i = new C2010i(m92K((C2974r) this.f98j));
                }
                c2003b = new C2003b(c2010i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2003b;
    }

    public String toString() {
        switch (this.f97i) {
            case 23:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f98j);
                sb.append('{');
                C1957m c1957m = ((C1957m) this.f99k).f6676b;
                String str = "";
                while (c1957m != null) {
                    Object obj = c1957m.f6675a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    c1957m = c1957m.f6676b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX INFO: renamed from: u */
    public void m121u(long j4, List list, boolean z4) {
        boolean z5;
        boolean z6;
        long j5;
        C2386e c2386e;
        Object objM5055b;
        C2616y c2616y;
        Object obj;
        C2387f c2387f = (C2387f) this.f99k;
        C2612u c2612u = (C2612u) this.f100l;
        int i4 = 0;
        c2612u.f8953e = 0;
        long[] jArr = c2612u.f8949a;
        char c2 = 7;
        if (jArr != AbstractC2588G.f8884a) {
            AbstractC2348k.m4538t0(jArr);
            long[] jArr2 = c2612u.f8949a;
            int i5 = c2612u.f8952d;
            int i6 = i5 >> 3;
            long j6 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j6)) | j6;
        }
        AbstractC2348k.m4537s0(c2612u.f8951c, 0, c2612u.f8952d);
        c2612u.f8954f = AbstractC2588G.m4998c(c2612u.f8952d) - c2612u.f8953e;
        int size = list.size();
        boolean z7 = true;
        C2387f c2387f2 = c2387f;
        int i7 = 0;
        boolean z8 = true;
        while (i7 < size) {
            AbstractC1363k abstractC1363k = (AbstractC1363k) list.get(i7);
            if (z8) {
                C0902d c0902d = c2387f2.f8297a;
                int i8 = c0902d.f3519k;
                if (i8 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = c0902d.f3517i;
                int i9 = i4;
                while (true) {
                    obj = objArr[i9];
                    if (AbstractC3284h.m5894a(((C2386e) obj).f8289b, abstractC1363k)) {
                        break;
                    }
                    int i10 = i9 + 1;
                    if (i10 >= i8) {
                        obj = null;
                        break;
                    }
                    i9 = i10;
                }
                c2386e = (C2386e) obj;
                if (c2386e != null) {
                    c2386e.f8295h = true;
                    c2386e.f8290c.m2015a(j4);
                    Object objM5055b2 = c2612u.m5055b(j4);
                    C2616y c2616y2 = objM5055b2;
                    if (objM5055b2 == null) {
                        C2616y c2616y3 = new C2616y();
                        c2612u.m5057d(j4, c2616y3);
                        c2616y2 = c2616y3;
                    }
                    c2616y2.m5071a(c2386e);
                } else {
                    z8 = false;
                    c2386e = new C2386e(abstractC1363k);
                    c2386e.f8290c.m2015a(j4);
                    objM5055b = c2612u.m5055b(j4);
                    c2616y = objM5055b;
                    if (objM5055b == null) {
                        C2616y c2616y4 = new C2616y();
                        c2612u.m5057d(j4, c2616y4);
                        c2616y = c2616y4;
                    }
                    c2616y.m5071a(c2386e);
                    c2387f2.f8297a.m1675c(c2386e);
                }
            } else {
                c2386e = new C2386e(abstractC1363k);
                c2386e.f8290c.m2015a(j4);
                objM5055b = c2612u.m5055b(j4);
                c2616y = objM5055b;
                if (objM5055b == null) {
                    C2616y c2616y5 = new C2616y();
                    c2612u.m5057d(j4, c2616y5);
                    c2616y = c2616y5;
                }
                c2616y.m5071a(c2386e);
                c2387f2.f8297a.m1675c(c2386e);
            }
            c2387f2 = c2386e;
            i7++;
            i4 = 0;
        }
        if (!z4) {
            return;
        }
        long[] jArr3 = c2612u.f8950b;
        Object[] objArr2 = c2612u.f8951c;
        long[] jArr4 = c2612u.f8949a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j7 = jArr4[i11];
            if ((((~j7) << c2) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j7 & 255) < 128) {
                        int i14 = (i11 << 3) + i13;
                        boolean z9 = z7;
                        j5 = j7;
                        long j8 = jArr3[i14];
                        C2616y c2616y6 = (C2616y) objArr2[i14];
                        C0902d c0902d2 = c2387f.f8297a;
                        int i15 = c0902d2.f3519k;
                        if (i15 > 0) {
                            Object[] objArr3 = c0902d2.f3517i;
                            int i16 = 0;
                            while (true) {
                                z6 = z9;
                                ((C2386e) objArr3[i16]).m4705i(j8, c2616y6);
                                int i17 = i16 + 1;
                                if (i17 >= i15) {
                                    break;
                                }
                                i16 = i17;
                                z9 = z6;
                            }
                        } else {
                            z6 = z9;
                        }
                    } else {
                        z6 = z7;
                        j5 = j7;
                    }
                    j7 = j5 >> 8;
                    i13++;
                    z7 = z6;
                }
                z5 = z7;
                if (i12 != 8) {
                    return;
                }
            } else {
                z5 = z7;
            }
            if (i11 == length) {
                return;
            }
            i11++;
            z7 = z5;
            c2 = 7;
        }
    }

    /* JADX INFO: renamed from: v */
    public C1385i m122v() {
        String strConcat = ((String) this.f98j) == null ? " backendName" : "";
        if (((EnumC1266c) this.f100l) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C1385i((String) this.f98j, (byte[]) this.f99k, (EnumC1266c) this.f100l);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    /* JADX INFO: renamed from: w */
    public SharedPreferences m123w(C2106g c2106g) {
        Context context = (Context) this.f99k;
        String str = c2106g.f7291a;
        if (str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            AbstractC3284h.m5895b(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        AbstractC3284h.m5895b(sharedPreferences2);
        return sharedPreferences2;
    }

    /* JADX INFO: renamed from: x */
    public boolean m124x(C1522a c1522a, boolean z4) {
        boolean z5;
        boolean z6;
        C2387f c2387f = (C2387f) this.f99k;
        boolean zMo4700a = c2387f.mo4700a((C2604m) c1522a.f5312j, (InterfaceC2644j) this.f98j, c1522a, z4);
        C0902d c0902d = c2387f.f8297a;
        if (zMo4700a) {
            int i4 = c0902d.f3519k;
            if (i4 > 0) {
                Object[] objArr = c0902d.f3517i;
                int i5 = 0;
                z5 = false;
                do {
                    z5 = ((C2386e) objArr[i5]).m4704h(c1522a, z4) || z5;
                    i5++;
                } while (i5 < i4);
            } else {
                z5 = false;
            }
            int i6 = c0902d.f3519k;
            if (i6 > 0) {
                Object[] objArr2 = c0902d.f3517i;
                int i7 = 0;
                z6 = false;
                do {
                    z6 = ((C2386e) objArr2[i7]).m4703g(c1522a) || z6;
                    i7++;
                } while (i7 < i6);
            } else {
                z6 = false;
            }
            c2387f.mo4701c(c1522a);
            if (z6 || z5) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: y */
    public Object m125y(long j4, long j5, AbstractC2666c abstractC2666c) {
        C2311b c2311b;
        long j6;
        if (abstractC2666c instanceof C2311b) {
            c2311b = (C2311b) abstractC2666c;
            int i4 = c2311b.f8029n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2311b.f8029n = i4 - Integer.MIN_VALUE;
            } else {
                c2311b = new C2311b(this, abstractC2666c);
            }
        } else {
            c2311b = new C2311b(this, abstractC2666c);
        }
        C2311b c2311b2 = c2311b;
        Object objMo1242d = c2311b2.f8027l;
        int i5 = c2311b2.f8029n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objMo1242d);
            C2315f c2315f = (C2315f) this.f98j;
            C2315f c2315f2 = null;
            if (c2315f != null && c2315f.f4914u) {
                c2315f2 = (C2315f) AbstractC2739D.m5287k(c2315f);
            }
            if (c2315f2 != null) {
                c2311b2.f8029n = 1;
                objMo1242d = c2315f2.mo1242d(j4, j5, c2311b2);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objMo1242d == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                j6 = 0;
            }
            return new C0918n(j6);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(objMo1242d);
        j6 = ((C0918n) objMo1242d).f3554a;
        return new C0918n(j6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public Object m126z(long j4, AbstractC2666c abstractC2666c) {
        C2312c c2312c;
        long j5;
        if (abstractC2666c instanceof C2312c) {
            c2312c = (C2312c) abstractC2666c;
            int i4 = c2312c.f8032n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2312c.f8032n = i4 - Integer.MIN_VALUE;
            } else {
                c2312c = new C2312c(this, abstractC2666c);
            }
        } else {
            c2312c = new C2312c(this, abstractC2666c);
        }
        Object objMo4482T = c2312c.f8030l;
        int i5 = c2312c.f8032n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objMo4482T);
            C2315f c2315f = (C2315f) this.f98j;
            C2315f c2315f2 = null;
            if (c2315f != null && c2315f.f4914u) {
                c2315f2 = (C2315f) AbstractC2739D.m5287k(c2315f);
            }
            if (c2315f2 != null) {
                c2312c.f8032n = 1;
                objMo4482T = c2315f2.mo4482T(j4, c2312c);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objMo4482T == enumC2577a) {
                    return enumC2577a;
                }
            } else {
                j5 = 0;
            }
            return new C0918n(j5);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC3457a.m6026U(objMo4482T);
        j5 = ((C0918n) objMo4482T).f3554a;
        return new C0918n(j5);
    }

    public /* synthetic */ C0039g(Object obj, Object obj2, Object obj3, int i4) {
        this.f97i = i4;
        this.f98j = obj;
        this.f99k = obj2;
        this.f100l = obj3;
    }

    public C0039g(String str) {
        this.f97i = 23;
        C1957m c1957m = new C1957m();
        this.f99k = c1957m;
        this.f100l = c1957m;
        this.f98j = str;
    }

    public C0039g(C1385i c1385i, C1265b c1265b, C2148g c2148g, C1393q c1393q) {
        this.f97i = 15;
        this.f98j = c1385i;
        this.f99k = c1265b;
        this.f100l = c1393q;
    }

    public C0039g(InterfaceC2644j interfaceC2644j) {
        this.f97i = 28;
        this.f98j = interfaceC2644j;
        this.f99k = new C2387f(0);
        C2612u c2612u = new C2612u();
        c2612u.f8949a = AbstractC2588G.f8884a;
        c2612u.f8950b = AbstractC2603l.f8914a;
        c2612u.f8951c = AbstractC2673a.f9077c;
        c2612u.m5056c(AbstractC2588G.m5001f(10));
        this.f100l = c2612u;
    }

    public C0039g(C2974r c2974r) {
        this.f97i = 21;
        this.f98j = c2974r;
        this.f99k = new Object();
    }

    public C0039g(int i4) {
        this.f97i = i4;
        switch (i4) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                this.f98j = new RectF();
                this.f99k = new Path();
                this.f100l = new Path();
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                this.f98j = new WeakHashMap();
                this.f99k = new WeakHashMap();
                this.f100l = new WeakHashMap();
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                this.f98j = new AtomicReference(AbstractC1197g.f4453a);
                this.f99k = new Object();
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                int i5 = 0;
                boolean z4 = false;
                this.f98j = new C0980f(i5, z4);
                this.f99k = new C0980f(i5, z4);
                this.f100l = new C0980f(i5, z4);
                break;
            case 19:
                this.f98j = new ConcurrentLinkedQueue();
                break;
            case 27:
                this.f99k = new C0051g(14, this);
                break;
            default:
                this.f100l = new C2148g(13);
                break;
        }
    }

    public C0039g(C1848b c1848b) {
        this.f97i = 22;
        this.f100l = c1848b;
        this.f98j = new C1496k(17, this);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0379  */
    /* JADX WARN: Multi-variable type inference failed */
    public C0039g(C1215k c1215k) {
        Notification.BubbleMetadata bubbleMetadataM2166a;
        Bundle bundle;
        int i4;
        ArrayList arrayList;
        Bundle bundle2;
        int i5;
        this.f97i = 10;
        new ArrayList();
        this.f100l = new Bundle();
        this.f99k = c1215k;
        Context context = c1215k.f4475a;
        ArrayList arrayList2 = c1215k.f4495u;
        ArrayList arrayList3 = c1215k.f4477c;
        ArrayList arrayList4 = c1215k.f4478d;
        Notification.Builder builderM2219a = AbstractC1228x.m2219a(context, c1215k.f4489o);
        this.f98j = builderM2219a;
        Notification notification = c1215k.f4493s;
        Context context2 = null;
        builderM2219a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c1215k.f4479e).setContentText(c1215k.f4480f).setContentInfo(null).setContentIntent(c1215k.f4481g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        AbstractC1226v.m2212b(builderM2219a, null);
        builderM2219a.setSubText(null).setUsesChronometer(false).setPriority(c1215k.f4482h);
        ArrayList arrayList5 = c1215k.f4476b;
        int size = arrayList5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList5.get(i6);
            i6++;
            C1209e c1209e = (C1209e) obj;
            if (c1209e.f4464b == null && (i5 = c1209e.f4467e) != 0) {
                c1209e.f4464b = IconCompat.m3305a(i5, "");
            }
            IconCompat iconCompat = c1209e.f4464b;
            boolean z4 = c1209e.f4465c;
            Bundle bundle3 = c1209e.f4463a;
            Notification.Action.Builder builderM2211a = AbstractC1226v.m2211a(iconCompat != null ? AbstractC1405b.m2500f(iconCompat, context2) : context2, c1209e.f4468f, c1209e.f4469g);
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z4);
            int i7 = Build.VERSION.SDK_INT;
            AbstractC1227w.m2214a(builderM2211a, z4);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i7 >= 28) {
                AbstractC1229y.m2227b(builderM2211a, 0);
            }
            if (i7 >= 29) {
                AbstractC1230z.m2230c(builderM2211a, false);
            }
            if (i7 >= 31) {
                AbstractC1198A.m2145a(builderM2211a, false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", c1209e.f4466d);
            AbstractC1224t.m2196b(builderM2211a, bundle2);
            AbstractC1224t.m2195a((Notification.Builder) this.f98j, AbstractC1224t.m2198d(builderM2211a));
            context2 = null;
        }
        Bundle bundle4 = c1215k.f4487m;
        if (bundle4 != null) {
            ((Bundle) this.f100l).putAll(bundle4);
        }
        int i8 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f98j).setShowWhen(c1215k.f4483i);
        AbstractC1224t.m2203i((Notification.Builder) this.f98j, c1215k.f4485k);
        AbstractC1224t.m2201g((Notification.Builder) this.f98j, null);
        AbstractC1224t.m2204j((Notification.Builder) this.f98j, null);
        AbstractC1224t.m2202h((Notification.Builder) this.f98j, false);
        AbstractC1225u.m2206b((Notification.Builder) this.f98j, c1215k.f4486l);
        AbstractC1225u.m2207c((Notification.Builder) this.f98j, 0);
        AbstractC1225u.m2210f((Notification.Builder) this.f98j, c1215k.f4488n);
        AbstractC1225u.m2208d((Notification.Builder) this.f98j, null);
        AbstractC1225u.m2209e((Notification.Builder) this.f98j, notification.sound, notification.audioAttributes);
        if (i8 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList3.get(i9);
                    i9++;
                    C1203F c1203f = (C1203F) obj2;
                    CharSequence charSequence = c1203f.f4455a;
                    String str = c1203f.f4457c;
                    if (str == null) {
                        if (charSequence != null) {
                            str = "name:" + ((Object) charSequence);
                        } else {
                            str = "";
                        }
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C2597f c2597f = new C2597f(arrayList2.size() + arrayList.size());
                    c2597f.addAll(arrayList);
                    c2597f.addAll(arrayList2);
                    arrayList2 = new ArrayList(c2597f);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                AbstractC1225u.m2205a((Notification.Builder) this.f98j, (String) obj3);
            }
        }
        if (arrayList4.size() > 0) {
            if (c1215k.f4487m == null) {
                c1215k.f4487m = new Bundle();
            }
            Bundle bundle5 = c1215k.f4487m.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i11 = 0;
            while (i11 < arrayList4.size()) {
                String string = Integer.toString(i11);
                C1209e c1209e2 = (C1209e) arrayList4.get(i11);
                Bundle bundle8 = new Bundle();
                if (c1209e2.f4464b == null && (i4 = c1209e2.f4467e) != 0) {
                    c1209e2.f4464b = IconCompat.m3305a(i4, "");
                }
                IconCompat iconCompat2 = c1209e2.f4464b;
                ArrayList arrayList6 = arrayList4;
                Bundle bundle9 = c1209e2.f4463a;
                int i12 = i11;
                bundle8.putInt("icon", iconCompat2 != null ? iconCompat2.m3306b() : 0);
                bundle8.putCharSequence("title", c1209e2.f4468f);
                bundle8.putParcelable("actionIntent", c1209e2.f4469g);
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c1209e2.f4465c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c1209e2.f4466d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i11 = i12 + 1;
                arrayList4 = arrayList6;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (c1215k.f4487m == null) {
                c1215k.f4487m = new Bundle();
            }
            c1215k.f4487m.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f100l).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f98j).setExtras(c1215k.f4487m);
        AbstractC1227w.m2218e((Notification.Builder) this.f98j, null);
        AbstractC1228x.m2220b((Notification.Builder) this.f98j, 0);
        AbstractC1228x.m2223e((Notification.Builder) this.f98j, null);
        AbstractC1228x.m2224f((Notification.Builder) this.f98j, c1215k.f4490p);
        AbstractC1228x.m2225g((Notification.Builder) this.f98j, 0L);
        AbstractC1228x.m2222d((Notification.Builder) this.f98j, 0);
        if (!TextUtils.isEmpty(c1215k.f4489o)) {
            ((Notification.Builder) this.f98j).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i13 >= 28) {
            int size4 = arrayList3.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = arrayList3.get(i14);
                i14++;
                C1203F c1203f2 = (C1203F) obj4;
                Notification.Builder builder = (Notification.Builder) this.f98j;
                c1203f2.getClass();
                AbstractC1229y.m2226a(builder, AbstractC1202E.m2152b(c1203f2));
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            AbstractC1230z.m2228a((Notification.Builder) this.f98j, c1215k.f4491q);
            Notification.Builder builder2 = (Notification.Builder) this.f98j;
            C1213i c1213i = c1215k.f4492r;
            if (c1213i == null) {
                bubbleMetadataM2166a = null;
            } else if (i15 >= 30) {
                bubbleMetadataM2166a = AbstractC1212h.m2167a(c1213i);
            } else if (i15 == 29) {
                bubbleMetadataM2166a = AbstractC1211g.m2166a(c1213i);
            } else {
                bubbleMetadataM2166a = null;
            }
            AbstractC1230z.m2229b(builder2, bubbleMetadataM2166a);
        }
        if (c1215k.f4494t) {
            ((C1215k) this.f99k).getClass();
            ((Notification.Builder) this.f98j).setVibrate(null);
            ((Notification.Builder) this.f98j).setSound(null);
            int i16 = notification.defaults & (-4);
            notification.defaults = i16;
            ((Notification.Builder) this.f98j).setDefaults(i16);
            ((C1215k) this.f99k).getClass();
            if (TextUtils.isEmpty(null)) {
                AbstractC1224t.m2201g((Notification.Builder) this.f98j, "silent");
            }
            AbstractC1228x.m2222d((Notification.Builder) this.f98j, 1);
        }
    }

    public C0039g(C1268b c1268b, FlutterJNI flutterJNI) {
        this.f97i = 18;
        C0020c c0020c = new C0020c(21, this);
        C0417j c0417j = new C0417j(c1268b, "flutter/accessibility", C1538q.f5326a, null);
        this.f98j = c0417j;
        c0417j.m983o(c0020c);
        this.f99k = flutterJNI;
    }

    public C0039g(InterfaceC1185v interfaceC1185v) {
        this.f97i = 9;
        this.f99k = new HashSet();
        this.f100l = interfaceC1185v;
        C1176m c1176m = (C1176m) interfaceC1185v;
        this.f98j = new InterfaceC1184u[]{new C1182s(c1176m.getBinaryMessenger()), new C0072s(new C1487b(c1176m.getBinaryMessenger()))};
        new C0020c(c1176m.getBinaryMessenger()).f43j = this;
    }

    public C0039g(C1530i c1530i, C0099Z c0099z) {
        this.f97i = 20;
        this.f100l = c1530i;
        this.f99k = new AtomicReference(null);
        this.f98j = c0099z;
    }

    public C0039g(C0073t c0073t, C0039g c0039g) {
        this.f97i = 3;
        this.f98j = c0073t;
        this.f99k = c0039g;
        this.f100l = c0073t.f202i;
    }

    public C0039g(InterfaceC1528g interfaceC1528g, Context context, C1485d c1485d) {
        this.f97i = 25;
        AbstractC3284h.m5898e(interfaceC1528g, "messenger");
        AbstractC3284h.m5898e(context, "context");
        this.f98j = interfaceC1528g;
        this.f99k = context;
        this.f100l = c1485d;
        try {
            InterfaceC2105f.f7290g.getClass();
            C2104e.m4320b(interfaceC1528g, this, "shared_preferences");
        } catch (Exception e2) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e2);
        }
    }

    public C0039g(C0020c c0020c) {
        this.f97i = 7;
        this.f98j = c0020c;
        this.f99k = new ReentrantLock();
        this.f100l = new WeakHashMap();
    }
}
