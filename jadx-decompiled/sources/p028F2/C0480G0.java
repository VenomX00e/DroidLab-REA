package p028F2;

import p043I3.AbstractC0860G;
import p043I3.C0870Q;
import p152i3.C2239f;

/* JADX INFO: renamed from: F2.G0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0480G0 {

    /* JADX INFO: renamed from: a */
    public static final C0870Q f2243a;

    /* JADX INFO: renamed from: b */
    public static final C0870Q f2244b;

    /* JADX INFO: renamed from: c */
    public static long f2245c;

    static {
        C0870Q c0870qM1659a = AbstractC0860G.m1659a(null);
        f2243a = c0870qM1659a;
        f2244b = c0870qM1659a;
    }

    /* JADX INFO: renamed from: a */
    public static final C2239f m1069a(int i4) {
        if (i4 == 0) {
            return new C2239f("Clear", "☀️");
        }
        if (i4 == 1 || i4 == 2) {
            return new C2239f("Partly cloudy", "🌤️");
        }
        if (i4 == 3) {
            return new C2239f("Overcast", "☁️");
        }
        if (i4 == 45 || i4 == 48) {
            return new C2239f("Fog", "🌫️");
        }
        if (51 <= i4 && i4 < 58) {
            return new C2239f("Drizzle", "🌦️");
        }
        if (61 <= i4 && i4 < 68) {
            return new C2239f("Rain", "🌧️");
        }
        if (71 <= i4 && i4 < 78) {
            return new C2239f("Snow", "🌨️");
        }
        if (80 <= i4 && i4 < 83) {
            return new C2239f("Showers", "🌧️");
        }
        if (i4 == 85 || i4 == 86) {
            return new C2239f("Snow showers", "🌨️");
        }
        return (95 > i4 || i4 >= 100) ? new C2239f("—", "🌡️") : new C2239f("Thunderstorm", "⛈️");
    }
}
