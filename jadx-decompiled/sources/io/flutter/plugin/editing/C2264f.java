package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import p106Y2.C1503r;

/* JADX INFO: renamed from: io.flutter.plugin.editing.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2264f extends SpannableStringBuilder {

    /* JADX INFO: renamed from: i */
    public int f7758i = 0;

    /* JADX INFO: renamed from: j */
    public int f7759j = 0;

    /* JADX INFO: renamed from: k */
    public final ArrayList f7760k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public final ArrayList f7761l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final ArrayList f7762m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public String f7763n;

    /* JADX INFO: renamed from: o */
    public String f7764o;

    /* JADX INFO: renamed from: p */
    public int f7765p;

    /* JADX INFO: renamed from: q */
    public int f7766q;

    /* JADX INFO: renamed from: r */
    public int f7767r;

    /* JADX INFO: renamed from: s */
    public int f7768s;

    /* JADX INFO: renamed from: t */
    public final C2262d f7769t;

    public C2264f(C1503r c1503r, View view) {
        this.f7769t = new C2262d(view, this);
        if (c1503r != null) {
            m4422f(c1503r);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4417a(InterfaceC2263e interfaceC2263e) {
        if (this.f7759j > 0) {
            Log.e("ListenableEditingState", "adding a listener " + interfaceC2263e.toString() + " in a listener callback");
        }
        if (this.f7758i <= 0) {
            this.f7760k.add(interfaceC2263e);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f7761l.add(interfaceC2263e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4418b() {
        this.f7758i++;
        if (this.f7759j > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f7758i != 1 || this.f7760k.isEmpty()) {
            return;
        }
        this.f7764o = toString();
        this.f7765p = Selection.getSelectionStart(this);
        this.f7766q = Selection.getSelectionEnd(this);
        this.f7767r = BaseInputConnection.getComposingSpanStart(this);
        this.f7768s = BaseInputConnection.getComposingSpanEnd(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m4419c() {
        int i4 = this.f7758i;
        if (i4 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f7760k;
        ArrayList arrayList2 = this.f7761l;
        if (i4 == 1) {
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                this.f7759j++;
                ((InterfaceC2263e) obj).mo4412a(true);
                this.f7759j--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                m4420d(!toString().equals(this.f7764o), (this.f7765p == Selection.getSelectionStart(this) && this.f7766q == Selection.getSelectionEnd(this)) ? false : true, (this.f7767r == BaseInputConnection.getComposingSpanStart(this) && this.f7768s == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f7758i--;
    }

    /* JADX INFO: renamed from: d */
    public final void m4420d(boolean z4, boolean z5, boolean z6) {
        if (z4 || z5 || z6) {
            ArrayList arrayList = this.f7760k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.f7759j++;
                ((InterfaceC2263e) obj).mo4412a(z4);
                this.f7759j--;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4421e(InterfaceC2263e interfaceC2263e) {
        if (this.f7759j > 0) {
            Log.e("ListenableEditingState", "removing a listener " + interfaceC2263e.toString() + " in a listener callback");
        }
        this.f7760k.remove(interfaceC2263e);
        if (this.f7758i > 0) {
            this.f7761l.remove(interfaceC2263e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4422f(C1503r c1503r) {
        m4418b();
        replace(0, length(), (CharSequence) c1503r.f5243a);
        int i4 = c1503r.f5244b;
        if (i4 >= 0) {
            Selection.setSelection(this, i4, c1503r.f5245c);
        } else {
            Selection.removeSelection(this);
        }
        int i5 = c1503r.f5246d;
        int i6 = c1503r.f5247e;
        if (i5 < 0 || i5 >= i6) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f7769t.setComposingRegion(i5, i6);
        }
        this.f7762m.clear();
        m4419c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        super.setSpan(obj, i4, i5, i6);
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        C2266h c2266h = new C2266h();
        c2266h.f7778e = selectionStart;
        c2266h.f7779f = selectionEnd;
        c2266h.f7780g = composingSpanStart;
        c2266h.f7781h = composingSpanEnd;
        c2266h.f7774a = string;
        c2266h.f7775b = "";
        c2266h.f7776c = -1;
        c2266h.f7777d = -1;
        this.f7762m.add(c2266h);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f7763n;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f7763n = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i4, int i5, CharSequence charSequence, int i6, int i7) {
        if (this.f7759j > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i8 = i5 - i4;
        boolean z4 = i8 != i7 - i6;
        for (int i9 = 0; i9 < i8 && !z4; i9++) {
            z4 |= charAt(i4 + i9) != charSequence.charAt(i6 + i9);
        }
        if (z4) {
            this.f7763n = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i4, i5, charSequence, i6, i7);
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        C2266h c2266h = new C2266h();
        c2266h.f7778e = selectionStart2;
        c2266h.f7779f = selectionEnd2;
        c2266h.f7780g = composingSpanStart2;
        c2266h.f7781h = composingSpanEnd2;
        String string2 = charSequence.toString();
        c2266h.f7774a = string;
        c2266h.f7775b = string2;
        c2266h.f7776c = i4;
        c2266h.f7777d = i5;
        this.f7762m.add(c2266h);
        if (this.f7758i > 0) {
            return spannableStringBuilderReplace;
        }
        m4420d(z4, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
