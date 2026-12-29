package com.lightsourcelabs.droidlab;

import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import p005B.AbstractC0025a;
import p013C2.RunnableC0104c;

/* JADX INFO: loaded from: classes.dex */
public final class DroidLabTileService extends TileService {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f6734i = 0;

    /* JADX INFO: renamed from: a */
    public final void m4087a() {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        boolean z4 = GestureDetectionService.f6738R0 != null;
        qsTile.setState(z4 ? 2 : 1);
        qsTile.setLabel("DroidLab Service");
        if (Build.VERSION.SDK_INT >= 29) {
            qsTile.setSubtitle(z4 ? "Active" : "Off");
        }
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        if (GestureDetectionService.f6738R0 != null) {
            Intent intent = new Intent(this, (Class<?>) GestureDetectionService.class);
            intent.setAction("ACTION_STOP");
            startService(intent);
        } else {
            Intent intent2 = new Intent(this, (Class<?>) GestureDetectionService.class);
            intent2.setAction("ACTION_START");
            try {
                startForegroundService(intent2);
            } catch (Exception e2) {
                AbstractC0025a.m54p("Failed to start service from tile: ", e2.getMessage(), "DroidLabTile", e2);
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0104c(2, this), 300L);
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        m4087a();
    }
}
