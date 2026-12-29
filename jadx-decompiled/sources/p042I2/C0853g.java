package p042I2;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.SurfaceHolder;
import com.lightsourcelabs.droidlab.kineticglass.KineticGlassWallpaperService;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import p156j3.AbstractC2360w;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0853g {

    /* JADX INFO: renamed from: a */
    public final int f3354a;

    /* JADX INFO: renamed from: b */
    public final int f3355b;

    /* JADX INFO: renamed from: c */
    public EGLDisplay f3356c;

    /* JADX INFO: renamed from: d */
    public final EGLContext f3357d;

    /* JADX INFO: renamed from: e */
    public final EGLSurface f3358e;

    /* JADX INFO: renamed from: f */
    public final int f3359f;

    /* JADX INFO: renamed from: g */
    public int f3360g;

    /* JADX INFO: renamed from: h */
    public int f3361h;

    /* JADX INFO: renamed from: i */
    public float f3362i;

    /* JADX INFO: renamed from: j */
    public float f3363j;

    /* JADX INFO: renamed from: k */
    public float f3364k;

    /* JADX INFO: renamed from: l */
    public final int f3365l;

    /* JADX INFO: renamed from: m */
    public final HashMap f3366m;

    /* JADX INFO: renamed from: n */
    public final FloatBuffer f3367n;

    public C0853g(SurfaceHolder surfaceHolder, int i4, int i5) {
        this.f3354a = i4;
        this.f3355b = i5;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        AbstractC3284h.m5897d(eGLDisplay, "EGL_NO_DISPLAY");
        this.f3356c = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        AbstractC3284h.m5897d(eGLContext, "EGL_NO_CONTEXT");
        this.f3357d = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        AbstractC3284h.m5897d(eGLSurface, "EGL_NO_SURFACE");
        this.f3358e = eGLSurface;
        this.f3362i = 1.0f;
        this.f3363j = 1.0f;
        this.f3364k = 1.0f;
        this.f3365l = -1;
        HashMap map = new HashMap();
        this.f3366m = map;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        this.f3367n = floatBufferAsFloatBuffer;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC3284h.m5897d(eGLDisplayEglGetDisplay, "eglGetDisplay(...)");
        this.f3356c = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!EGL14.eglInitialize(this.f3356c, new int[2], 0, new int[2], 0)) {
            throw new IllegalStateException("Check failed.");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f3356c, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Check failed.");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f3356c, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        AbstractC3284h.m5897d(eGLContextEglCreateContext, "eglCreateContext(...)");
        this.f3357d = eGLContextEglCreateContext;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f3356c, eGLConfig, surfaceHolder.getSurface(), new int[]{12344}, 0);
        AbstractC3284h.m5897d(eGLSurfaceEglCreateWindowSurface, "eglCreateWindowSurface(...)");
        this.f3358e = eGLSurfaceEglCreateWindowSurface;
        if (!EGL14.eglMakeCurrent(this.f3356c, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext)) {
            throw new IllegalStateException("Check failed.");
        }
        int iM1638a = m1638a(35633, "\n            attribute vec2 aPosition;\n            varying vec2 vUv;\n            void main() {\n                vUv = vec2(aPosition.x * .5 + .5, .5 - aPosition.y * .5);\n                gl_Position = vec4(aPosition, 0.0, 1.0);\n            }\n        ");
        int iM1638a2 = m1638a(35632, "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            uniform sampler2D uDockTexture;\n            uniform vec2 uResolution;\n            uniform vec2 uTextureScale;\n            uniform float uTime;\n            uniform vec2 uTilt;\n            uniform float uPageOffset;\n            uniform float uDockEnabled;\n            uniform vec4 uDock;\n            uniform vec4 uGlass;\n            uniform float uGrain;\n            uniform float uHighlight;\n            uniform int uHomeEffect;\n            uniform float uHomeIntensity;\n            uniform int uQuality;\n            uniform float uReaction;\n            uniform float uDockImageEnabled;\n            uniform vec4 uDockImage;\n            uniform float uDockTextureAspect;\n            uniform int uDockImageEffect;\n            uniform float uDockImageEffectIntensity;\n            varying vec2 vUv;\n\n            float hash(vec2 p) { return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453); }\n            float roundedBox(vec2 p, vec2 b, float r) {\n                vec2 q = abs(p) - b + r;\n                return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;\n            }\n            vec2 sourceUv(vec2 uv) {\n                return clamp((uv - .5) * uTextureScale + .5, .001, .999);\n            }\n            vec3 wallpaper(vec2 uv) { return texture2D(uTexture, sourceUv(uv)).rgb; }\n            vec3 saturateColor(vec3 c, float amount) {\n                float l = dot(c, vec3(.2126, .7152, .0722));\n                return mix(vec3(l), c, amount);\n            }\n            vec3 blurSample(vec2 uv, float radius) {\n                if (radius <= .001) return wallpaper(uv);\n                vec2 px = vec2(1.0) / uResolution;\n                float maxDist = (2.0 + radius * 16.0);\n                vec3 accum = wallpaper(uv) * 1.0;\n                float totalWeight = 1.0;\n                int taps = (uQuality == 0) ? 8 : 16;\n                for (int i = 0; i < 16; i++) {\n                    if (i >= taps) break;\n                    float fi = float(i);\n                    float angle = fi * 2.39996323;\n                    float dist = sqrt((fi + 0.5) / float(taps));\n                    vec2 offset = vec2(cos(angle), sin(angle)) * dist * px * maxDist;\n                    float weight = exp(-2.2 * dist * dist);\n                    accum += wallpaper(clamp(uv + offset, .001, .999)) * weight;\n                    totalWeight += weight;\n                }\n                return accum / totalWeight;\n            }\n            vec2 homeUv(vec2 uv) {\n                float k = uHomeIntensity;\n                if (uHomeEffect == 1) {\n                    float aspect = uResolution.x / uResolution.y;\n                    vec2 p = (uv - vec2(.5, .72)) * vec2(aspect, 1.0);\n                    float radial = length(p);\n                    float theta = atan(p.x, -p.y);\n                    float ray = sin(theta * 36.0 + radial * 8.0 - uTime * .48);\n                    float envelope = smoothstep(.025, .62, radial);\n                    vec2 tangent = normalize(vec2(-p.y, p.x) + .0001);\n                    uv += vec2(tangent.x / aspect, tangent.y) * ray * (.004 + .013 * envelope) * k;\n                    uv += vec2(p.x / aspect, p.y) * sin(theta * 18.0 - uTime * .28) * .006 * k;\n                } else if (uHomeEffect == 2) {\n                    float flow = uv.x + sin(uv.y * 5.4 + uTime * .18) * .055;\n                    flow += sin(uv.y * 11.3 - uTime * .12) * .014;\n                    float phase = flow * 87.9646;\n                    uv.x += sin(phase) * .018 * k;\n                    uv.y += cos(phase) * .003 * k;\n                } else if (uHomeEffect == 3) {\n                    float slatPhase = uv.x * 62.83185;\n                    uv.x += sin(slatPhase) * .018 * k;\n                }\n                return clamp(uv, .001, .999);\n            }\n            void main() {\n                vec2 uv = vUv;\n                vec2 baseUv = homeUv(uv + vec2(uPageOffset * .012, 0.0));\n                vec3 color = wallpaper(baseUv);\n                if (uHomeEffect == 2) {\n                    float flow = uv.x + sin(uv.y * 5.4 + uTime * .18) * .055;\n                    flow += sin(uv.y * 11.3 - uTime * .12) * .014;\n                    float ridge = pow(abs(cos(flow * 87.9646)), 4.0);\n                    color *= 1.0 + (ridge * .19 - .1) * uHomeIntensity;\n                } else if (uHomeEffect == 1) {\n                    float aspect = uResolution.x / uResolution.y;\n                    vec2 flareP = (uv - vec2(.5, .72)) * vec2(aspect, 1.0);\n                    float theta = atan(flareP.x, -flareP.y);\n                    float ray = .5 + .5 * sin(theta * 36.0 + length(flareP) * 8.0 - uTime * .48);\n                    color *= 1.0 + (pow(ray, 5.0) * .22 - .12) * uHomeIntensity;\n                } else if (uHomeEffect == 3) {\n                    float slatPhase = uv.x * 62.83185;\n                    float softRidge = pow(abs(cos(slatPhase)), 4.0);\n                    color *= 1.0 + (softRidge * .19 - .1) * uHomeIntensity;\n                } else if (uHomeEffect == 4) {\n                    vec2 blurUv = vec2(.5) + (uv - vec2(.5)) * (1.0 - .018 * uHomeIntensity);\n                    color = blurSample(clamp(blurUv, .001, .999), 1.65 * uHomeIntensity);\n                    color = saturateColor(color, 1.0 - .06 * uHomeIntensity);\n                    color = mix(color, vec3(.92, .96, 1.0), .035 * uHomeIntensity);\n                }\n\n                float aspect = uResolution.x / uResolution.y;\n                vec2 center = vec2(.5, 1.0 - uDock.z - uDock.y * .5);\n                vec2 halfSize = vec2(uDock.x * .5, uDock.y * .5);\n                vec2 p = vec2((uv.x - center.x) * aspect, uv.y - center.y);\n                vec2 b = vec2(halfSize.x * aspect, halfSize.y);\n                float radius = min(b.x, b.y) * mix(.08, 1.0, uDock.w);\n                float d = roundedBox(p, b, radius);\n                if (uDockEnabled > .5 && d <= 0.0) {\n                    if (uDockImageEnabled > .5) {\n                        vec2 localUv = (uv - (center - halfSize)) / (halfSize * 2.0);\n                        float dockAspect = (uResolution.x * uDock.x) /\n                            max(uResolution.y * uDock.y, .001);\n                        vec2 span = vec2(1.0);\n                        if (uDockTextureAspect > dockAspect) {\n                            span.x = dockAspect / uDockTextureAspect;\n                        } else {\n                            span.y = uDockTextureAspect / dockAspect;\n                        }\n                        span /= max(uDockImage.z, 1.0);\n                        vec2 artworkUv = vec2(.5) + (localUv - vec2(.5)) * span;\n                        artworkUv += uDockImage.xy * (vec2(1.0) - span) * .5;\n                        vec2 sampleUv = clamp(artworkUv, .002, .998);\n                        float k = uDockImageEffectIntensity;\n\n                        if (uDockImageEffect == 7) {\n                            vec2 px = vec2(1.0) / uResolution;\n                            vec3 accum = texture2D(uDockTexture, sampleUv).rgb;\n                            float totalW = 1.0;\n                            for (int bi = 1; bi <= 5; bi++) {\n                                float fbi = float(bi);\n                                float rad = fbi * 2.8 * k;\n                                accum += texture2D(uDockTexture, clamp(sampleUv + vec2(rad * px.x, 0.0), .002, .998)).rgb;\n                                accum += texture2D(uDockTexture, clamp(sampleUv - vec2(rad * px.x, 0.0), .002, .998)).rgb;\n                                accum += texture2D(uDockTexture, clamp(sampleUv + vec2(0.0, rad * px.y), .002, .998)).rgb;\n                                accum += texture2D(uDockTexture, clamp(sampleUv - vec2(0.0, rad * px.y), .002, .998)).rgb;\n                                totalW += 4.0;\n                            }\n                            color = accum / totalW;\n                        } else if (uDockImageEffect == 5) {\n                            vec2 blockCount = vec2(36.0, 10.0) / max(0.2, k);\n                            vec2 pixelUv = floor(sampleUv * blockCount) / blockCount;\n                            color = texture2D(uDockTexture, clamp(pixelUv, .002, .998)).rgb;\n                        } else {\n                            color = texture2D(uDockTexture, sampleUv).rgb;\n                        }\n\n                        if (uDockImageEffect == 1) {\n                            color = mix(color, vec3(dot(color, vec3(.2126, .7152, .0722))), .15 * k);\n                            color = color * (1.0 + .18 * k) + vec3(.04, .05, .08) * k;\n                        } else if (uDockImageEffect == 2) {\n                            float louvers = pow(abs(cos(localUv.x * 62.83185)), 3.5);\n                            color *= 1.0 + (louvers * .42 - .18) * k;\n                        } else if (uDockImageEffect == 3) {\n                            vec2 dotCoord = fract(localUv * vec2(48.0, 14.0)) - vec2(.5);\n                            float dist = length(dotCoord);\n                            float dotMask = smoothstep(.42, .32, dist);\n                            color = mix(color * .35, color * 1.25, dotMask * k + (1.0 - k));\n                        } else if (uDockImageEffect == 4) {\n                            vec2 htCoord = fract(localUv * vec2(38.0, 12.0)) - vec2(.5);\n                            float luma = dot(color, vec3(.2126, .7152, .0722));\n                            float htMask = smoothstep(luma * .45, luma * .45 - .08, length(htCoord));\n                            color = mix(color, mix(vec3(0.0), vec3(1.0), htMask), .65 * k);\n                        } else if (uDockImageEffect == 6) {\n                            float luma = dot(color, vec3(.2126, .7152, .0722));\n                            float dither = fract(sin(dot(floor(localUv * vec2(96.0, 32.0)), vec2(12.9898, 78.233))) * 43758.5453);\n                            float bw = step(dither * .75 + .12, luma);\n                            color = mix(color, vec3(bw), .88 * k);\n                        } else if (uDockImageEffect == 8) {\n                            float luma = dot(color, vec3(.2126, .7152, .0722));\n                            vec3 noir = vec3(pow(luma, 1.25) * 1.1);\n                            color = mix(color, noir, k);\n                        } else if (uDockImageEffect == 9) {\n                            color = saturateColor(color, 1.0 + .9 * k);\n                            color = pow(color, vec3(1.0 - .15 * k));\n                        } else if (uDockImageEffect == 10) {\n                            float luma = dot(color, vec3(.2126, .7152, .0722));\n                            vec3 darkTone = vec3(.04, .06, .12);\n                            vec3 lightTone = vec3(.68, .78, 1.0);\n                            vec3 duo = mix(darkTone, lightTone, luma);\n                            color = mix(color, duo, .85 * k);\n                        } else if (uDockImageEffect == 11) {\n                            float vignette = 1.0 - length(localUv - vec2(.5)) * 1.1;\n                            color *= clamp(vignette, .2, 1.0) * (1.0 - .35 * k);\n                        }\n\n                        color *= 1.0 - clamp(uDockImage.w, 0.0, .7);\n                    } else {\n                    float epsilon = .002;\n                    vec2 lensNormal = normalize(vec2(\n                        roundedBox(p + vec2(epsilon, 0.0), b, radius) - roundedBox(p - vec2(epsilon, 0.0), b, radius),\n                        roundedBox(p + vec2(0.0, epsilon), b, radius) - roundedBox(p - vec2(0.0, epsilon), b, radius)\n                    ) + vec2(.0001));\n                    float meniscusWidth = max(.014, min(b.x, b.y) * .78);\n                    float edgeDepth = clamp(-d / meniscusWidth, 0.0, 1.0);\n                    float meniscus = pow(1.0 - smoothstep(0.0, 1.0, edgeDepth), 1.25);\n                    float innerCaustic = exp(-pow((edgeDepth - .3) * 6.5, 2.0));\n                    float refractionBand = clamp(meniscus * .9 + innerCaustic * .28, 0.0, 1.0);\n                    lensNormal += uTilt * .08;\n                    vec2 normalUv = vec2(lensNormal.x / aspect, lensNormal.y);\n                    vec2 tangentUv = vec2(-lensNormal.y / aspect, lensNormal.x);\n                    vec2 magnifiedUv = center + (baseUv - center) * (1.0 - .072 * uGlass.y);\n                    float broadRipple = sin((p.x + p.y) * 92.0);\n                    float microRipple = sin(p.x * 236.0 + sin(p.y * 171.0) * 1.7) * sin(p.y * 193.0);\n                    float shearWave = (broadRipple * .58 + microRipple * .42) * uGrain;\n                    vec3 surfaceNormal = normalize(vec3(lensNormal * refractionBand * 2.15, 1.0));\n                    vec3 incident = vec3(0.0, 0.0, -1.0);\n                    vec3 refractedRay = refract(incident, surfaceNormal, .68027);\n                    vec2 rayOffset = vec2(refractedRay.x / aspect, refractedRay.y);\n                    rayOffset *= (.102 * uGlass.y) / max(abs(refractedRay.z), .18);\n                    rayOffset += tangentUv * shearWave * refractionBand * uGlass.y * .005;\n                    vec2 refractedUv = clamp(magnifiedUv + rayOffset, .002, .998);\n                    vec3 glass = blurSample(refractedUv, uGlass.x);\n                    glass = saturateColor(glass, uGlass.z);\n\n                    float dispersion = uGlass.y * refractionBand * .0078;\n                    vec2 dispersionVector = normalUv * dispersion;\n                    vec3 refractedSource = wallpaper(refractedUv);\n                    vec3 dispersed = refractedSource;\n                    dispersed.r = wallpaper(clamp(refractedUv - dispersionVector, .002, .998)).r;\n                    dispersed.b = wallpaper(clamp(refractedUv + dispersionVector, .002, .998)).b;\n                    vec3 opticalSource = mix(refractedSource, dispersed, .22 + .78 * uGrain);\n                    vec3 edgeNear = wallpaper(clamp(magnifiedUv + rayOffset * 1.35, .002, .998));\n                    vec3 edgeFar = wallpaper(clamp(magnifiedUv + rayOffset * 2.05 + tangentUv * shearWave * .006, .002, .998));\n                    vec3 edgeSource = mix(edgeNear, edgeFar, .52);\n                    vec3 spectralDeposit = vec3(edgeFar.r, edgeSource.g, dispersed.b);\n                    vec3 clearDeposit = clamp(saturateColor(edgeSource, 1.38), 0.0, 1.0);\n                    vec3 texturedDeposit = clamp(saturateColor(max(max(edgeNear, edgeFar), spectralDeposit), 1.48), 0.0, 1.0);\n                    vec3 edgeDeposit = mix(clearDeposit, texturedDeposit, uGrain);\n                    float depositMask = clamp(meniscus * .74 + innerCaustic * .56, 0.0, 1.0);\n                    float opticalMask = refractionBand * uGlass.y;\n                    float depositStrength = depositMask * uGlass.y;\n                    glass = mix(glass, opticalSource, opticalMask * .68);\n                    glass = mix(glass, edgeSource, depositStrength * .56);\n                    glass = mix(glass, edgeDeposit, depositStrength * .58);\n                    glass += (vec3(1.0) - glass) * edgeDeposit * depositStrength * .15;\n                    float rimCore = 1.0 - smoothstep(0.0, .0038, abs(d));\n                    float rimHalo = 1.0 - smoothstep(0.0, .0105, abs(d));\n                    float facing = max(dot(-incident, surfaceNormal), 0.0);\n                    float fresnel = .035 + .965 * pow(1.0 - facing, 5.0);\n                    vec3 rimSource = max(max(edgeNear, edgeFar), refractedSource);\n                    float rimLuma = dot(rimSource, vec3(.2126, .7152, .0722));\n                    float rimContrast = min(1.0, length(edgeFar - edgeNear) * 1.35);\n                    float lightResponse = clamp(smoothstep(.08, .88, rimLuma) + rimContrast * .42, 0.0, 1.0);\n                    vec3 illuminatedRim = clamp(saturateColor(rimSource, 1.24), 0.0, 1.0);\n                    vec2 diagonalLight = normalize(vec2(.66, -.75));\n                    float opposedSheen = pow(abs(dot(lensNormal, diagonalLight)), 2.2);\n                    float fixedDirection = .66 + .34 * opposedSheen;\n                    float whiteEnergy = (.07 + uGlass.w * .085) * fixedDirection;\n                    float sourceEnergy = .025 + lightResponse * (.085 + uGlass.w * .075);\n                    glass = mix(glass, illuminatedRim, fresnel * .08 * uGlass.w * lightResponse);\n                    glass += (vec3(1.0) - glass) * vec3(1.0) * rimCore * whiteEnergy;\n                    glass += (vec3(1.0) - glass) * illuminatedRim * rimHalo * sourceEnergy;\n                    color = glass;\n                    }\n                }\n\n                vec2 dockPosition = normalize(vec2(\n                    p.x / max(b.x, .001),\n                    p.y / max(b.y, .001)\n                ) + .0001);\n                vec2 opposedAxis = normalize(vec2(.66, -.75));\n                float cornerIllumination = pow(abs(dot(dockPosition, opposedAxis)), 7.0);\n                float illuminatedBorder = 1.0 - smoothstep(.0, .0075, abs(d));\n                illuminatedBorder *= cornerIllumination * uDockEnabled;\n                color = mix(color, vec3(1.0), illuminatedBorder * (.68 * uHighlight));\n\n                if (uReaction >= 0.0) {\n                    float r = length((uv - vec2(.5, .52)) * vec2(aspect, 1.0));\n                    float ring = 1.0 - smoothstep(.004, .014, abs(r - mix(.04, .55, uReaction)));\n                    color += vec3(.42, .68, 1.0) * ring * (1.0 - uReaction) * .28;\n                }\n                gl_FragColor = vec4(color, 1.0);\n            }\n        ");
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iM1638a);
        GLES20.glAttachShader(iGlCreateProgram, iM1638a2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
            AbstractC3284h.m5897d(strGlGetProgramInfoLog, "glGetProgramInfoLog(...)");
            throw new IllegalStateException(strGlGetProgramInfoLog.toString());
        }
        GLES20.glDeleteShader(iM1638a);
        GLES20.glDeleteShader(iM1638a2);
        this.f3359f = iGlCreateProgram;
        this.f3365l = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
        String[] strArr = KineticGlassWallpaperService.f6905i;
        for (int i6 = 0; i6 < 21; i6++) {
            String str = strArr[i6];
            map.put(str, Integer.valueOf(GLES20.glGetUniformLocation(this.f3359f, str)));
        }
        GLES20.glViewport(0, 0, this.f3354a, this.f3355b);
        GLES20.glClearColor(0.03f, 0.04f, 0.06f, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public static final int m1638a(int i4, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i4);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        AbstractC3284h.m5897d(strGlGetShaderInfoLog, "glGetShaderInfoLog(...)");
        throw new IllegalStateException(strGlGetShaderInfoLog.toString());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1639b() {
        if (AbstractC3284h.m5894a(this.f3356c, EGL14.EGL_NO_DISPLAY)) {
            return false;
        }
        EGLDisplay eGLDisplay = this.f3356c;
        EGLSurface eGLSurface = this.f3358e;
        return EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f3357d);
    }

    /* JADX INFO: renamed from: c */
    public final void m1640c(String str, float f) {
        GLES20.glUniform1f(((Number) AbstractC2360w.m4610i(this.f3366m, str)).intValue(), f);
    }

    /* JADX INFO: renamed from: d */
    public final void m1641d(int i4, String str) {
        GLES20.glUniform1i(((Number) AbstractC2360w.m4610i(this.f3366m, str)).intValue(), i4);
    }
}
