package p018D2;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lightsourcelabs.droidlab.MainActivity;
import com.lightsourcelabs.droidlab.TapAccessibilityService;
import java.util.ArrayList;
import java.util.List;
import p005B.AbstractC0025a;
import p013C2.C0126n;
import p013C2.RunnableC0131r;
import p019D3.AbstractC0388i;
import p024E3.AbstractC0437g;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p216w3.AbstractC3284h;
import p216w3.C3291o;
import p216w3.C3292p;
import p216w3.C3293q;

/* JADX INFO: renamed from: D2.R0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0225R0 {

    /* JADX INFO: renamed from: a */
    public static WindowManager f807a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f808b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public static boolean f809c;

    /* JADX INFO: renamed from: a */
    public static FrameLayout m525a(Context context, int i4) {
        int iM530f = m530f(context, 50.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM530f, iM530f);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i4);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setElevation(m530f(context, 8.0f));
        TextView textView = new TextView(context);
        textView.setText("📌");
        textView.setTextSize(20.0f);
        textView.setGravity(17);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(textView);
        return frameLayout;
    }

    /* JADX INFO: renamed from: b */
    public static void m526b(C0214O0 c0214o0, Context context) {
        C2239f c2239fM534j = m534j(context);
        WindowManager windowManager = (WindowManager) c2239fM534j.f7683i;
        int iIntValue = ((Number) c2239fM534j.f7684j).intValue();
        int iM530f = m530f(context, 12.0f);
        int iM530f2 = m530f(context, 50.0f);
        int iM530f3 = c0214o0.f742i;
        String str = c0214o0.f736c;
        if (iM530f3 <= 0) {
            iM530f3 = m530f(context, 260.0f);
        }
        int iM530f4 = c0214o0.f743j;
        if (iM530f4 <= 0) {
            iM530f4 = m530f(context, 240.0f);
        }
        c0214o0.f742i = iM530f3;
        c0214o0.f743j = iM530f4;
        boolean z4 = c0214o0.f737d;
        int i4 = z4 ? (iM530f * 2) + iM530f2 : iM530f3 + (iM530f * 2);
        int i5 = z4 ? (iM530f * 2) + iM530f2 : (iM530f * 2) + iM530f4;
        boolean zM535k = m535k(context);
        int i6 = c0214o0.f737d ? 8 : 0;
        int i7 = i6 | 288;
        if (zM535k) {
            i7 = i6 | 524576;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i5, iIntValue, i7, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = c0214o0.f738e;
        layoutParams.y = c0214o0.f739f;
        C3293q c3293q = new C3293q();
        C3293q c3293q2 = new C3293q();
        int i8 = 1;
        RunnableC0131r runnableC0131r = new RunnableC0131r(c0214o0, i8, windowManager);
        C0210N0 c0210n0 = new C0210N0(context, new C0295h(c0214o0, c3293q, c3293q2, i8), new C0202L0(c0214o0, c3293q, c3293q2, runnableC0131r, 0), new C0206M0(c0214o0, runnableC0131r, context, iM530f, windowManager, 0), new C0158A0(c0214o0, 0, context), new C0126n(5, c0214o0), new C0162B0(c0214o0, context));
        c0210n0.setClipChildren(false);
        c0210n0.setClipToPadding(false);
        c0214o0.f745l = c0210n0;
        int iM531g = m531g(str);
        View viewM525a = c0214o0.f737d ? m525a(context, iM531g) : m527c(context, c0214o0, iM531g, m532h(str));
        c0210n0.addView(viewM525a);
        windowManager.addView(c0210n0, layoutParams);
        viewM525a.setAlpha(0.0f);
        viewM525a.setScaleX(0.6f);
        viewM525a.setScaleY(0.6f);
        viewM525a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator(1.2f)).start();
    }

    /* JADX INFO: renamed from: c */
    public static View m527c(final Context context, final C0214O0 c0214o0, int i4, int i5) {
        WindowManager windowManager = f807a;
        if (windowManager == null) {
            return new View(context);
        }
        int iM530f = m530f(context, 12.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i4);
        gradientDrawable.setCornerRadius(m530f(context, 16.0f));
        linearLayout.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(iM530f, iM530f, iM530f, iM530f);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setElevation(m530f(context, 8.0f));
        linearLayout.setPadding(m530f(context, 12.0f), m530f(context, 8.0f), m530f(context, 12.0f), m530f(context, 10.0f));
        LinearLayout linearLayoutM43e = AbstractC0025a.m43e(context, 0, 16);
        linearLayoutM43e.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int iArgb = Color.argb(160, Color.red(i5), Color.green(i5), Color.blue(i5));
        TextView textView = new TextView(context);
        textView.setText("⠿");
        textView.setTextSize(15.0f);
        textView.setTextColor(iArgb);
        textView.setPadding(0, 0, m530f(context, 8.0f), 0);
        linearLayoutM43e.addView(textView);
        EditText editText = new EditText(context);
        editText.setText(c0214o0.f741h);
        editText.setTextColor(i5);
        editText.setTypeface(null, 1);
        editText.setTextSize(14.0f);
        editText.setBackground(null);
        editText.setGravity(16);
        editText.setSingleLine(true);
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        final int i6 = 0;
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: D2.C0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C0210N0 c0210n0;
                C0210N0 c0210n1;
                switch (i6) {
                    case 0:
                        if (motionEvent.getAction() == 1 && (c0210n0 = c0214o0.f745l) != null) {
                            ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                            if (layoutParams3 != null) {
                                int i7 = layoutParams3.flags;
                                if ((i7 & 8) != 0) {
                                    layoutParams3.flags = i7 & (-9);
                                    WindowManager windowManager2 = AbstractC0225R0.f807a;
                                    if (windowManager2 != null) {
                                        windowManager2.updateViewLayout(c0210n0, layoutParams3);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if (motionEvent.getAction() == 1 && (c0210n1 = c0214o0.f745l) != null) {
                            ViewGroup.LayoutParams layoutParams4 = c0210n1.getLayoutParams();
                            WindowManager.LayoutParams layoutParams5 = layoutParams4 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams4 : null;
                            if (layoutParams5 != null) {
                                int i8 = layoutParams5.flags;
                                if ((i8 & 8) != 0) {
                                    layoutParams5.flags = i8 & (-9);
                                    WindowManager windowManager3 = AbstractC0225R0.f807a;
                                    if (windowManager3 != null) {
                                        windowManager3.updateViewLayout(c0210n1, layoutParams5);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        editText.addTextChangedListener(new C0218P0(1, c0214o0, context));
        c0214o0.f752s = editText;
        linearLayoutM43e.addView(editText);
        TextView textView2 = new TextView(context);
        textView2.setText("−");
        textView2.setTextSize(16.0f);
        textView2.setTextColor(iArgb);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setPadding(m530f(context, 7.0f), m530f(context, 4.0f), m530f(context, 7.0f), m530f(context, 4.0f));
        final int i7 = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: D2.D0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager2;
                int iM530f2;
                int iM530f3;
                int i8 = i7;
                int i9 = 0;
                C0214O0 c0214o1 = c0214o0;
                Context context2 = context;
                switch (i8) {
                    case 0:
                        AbstractC0225R0.m541q(c0214o1, context2);
                        break;
                    case 1:
                        WindowManager windowManager3 = AbstractC0225R0.f807a;
                        C0214O0 c0214o2 = c0214o0;
                        C0210N0 c0210n0 = c0214o2.f745l;
                        if (c0210n0 != null && (windowManager2 = AbstractC0225R0.f807a) != null) {
                            ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                            if (layoutParams3 != null) {
                                Context context3 = context;
                                int iM530f4 = AbstractC0225R0.m530f(context3, 12.0f);
                                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                                int i10 = displayMetrics.widthPixels;
                                int i11 = displayMetrics.heightPixels;
                                int i12 = layoutParams3.width;
                                int i13 = layoutParams3.height;
                                int i14 = layoutParams3.x;
                                int i15 = layoutParams3.y;
                                if (c0214o2.f744k) {
                                    c0214o2.f744k = false;
                                    int i16 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 260.0f) + i16;
                                    iM530f3 = AbstractC0225R0.m530f(context3, 240.0f) + i16;
                                    TextView textView3 = c0214o2.f753t;
                                    if (textView3 != null) {
                                        textView3.setText("↗");
                                    }
                                } else {
                                    c0214o2.f744k = true;
                                    int iM530f5 = i10 - AbstractC0225R0.m530f(context3, 32.0f);
                                    int i17 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 340.0f) + i17;
                                    if (iM530f5 <= iM530f2) {
                                        iM530f2 = iM530f5;
                                    }
                                    int iM530f6 = i11 - AbstractC0225R0.m530f(context3, 64.0f);
                                    iM530f3 = AbstractC0225R0.m530f(context3, 380.0f) + i17;
                                    if (iM530f6 <= iM530f3) {
                                        iM530f3 = iM530f6;
                                    }
                                    TextView textView4 = c0214o2.f753t;
                                    if (textView4 != null) {
                                        textView4.setText("↙");
                                    }
                                }
                                C3293q c3293q = new C3293q();
                                c3293q.f11162i = i14;
                                C3293q c3293q2 = new C3293q();
                                c3293q2.f11162i = i15;
                                if (c3293q.f11162i + iM530f2 > i10) {
                                    int i18 = i10 - iM530f2;
                                    if (i18 < 0) {
                                        i18 = 0;
                                    }
                                    c3293q.f11162i = i18;
                                }
                                if (c3293q2.f11162i + iM530f3 > i11) {
                                    int i19 = i11 - iM530f3;
                                    if (i19 < 0) {
                                        i19 = 0;
                                    }
                                    c3293q2.f11162i = i19;
                                }
                                ValueAnimator valueAnimator = c0214o2.f746m;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(250L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
                                int i20 = iM530f2;
                                int i21 = iM530f3;
                                valueAnimatorOfFloat.addUpdateListener(new C0194J0(layoutParams3, i12, i20, i13, i21, i14, c3293q, i15, c3293q2, c0214o2, windowManager2, c0210n0, 0));
                                valueAnimatorOfFloat.addListener(new C0222Q0(c0214o2, i20, iM530f4, i21, context3, 0));
                                valueAnimatorOfFloat.start();
                                c0214o2.f746m = valueAnimatorOfFloat;
                                break;
                            }
                        }
                        break;
                    default:
                        AbstractC0225R0.m529e(c0214o1);
                        String str = c0214o1.f734a;
                        AbstractC0225R0.f808b.remove(c0214o1);
                        SharedPreferences sharedPreferences = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                        String string = sharedPreferences.getString("flutter.feature_config_floatpin_active_ids", "");
                        if (string == null) {
                            string = "";
                        }
                        ArrayList arrayList = string.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string, new String[]{","}, 6));
                        arrayList.remove(str);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i22 = 0;
                        while (i22 < size) {
                            Object obj = arrayList.get(i22);
                            i22++;
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        editorEdit.putString("flutter.feature_config_floatpin_active_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62));
                        if (c0214o1.f740g.length() == 0) {
                            editorEdit.remove("flutter.feature_config_floatpin_collapsed_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_x_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_y_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_text_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_number_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_color_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_title_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_width_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_height_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_maximized_" + str);
                            String string2 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string2 == null) {
                                string2 = "";
                            }
                            ArrayList arrayList3 = string2.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string2, new String[]{","}, 6));
                            if (arrayList3.contains(str)) {
                                arrayList3.remove(str);
                                ArrayList arrayList4 = new ArrayList();
                                int size2 = arrayList3.size();
                                int i23 = 0;
                                while (i23 < size2) {
                                    Object obj2 = arrayList3.get(i23);
                                    i23++;
                                    if (((String) obj2).length() > 0) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList4, ",", null, null, null, 62));
                            }
                        } else {
                            String string3 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string3 == null) {
                                string3 = "";
                            }
                            ArrayList arrayList5 = string3.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string3, new String[]{","}, 6));
                            if (!arrayList5.contains(str)) {
                                arrayList5.add(str);
                                ArrayList arrayList6 = new ArrayList();
                                int size3 = arrayList5.size();
                                int i24 = 0;
                                while (i24 < size3) {
                                    Object obj3 = arrayList5.get(i24);
                                    i24++;
                                    if (((String) obj3).length() > 0) {
                                        arrayList6.add(obj3);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList6, ",", null, null, null, 62));
                            }
                        }
                        String string4 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                        List listM1026y0 = AbstractC0437g.m1026y0(string4 != null ? string4 : "", new String[]{","}, 6);
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : listM1026y0) {
                            if (((String) obj4).length() > 0) {
                                arrayList7.add(obj4);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        int size4 = arrayList.size();
                        while (i9 < size4) {
                            Object obj5 = arrayList.get(i9);
                            i9++;
                            if (((String) obj5).length() > 0) {
                                arrayList8.add(obj5);
                            }
                        }
                        if (arrayList8.isEmpty() && arrayList7.isEmpty()) {
                            editorEdit.putLong("flutter.feature_config_floatpin_counter", 0L);
                        }
                        editorEdit.apply();
                        MainActivity mainActivity = MainActivity.f6823T;
                        AbstractC0388i.m913L();
                        break;
                }
            }
        });
        linearLayoutM43e.addView(textView2);
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(m530f(context, 4.0f), -1));
        linearLayoutM43e.addView(view);
        TextView textView3 = new TextView(context);
        textView3.setText(c0214o0.f744k ? "↙" : "↗");
        textView3.setTextSize(16.0f);
        textView3.setTextColor(iArgb);
        textView3.setGravity(17);
        textView3.setIncludeFontPadding(false);
        textView3.setPadding(m530f(context, 7.0f), m530f(context, 4.0f), m530f(context, 7.0f), m530f(context, 4.0f));
        final int i8 = 1;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: D2.D0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WindowManager windowManager2;
                int iM530f2;
                int iM530f3;
                int i9 = i8;
                int i10 = 0;
                C0214O0 c0214o1 = c0214o0;
                Context context2 = context;
                switch (i9) {
                    case 0:
                        AbstractC0225R0.m541q(c0214o1, context2);
                        break;
                    case 1:
                        WindowManager windowManager3 = AbstractC0225R0.f807a;
                        C0214O0 c0214o2 = c0214o0;
                        C0210N0 c0210n0 = c0214o2.f745l;
                        if (c0210n0 != null && (windowManager2 = AbstractC0225R0.f807a) != null) {
                            ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                            if (layoutParams3 != null) {
                                Context context3 = context;
                                int iM530f4 = AbstractC0225R0.m530f(context3, 12.0f);
                                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                                int i11 = displayMetrics.widthPixels;
                                int i12 = displayMetrics.heightPixels;
                                int i13 = layoutParams3.width;
                                int i14 = layoutParams3.height;
                                int i15 = layoutParams3.x;
                                int i16 = layoutParams3.y;
                                if (c0214o2.f744k) {
                                    c0214o2.f744k = false;
                                    int i17 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 260.0f) + i17;
                                    iM530f3 = AbstractC0225R0.m530f(context3, 240.0f) + i17;
                                    TextView textView4 = c0214o2.f753t;
                                    if (textView4 != null) {
                                        textView4.setText("↗");
                                    }
                                } else {
                                    c0214o2.f744k = true;
                                    int iM530f5 = i11 - AbstractC0225R0.m530f(context3, 32.0f);
                                    int i18 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 340.0f) + i18;
                                    if (iM530f5 <= iM530f2) {
                                        iM530f2 = iM530f5;
                                    }
                                    int iM530f6 = i12 - AbstractC0225R0.m530f(context3, 64.0f);
                                    iM530f3 = AbstractC0225R0.m530f(context3, 380.0f) + i18;
                                    if (iM530f6 <= iM530f3) {
                                        iM530f3 = iM530f6;
                                    }
                                    TextView textView5 = c0214o2.f753t;
                                    if (textView5 != null) {
                                        textView5.setText("↙");
                                    }
                                }
                                C3293q c3293q = new C3293q();
                                c3293q.f11162i = i15;
                                C3293q c3293q2 = new C3293q();
                                c3293q2.f11162i = i16;
                                if (c3293q.f11162i + iM530f2 > i11) {
                                    int i19 = i11 - iM530f2;
                                    if (i19 < 0) {
                                        i19 = 0;
                                    }
                                    c3293q.f11162i = i19;
                                }
                                if (c3293q2.f11162i + iM530f3 > i12) {
                                    int i110 = i12 - iM530f3;
                                    if (i110 < 0) {
                                        i110 = 0;
                                    }
                                    c3293q2.f11162i = i110;
                                }
                                ValueAnimator valueAnimator = c0214o2.f746m;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(250L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
                                int i20 = iM530f2;
                                int i21 = iM530f3;
                                valueAnimatorOfFloat.addUpdateListener(new C0194J0(layoutParams3, i13, i20, i14, i21, i15, c3293q, i16, c3293q2, c0214o2, windowManager2, c0210n0, 0));
                                valueAnimatorOfFloat.addListener(new C0222Q0(c0214o2, i20, iM530f4, i21, context3, 0));
                                valueAnimatorOfFloat.start();
                                c0214o2.f746m = valueAnimatorOfFloat;
                                break;
                            }
                        }
                        break;
                    default:
                        AbstractC0225R0.m529e(c0214o1);
                        String str = c0214o1.f734a;
                        AbstractC0225R0.f808b.remove(c0214o1);
                        SharedPreferences sharedPreferences = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                        String string = sharedPreferences.getString("flutter.feature_config_floatpin_active_ids", "");
                        if (string == null) {
                            string = "";
                        }
                        ArrayList arrayList = string.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string, new String[]{","}, 6));
                        arrayList.remove(str);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i22 = 0;
                        while (i22 < size) {
                            Object obj = arrayList.get(i22);
                            i22++;
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        editorEdit.putString("flutter.feature_config_floatpin_active_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62));
                        if (c0214o1.f740g.length() == 0) {
                            editorEdit.remove("flutter.feature_config_floatpin_collapsed_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_x_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_y_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_text_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_number_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_color_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_title_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_width_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_height_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_maximized_" + str);
                            String string2 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string2 == null) {
                                string2 = "";
                            }
                            ArrayList arrayList3 = string2.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string2, new String[]{","}, 6));
                            if (arrayList3.contains(str)) {
                                arrayList3.remove(str);
                                ArrayList arrayList4 = new ArrayList();
                                int size2 = arrayList3.size();
                                int i23 = 0;
                                while (i23 < size2) {
                                    Object obj2 = arrayList3.get(i23);
                                    i23++;
                                    if (((String) obj2).length() > 0) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList4, ",", null, null, null, 62));
                            }
                        } else {
                            String string3 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string3 == null) {
                                string3 = "";
                            }
                            ArrayList arrayList5 = string3.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string3, new String[]{","}, 6));
                            if (!arrayList5.contains(str)) {
                                arrayList5.add(str);
                                ArrayList arrayList6 = new ArrayList();
                                int size3 = arrayList5.size();
                                int i24 = 0;
                                while (i24 < size3) {
                                    Object obj3 = arrayList5.get(i24);
                                    i24++;
                                    if (((String) obj3).length() > 0) {
                                        arrayList6.add(obj3);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList6, ",", null, null, null, 62));
                            }
                        }
                        String string4 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                        List listM1026y0 = AbstractC0437g.m1026y0(string4 != null ? string4 : "", new String[]{","}, 6);
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : listM1026y0) {
                            if (((String) obj4).length() > 0) {
                                arrayList7.add(obj4);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        int size4 = arrayList.size();
                        while (i10 < size4) {
                            Object obj5 = arrayList.get(i10);
                            i10++;
                            if (((String) obj5).length() > 0) {
                                arrayList8.add(obj5);
                            }
                        }
                        if (arrayList8.isEmpty() && arrayList7.isEmpty()) {
                            editorEdit.putLong("flutter.feature_config_floatpin_counter", 0L);
                        }
                        editorEdit.apply();
                        MainActivity mainActivity = MainActivity.f6823T;
                        AbstractC0388i.m913L();
                        break;
                }
            }
        });
        c0214o0.f753t = textView3;
        linearLayoutM43e.addView(textView3);
        View view2 = new View(context);
        view2.setLayoutParams(new LinearLayout.LayoutParams(m530f(context, 4.0f), -1));
        linearLayoutM43e.addView(view2);
        TextView textView4 = new TextView(context);
        textView4.setText("×");
        textView4.setTextSize(18.0f);
        textView4.setTextColor(iArgb);
        textView4.setGravity(17);
        textView4.setIncludeFontPadding(false);
        textView4.setPadding(m530f(context, 7.0f), m530f(context, 4.0f), m530f(context, 7.0f), m530f(context, 4.0f));
        final int i9 = 2;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: D2.D0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                WindowManager windowManager2;
                int iM530f2;
                int iM530f3;
                int i10 = i9;
                int i11 = 0;
                C0214O0 c0214o1 = c0214o0;
                Context context2 = context;
                switch (i10) {
                    case 0:
                        AbstractC0225R0.m541q(c0214o1, context2);
                        break;
                    case 1:
                        WindowManager windowManager3 = AbstractC0225R0.f807a;
                        C0214O0 c0214o2 = c0214o0;
                        C0210N0 c0210n0 = c0214o2.f745l;
                        if (c0210n0 != null && (windowManager2 = AbstractC0225R0.f807a) != null) {
                            ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
                            if (layoutParams3 != null) {
                                Context context3 = context;
                                int iM530f4 = AbstractC0225R0.m530f(context3, 12.0f);
                                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                                int i12 = displayMetrics.widthPixels;
                                int i13 = displayMetrics.heightPixels;
                                int i14 = layoutParams3.width;
                                int i15 = layoutParams3.height;
                                int i16 = layoutParams3.x;
                                int i17 = layoutParams3.y;
                                if (c0214o2.f744k) {
                                    c0214o2.f744k = false;
                                    int i18 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 260.0f) + i18;
                                    iM530f3 = AbstractC0225R0.m530f(context3, 240.0f) + i18;
                                    TextView textView5 = c0214o2.f753t;
                                    if (textView5 != null) {
                                        textView5.setText("↗");
                                    }
                                } else {
                                    c0214o2.f744k = true;
                                    int iM530f5 = i12 - AbstractC0225R0.m530f(context3, 32.0f);
                                    int i19 = iM530f4 * 2;
                                    iM530f2 = AbstractC0225R0.m530f(context3, 340.0f) + i19;
                                    if (iM530f5 <= iM530f2) {
                                        iM530f2 = iM530f5;
                                    }
                                    int iM530f6 = i13 - AbstractC0225R0.m530f(context3, 64.0f);
                                    iM530f3 = AbstractC0225R0.m530f(context3, 380.0f) + i19;
                                    if (iM530f6 <= iM530f3) {
                                        iM530f3 = iM530f6;
                                    }
                                    TextView textView6 = c0214o2.f753t;
                                    if (textView6 != null) {
                                        textView6.setText("↙");
                                    }
                                }
                                C3293q c3293q = new C3293q();
                                c3293q.f11162i = i16;
                                C3293q c3293q2 = new C3293q();
                                c3293q2.f11162i = i17;
                                if (c3293q.f11162i + iM530f2 > i12) {
                                    int i110 = i12 - iM530f2;
                                    if (i110 < 0) {
                                        i110 = 0;
                                    }
                                    c3293q.f11162i = i110;
                                }
                                if (c3293q2.f11162i + iM530f3 > i13) {
                                    int i111 = i13 - iM530f3;
                                    if (i111 < 0) {
                                        i111 = 0;
                                    }
                                    c3293q2.f11162i = i111;
                                }
                                ValueAnimator valueAnimator = c0214o2.f746m;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(250L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
                                int i20 = iM530f2;
                                int i21 = iM530f3;
                                valueAnimatorOfFloat.addUpdateListener(new C0194J0(layoutParams3, i14, i20, i15, i21, i16, c3293q, i17, c3293q2, c0214o2, windowManager2, c0210n0, 0));
                                valueAnimatorOfFloat.addListener(new C0222Q0(c0214o2, i20, iM530f4, i21, context3, 0));
                                valueAnimatorOfFloat.start();
                                c0214o2.f746m = valueAnimatorOfFloat;
                                break;
                            }
                        }
                        break;
                    default:
                        AbstractC0225R0.m529e(c0214o1);
                        String str = c0214o1.f734a;
                        AbstractC0225R0.f808b.remove(c0214o1);
                        SharedPreferences sharedPreferences = context2.getSharedPreferences("FlutterSharedPreferences", 0);
                        String string = sharedPreferences.getString("flutter.feature_config_floatpin_active_ids", "");
                        if (string == null) {
                            string = "";
                        }
                        ArrayList arrayList = string.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string, new String[]{","}, 6));
                        arrayList.remove(str);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i22 = 0;
                        while (i22 < size) {
                            Object obj = arrayList.get(i22);
                            i22++;
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        editorEdit.putString("flutter.feature_config_floatpin_active_ids", AbstractC2349l.m4551W(arrayList2, ",", null, null, null, 62));
                        if (c0214o1.f740g.length() == 0) {
                            editorEdit.remove("flutter.feature_config_floatpin_collapsed_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_x_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_pos_y_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_text_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_number_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_color_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_title_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_width_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_height_" + str);
                            editorEdit.remove("flutter.feature_config_floatpin_maximized_" + str);
                            String string2 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string2 == null) {
                                string2 = "";
                            }
                            ArrayList arrayList3 = string2.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string2, new String[]{","}, 6));
                            if (arrayList3.contains(str)) {
                                arrayList3.remove(str);
                                ArrayList arrayList4 = new ArrayList();
                                int size2 = arrayList3.size();
                                int i23 = 0;
                                while (i23 < size2) {
                                    Object obj2 = arrayList3.get(i23);
                                    i23++;
                                    if (((String) obj2).length() > 0) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList4, ",", null, null, null, 62));
                            }
                        } else {
                            String string3 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                            if (string3 == null) {
                                string3 = "";
                            }
                            ArrayList arrayList5 = string3.length() == 0 ? new ArrayList() : AbstractC2349l.m4561g0(AbstractC0437g.m1026y0(string3, new String[]{","}, 6));
                            if (!arrayList5.contains(str)) {
                                arrayList5.add(str);
                                ArrayList arrayList6 = new ArrayList();
                                int size3 = arrayList5.size();
                                int i24 = 0;
                                while (i24 < size3) {
                                    Object obj3 = arrayList5.get(i24);
                                    i24++;
                                    if (((String) obj3).length() > 0) {
                                        arrayList6.add(obj3);
                                    }
                                }
                                editorEdit.putString("flutter.feature_config_floatpin_saved_ids", AbstractC2349l.m4551W(arrayList6, ",", null, null, null, 62));
                            }
                        }
                        String string4 = sharedPreferences.getString("flutter.feature_config_floatpin_saved_ids", "");
                        List listM1026y0 = AbstractC0437g.m1026y0(string4 != null ? string4 : "", new String[]{","}, 6);
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : listM1026y0) {
                            if (((String) obj4).length() > 0) {
                                arrayList7.add(obj4);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        int size4 = arrayList.size();
                        while (i11 < size4) {
                            Object obj5 = arrayList.get(i11);
                            i11++;
                            if (((String) obj5).length() > 0) {
                                arrayList8.add(obj5);
                            }
                        }
                        if (arrayList8.isEmpty() && arrayList7.isEmpty()) {
                            editorEdit.putLong("flutter.feature_config_floatpin_counter", 0L);
                        }
                        editorEdit.apply();
                        MainActivity mainActivity = MainActivity.f6823T;
                        AbstractC0388i.m913L();
                        break;
                }
            }
        });
        linearLayoutM43e.addView(textView4);
        linearLayout.addView(linearLayoutM43e);
        View view3 = new View(context);
        view3.setBackgroundColor(Color.argb(40, Color.red(i5), Color.green(i5), Color.blue(i5)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, m530f(context, 1.0f));
        layoutParams2.topMargin = m530f(context, 4.0f);
        layoutParams2.bottomMargin = m530f(context, 8.0f);
        view3.setLayoutParams(layoutParams2);
        linearLayout.addView(view3);
        final EditText editText2 = new EditText(context);
        editText2.setText(c0214o0.f740g);
        editText2.setHint("Start typing here...");
        editText2.setHintTextColor(Color.argb(100, 0, 0, 0));
        editText2.setTextColor(-16777216);
        editText2.setTextSize(14.0f);
        editText2.setBackground(null);
        editText2.setGravity(8388659);
        editText2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        editText2.setVerticalScrollBarEnabled(true);
        editText2.setHorizontallyScrolling(false);
        editText2.setMaxLines(100);
        final int i10 = 1;
        editText2.setOnTouchListener(new View.OnTouchListener() { // from class: D2.C0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                C0210N0 c0210n0;
                C0210N0 c0210n1;
                switch (i10) {
                    case 0:
                        if (motionEvent.getAction() == 1 && (c0210n0 = c0214o0.f745l) != null) {
                            ViewGroup.LayoutParams layoutParams3 = c0210n0.getLayoutParams();
                            WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                            if (layoutParams4 != null) {
                                int i11 = layoutParams4.flags;
                                if ((i11 & 8) != 0) {
                                    layoutParams4.flags = i11 & (-9);
                                    WindowManager windowManager2 = AbstractC0225R0.f807a;
                                    if (windowManager2 != null) {
                                        windowManager2.updateViewLayout(c0210n0, layoutParams4);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if (motionEvent.getAction() == 1 && (c0210n1 = c0214o0.f745l) != null) {
                            ViewGroup.LayoutParams layoutParams5 = c0210n1.getLayoutParams();
                            WindowManager.LayoutParams layoutParams6 = layoutParams5 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams5 : null;
                            if (layoutParams6 != null) {
                                int i12 = layoutParams6.flags;
                                if ((i12 & 8) != 0) {
                                    layoutParams6.flags = i12 & (-9);
                                    WindowManager windowManager3 = AbstractC0225R0.f807a;
                                    if (windowManager3 != null) {
                                        windowManager3.updateViewLayout(c0210n1, layoutParams6);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        editText2.addTextChangedListener(new C0218P0(0, c0214o0, context));
        c0214o0.f751r = editText2;
        linearLayout.addView(editText2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = m530f(context, 8.0f);
        linearLayout2.setLayoutParams(layoutParams3);
        TextView textView5 = new TextView(context);
        textView5.setText("Copy Text");
        textView5.setTextSize(9.5f);
        textView5.setMaxLines(1);
        textView5.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView5.setEllipsize(truncateAt);
        textView5.setTextColor(i5);
        textView5.setGravity(17);
        textView5.setBackground(m528d(context, i5));
        textView5.setPadding(m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f));
        textView5.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        final int i11 = 0;
        textView5.setOnClickListener(new View.OnClickListener() { // from class: D2.E0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                String string;
                int i12 = i11;
                C0214O0 c0214o1 = c0214o0;
                EditText editText3 = editText2;
                Context context2 = context;
                switch (i12) {
                    case 0:
                        try {
                            Object systemService = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("FloatPin Text", editText3.getText().toString()));
                            AbstractC0225R0.m539o(context2, c0214o1, "Copied");
                        } catch (Exception e2) {
                            Log.e("FloatPinManager", "Copy failed", e2);
                            return;
                        }
                        break;
                    default:
                        WindowManager windowManager2 = AbstractC0225R0.f807a;
                        try {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService2).getPrimaryClip();
                            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                                CharSequence text = primaryClip.getItemAt(0).getText();
                                if (text == null || (string = text.toString()) == null) {
                                    string = "";
                                }
                                if (string.length() <= 0) {
                                    AbstractC0225R0.m539o(context2, c0214o1, "Clipboard empty");
                                } else {
                                    int selectionStart = editText3.getSelectionStart();
                                    int selectionEnd = editText3.getSelectionEnd();
                                    String string2 = editText3.getText().toString();
                                    if (selectionStart < 0 || selectionEnd < 0) {
                                        editText3.append(string);
                                    } else {
                                        String string3 = new StringBuilder(string2).replace(selectionStart, selectionEnd, string).toString();
                                        AbstractC3284h.m5897d(string3, "toString(...)");
                                        editText3.setText(string3);
                                        editText3.setSelection(selectionStart + string.length());
                                    }
                                    String string4 = editText3.getText().toString();
                                    AbstractC3284h.m5898e(string4, "<set-?>");
                                    c0214o1.f740g = string4;
                                    context2.getSharedPreferences("FlutterSharedPreferences", 0).edit().putString("flutter.feature_config_floatpin_text_" + c0214o1.f734a, c0214o1.f740g).apply();
                                    AbstractC0225R0.m539o(context2, c0214o1, "Pasted from Clipboard");
                                }
                            } else {
                                AbstractC0225R0.m539o(context2, c0214o1, "Clipboard empty");
                            }
                        } catch (Exception e4) {
                            Log.e("FloatPinManager", "Paste failed", e4);
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(textView5);
        View view4 = new View(context);
        view4.setLayoutParams(new LinearLayout.LayoutParams(m530f(context, 6.0f), -1));
        linearLayout2.addView(view4);
        TextView textView6 = new TextView(context);
        textView6.setText("Paste from Clipboard");
        textView6.setTextSize(9.5f);
        textView6.setMaxLines(1);
        textView6.setSingleLine(true);
        textView6.setEllipsize(truncateAt);
        textView6.setTextColor(i5);
        textView6.setGravity(17);
        textView6.setBackground(m528d(context, i5));
        textView6.setPadding(m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f));
        textView6.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        final int i12 = 1;
        textView6.setOnClickListener(new View.OnClickListener() { // from class: D2.E0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                String string;
                int i13 = i12;
                C0214O0 c0214o1 = c0214o0;
                EditText editText3 = editText2;
                Context context2 = context;
                switch (i13) {
                    case 0:
                        try {
                            Object systemService = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("FloatPin Text", editText3.getText().toString()));
                            AbstractC0225R0.m539o(context2, c0214o1, "Copied");
                        } catch (Exception e2) {
                            Log.e("FloatPinManager", "Copy failed", e2);
                            return;
                        }
                        break;
                    default:
                        WindowManager windowManager2 = AbstractC0225R0.f807a;
                        try {
                            Object systemService2 = context2.getSystemService("clipboard");
                            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService2).getPrimaryClip();
                            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                                CharSequence text = primaryClip.getItemAt(0).getText();
                                if (text == null || (string = text.toString()) == null) {
                                    string = "";
                                }
                                if (string.length() <= 0) {
                                    AbstractC0225R0.m539o(context2, c0214o1, "Clipboard empty");
                                } else {
                                    int selectionStart = editText3.getSelectionStart();
                                    int selectionEnd = editText3.getSelectionEnd();
                                    String string2 = editText3.getText().toString();
                                    if (selectionStart < 0 || selectionEnd < 0) {
                                        editText3.append(string);
                                    } else {
                                        String string3 = new StringBuilder(string2).replace(selectionStart, selectionEnd, string).toString();
                                        AbstractC3284h.m5897d(string3, "toString(...)");
                                        editText3.setText(string3);
                                        editText3.setSelection(selectionStart + string.length());
                                    }
                                    String string4 = editText3.getText().toString();
                                    AbstractC3284h.m5898e(string4, "<set-?>");
                                    c0214o1.f740g = string4;
                                    context2.getSharedPreferences("FlutterSharedPreferences", 0).edit().putString("flutter.feature_config_floatpin_text_" + c0214o1.f734a, c0214o1.f740g).apply();
                                    AbstractC0225R0.m539o(context2, c0214o1, "Pasted from Clipboard");
                                }
                            } else {
                                AbstractC0225R0.m539o(context2, c0214o1, "Clipboard empty");
                            }
                        } catch (Exception e4) {
                            Log.e("FloatPinManager", "Paste failed", e4);
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(textView6);
        View view5 = new View(context);
        view5.setLayoutParams(new LinearLayout.LayoutParams(m530f(context, 6.0f), -1));
        linearLayout2.addView(view5);
        C3293q c3293q = new C3293q();
        C3293q c3293q2 = new C3293q();
        C3292p c3292p = new C3292p();
        C3292p c3292p2 = new C3292p();
        C3291o c3291o = new C3291o();
        TextView textView7 = new TextView(context);
        textView7.setText("◢");
        textView7.setTextSize(11.5f);
        textView7.setTextColor(i5);
        textView7.setGravity(17);
        textView7.setBackground(m528d(context, i5));
        textView7.setPadding(m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f), m530f(context, 6.0f));
        textView7.setLayoutParams(new LinearLayout.LayoutParams(m530f(context, 26.0f), -1));
        textView7.setOnTouchListener(new ViewOnTouchListenerC0178F0(c0214o0, c3293q, c3293q2, c3292p, c3292p2, c3291o, context, iM530f, windowManager));
        linearLayout2.addView(textView7);
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    /* JADX INFO: renamed from: d */
    public static final GradientDrawable m528d(Context context, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(30, Color.red(i4), Color.green(i4), Color.blue(i4)));
        gradientDrawable.setCornerRadius(m530f(context, 8.0f));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: e */
    public static void m529e(C0214O0 c0214o0) {
        WindowManager windowManager;
        C0210N0 c0210n0 = c0214o0.f745l;
        if (c0210n0 == null || (windowManager = f807a) == null) {
            return;
        }
        try {
            windowManager.removeView(c0210n0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        c0214o0.f745l = null;
        ValueAnimator valueAnimator = c0214o0.f746m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m530f(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g */
    public static int m531g(String str) {
        switch (str.hashCode()) {
            case -1321965081:
                if (str.equals("Lavender")) {
                    return Color.parseColor("#E1BEE7");
                }
                break;
            case 83201:
                if (str.equals("Sky")) {
                    return Color.parseColor("#B3E5FC");
                }
                break;
            case 2398338:
                if (str.equals("Mint")) {
                    return Color.parseColor("#C8E6C9");
                }
                break;
            case 63373507:
                if (str.equals("Amber")) {
                    return Color.parseColor("#FFE082");
                }
                break;
        }
        return Color.parseColor("#FFE082");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: h */
    public static int m532h(String str) {
        switch (str.hashCode()) {
            case -1321965081:
                if (str.equals("Lavender")) {
                    return Color.parseColor("#6A1B9A");
                }
                break;
            case 83201:
                if (str.equals("Sky")) {
                    return Color.parseColor("#0277BD");
                }
                break;
            case 2398338:
                if (str.equals("Mint")) {
                    return Color.parseColor("#2E7D32");
                }
                break;
            case 63373507:
                if (str.equals("Amber")) {
                    return Color.parseColor("#E65100");
                }
                break;
        }
        return Color.parseColor("#E65100");
    }

    /* JADX INFO: renamed from: i */
    public static int m533i(SharedPreferences sharedPreferences, String str, int i4) {
        try {
            return sharedPreferences.getInt(str, i4);
        } catch (ClassCastException unused) {
            try {
                return (int) sharedPreferences.getLong(str, i4);
            } catch (Exception unused2) {
                return i4;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static C2239f m534j(Context context) {
        TapAccessibilityService tapAccessibilityService = TapAccessibilityService.f6868F;
        if (tapAccessibilityService != null) {
            Object systemService = tapAccessibilityService.getSystemService("window");
            AbstractC3284h.m5896c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return new C2239f((WindowManager) systemService, 2032);
        }
        WindowManager windowManager = f807a;
        if (windowManager == null) {
            Object systemService2 = context.getSystemService("window");
            AbstractC3284h.m5896c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService2;
            f807a = windowManager;
        }
        return new C2239f(windowManager, 2038);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m535k(Context context) {
        return context.getSharedPreferences("droidlab_prefs", 0).getBoolean("feature_config_floatpin_lockscreen", context.getSharedPreferences("FlutterSharedPreferences", 0).getBoolean("flutter.feature_config_floatpin_lockscreen", false));
    }

    /* JADX INFO: renamed from: l */
    public static void m536l(Context context) {
        AbstractC3284h.m5898e(context, "context");
        new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 5));
    }

    /* JADX INFO: renamed from: m */
    public static void m537m(Context context) {
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("FloatPinManager", "restoreNotes: service is inactive. Suppressing float pin restore.");
        } else if (Settings.canDrawOverlays(context)) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 4));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m538n(C0214O0 c0214o0, Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("FlutterSharedPreferences", 0).edit();
        editorEdit.putLong(AbstractC0025a.m58t("flutter.feature_config_floatpin_pos_x_", c0214o0.f734a), c0214o0.f738e);
        String str = c0214o0.f734a;
        editorEdit.putLong(AbstractC0025a.m58t("flutter.feature_config_floatpin_pos_y_", str), c0214o0.f739f);
        editorEdit.putBoolean("flutter.feature_config_floatpin_collapsed_" + str, c0214o0.f737d);
        editorEdit.putString("flutter.feature_config_floatpin_text_" + str, c0214o0.f740g);
        editorEdit.putLong("flutter.feature_config_floatpin_number_" + str, c0214o0.f735b);
        editorEdit.putString("flutter.feature_config_floatpin_color_" + str, c0214o0.f736c);
        editorEdit.putString("flutter.feature_config_floatpin_title_" + str, c0214o0.f741h);
        editorEdit.putLong("flutter.feature_config_floatpin_width_" + str, c0214o0.f742i);
        editorEdit.putLong("flutter.feature_config_floatpin_height_" + str, c0214o0.f743j);
        editorEdit.putBoolean("flutter.feature_config_floatpin_maximized_" + str, c0214o0.f744k);
        editorEdit.apply();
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
    /* JADX INFO: renamed from: o */
    public static void m539o(Context context, C0214O0 c0214o0, String str) {
        C0210N0 c0210n0 = c0214o0.f745l;
        if (c0210n0 == null) {
            return;
        }
        View viewFindViewWithTag = c0210n0.findViewWithTag("custom_toast");
        if (viewFindViewWithTag != null) {
            c0210n0.removeView(viewFindViewWithTag);
        }
        TextView textView = new TextView(context);
        textView.setTag("custom_toast");
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(m530f(context, 16.0f), m530f(context, 8.0f), m530f(context, 16.0f), m530f(context, 8.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(235, 30, 30, 30));
        gradientDrawable.setCornerRadius(m530f(context, 20.0f));
        textView.setBackground(gradientDrawable);
        textView.setElevation(m530f(context, 12.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        textView.setAlpha(0.0f);
        c0210n0.addView(textView);
        textView.animate().alpha(1.0f).setDuration(180L).withEndAction(new RunnableC0198K0(textView, c0210n0, 0)).start();
    }

    /* JADX INFO: renamed from: p */
    public static void m540p(Context context) {
        AbstractC3284h.m5898e(context, "context");
        if (!context.getSharedPreferences("droidlab_prefs", 0).getBoolean("service_active", false)) {
            Log.d("FloatPinManager", "showFloatPin: service is inactive. Suppressing float pin.");
        } else if (Settings.canDrawOverlays(context)) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0185H(context, 6));
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m541q(C0214O0 c0214o0, Context context) {
        final WindowManager windowManager;
        final C0214O0 c0214o1;
        final Context context2;
        final int i4;
        final WindowManager.LayoutParams layoutParams;
        View viewM527c;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        final C0210N0 c0210n0 = c0214o0.f745l;
        String str = c0214o0.f736c;
        if (c0210n0 == null || (windowManager = f807a) == null) {
            return;
        }
        ValueAnimator valueAnimator = c0214o0.f746m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c0214o0.f737d = !c0214o0.f737d;
        final int iM531g = m531g(str);
        final int iM532h = m532h(str);
        int iM530f = m530f(context, 12.0f);
        int iM530f2 = m530f(context, 50.0f);
        int iM530f3 = c0214o0.f742i;
        if (iM530f3 <= 0) {
            iM530f3 = m530f(context, 260.0f);
        }
        int iM530f4 = c0214o0.f743j;
        if (iM530f4 <= 0) {
            iM530f4 = m530f(context, 240.0f);
        }
        final int width = c0210n0.getWidth();
        final int height = c0210n0.getHeight();
        boolean z4 = c0214o0.f737d;
        int i5 = z4 ? (iM530f * 2) + iM530f2 : iM530f3 + (iM530f * 2);
        int i6 = iM530f * 2;
        final int i7 = z4 ? i6 + iM530f2 : i6 + iM530f4;
        ViewGroup.LayoutParams layoutParams2 = c0210n0.getLayoutParams();
        AbstractC3284h.m5896c(layoutParams2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams3 = (WindowManager.LayoutParams) layoutParams2;
        View childAt = c0210n0.getChildCount() > 0 ? c0210n0.getChildAt(0) : null;
        if (childAt == null || (viewPropertyAnimatorAnimate = childAt.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(120L)) == null) {
            c0214o1 = c0214o0;
            context2 = context;
            i4 = i5;
            layoutParams = layoutParams3;
        } else {
            i4 = i5;
            layoutParams = layoutParams3;
            c0214o1 = c0214o0;
            context2 = context;
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: D2.H0
                @Override // java.lang.Runnable
                public final void run() {
                    View viewM527c2;
                    WindowManager windowManager2 = AbstractC0225R0.f807a;
                    FrameLayout frameLayout = c0210n0;
                    frameLayout.removeAllViews();
                    C0214O0 c0214o2 = c0214o1;
                    boolean z5 = c0214o2.f737d;
                    WindowManager.LayoutParams layoutParams4 = layoutParams;
                    Context context3 = context2;
                    int i8 = iM531g;
                    if (z5) {
                        layoutParams4.flags |= 8;
                        c0214o2.f751r = null;
                        c0214o2.f752s = null;
                        c0214o2.f753t = null;
                        viewM527c2 = AbstractC0225R0.m525a(context3, i8);
                    } else {
                        layoutParams4.flags &= -9;
                        viewM527c2 = AbstractC0225R0.m527c(context3, c0214o2, i8, iM532h);
                    }
                    View view = viewM527c2;
                    view.setAlpha(0.0f);
                    frameLayout.addView(view);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(220L);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.6f));
                    valueAnimatorOfFloat.addUpdateListener(new C0190I0(layoutParams4, width, i4, height, i7, windowManager, frameLayout, 0));
                    valueAnimatorOfFloat.addListener(new C0315l(view, context3, c0214o2, 1));
                    valueAnimatorOfFloat.start();
                    c0214o2.f746m = valueAnimatorOfFloat;
                }
            });
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
                return;
            }
        }
        c0210n0.removeAllViews();
        if (c0214o1.f737d) {
            layoutParams.flags |= 8;
            viewM527c = m525a(context2, iM531g);
        } else {
            layoutParams.flags &= -9;
            viewM527c = m527c(context2, c0214o1, iM531g, iM532h);
        }
        c0210n0.addView(viewM527c);
        layoutParams.width = i4;
        layoutParams.height = i7;
        try {
            windowManager.updateViewLayout(c0210n0, layoutParams);
        } catch (Exception unused) {
        }
        m538n(c0214o1, context2);
    }
}
