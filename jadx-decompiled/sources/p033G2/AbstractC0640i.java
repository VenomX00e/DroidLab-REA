package p033G2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p018D2.C0165C;
import p156j3.AbstractC2350m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: G2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0640i {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f2669a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f2670b;

    static {
        AbstractC2350m.m4592u(new C0638g("gingerbread", "Gingerbread", "classic_crt", "crt_power_down", "subtle", 380L, "center"), new C0638g("ics", "ICS", "classic_crt", "crt_power_down", "subtle", 280L, "center"), new C0638g("cyberpunk", "Cyberpunk", "digital_disintegration", "scifi_shutdown", "medium", 400L, "center"), new C0638g("terminal", "Terminal", "old_computer", "digital_shutdown", "subtle", 350L, "bottom_center"), new C0638g("singularity", "Singularity", "black_hole", "scifi_shutdown", "medium", 450L, "center"), new C0638g("cinematic", "Cinematic", "light_leak", "vhs_power_down", "subtle", 380L, "center"), new C0638g("minimal", "Minimal", "minimal_scale", "none", "subtle", 260L, "center"), new C0638g("chaos", "Chaos", "classic_crt", "mechanical_click", "medium", 350L, "center"));
        f2669a = new LinkedHashMap();
        f2670b = new ArrayList();
        m1238b("classic_crt", "Classic CRT", "Retro", "Iconic Gingerbread/ICS phosphor beam collapse into a center dot.", new C0165C(8));
        m1238b("crt_scanline", "CRT Scanline", "Retro", "Phosphor scanlines intensify and squeeze vertically to center.", new C0165C(10));
        m1238b("analog_static", "Analog Static", "Retro", "Analog RF noise and horizontal scanline jitter.", new C0165C(22));
        m1238b("vhs_shutdown", "VHS Shutdown", "Retro", "Chromatic aberration, tracking tear bar, and tape collapse.", new C0165C(23));
        m1238b("pixel_crt", "Pixel CRT", "Retro", "Screen becomes coarse mosaic pixels and collapses to void.", new C0165C(24));
        m1238b("old_computer", "Old Computer", "Retro", "Green phosphor terminal scanline drop and fade.", new C0165C(25));
        m1238b("black_hole", "Black Hole", "Sci-Fi", "Singularity gravitational pull with luminous accretion ring.", new C0165C(26));
        m1238b("quantum_collapse", "Quantum Collapse", "Sci-Fi", "0.92x scale-down with soft vignette and corner expansion.", new C0165C(27));
        m1238b("hologram_shutdown", "Hologram Shutdown", "Sci-Fi", "RGB holographic channel separation and raster flicker.", new C0165C(28));
        m1238b("energy_core", "Energy Core", "Sci-Fi", "Display contracts toward a glowing central plasma core.", new C0165C(29));
        m1238b("digital_disintegration", "Digital Disintegration", "Sci-Fi", "Digital binary matrix blocks accelerating to void.", new C0165C(19));
        m1238b("cyber_grid", "Cyber Grid", "Sci-Fi", "3D perspective grid lines converging to vanishing horizon.", new C0639h(0));
        m1238b("scanner_sweep", "Scanner Sweep", "Sci-Fi", "High-intensity neon laser beam clearing display to black.", new C0639h(1));
        m1238b("teleport", "Teleport", "Sci-Fi", "Vertical particle compression beam flash into nothingness.", new C0639h(2));
        m1238b("circular_iris", "Circular Iris", "Geometric", "Camera aperture circular mask contracting to focus point.", new C0639h(3));
        m1238b("radial_shutter", "Radial Shutter", "Geometric", "Segmented rotating aperture blades closing inward.", new C0639h(4));
        m1238b("horizontal_blinds", "Horizontal Blinds", "Geometric", "Venetian blinds rotating simultaneously into blackness.", new C0639h(5));
        m1238b("vertical_blinds", "Vertical Blinds", "Geometric", "Vertical slat blinds closing from left and right.", new C0639h(6));
        m1238b("four_way_collapse", "Four-Way Collapse", "Geometric", "Four viewport boundaries converging symmetrically to center.", new C0639h(7));
        m1238b("diamond_collapse", "Diamond Collapse", "Geometric", "Diamond rhombus mask contracting toward center.", new C0165C(9));
        m1238b("pixel_dissolve", "Pixel Dissolve", "Geometric", "Deterministic Bayer matrix pixel fade.", new C0165C(11));
        m1238b("minimal_scale", "Minimal Scale & Fade", "Geometric", "Subtle 0.96x exponential fade with corner expansion.", new C0165C(12));
        m1238b("curtain_close", "Curtain Close", "Cinematic", "Theatrical velvet curtains glide from sides to center.", new C0165C(13));
        m1238b("page_fold", "Page Fold", "Cinematic", "3D diagonal origami curl fold with realistic lighting.", new C0165C(14));
        m1238b("thermal_burnout", "Thermal Burnout", "Cinematic", "Infrared thermal solarization cooling down to ash black.", new C0165C(15));
        m1238b("glass_shatter", "Glass Shatter", "Cinematic", "Geometric polygon glass shards fracture outward.", new C0165C(16));
        m1238b("ink_spread", "Ink Spread", "Cinematic", "Organic fluid ink dispersion consuming display in black.", new C0165C(17));
        m1238b("liquid_drain", "Liquid Drain", "Cinematic", "Liquid meniscus drops downward like a draining reservoir.", new C0165C(18));
        m1238b("light_leak", "Light Leak", "Cinematic", "Cinematic anamorphic flare extinguishing into darkness.", new C0165C(20));
        m1238b("starfield_collapse", "Starfield Collapse", "Cinematic", "Glowing stars pulled inward into central singularity.", new C0165C(21));
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC0632a m1237a(String str) {
        AbstractC3284h.m5898e(str, "id");
        LinkedHashMap linkedHashMap = f2669a;
        InterfaceC3202a interfaceC3202a = (InterfaceC3202a) linkedHashMap.get(str);
        if (interfaceC3202a == null) {
            Object obj = linkedHashMap.get("classic_crt");
            AbstractC3284h.m5895b(obj);
            interfaceC3202a = (InterfaceC3202a) obj;
        }
        return (AbstractC0632a) interfaceC3202a.mo135a();
    }

    /* JADX INFO: renamed from: b */
    public static void m1238b(String str, String str2, String str3, String str4, InterfaceC3202a interfaceC3202a) {
        f2669a.put(str, interfaceC3202a);
        f2670b.add(new C0635d(str, str2, str3, str4));
    }
}
