package p069O2;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.C2294i;
import p038H3.C0770c;
import p152i3.C2246m;
import p159k1.C2412i;
import p162l.ViewOnClickListenerC2476d0;

/* JADX INFO: renamed from: O2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1173j extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4371a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4372b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1173j(Object obj, Handler handler, int i4) {
        super(handler);
        this.f4371a = i4;
        this.f4372b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f4371a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z4, Uri uri) {
        switch (this.f4371a) {
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2294i c2294i = (C2294i) this.f4372b;
                if (!c2294i.f7962t) {
                    if (Settings.Global.getFloat(c2294i.f7948f, "transition_animation_scale", 1.0f) == 0.0f) {
                        c2294i.f7953k |= 4;
                    } else {
                        c2294i.f7953k &= -5;
                    }
                    ((FlutterJNI) c2294i.f7944b.f99k).setAccessibilityFeatures(c2294i.f7953k);
                    break;
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((C0770c) this.f4372b).mo1552q(C2246m.f7694a);
                break;
            default:
                super.onChange(z4, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1173j(ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0) {
        super(new Handler());
        this.f4371a = 1;
        this.f4372b = viewOnClickListenerC2476d0;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z4) {
        Cursor cursor;
        switch (this.f4371a) {
            case 0:
                super.onChange(z4);
                C1176m c1176m = (C1176m) this.f4372b;
                if (c1176m.f4393p != null) {
                    c1176m.m2122c();
                    break;
                }
                break;
            case 1:
                ViewOnClickListenerC2476d0 viewOnClickListenerC2476d0 = (ViewOnClickListenerC2476d0) this.f4372b;
                if (viewOnClickListenerC2476d0.f7222j && (cursor = viewOnClickListenerC2476d0.f7223k) != null && !cursor.isClosed()) {
                    viewOnClickListenerC2476d0.f7221i = viewOnClickListenerC2476d0.f7223k.requery();
                    break;
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                onChange(z4, null);
                break;
            default:
                super.onChange(z4);
                break;
        }
    }
}
