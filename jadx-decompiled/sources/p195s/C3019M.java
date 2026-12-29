package p195s;

import android.content.Context;
import android.widget.EdgeEffect;
import p080R0.AbstractC1312d;

/* JADX INFO: renamed from: s.M */
/* JADX INFO: loaded from: classes.dex */
public final class C3019M extends EdgeEffect {

    /* JADX INFO: renamed from: a */
    public final float f10367a;

    /* JADX INFO: renamed from: b */
    public float f10368b;

    public C3019M(Context context) {
        super(context);
        this.f10367a = AbstractC1312d.m2374b(context).f3534i * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i4) {
        this.f10368b = 0.0f;
        super.onAbsorb(i4);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f4) {
        this.f10368b = 0.0f;
        super.onPull(f, f4);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f10368b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        this.f10368b = 0.0f;
        super.onPull(f);
    }
}
