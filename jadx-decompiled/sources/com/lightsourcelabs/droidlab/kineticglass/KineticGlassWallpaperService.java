package com.lightsourcelabs.droidlab.kineticglass;

import android.service.wallpaper.WallpaperService;
import p042I2.SharedPreferencesOnSharedPreferenceChangeListenerC0851e;

/* JADX INFO: loaded from: classes.dex */
public final class KineticGlassWallpaperService extends WallpaperService {

    /* JADX INFO: renamed from: i */
    public static final String[] f6905i = {"uTexture", "uDockTexture", "uResolution", "uTextureScale", "uTime", "uTilt", "uPageOffset", "uDockEnabled", "uDock", "uGlass", "uGrain", "uHighlight", "uHomeEffect", "uHomeIntensity", "uQuality", "uReaction", "uDockImageEnabled", "uDockImage", "uDockTextureAspect", "uDockImageEffect", "uDockImageEffectIntensity"};

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new SharedPreferencesOnSharedPreferenceChangeListenerC0851e(this);
    }
}
