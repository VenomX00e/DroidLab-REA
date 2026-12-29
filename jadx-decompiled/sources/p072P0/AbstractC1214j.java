package p072P0;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: P0.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1214j {
    /* JADX INFO: renamed from: a */
    public static AudioAttributes m2168a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public static AudioAttributes.Builder m2169b() {
        return new AudioAttributes.Builder();
    }

    /* JADX INFO: renamed from: c */
    public static AudioAttributes.Builder m2170c(AudioAttributes.Builder builder, int i4) {
        return builder.setContentType(i4);
    }

    /* JADX INFO: renamed from: d */
    public static AudioAttributes.Builder m2171d(AudioAttributes.Builder builder, int i4) {
        return builder.setLegacyStreamType(i4);
    }

    /* JADX INFO: renamed from: e */
    public static AudioAttributes.Builder m2172e(AudioAttributes.Builder builder, int i4) {
        return builder.setUsage(i4);
    }
}
