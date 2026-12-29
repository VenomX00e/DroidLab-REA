package p018D2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.lightsourcelabs.droidlab.GestureDetectionService;
import com.lightsourcelabs.droidlab.R;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p005B.AbstractC0025a;
import p013C2.C0112g;
import p013C2.RunnableC0104c;
import p013C2.RunnableC0108e;
import p024E3.AbstractC0437g;
import p080R0.AbstractC1312d;
import p146h2.C2148g;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: D2.Y */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0252Y implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f1004i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1005j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f1006k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1007l;

    public /* synthetic */ ViewOnClickListenerC0252Y(LinearLayout linearLayout, C0279d3 c0279d3, C0259Z2 c0259z2) {
        this.f1004i = 7;
        this.f1005j = linearLayout;
        this.f1006k = c0279d3;
        this.f1007l = c0259z2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v40, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v80, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r14v20, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v48, types: [D2.l2, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.view.View, android.widget.ScrollView] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r4v28, types: [android.view.View, android.view.ViewGroup, android.widget.GridLayout] */
    /* JADX WARN: Type inference failed for: r4v30, types: [android.view.ViewManager, android.view.WindowManager] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4;
        View view2;
        ?? r4;
        String str;
        String upperCase;
        ?? r5;
        int i5 = this.f1004i;
        int i6 = 6;
        int i7 = 0;
        Object obj = this.f1007l;
        Object obj2 = this.f1005j;
        Object obj3 = this.f1006k;
        switch (i5) {
            case 0:
                C0291g0 c0291g0 = (C0291g0) obj3;
                LinearLayout linearLayout = (LinearLayout) obj2;
                c0291g0.m664b(false);
                Object obj4 = C0291g0.f1161p;
                Context context = linearLayout.getContext();
                AbstractC3284h.m5897d(context, "getContext(...)");
                C2148g.m4355j(context, ((C0286f0) obj).f1149b);
                if (c0291g0.m665c()) {
                    linearLayout.getHandler().postDelayed(new RunnableC0104c(5, linearLayout), 50L);
                    return;
                } else {
                    Toast.makeText(linearLayout.getContext(), R.string.clipboard_copied, 0).show();
                    return;
                }
            case 1:
                C0249X0 c0249x0 = (C0249X0) obj3;
                LinearLayout linearLayout2 = (LinearLayout) obj2;
                TextView textView = (TextView) obj;
                float f = c0249x0.f975i;
                float f4 = f > 0.85f ? 0.75f : f > 0.6f ? 0.5f : 1.0f;
                c0249x0.f975i = f4;
                linearLayout2.setAlpha(f4);
                textView.setText(((int) (f4 * 100)) + "%");
                return;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C0343q2 c0343q2 = (C0343q2) obj3;
                SharedPreferences sharedPreferences = (SharedPreferences) obj2;
                Context context2 = (Context) obj;
                c0343q2.m825x();
                c0343q2.m810b(false);
                boolean z4 = sharedPreferences.getBoolean("feature_clipboard", false);
                if (!sharedPreferences.getBoolean("service_active", false) || !z4) {
                    Toast.makeText(context2, R.string.clipboard_feature_disabled, 0).show();
                    return;
                }
                GestureDetectionService gestureDetectionService = GestureDetectionService.f6738R0;
                if (gestureDetectionService != null) {
                    gestureDetectionService.m4095E("clipboard", "TRIGGER_CLIPBOARD", null);
                    return;
                } else {
                    C0112g.m254k(c0343q2.f1668b, "TRIGGER_CLIPBOARD", null, 6);
                    return;
                }
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                C0343q2 c0343q3 = (C0343q2) obj3;
                String str2 = ((C0308j2) obj2).f1317b;
                Context context3 = (Context) obj;
                c0343q3.m825x();
                c0343q3.m810b(false);
                try {
                    if (AbstractC0437g.m1009h0(str2, "|", false)) {
                        str2 = (String) AbstractC2349l.m4552X(AbstractC0437g.m1026y0(str2, new String[]{"|"}, 6));
                    }
                    String string = AbstractC0437g.m1008E0(str2).toString();
                    if (string.length() > 0) {
                        Intent intent = new Intent(AbstractC2686a.m5197l(context3, "android.permission.CALL_PHONE") == 0 ? "android.intent.action.CALL" : "android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(string)));
                        intent.setFlags(268435456);
                        context3.startActivity(intent);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    AbstractC0025a.m60v("Failed to call contact: ", e2.getMessage(), "DroidLab.SmartSidebar");
                    return;
                }
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C0343q2 c0343q4 = (C0343q2) obj3;
                C0112g c0112g = c0343q4.f1668b;
                C0308j2 c0308j2 = (C0308j2) obj2;
                SharedPreferences sharedPreferences2 = (SharedPreferences) obj;
                c0343q4.m825x();
                c0343q4.m812d();
                c0343q4.m810b(false);
                String str3 = c0308j2.f1316a;
                String str4 = c0308j2.f1319d;
                String str5 = c0308j2.f1317b;
                int iHashCode = str3.hashCode();
                if (iHashCode != 96801) {
                    if (iHashCode != 3565976) {
                        if (iHashCode == 951526432 && str3.equals("contact")) {
                            C0112g.m254k(c0112g, "CALL_CONTACT", str5, 4);
                            return;
                        }
                    } else if (str3.equals("tool")) {
                        if (str4.length() > 0) {
                            sharedPreferences2.edit().putString("feature_config_smart_sidebar_tool_" + str5 + "_extra", str4).apply();
                        }
                        if (str4.length() == 0) {
                            String strM49k = AbstractC0025a.m49k("feature_config_smart_sidebar_tool_", str5, "_extra", sharedPreferences2, "");
                            str4 = strM49k != null ? strM49k : "";
                        }
                        String str6 = str4.length() == 0 ? null : str4;
                        GestureDetectionService gestureDetectionService2 = GestureDetectionService.f6738R0;
                        if (gestureDetectionService2 != null) {
                            gestureDetectionService2.m4095E("smart_sidebar", str5, str6);
                            return;
                        } else {
                            C0112g.m254k(c0112g, str5, str6, 4);
                            return;
                        }
                    }
                    i4 = 4;
                } else {
                    i4 = 4;
                    if (str3.equals("app")) {
                        c0343q4.m817n(str5);
                        return;
                    }
                }
                C0112g.m254k(c0112g, str5, str4, i4);
                return;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                AbstractC0196J2.m486e((Context) obj3, (String) obj2, (String) obj);
                return;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                final C0279d3 c0279d3 = (C0279d3) obj2;
                C0259Z2 c0259z2 = (C0259Z2) obj;
                Context context4 = ((FrameLayout) obj3).getContext();
                AbstractC3284h.m5897d(context4, "getContext(...)");
                AbstractC1312d.m2360F(context4);
                Context context5 = c0279d3.f1097a;
                c0279d3.m644b(false);
                Set setM646e = c0279d3.m646e();
                ArrayList arrayList = new ArrayList();
                String str7 = c0259z2.f1027d;
                if (str7.length() > 0) {
                    try {
                        JSONArray jSONArray = new JSONArray(str7);
                        int length = jSONArray.length();
                        while (i7 < length) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            String strOptString = jSONObject.optString("type", "tool");
                            int i8 = i7;
                            String strOptString2 = jSONObject.optString("value", "");
                            if (AbstractC3284h.m5894a(strOptString, "app")) {
                                AbstractC3284h.m5895b(strOptString2);
                                if (!C0279d3.m629z(strOptString2, setM646e)) {
                                    AbstractC3284h.m5895b(strOptString);
                                    AbstractC3284h.m5895b(strOptString2);
                                    String strOptString3 = jSONObject.optString("label", "");
                                    AbstractC3284h.m5897d(strOptString3, "optString(...)");
                                    String strOptString4 = jSONObject.optString("extra", "");
                                    AbstractC3284h.m5897d(strOptString4, "optString(...)");
                                    arrayList.add(new C0259Z2(strOptString, strOptString2, strOptString3, strOptString4));
                                }
                            } else {
                                AbstractC3284h.m5895b(strOptString);
                                AbstractC3284h.m5895b(strOptString2);
                                String strOptString5 = jSONObject.optString("label", "");
                                AbstractC3284h.m5897d(strOptString5, "optString(...)");
                                String strOptString6 = jSONObject.optString("extra", "");
                                AbstractC3284h.m5897d(strOptString6, "optString(...)");
                                arrayList.add(new C0259Z2(strOptString, strOptString2, strOptString5, strOptString6));
                            }
                            i7 = i8 + 1;
                            setM646e = setM646e;
                            length = length;
                            jSONArray = jSONArray;
                        }
                    } catch (Exception e4) {
                        AbstractC0025a.m60v("Error parsing folder child items: ", e4.getMessage(), "DroidLab.Taskbar");
                    }
                }
                C0318l2 c0318l2 = new C0318l2(c0279d3, context5);
                c0318l2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                c0318l2.setClickable(true);
                c0318l2.setFocusable(true);
                c0318l2.setFocusableInTouchMode(true);
                View view3 = new View(context5);
                view3.setTag("popover_scrim");
                view3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                final int i9 = 0;
                view3.setBackgroundColor(Color.argb(140, 0, 0, 0));
                view3.setOnClickListener(new View.OnClickListener() { // from class: D2.Y2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        switch (i9) {
                            case 0:
                                c0279d3.m644b(true);
                                break;
                            default:
                                c0279d3.m644b(true);
                                break;
                        }
                    }
                });
                c0318l2.addView(view3);
                int iMin = Math.min(context5.getResources().getDisplayMetrics().widthPixels - c0279d3.m645c(36.0f), c0279d3.m645c(310.0f));
                ?? linearLayout3 = new LinearLayout(context5);
                linearLayout3.setTag("popover_card");
                linearLayout3.setOrientation(1);
                linearLayout3.setClickable(true);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#FF14151C"));
                gradientDrawable.setCornerRadius(c0279d3.m645c(20.0f));
                gradientDrawable.setStroke(c0279d3.m645c(1.0f), Color.argb(20, 255, 255, 255));
                linearLayout3.setBackground(gradientDrawable);
                linearLayout3.setElevation(c0279d3.m645c(16.0f));
                linearLayout3.setClipToOutline(true);
                linearLayout3.setPadding(c0279d3.m645c(18.0f), c0279d3.m645c(16.0f), c0279d3.m645c(18.0f), c0279d3.m645c(16.0f));
                linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(iMin, -2, 17));
                ?? linearLayout4 = new LinearLayout(context5);
                linearLayout4.setOrientation(0);
                linearLayout4.setGravity(16);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = c0279d3.m645c(10.0f);
                linearLayout4.setLayoutParams(layoutParams);
                TextView textView2 = new TextView(context5);
                String str8 = c0259z2.f1026c;
                if (str8.length() == 0) {
                    str8 = "Folder";
                }
                textView2.setText(str8);
                textView2.setTextColor(-1);
                textView2.setTextSize(15.0f);
                textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
                textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout4.addView(textView2);
                TextView textView3 = new TextView(context5);
                textView3.setText(arrayList.size() + " " + (arrayList.size() == 1 ? "item" : "items"));
                textView3.setTextColor(Color.argb(180, 255, 255, 255));
                textView3.setTextSize(10.0f);
                textView3.setTypeface(Typeface.create("sans-serif-medium", 0));
                textView3.setPadding(c0279d3.m645c(6.0f), c0279d3.m645c(2.0f), c0279d3.m645c(6.0f), c0279d3.m645c(2.0f));
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(Color.argb(20, 255, 255, 255));
                float f5 = 4.0f;
                gradientDrawable2.setCornerRadius(c0279d3.m645c(4.0f));
                textView3.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.rightMargin = c0279d3.m645c(8.0f);
                textView3.setLayoutParams(layoutParams2);
                linearLayout4.addView(textView3);
                ImageView imageView = new ImageView(context5);
                int iM645c = c0279d3.m645c(22.0f);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(iM645c, iM645c));
                imageView.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
                imageView.setColorFilter(Color.argb(180, 255, 255, 255));
                final int i10 = 1;
                imageView.setOnClickListener(new View.OnClickListener() { // from class: D2.Y2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        switch (i10) {
                            case 0:
                                c0279d3.m644b(true);
                                break;
                            default:
                                c0279d3.m644b(true);
                                break;
                        }
                    }
                });
                linearLayout4.addView(imageView);
                linearLayout3.addView(linearLayout4);
                View view4 = new View(context5);
                view4.setBackgroundColor(Color.argb(15, 255, 255, 255));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, c0279d3.m645c(1.0f));
                layoutParams3.bottomMargin = c0279d3.m645c(14.0f);
                view4.setLayoutParams(layoutParams3);
                linearLayout3.addView(view4);
                if (arrayList.isEmpty()) {
                    TextView textView4 = new TextView(context5);
                    textView4.setText("No items in folder");
                    textView4.setTextColor(-7829368);
                    textView4.setTextSize(12.0f);
                    textView4.setGravity(17);
                    textView4.setPadding(0, c0279d3.m645c(20.0f), 0, c0279d3.m645c(20.0f));
                    linearLayout3.addView(textView4);
                    view2 = view3;
                    r4 = c0318l2;
                    r5 = linearLayout3;
                } else {
                    ?? scrollView = new ScrollView(context5);
                    scrollView.setVerticalScrollBarEnabled(false);
                    scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    ?? gridLayout = new GridLayout(context5);
                    gridLayout.setColumnCount(3);
                    gridLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                    int size = arrayList.size();
                    int i11 = 0;
                    int i12 = 0;
                    ?? r6 = linearLayout3;
                    while (i12 < size) {
                        Object obj5 = arrayList.get(i12);
                        int i13 = i12 + 1;
                        int i14 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC2350m.m4568F();
                            throw null;
                        }
                        C0259Z2 c0259z3 = (C0259Z2) obj5;
                        ArrayList arrayList2 = arrayList;
                        int i15 = size;
                        ?? M43e = AbstractC0025a.m43e(context5, 1, 17);
                        View view5 = view3;
                        C0318l2 c0318l3 = c0318l2;
                        M43e.setPadding(c0279d3.m645c(f5), c0279d3.m645c(6.0f), c0279d3.m645c(f5), c0279d3.m645c(6.0f));
                        GridLayout.LayoutParams layoutParams4 = new GridLayout.LayoutParams();
                        layoutParams4.width = 0;
                        layoutParams4.columnSpec = GridLayout.spec(i11 % 3, 1, 1.0f);
                        layoutParams4.setMargins(c0279d3.m645c(2.0f), c0279d3.m645c(4.0f), c0279d3.m645c(2.0f), c0279d3.m645c(4.0f));
                        M43e.setLayoutParams(layoutParams4);
                        M43e.setClickable(true);
                        M43e.setFocusable(true);
                        M43e.setOnClickListener(new ViewOnClickListenerC0252Y(M43e, c0279d3, c0259z3));
                        int iM645c2 = c0279d3.m645c(52.0f);
                        FrameLayout frameLayout = new FrameLayout(context5);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iM645c2, iM645c2);
                        layoutParams5.bottomMargin = c0279d3.m645c(4.0f);
                        layoutParams5.gravity = 1;
                        frameLayout.setLayoutParams(layoutParams5);
                        GradientDrawable gradientDrawable3 = new GradientDrawable();
                        gradientDrawable3.setShape(1);
                        ?? r30 = r6;
                        gradientDrawable3.setColor(Color.argb(35, 173, 198, 255));
                        frameLayout.setBackground(gradientDrawable3);
                        frameLayout.setClipToOutline(true);
                        String str9 = c0259z3.f1024a;
                        String str10 = c0259z3.f1026c;
                        String str11 = c0259z3.f1025b;
                        if (str9.equals("app")) {
                            Drawable drawableM631B = c0279d3.m631B(str11);
                            if (drawableM631B == null) {
                                try {
                                    drawableM631B = context5.getPackageManager().getApplicationIcon(AbstractC0437g.m1006C0(str11, "#user_"));
                                } catch (Exception unused) {
                                    drawableM631B = null;
                                }
                            }
                            ImageView imageView2 = new ImageView(context5);
                            if (drawableM631B != null) {
                                imageView2.setImageDrawable(drawableM631B);
                            } else {
                                imageView2.setImageResource(android.R.drawable.sym_def_app_icon);
                            }
                            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            frameLayout.addView(imageView2);
                            break;
                        } else if (str9.equals("contact")) {
                            if (str10.length() > 0) {
                                String strValueOf = String.valueOf(AbstractC0437g.m1011j0(str10));
                                AbstractC3284h.m5896c(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                                AbstractC3284h.m5897d(upperCase, "toUpperCase(...)");
                            } else {
                                upperCase = "?";
                            }
                            TextView textView5 = new TextView(context5);
                            textView5.setText(upperCase);
                            textView5.setTextColor(Color.parseColor("#ADC6FF"));
                            textView5.setTextSize(18.0f);
                            textView5.setGravity(17);
                            textView5.setTypeface(Typeface.create("sans-serif-bold", 1));
                            textView5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            frameLayout.addView(textView5);
                        } else {
                            Drawable drawableM655r = c0279d3.m655r(context5, str11, c0259z3.f1027d);
                            if (drawableM655r != null) {
                                ImageView imageView3 = new ImageView(context5);
                                imageView3.setImageDrawable(drawableM655r);
                                int i16 = (int) (iM645c2 * 0.52f);
                                imageView3.setLayoutParams(new FrameLayout.LayoutParams(i16, i16, 17));
                                if (!AbstractC3284h.m5894a(str11, "CALMSCREEN_FILTER") && !AbstractC3284h.m5894a(str11, "LAUNCH_APP") && !AbstractC3284h.m5894a(str11, "LAUNCH_SHORTCUT")) {
                                    imageView3.setColorFilter(Color.parseColor("#ADC6FF"));
                                }
                                frameLayout.addView(imageView3);
                            } else {
                                Integer numM624d = C0279d3.m624d(str11);
                                if (numM624d != null) {
                                    char[] chars = Character.toChars(numM624d.intValue());
                                    AbstractC3284h.m5897d(chars, "toChars(...)");
                                    str = new String(chars);
                                } else {
                                    str = null;
                                }
                                if (c0279d3.m648g() == null || str == null) {
                                    ImageView imageView4 = new ImageView(context5);
                                    int i17 = (int) (iM645c2 * 0.5f);
                                    imageView4.setLayoutParams(new FrameLayout.LayoutParams(i17, i17, 17));
                                    imageView4.setImageResource(android.R.drawable.ic_menu_agenda);
                                    imageView4.setColorFilter(Color.parseColor("#ADC6FF"));
                                    frameLayout.addView(imageView4);
                                } else {
                                    TextView textView6 = new TextView(context5);
                                    textView6.setText(str);
                                    textView6.setTypeface(c0279d3.m648g());
                                    textView6.setTextSize(0, c0279d3.m645c(22.0f));
                                    textView6.setGravity(17);
                                    textView6.setTextColor(Color.parseColor("#ADC6FF"));
                                    textView6.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                    frameLayout.addView(textView6);
                                }
                            }
                        }
                        M43e.addView(frameLayout);
                        TextView textView7 = new TextView(context5);
                        if (str10.length() == 0) {
                            str10 = str11;
                        }
                        textView7.setText(str10);
                        textView7.setTextColor(-1);
                        textView7.setTextSize(9.5f);
                        textView7.setMaxLines(1);
                        textView7.setEllipsize(TextUtils.TruncateAt.END);
                        textView7.setGravity(17);
                        textView7.setTypeface(Typeface.create("sans-serif-medium", 0));
                        textView7.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        M43e.addView(textView7);
                        gridLayout.addView(M43e);
                        arrayList = arrayList2;
                        i11 = i14;
                        view3 = view5;
                        size = i15;
                        i12 = i13;
                        c0318l2 = c0318l3;
                        r6 = r30;
                        f5 = 4.0f;
                    }
                    C0318l2 c0318l4 = c0318l2;
                    view2 = view3;
                    scrollView.addView(gridLayout);
                    ?? r7 = r6;
                    r7.addView(scrollView);
                    r4 = c0318l4;
                    r5 = r7;
                }
                r4.addView(r5);
                View view6 = view2;
                view6.setAlpha(0.0f);
                r5.setScaleX(0.88f);
                r5.setScaleY(0.88f);
                r5.setAlpha(0.0f);
                try {
                    c0279d3.f1099c.addView(r4, new WindowManager.LayoutParams(-1, -1, 2038, 288, -3));
                    c0279d3.f1112p = r4;
                    view6.animate().alpha(1.0f).setDuration(180L).start();
                    r5.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
                    return;
                } catch (Exception e5) {
                    AbstractC0025a.m60v("Failed to add folder popover: ", e5.getMessage(), "DroidLab.Taskbar");
                    return;
                }
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                LinearLayout linearLayout5 = (LinearLayout) obj2;
                C0279d3 c0279d4 = (C0279d3) obj3;
                C0259Z2 c0259z4 = (C0259Z2) obj;
                Context context6 = linearLayout5.getContext();
                AbstractC3284h.m5897d(context6, "getContext(...)");
                AbstractC1312d.m2360F(context6);
                c0279d4.m644b(true);
                String str12 = c0259z4.f1024a;
                String str13 = c0259z4.f1025b;
                int iHashCode2 = str12.hashCode();
                if (iHashCode2 == 96801) {
                    if (str12.equals("app")) {
                        c0279d4.m630A(str13);
                        return;
                    }
                    return;
                }
                if (iHashCode2 == 3565976) {
                    if (str12.equals("tool")) {
                        C0112g c0112g2 = c0279d4.f1098b;
                        String str14 = c0259z4.f1027d;
                        C0112g.m254k(c0112g2, str13, str14.length() == 0 ? null : str14, 4);
                        return;
                    }
                    return;
                }
                if (iHashCode2 == 951526432 && str12.equals("contact")) {
                    Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str13));
                    intent2.addFlags(268435456);
                    linearLayout5.getContext().startActivity(intent2);
                    return;
                }
                return;
            default:
                FrameLayout frameLayout2 = (FrameLayout) obj3;
                ComponentCallbacks2C0314k3 componentCallbacks2C0314k3 = (ComponentCallbacks2C0314k3) obj2;
                frameLayout2.setClickable(false);
                componentCallbacks2C0314k3.m688l();
                frameLayout2.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(160L).setInterpolator(new AccelerateInterpolator()).withEndAction(new RunnableC0108e((WindowManager) obj, frameLayout2, componentCallbacks2C0314k3, i6)).start();
                return;
        }
    }

    public /* synthetic */ ViewOnClickListenerC0252Y(Object obj, Object obj2, Object obj3, int i4) {
        this.f1004i = i4;
        this.f1006k = obj;
        this.f1005j = obj2;
        this.f1007l = obj3;
    }
}
