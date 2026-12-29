package com.lightsourcelabs.droidlab.ambient;

import android.R;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import p013C2.RunnableC0083I;
import p013C2.ViewOnClickListenerC0116i;
import p013C2.ViewOnClickListenerC0120k;
import p018D2.AbstractC0363v2;
import p018D2.ViewOnTouchListenerC0161B;
import p018D2.ViewOnTouchListenerC0367w2;
import p018D2.ViewTreeObserverOnGlobalLayoutListenerC0371x2;
import p117b.AbstractActivityC1798l;

/* JADX INFO: loaded from: classes.dex */
public final class SnapTextRefineActivity extends AbstractActivityC1798l {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f6899B = 0;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    /* JADX INFO: renamed from: h */
    public final int m4174h(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    @Override // p117b.AbstractActivityC1798l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        String stringExtra = getIntent().getStringExtra("text");
        if (stringExtra == null) {
            stringExtra = "";
        }
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(Color.argb(90, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#E624252C"));
        gradientDrawable.setCornerRadius(m4174h(24.0f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(m4174h(20.0f), m4174h(20.0f), m4174h(20.0f), m4174h(20.0f));
        linearLayout.setElevation(m4174h(12.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = m4174h(48.0f);
        layoutParams.leftMargin = m4174h(16.0f);
        layoutParams.rightMargin = m4174h(16.0f);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOnTouchListener(new ViewOnTouchListenerC0367w2());
        frameLayout.setOnTouchListener(new ViewOnTouchListenerC0161B(4, this));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setText("Select Part");
        textView.setTextColor(-1);
        textView.setTextSize(18.0f);
        textView.setTypeface(null, 1);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("Press and drag handles to select specific text to copy");
        textView2.setTextColor(Color.parseColor("#8E8E93"));
        textView2.setTextSize(12.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = m4174h(2.0f);
        textView2.setLayoutParams(layoutParams2);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        EditText editText = new EditText(this);
        editText.setText(stringExtra);
        editText.setTextColor(-1);
        editText.setTextSize(15.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(Color.parseColor("#1F1F24"));
        gradientDrawable2.setCornerRadius(m4174h(12.0f));
        editText.setBackground(gradientDrawable2);
        editText.setPadding(m4174h(12.0f), m4174h(12.0f), m4174h(12.0f), m4174h(12.0f));
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setCursorVisible(true);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, m4174h(160.0f));
        layoutParams3.topMargin = m4174h(16.0f);
        layoutParams3.bottomMargin = m4174h(16.0f);
        editText.setLayoutParams(layoutParams3);
        editText.requestFocus();
        linearLayout.addView(editText);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(8388613);
        TextView textView3 = new TextView(this);
        textView3.setText("Cancel");
        textView3.setTextColor(Color.parseColor("#ADC6FF"));
        textView3.setTextSize(15.0f);
        textView3.setTypeface(null, 1);
        textView3.setGravity(17);
        textView3.setPadding(m4174h(16.0f), m4174h(8.0f), m4174h(16.0f), m4174h(8.0f));
        textView3.setOnClickListener(new ViewOnClickListenerC0116i(this, 1));
        linearLayout3.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText("Copy Selected");
        textView4.setTextColor(Color.parseColor("#24252C"));
        textView4.setTextSize(15.0f);
        textView4.setTypeface(null, 1);
        textView4.setGravity(17);
        textView4.setPadding(m4174h(20.0f), m4174h(10.0f), m4174h(20.0f), m4174h(10.0f));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setColor(Color.parseColor("#ADC6FF"));
        gradientDrawable3.setCornerRadius(m4174h(20.0f));
        textView4.setBackground(gradientDrawable3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = m4174h(12.0f);
        textView4.setLayoutParams(layoutParams4);
        textView4.setOnClickListener(new ViewOnClickListenerC0120k(editText, 7, this));
        linearLayout3.addView(textView4);
        linearLayout.addView(linearLayout3);
        frameLayout.addView(linearLayout);
        setContentView(frameLayout);
        Animation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        linearLayout.startAnimation(translateAnimation);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0371x2(frameLayout, linearLayout, this));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (AbstractC0363v2.f1821b != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0083I(7));
        }
    }
}
