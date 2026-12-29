package io.flutter.plugin.editing;

import android.graphics.Rect;
import android.os.Build;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.platform.C2276h;
import io.flutter.plugin.platform.C2277i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011C0.C0072s;
import p023E2.C0417j;
import p068O1.C1146j;
import p106Y2.C1496k;
import p106Y2.C1501p;
import p106Y2.C1503r;
import p110Z2.C1530i;

/* JADX INFO: renamed from: io.flutter.plugin.editing.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2268j implements InterfaceC2263e {

    /* JADX INFO: renamed from: a */
    public final View f7783a;

    /* JADX INFO: renamed from: b */
    public final InputMethodManager f7784b;

    /* JADX INFO: renamed from: c */
    public final AutofillManager f7785c;

    /* JADX INFO: renamed from: d */
    public final C0072s f7786d;

    /* JADX INFO: renamed from: e */
    public C1146j f7787e = new C1146j(1, 0);

    /* JADX INFO: renamed from: f */
    public C1501p f7788f;

    /* JADX INFO: renamed from: g */
    public SparseArray f7789g;

    /* JADX INFO: renamed from: h */
    public C2264f f7790h;

    /* JADX INFO: renamed from: i */
    public boolean f7791i;

    /* JADX INFO: renamed from: j */
    public C2261c f7792j;

    /* JADX INFO: renamed from: k */
    public final C2277i f7793k;

    /* JADX INFO: renamed from: l */
    public final C2276h f7794l;

    /* JADX INFO: renamed from: m */
    public Rect f7795m;

    /* JADX INFO: renamed from: n */
    public final ImeSyncDeferringInsetsCallback f7796n;

    /* JADX INFO: renamed from: o */
    public C1503r f7797o;

    /* JADX INFO: renamed from: p */
    public boolean f7798p;

    public C2268j(View view, C0072s c0072s, C1496k c1496k, C2277i c2277i, C2276h c2276h) {
        this.f7783a = view;
        this.f7790h = new C2264f(null, view);
        this.f7784b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i4 = Build.VERSION.SDK_INT;
        this.f7785c = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (i4 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f7796n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new C2267i(this));
        }
        this.f7786d = c0072s;
        c0072s.f201k = new C2267i(this);
        ((C1530i) c0072s.f200j).m2770a("TextInputClient.requestExistingInputState", null, null);
        this.f7793k = c2277i;
        c2277i.f7829n = this;
        this.f7794l = c2276h;
        c2276h.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (r7 == r0.f5247e) goto L36;
     */
    @Override // io.flutter.plugin.editing.InterfaceC2263e
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo4412a(boolean z4) {
        if (z4) {
            String string = this.f7790h.toString();
            AutofillManager autofillManager = this.f7785c;
            if (autofillManager != null && this.f7789g != null) {
                autofillManager.notifyValueChanged(this.f7783a, ((String) this.f7788f.f5236j.f2043i).hashCode(), AutofillValue.forText(string));
            }
        }
        C2264f c2264f = this.f7790h;
        c2264f.getClass();
        int selectionStart = Selection.getSelectionStart(c2264f);
        C2264f c2264f2 = this.f7790h;
        c2264f2.getClass();
        int selectionEnd = Selection.getSelectionEnd(c2264f2);
        C2264f c2264f3 = this.f7790h;
        c2264f3.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(c2264f3);
        C2264f c2264f4 = this.f7790h;
        c2264f4.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(c2264f4);
        C2264f c2264f5 = this.f7790h;
        c2264f5.getClass();
        ArrayList arrayList = c2264f5.f7762m;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f7797o != null) {
            if (this.f7790h.toString().equals(this.f7797o.f5243a)) {
                C1503r c1503r = this.f7797o;
                if (selectionStart == c1503r.f5244b) {
                    if (selectionEnd == c1503r.f5245c) {
                        if (composingSpanStart == c1503r.f5246d) {
                        }
                    }
                }
            }
            this.f7790h.toString();
            boolean z5 = this.f7788f.f5231e;
            C0072s c0072s = this.f7786d;
            if (z5) {
                int i4 = this.f7787e.f4271c;
                c0072s.getClass();
                arrayList2.size();
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray();
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    C2266h c2266h = (C2266h) arrayList2.get(i5);
                    c2266h.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", c2266h.f7774a.toString());
                        jSONObject.put("deltaText", c2266h.f7775b.toString());
                        jSONObject.put("deltaStart", c2266h.f7776c);
                        jSONObject.put("deltaEnd", c2266h.f7777d);
                        jSONObject.put("selectionBase", c2266h.f7778e);
                        jSONObject.put("selectionExtent", c2266h.f7779f);
                        jSONObject.put("composingBase", c2266h.f7780g);
                        jSONObject.put("composingExtent", c2266h.f7781h);
                    } catch (JSONException e2) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e2);
                    }
                    jSONArray.put(jSONObject);
                    i5 = i6;
                }
                map.put("deltas", jSONArray);
                ((C1530i) c0072s.f200j).m2770a("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i4), map), null);
                this.f7790h.f7762m.clear();
            } else {
                int i7 = this.f7787e.f4271c;
                String string2 = this.f7790h.toString();
                c0072s.getClass();
                ((C1530i) c0072s.f200j).m2770a("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i7), C0072s.m148k(string2, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f7797o = new C1503r(this.f7790h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f7790h.f7762m.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m4427b() {
        this.f7793k.f7829n = null;
        this.f7794l.getClass();
        this.f7786d.f201k = null;
        m4428c();
        this.f7790h.m4421e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f7796n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4428c() {
        C1501p c1501p;
        C0417j c0417j;
        AutofillManager autofillManager = this.f7785c;
        if (autofillManager == null || (c1501p = this.f7788f) == null || (c0417j = c1501p.f5236j) == null || this.f7789g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f7783a, ((String) c0417j.f2043i).hashCode());
    }
}
