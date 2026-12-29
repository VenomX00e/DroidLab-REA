package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.lightsourcelabs.droidlab.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p018D2.C0188H2;
import p113a1.AbstractC1583A;
import p135f1.AbstractC2083b;
import p138g.AbstractC2126a;
import p153j.InterfaceC2306a;
import p162l.AbstractC2447D;
import p162l.AbstractC2489k;
import p162l.C2448E;
import p162l.C2463U;
import p162l.C2464V;
import p162l.C2465W;
import p162l.C2470a0;
import p162l.C2472b0;
import p162l.C2488j0;
import p162l.InterfaceC2466X;
import p162l.InterfaceC2467Y;
import p162l.InterfaceC2468Z;
import p162l.RunnableC2460Q;
import p162l.ViewOnClickListenerC2476d0;
import p162l.ViewOnFocusChangeListenerC2461S;
import p162l.ViewOnLayoutChangeListenerC2462T;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends AbstractC2447D implements InterfaceC2306a {

    /* JADX INFO: renamed from: o0 */
    public static final C2465W f5608o0;

    /* JADX INFO: renamed from: A */
    public final View f5609A;

    /* JADX INFO: renamed from: B */
    public final ImageView f5610B;

    /* JADX INFO: renamed from: C */
    public final ImageView f5611C;

    /* JADX INFO: renamed from: D */
    public final ImageView f5612D;

    /* JADX INFO: renamed from: E */
    public final ImageView f5613E;

    /* JADX INFO: renamed from: F */
    public final View f5614F;

    /* JADX INFO: renamed from: G */
    public C2472b0 f5615G;

    /* JADX INFO: renamed from: H */
    public final Rect f5616H;

    /* JADX INFO: renamed from: I */
    public final Rect f5617I;

    /* JADX INFO: renamed from: J */
    public final int[] f5618J;

    /* JADX INFO: renamed from: K */
    public final int[] f5619K;

    /* JADX INFO: renamed from: L */
    public final ImageView f5620L;

    /* JADX INFO: renamed from: M */
    public final Drawable f5621M;

    /* JADX INFO: renamed from: N */
    public final int f5622N;

    /* JADX INFO: renamed from: O */
    public final int f5623O;

    /* JADX INFO: renamed from: P */
    public final Intent f5624P;

    /* JADX INFO: renamed from: Q */
    public final Intent f5625Q;

    /* JADX INFO: renamed from: R */
    public final CharSequence f5626R;

    /* JADX INFO: renamed from: S */
    public View.OnFocusChangeListener f5627S;

    /* JADX INFO: renamed from: T */
    public View.OnClickListener f5628T;

    /* JADX INFO: renamed from: U */
    public boolean f5629U;

    /* JADX INFO: renamed from: V */
    public boolean f5630V;

    /* JADX INFO: renamed from: W */
    public AbstractC2083b f5631W;

    /* JADX INFO: renamed from: a0 */
    public boolean f5632a0;

    /* JADX INFO: renamed from: b0 */
    public CharSequence f5633b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f5634c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f5635d0;

    /* JADX INFO: renamed from: e0 */
    public int f5636e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f5637f0;

    /* JADX INFO: renamed from: g0 */
    public CharSequence f5638g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f5639h0;

    /* JADX INFO: renamed from: i0 */
    public int f5640i0;

    /* JADX INFO: renamed from: j0 */
    public SearchableInfo f5641j0;

    /* JADX INFO: renamed from: k0 */
    public Bundle f5642k0;

    /* JADX INFO: renamed from: l0 */
    public final RunnableC2460Q f5643l0;

    /* JADX INFO: renamed from: m0 */
    public final RunnableC2460Q f5644m0;

    /* JADX INFO: renamed from: n0 */
    public final WeakHashMap f5645n0;

    /* JADX INFO: renamed from: x */
    public final SearchAutoComplete f5646x;

    /* JADX INFO: renamed from: y */
    public final View f5647y;

    /* JADX INFO: renamed from: z */
    public final View f5648z;

    public static class SearchAutoComplete extends AbstractC2489k {

        /* JADX INFO: renamed from: l */
        public int f5649l;

        /* JADX INFO: renamed from: m */
        public SearchView f5650m;

        /* JADX INFO: renamed from: n */
        public boolean f5651n;

        /* JADX INFO: renamed from: o */
        public final RunnableC1647c f5652o;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5652o = new RunnableC1647c(this);
            this.f5649l = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i4 = configuration.screenWidthDp;
            int i5 = configuration.screenHeightDp;
            if (i4 >= 960 && i5 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i4 < 600) {
                return (i4 < 640 || i5 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f5649l <= 0 || super.enoughToFilter();
        }

        @Override // p162l.AbstractC2489k, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f5651n) {
                RunnableC1647c runnableC1647c = this.f5652o;
                removeCallbacks(runnableC1647c);
                post(runnableC1647c);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z4, int i4, Rect rect) {
            super.onFocusChanged(z4, i4, rect);
            SearchView searchView = this.f5650m;
            searchView.m3247u(searchView.f5630V);
            searchView.post(searchView.f5643l0);
            if (searchView.f5646x.hasFocus()) {
                searchView.m3236j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i4, KeyEvent keyEvent) {
            if (i4 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f5650m.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i4, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z4) {
            Method method;
            super.onWindowFocusChanged(z4);
            if (z4 && this.f5650m.hasFocus() && getVisibility() == 0) {
                this.f5651n = true;
                Context context = getContext();
                C2465W c2465w = SearchView.f5608o0;
                if (context.getResources().getConfiguration().orientation != 2 || (method = SearchView.f5608o0.f8550c) == null) {
                    return;
                }
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            RunnableC1647c runnableC1647c = this.f5652o;
            if (!z4) {
                this.f5651n = false;
                removeCallbacks(runnableC1647c);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f5651n = true;
                    return;
                }
                this.f5651n = false;
                removeCallbacks(runnableC1647c);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f5650m = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i4) {
            super.setThreshold(i4);
            this.f5649l = i4;
        }
    }

    static {
        C2465W c2465w = new C2465W();
        try {
            Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
            c2465w.f8548a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        try {
            Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
            c2465w.f8549b = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
            c2465w.f8550c = method;
            method.setAccessible(true);
        } catch (NoSuchMethodException unused3) {
        }
        f5608o0 = c2465w;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f5646x;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f5635d0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f5646x;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f5635d0 = false;
    }

    public int getImeOptions() {
        return this.f5646x.getImeOptions();
    }

    public int getInputType() {
        return this.f5646x.getInputType();
    }

    public int getMaxWidth() {
        return this.f5636e0;
    }

    public CharSequence getQuery() {
        return this.f5646x.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f5633b0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f5641j0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f5626R : getContext().getText(this.f5641j0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f5623O;
    }

    public int getSuggestionRowLayout() {
        return this.f5622N;
    }

    public AbstractC2083b getSuggestionsAdapter() {
        return this.f5631W;
    }

    /* JADX INFO: renamed from: h */
    public final Intent m3234h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f5638g0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f5642k0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f5641j0.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: i */
    public final Intent m3235i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5642k0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX INFO: renamed from: j */
    public final void m3236j() {
        int i4 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f5646x;
        if (i4 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        C2465W c2465w = f5608o0;
        Method method = c2465w.f8548a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        Method method2 = c2465w.f8549b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3237k() {
        SearchAutoComplete searchAutoComplete = this.f5646x;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f5629U) {
            clearFocus();
            m3247u(true);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3238l(int i4) {
        int position;
        String strM4808h;
        Cursor cursor = this.f5631W.f7223k;
        if (cursor != null && cursor.moveToPosition(i4)) {
            Intent intentM3234h = null;
            try {
                int i5 = ViewOnClickListenerC2476d0.f8567G;
                String strM4808h2 = ViewOnClickListenerC2476d0.m4808h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strM4808h2 == null) {
                    strM4808h2 = this.f5641j0.getSuggestIntentAction();
                }
                if (strM4808h2 == null) {
                    strM4808h2 = "android.intent.action.SEARCH";
                }
                String strM4808h3 = ViewOnClickListenerC2476d0.m4808h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strM4808h3 == null) {
                    strM4808h3 = this.f5641j0.getSuggestIntentData();
                }
                if (strM4808h3 != null && (strM4808h = ViewOnClickListenerC2476d0.m4808h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strM4808h3 = strM4808h3 + "/" + Uri.encode(strM4808h);
                }
                intentM3234h = m3234h(strM4808h2, strM4808h3 == null ? null : Uri.parse(strM4808h3), ViewOnClickListenerC2476d0.m4808h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC2476d0.m4808h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e2) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e2);
            }
            if (intentM3234h != null) {
                try {
                    getContext().startActivity(intentM3234h);
                } catch (RuntimeException e4) {
                    Log.e("SearchView", "Failed launch activity: " + intentM3234h, e4);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f5646x;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    /* JADX INFO: renamed from: m */
    public final void m3239m(int i4) {
        Editable text = this.f5646x.getText();
        Cursor cursor = this.f5631W.f7223k;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i4)) {
            setQuery(text);
            return;
        }
        String strMo4307c = this.f5631W.mo4307c(cursor);
        if (strMo4307c != null) {
            setQuery(strMo4307c);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3240n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: o */
    public final void m3241o() {
        SearchAutoComplete searchAutoComplete = this.f5646x;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f5641j0 != null) {
            getContext().startActivity(m3234h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f5643l0);
        post(this.f5644m0);
        super.onDetachedFromWindow();
    }

    @Override // p162l.AbstractC2447D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        if (z4) {
            SearchAutoComplete searchAutoComplete = this.f5646x;
            int[] iArr = this.f5618J;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f5619K;
            getLocationInWindow(iArr2);
            int i8 = iArr[1] - iArr2[1];
            int i9 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i9;
            int height = searchAutoComplete.getHeight() + i8;
            Rect rect = this.f5616H;
            rect.set(i9, i8, width, height);
            int i10 = rect.left;
            int i11 = rect.right;
            int i12 = i7 - i5;
            Rect rect2 = this.f5617I;
            rect2.set(i10, 0, i11, i12);
            C2472b0 c2472b0 = this.f5615G;
            if (c2472b0 == null) {
                C2472b0 c2472b1 = new C2472b0(rect2, rect, searchAutoComplete);
                this.f5615G = c2472b1;
                setTouchDelegate(c2472b1);
            } else {
                c2472b0.f8555b.set(rect2);
                Rect rect3 = c2472b0.f8557d;
                rect3.set(rect2);
                int i13 = -c2472b0.f8558e;
                rect3.inset(i13, i13);
                c2472b0.f8556c.set(rect);
            }
        }
    }

    @Override // p162l.AbstractC2447D, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.f5630V) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            int i7 = this.f5636e0;
            size = i7 > 0 ? Math.min(i7, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f5636e0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i6 = this.f5636e0) > 0) {
            size = Math.min(i6, size);
        }
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2470a0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2470a0 c2470a0 = (C2470a0) parcelable;
        super.onRestoreInstanceState(c2470a0.f7399i);
        m3247u(c2470a0.f8553k);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2470a0 c2470a0 = new C2470a0(super.onSaveInstanceState());
        c2470a0.f8553k = this.f5630V;
        return c2470a0;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        post(this.f5643l0);
    }

    /* JADX INFO: renamed from: p */
    public final void m3242p() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f5646x.getText());
        int i4 = (!zIsEmpty || (this.f5629U && !this.f5639h0)) ? 0 : 8;
        ImageView imageView = this.f5612D;
        imageView.setVisibility(i4);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m3243q() {
        int[] iArr = this.f5646x.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f5648z.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f5609A.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: r */
    public final void m3244r() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z4 = this.f5629U;
        SearchAutoComplete searchAutoComplete = this.f5646x;
        CharSequence charSequence2 = charSequence;
        if (z4) {
            Drawable drawable = this.f5621M;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (this.f5635d0 || !isFocusable()) {
            return false;
        }
        if (this.f5630V) {
            return super.requestFocus(i4, rect);
        }
        boolean zRequestFocus = this.f5646x.requestFocus(i4, rect);
        if (zRequestFocus) {
            m3247u(false);
        }
        return zRequestFocus;
    }

    /* JADX INFO: renamed from: s */
    public final void m3245s() {
        this.f5609A.setVisibility(((this.f5632a0 || this.f5637f0) && !this.f5630V && (this.f5611C.getVisibility() == 0 || this.f5613E.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f5642k0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            m3237k();
            return;
        }
        m3247u(false);
        SearchAutoComplete searchAutoComplete = this.f5646x;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f5628T;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.f5629U == z4) {
            return;
        }
        this.f5629U = z4;
        m3247u(z4);
        m3244r();
    }

    public void setImeOptions(int i4) {
        this.f5646x.setImeOptions(i4);
    }

    public void setInputType(int i4) {
        this.f5646x.setInputType(i4);
    }

    public void setMaxWidth(int i4) {
        this.f5636e0 = i4;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC2466X interfaceC2466X) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f5627S = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC2467Y interfaceC2467Y) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f5628T = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC2468Z interfaceC2468Z) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f5633b0 = charSequence;
        m3244r();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.f5634c0 = z4;
        AbstractC2083b abstractC2083b = this.f5631W;
        if (abstractC2083b instanceof ViewOnClickListenerC2476d0) {
            ((ViewOnClickListenerC2476d0) abstractC2083b).f8582y = z4 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z4;
        this.f5641j0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f5646x;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f5641j0.getImeOptions());
            int inputType = this.f5641j0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f5641j0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            AbstractC2083b abstractC2083b = this.f5631W;
            if (abstractC2083b != null) {
                abstractC2083b.mo4306b(null);
            }
            if (this.f5641j0.getSuggestAuthority() != null) {
                ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = new ViewOnClickListenerC2476d0(getContext(), this, this.f5641j0, this.f5645n0);
                this.f5631W = viewOnClickListenerC2476d0;
                searchAutoComplete.setAdapter(viewOnClickListenerC2476d0);
                ((ViewOnClickListenerC2476d0) this.f5631W).f8582y = this.f5634c0 ? 2 : 1;
            }
            m3244r();
        }
        SearchableInfo searchableInfo2 = this.f5641j0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f5641j0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f5624P;
            } else if (this.f5641j0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f5625Q;
            }
            z4 = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.f5637f0 = z4;
        if (z4) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        m3247u(this.f5630V);
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.f5632a0 = z4;
        m3247u(this.f5630V);
    }

    public void setSuggestionsAdapter(AbstractC2083b abstractC2083b) {
        this.f5631W = abstractC2083b;
        this.f5646x.setAdapter(abstractC2083b);
    }

    /* JADX INFO: renamed from: t */
    public final void m3246t(boolean z4) {
        boolean z5 = this.f5632a0;
        this.f5611C.setVisibility((!z5 || !(z5 || this.f5637f0) || this.f5630V || !hasFocus() || (!z4 && this.f5637f0)) ? 8 : 0);
    }

    /* JADX INFO: renamed from: u */
    public final void m3247u(boolean z4) {
        this.f5630V = z4;
        int i4 = 8;
        int i5 = z4 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f5646x.getText());
        this.f5610B.setVisibility(i5);
        m3246t(!zIsEmpty);
        this.f5647y.setVisibility(z4 ? 8 : 0);
        ImageView imageView = this.f5620L;
        imageView.setVisibility((imageView.getDrawable() == null || this.f5629U) ? 8 : 0);
        m3242p();
        if (this.f5637f0 && !this.f5630V && zIsEmpty) {
            this.f5611C.setVisibility(8);
            i4 = 0;
        }
        this.f5613E.setVisibility(i4);
        m3245s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f5616H = new Rect();
        this.f5617I = new Rect();
        this.f5618J = new int[2];
        this.f5619K = new int[2];
        this.f5643l0 = new RunnableC2460Q(this, 0);
        int i5 = 1;
        this.f5644m0 = new RunnableC2460Q(this, i5);
        this.f5645n0 = new WeakHashMap();
        ViewOnClickListenerC1645a viewOnClickListenerC1645a = new ViewOnClickListenerC1645a(this);
        ViewOnKeyListenerC1646b viewOnKeyListenerC1646b = new ViewOnKeyListenerC1646b(this);
        C2463U c2463u = new C2463U(this);
        C2464V c2464v = new C2464V(this);
        C2448E c2448e = new C2448E(1, this);
        C0188H2 c0188h2 = new C0188H2(i5, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2126a.f7377q, i4, 0);
        C2488j0 c2488j0 = new C2488j0(context, typedArrayObtainStyledAttributes);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f5646x = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f5647y = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f5648z = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f5609A = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f5610B = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f5611C = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f5612D = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f5613E = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f5620L = imageView5;
        Drawable drawableM4825f = c2488j0.m4825f(10);
        Field field = AbstractC1583A.f5416a;
        viewFindViewById.setBackground(drawableM4825f);
        viewFindViewById2.setBackground(c2488j0.m4825f(14));
        imageView.setImageDrawable(c2488j0.m4825f(13));
        imageView2.setImageDrawable(c2488j0.m4825f(7));
        imageView3.setImageDrawable(c2488j0.m4825f(4));
        imageView4.setImageDrawable(c2488j0.m4825f(16));
        imageView5.setImageDrawable(c2488j0.m4825f(13));
        this.f5621M = c2488j0.m4825f(12);
        imageView.setTooltipText(getResources().getString(R.string.abc_searchview_description_search));
        this.f5622N = typedArrayObtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f5623O = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(viewOnClickListenerC1645a);
        imageView3.setOnClickListener(viewOnClickListenerC1645a);
        imageView2.setOnClickListener(viewOnClickListenerC1645a);
        imageView4.setOnClickListener(viewOnClickListenerC1645a);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC1645a);
        searchAutoComplete.addTextChangedListener(c0188h2);
        searchAutoComplete.setOnEditorActionListener(c2463u);
        searchAutoComplete.setOnItemClickListener(c2464v);
        searchAutoComplete.setOnItemSelectedListener(c2448e);
        searchAutoComplete.setOnKeyListener(viewOnKeyListenerC1646b);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC2461S(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f5626R = typedArrayObtainStyledAttributes.getText(6);
        this.f5633b0 = typedArrayObtainStyledAttributes.getText(11);
        int i6 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i6 != -1) {
            setImeOptions(i6);
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i7 != -1) {
            setInputType(i7);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        c2488j0.m4832n();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f5624P = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f5625Q = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f5614F = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC2462T(this));
        }
        m3247u(this.f5629U);
        m3244r();
    }
}
