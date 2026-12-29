package p182p1;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import p106Y2.AbstractC1489d;
import p167m.C2528a;

/* JADX INFO: renamed from: p1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2685g {

    /* JADX INFO: renamed from: A */
    public static final byte[] f9103A;

    /* JADX INFO: renamed from: B */
    public static final String[] f9104B;

    /* JADX INFO: renamed from: C */
    public static final int[] f9105C;

    /* JADX INFO: renamed from: D */
    public static final byte[] f9106D;

    /* JADX INFO: renamed from: E */
    public static final C2682d f9107E;

    /* JADX INFO: renamed from: F */
    public static final C2682d[][] f9108F;

    /* JADX INFO: renamed from: G */
    public static final C2682d[] f9109G;

    /* JADX INFO: renamed from: H */
    public static final HashMap[] f9110H;

    /* JADX INFO: renamed from: I */
    public static final HashMap[] f9111I;

    /* JADX INFO: renamed from: J */
    public static final Set f9112J;

    /* JADX INFO: renamed from: K */
    public static final HashMap f9113K;

    /* JADX INFO: renamed from: L */
    public static final Charset f9114L;

    /* JADX INFO: renamed from: M */
    public static final byte[] f9115M;

    /* JADX INFO: renamed from: N */
    public static final byte[] f9116N;

    /* JADX INFO: renamed from: l */
    public static final boolean f9117l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m */
    public static final int[] f9118m;

    /* JADX INFO: renamed from: n */
    public static final int[] f9119n;

    /* JADX INFO: renamed from: o */
    public static final byte[] f9120o;

    /* JADX INFO: renamed from: p */
    public static final byte[] f9121p;

    /* JADX INFO: renamed from: q */
    public static final byte[] f9122q;

    /* JADX INFO: renamed from: r */
    public static final byte[] f9123r;

    /* JADX INFO: renamed from: s */
    public static final byte[] f9124s;

    /* JADX INFO: renamed from: t */
    public static final byte[] f9125t;

    /* JADX INFO: renamed from: u */
    public static final byte[] f9126u;

    /* JADX INFO: renamed from: v */
    public static final byte[] f9127v;

    /* JADX INFO: renamed from: w */
    public static final byte[] f9128w;

    /* JADX INFO: renamed from: x */
    public static final byte[] f9129x;

    /* JADX INFO: renamed from: y */
    public static final byte[] f9130y;

    /* JADX INFO: renamed from: z */
    public static final byte[] f9131z;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f9132a;

    /* JADX INFO: renamed from: b */
    public int f9133b;

    /* JADX INFO: renamed from: c */
    public final HashMap[] f9134c;

    /* JADX INFO: renamed from: d */
    public final HashSet f9135d;

    /* JADX INFO: renamed from: e */
    public ByteOrder f9136e;

    /* JADX INFO: renamed from: f */
    public boolean f9137f;

    /* JADX INFO: renamed from: g */
    public int f9138g;

    /* JADX INFO: renamed from: h */
    public int f9139h;

    /* JADX INFO: renamed from: i */
    public int f9140i;

    /* JADX INFO: renamed from: j */
    public int f9141j;

    /* JADX INFO: renamed from: k */
    public C2681c f9142k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f9118m = new int[]{8, 8, 8};
        f9119n = new int[]{8};
        f9120o = new byte[]{-1, -40, -1};
        f9121p = new byte[]{102, 116, 121, 112};
        f9122q = new byte[]{109, 105, 102, 49};
        f9123r = new byte[]{104, 101, 105, 99};
        f9124s = new byte[]{97, 118, 105, 102};
        f9125t = new byte[]{97, 118, 105, 115};
        f9126u = new byte[]{79, 76, 89, 77, 80, 0};
        f9127v = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f9128w = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f9129x = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f9130y = new byte[]{82, 73, 70, 70};
        f9131z = new byte[]{87, 69, 66, 80};
        f9103A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f9104B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f9105C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f9106D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C2682d[] c2682dArr = {new C2682d(254, 4, "NewSubfileType"), new C2682d(255, 4, "SubfileType"), new C2682d(256, 3, 4, "ImageWidth"), new C2682d(257, 3, 4, "ImageLength"), new C2682d(258, 3, "BitsPerSample"), new C2682d(259, 3, "Compression"), new C2682d(262, 3, "PhotometricInterpretation"), new C2682d(270, 2, "ImageDescription"), new C2682d(271, 2, "Make"), new C2682d(272, 2, "Model"), new C2682d(273, 3, 4, "StripOffsets"), new C2682d(274, 3, "Orientation"), new C2682d(277, 3, "SamplesPerPixel"), new C2682d(278, 3, 4, "RowsPerStrip"), new C2682d(279, 3, 4, "StripByteCounts"), new C2682d(282, 5, "XResolution"), new C2682d(283, 5, "YResolution"), new C2682d(284, 3, "PlanarConfiguration"), new C2682d(296, 3, "ResolutionUnit"), new C2682d(301, 3, "TransferFunction"), new C2682d(305, 2, "Software"), new C2682d(306, 2, "DateTime"), new C2682d(315, 2, "Artist"), new C2682d(318, 5, "WhitePoint"), new C2682d(319, 5, "PrimaryChromaticities"), new C2682d(330, 4, "SubIFDPointer"), new C2682d(513, 4, "JPEGInterchangeFormat"), new C2682d(514, 4, "JPEGInterchangeFormatLength"), new C2682d(529, 5, "YCbCrCoefficients"), new C2682d(530, 3, "YCbCrSubSampling"), new C2682d(531, 3, "YCbCrPositioning"), new C2682d(532, 5, "ReferenceBlackWhite"), new C2682d(33432, 2, "Copyright"), new C2682d(34665, 4, "ExifIFDPointer"), new C2682d(34853, 4, "GPSInfoIFDPointer"), new C2682d(4, 4, "SensorTopBorder"), new C2682d(5, 4, "SensorLeftBorder"), new C2682d(6, 4, "SensorBottomBorder"), new C2682d(7, 4, "SensorRightBorder"), new C2682d(23, 3, "ISO"), new C2682d(46, 7, "JpgFromRaw"), new C2682d(700, 1, "Xmp")};
        C2682d[] c2682dArr2 = {new C2682d(33434, 5, "ExposureTime"), new C2682d(33437, 5, "FNumber"), new C2682d(34850, 3, "ExposureProgram"), new C2682d(34852, 2, "SpectralSensitivity"), new C2682d(34855, 3, "PhotographicSensitivity"), new C2682d(34856, 7, "OECF"), new C2682d(34864, 3, "SensitivityType"), new C2682d(34865, 4, "StandardOutputSensitivity"), new C2682d(34866, 4, "RecommendedExposureIndex"), new C2682d(34867, 4, "ISOSpeed"), new C2682d(34868, 4, "ISOSpeedLatitudeyyy"), new C2682d(34869, 4, "ISOSpeedLatitudezzz"), new C2682d(36864, 2, "ExifVersion"), new C2682d(36867, 2, "DateTimeOriginal"), new C2682d(36868, 2, "DateTimeDigitized"), new C2682d(36880, 2, "OffsetTime"), new C2682d(36881, 2, "OffsetTimeOriginal"), new C2682d(36882, 2, "OffsetTimeDigitized"), new C2682d(37121, 7, "ComponentsConfiguration"), new C2682d(37122, 5, "CompressedBitsPerPixel"), new C2682d(37377, 10, "ShutterSpeedValue"), new C2682d(37378, 5, "ApertureValue"), new C2682d(37379, 10, "BrightnessValue"), new C2682d(37380, 10, "ExposureBiasValue"), new C2682d(37381, 5, "MaxApertureValue"), new C2682d(37382, 5, "SubjectDistance"), new C2682d(37383, 3, "MeteringMode"), new C2682d(37384, 3, "LightSource"), new C2682d(37385, 3, "Flash"), new C2682d(37386, 5, "FocalLength"), new C2682d(37396, 3, "SubjectArea"), new C2682d(37500, 7, "MakerNote"), new C2682d(37510, 7, "UserComment"), new C2682d(37520, 2, "SubSecTime"), new C2682d(37521, 2, "SubSecTimeOriginal"), new C2682d(37522, 2, "SubSecTimeDigitized"), new C2682d(40960, 7, "FlashpixVersion"), new C2682d(40961, 3, "ColorSpace"), new C2682d(40962, 3, 4, "PixelXDimension"), new C2682d(40963, 3, 4, "PixelYDimension"), new C2682d(40964, 2, "RelatedSoundFile"), new C2682d(40965, 4, "InteroperabilityIFDPointer"), new C2682d(41483, 5, "FlashEnergy"), new C2682d(41484, 7, "SpatialFrequencyResponse"), new C2682d(41486, 5, "FocalPlaneXResolution"), new C2682d(41487, 5, "FocalPlaneYResolution"), new C2682d(41488, 3, "FocalPlaneResolutionUnit"), new C2682d(41492, 3, "SubjectLocation"), new C2682d(41493, 5, "ExposureIndex"), new C2682d(41495, 3, "SensingMethod"), new C2682d(41728, 7, "FileSource"), new C2682d(41729, 7, "SceneType"), new C2682d(41730, 7, "CFAPattern"), new C2682d(41985, 3, "CustomRendered"), new C2682d(41986, 3, "ExposureMode"), new C2682d(41987, 3, "WhiteBalance"), new C2682d(41988, 5, "DigitalZoomRatio"), new C2682d(41989, 3, "FocalLengthIn35mmFilm"), new C2682d(41990, 3, "SceneCaptureType"), new C2682d(41991, 3, "GainControl"), new C2682d(41992, 3, "Contrast"), new C2682d(41993, 3, "Saturation"), new C2682d(41994, 3, "Sharpness"), new C2682d(41995, 7, "DeviceSettingDescription"), new C2682d(41996, 3, "SubjectDistanceRange"), new C2682d(42016, 2, "ImageUniqueID"), new C2682d(42032, 2, "CameraOwnerName"), new C2682d(42033, 2, "BodySerialNumber"), new C2682d(42034, 5, "LensSpecification"), new C2682d(42035, 2, "LensMake"), new C2682d(42036, 2, "LensModel"), new C2682d(42240, 5, "Gamma"), new C2682d(50706, 1, "DNGVersion"), new C2682d(50720, 3, 4, "DefaultCropSize")};
        C2682d[] c2682dArr3 = {new C2682d(0, 1, "GPSVersionID"), new C2682d(1, 2, "GPSLatitudeRef"), new C2682d(2, 5, 10, "GPSLatitude"), new C2682d(3, 2, "GPSLongitudeRef"), new C2682d(4, 5, 10, "GPSLongitude"), new C2682d(5, 1, "GPSAltitudeRef"), new C2682d(6, 5, "GPSAltitude"), new C2682d(7, 5, "GPSTimeStamp"), new C2682d(8, 2, "GPSSatellites"), new C2682d(9, 2, "GPSStatus"), new C2682d(10, 2, "GPSMeasureMode"), new C2682d(11, 5, "GPSDOP"), new C2682d(12, 2, "GPSSpeedRef"), new C2682d(13, 5, "GPSSpeed"), new C2682d(14, 2, "GPSTrackRef"), new C2682d(15, 5, "GPSTrack"), new C2682d(16, 2, "GPSImgDirectionRef"), new C2682d(17, 5, "GPSImgDirection"), new C2682d(18, 2, "GPSMapDatum"), new C2682d(19, 2, "GPSDestLatitudeRef"), new C2682d(20, 5, "GPSDestLatitude"), new C2682d(21, 2, "GPSDestLongitudeRef"), new C2682d(22, 5, "GPSDestLongitude"), new C2682d(23, 2, "GPSDestBearingRef"), new C2682d(24, 5, "GPSDestBearing"), new C2682d(25, 2, "GPSDestDistanceRef"), new C2682d(26, 5, "GPSDestDistance"), new C2682d(27, 7, "GPSProcessingMethod"), new C2682d(28, 7, "GPSAreaInformation"), new C2682d(29, 2, "GPSDateStamp"), new C2682d(30, 3, "GPSDifferential"), new C2682d(31, 5, "GPSHPositioningError")};
        C2682d[] c2682dArr4 = {new C2682d(1, 2, "InteroperabilityIndex")};
        C2682d[] c2682dArr5 = {new C2682d(254, 4, "NewSubfileType"), new C2682d(255, 4, "SubfileType"), new C2682d(256, 3, 4, "ThumbnailImageWidth"), new C2682d(257, 3, 4, "ThumbnailImageLength"), new C2682d(258, 3, "BitsPerSample"), new C2682d(259, 3, "Compression"), new C2682d(262, 3, "PhotometricInterpretation"), new C2682d(270, 2, "ImageDescription"), new C2682d(271, 2, "Make"), new C2682d(272, 2, "Model"), new C2682d(273, 3, 4, "StripOffsets"), new C2682d(274, 3, "ThumbnailOrientation"), new C2682d(277, 3, "SamplesPerPixel"), new C2682d(278, 3, 4, "RowsPerStrip"), new C2682d(279, 3, 4, "StripByteCounts"), new C2682d(282, 5, "XResolution"), new C2682d(283, 5, "YResolution"), new C2682d(284, 3, "PlanarConfiguration"), new C2682d(296, 3, "ResolutionUnit"), new C2682d(301, 3, "TransferFunction"), new C2682d(305, 2, "Software"), new C2682d(306, 2, "DateTime"), new C2682d(315, 2, "Artist"), new C2682d(318, 5, "WhitePoint"), new C2682d(319, 5, "PrimaryChromaticities"), new C2682d(330, 4, "SubIFDPointer"), new C2682d(513, 4, "JPEGInterchangeFormat"), new C2682d(514, 4, "JPEGInterchangeFormatLength"), new C2682d(529, 5, "YCbCrCoefficients"), new C2682d(530, 3, "YCbCrSubSampling"), new C2682d(531, 3, "YCbCrPositioning"), new C2682d(532, 5, "ReferenceBlackWhite"), new C2682d(33432, 2, "Copyright"), new C2682d(34665, 4, "ExifIFDPointer"), new C2682d(34853, 4, "GPSInfoIFDPointer"), new C2682d(50706, 1, "DNGVersion"), new C2682d(50720, 3, 4, "DefaultCropSize")};
        f9107E = new C2682d(273, 3, "StripOffsets");
        f9108F = new C2682d[][]{c2682dArr, c2682dArr2, c2682dArr3, c2682dArr4, c2682dArr5, c2682dArr, new C2682d[]{new C2682d(256, 7, "ThumbnailImage"), new C2682d(8224, 4, "CameraSettingsIFDPointer"), new C2682d(8256, 4, "ImageProcessingIFDPointer")}, new C2682d[]{new C2682d(257, 4, "PreviewImageStart"), new C2682d(258, 4, "PreviewImageLength")}, new C2682d[]{new C2682d(4371, 3, "AspectFrame")}, new C2682d[]{new C2682d(55, 3, "ColorSpace")}};
        f9109G = new C2682d[]{new C2682d(330, 4, "SubIFDPointer"), new C2682d(34665, 4, "ExifIFDPointer"), new C2682d(34853, 4, "GPSInfoIFDPointer"), new C2682d(40965, 4, "InteroperabilityIFDPointer"), new C2682d(8224, 1, "CameraSettingsIFDPointer"), new C2682d(8256, 1, "ImageProcessingIFDPointer")};
        f9110H = new HashMap[10];
        f9111I = new HashMap[10];
        f9112J = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f9113K = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f9114L = charsetForName;
        f9115M = "Exif\u0000\u0000".getBytes(charsetForName);
        f9116N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i4 = 0;
        while (true) {
            C2682d[][] c2682dArr6 = f9108F;
            if (i4 >= c2682dArr6.length) {
                HashMap map = f9113K;
                C2682d[] c2682dArr7 = f9109G;
                map.put(Integer.valueOf(c2682dArr7[0].f9097a), 5);
                map.put(Integer.valueOf(c2682dArr7[1].f9097a), 1);
                map.put(Integer.valueOf(c2682dArr7[2].f9097a), 2);
                map.put(Integer.valueOf(c2682dArr7[3].f9097a), 3);
                map.put(Integer.valueOf(c2682dArr7[4].f9097a), 7);
                map.put(Integer.valueOf(c2682dArr7[5].f9097a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f9110H[i4] = new HashMap();
            f9111I[i4] = new HashMap();
            for (C2682d c2682d : c2682dArr6[i4]) {
                f9110H[i4].put(Integer.valueOf(c2682d.f9097a), c2682d);
                f9111I[i4].put(c2682d.f9098b, c2682d);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ad A[Catch: all -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x002e, blocks: (B:3:0x001f, B:5:0x0022, B:12:0x0037, B:18:0x0054, B:25:0x0067, B:31:0x007a, B:28:0x006f, B:29:0x0073, B:30:0x0077, B:32:0x0084, B:34:0x008d, B:36:0x0093, B:38:0x0099, B:40:0x009f, B:45:0x00ad), top: B:55:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public C2685g(ByteArrayInputStream byteArrayInputStream) {
        C2682d[][] c2682dArr = f9108F;
        this.f9134c = new HashMap[c2682dArr.length];
        this.f9135d = new HashSet(c2682dArr.length);
        this.f9136e = ByteOrder.BIG_ENDIAN;
        boolean z4 = f9117l;
        this.f9132a = null;
        for (int i4 = 0; i4 < c2682dArr.length; i4++) {
            try {
                try {
                    this.f9134c[i4] = new HashMap();
                } catch (Throwable th) {
                    m5148a();
                    if (z4) {
                        m5163p();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m5148a();
                if (!z4) {
                    return;
                }
            } catch (UnsupportedOperationException e4) {
                e = e4;
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m5148a();
                if (!z4) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(byteArrayInputStream, 5000);
        int iM5153f = m5153f(bufferedInputStream);
        this.f9133b = iM5153f;
        if (iM5153f == 4 || iM5153f == 9 || iM5153f == 13 || iM5153f == 14) {
            C2680b c2680b = new C2680b(bufferedInputStream);
            int i5 = this.f9133b;
            if (i5 == 4) {
                m5152e(c2680b, 0, 0);
            } else if (i5 == 13) {
                m5155h(c2680b);
            } else if (i5 == 9) {
                m5156i(c2680b);
            } else if (i5 == 14) {
                m5159l(c2680b);
            }
        } else {
            C2684f c2684f = new C2684f(bufferedInputStream);
            int i6 = this.f9133b;
            if (i6 == 12 || i6 == 15) {
                m5151d(c2684f, i6);
            } else if (i6 == 7) {
                m5154g(c2684f);
            } else if (i6 == 10) {
                m5158k(c2684f);
            } else {
                m5157j(c2684f);
            }
            c2684f.m5146b(this.f9138g);
            m5167u(c2684f);
        }
        m5148a();
        if (!z4) {
            return;
        }
        m5163p();
    }

    /* JADX INFO: renamed from: q */
    public static ByteOrder m5147q(C2680b c2680b) throws IOException {
        short s4 = c2680b.readShort();
        boolean z4 = f9117l;
        if (s4 == 18761) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s4 == 19789) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s4));
    }

    /* JADX INFO: renamed from: a */
    public final void m5148a() {
        String strM5149b = m5149b("DateTimeOriginal");
        HashMap[] mapArr = this.f9134c;
        if (strM5149b != null && m5149b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strM5149b.concat("\u0000").getBytes(f9114L);
            map.put("DateTime", new C2681c(bytes, 2, bytes.length));
        }
        if (m5149b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", C2681c.m5139a(0L, this.f9136e));
        }
        if (m5149b("ImageLength") == null) {
            mapArr[0].put("ImageLength", C2681c.m5139a(0L, this.f9136e));
        }
        if (m5149b("Orientation") == null) {
            mapArr[0].put("Orientation", C2681c.m5139a(0L, this.f9136e));
        }
        if (m5149b("LightSource") == null) {
            mapArr[1].put("LightSource", C2681c.m5139a(0L, this.f9136e));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m5149b(String str) {
        C2681c c2681cM5150c = m5150c(str);
        if (c2681cM5150c != null) {
            int i4 = c2681cM5150c.f9093a;
            if (str.equals("GPSTimeStamp")) {
                if (i4 != 5 && i4 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i4);
                    return null;
                }
                C2683e[] c2683eArr = (C2683e[]) c2681cM5150c.m5145g(this.f9136e);
                if (c2683eArr == null || c2683eArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c2683eArr));
                    return null;
                }
                C2683e c2683e = c2683eArr[0];
                Integer numValueOf = Integer.valueOf((int) (c2683e.f9101a / c2683e.f9102b));
                C2683e c2683e2 = c2683eArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c2683e2.f9101a / c2683e2.f9102b));
                C2683e c2683e3 = c2683eArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c2683e3.f9101a / c2683e3.f9102b)));
            }
            if (!f9112J.contains(str)) {
                return c2681cM5150c.m5144f(this.f9136e);
            }
            try {
                return Double.toString(c2681cM5150c.m5142d(this.f9136e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C2681c m5150c(String str) {
        C2681c c2681c;
        int i4;
        C2681c c2681c2;
        if ("ISOSpeedRatings".equals(str)) {
            if (f9117l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i4 = this.f9133b) != 4 && ((i4 == 9 || i4 == 15 || i4 == 12 || i4 == 13) && (c2681c2 = this.f9142k) != null)) {
            return c2681c2;
        }
        for (int i5 = 0; i5 < f9108F.length; i5++) {
            C2681c c2681c3 = (C2681c) this.f9134c[i5].get(str);
            if (c2681c3 != null) {
                return c2681c3;
            }
        }
        if (!"Xmp".equals(str) || (c2681c = this.f9142k) == null) {
            return null;
        }
        return c2681c;
    }

    /* JADX INFO: renamed from: d */
    public final void m5151d(C2684f c2684f, int i4) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i5;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i4 == 15 && i6 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new C2679a(c2684f));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f9134c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", C2681c.m5141c(Integer.parseInt(strExtractMetadata), this.f9136e));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", C2681c.m5141c(Integer.parseInt(strExtractMetadata3), this.f9136e));
                }
                if (strExtractMetadata2 != null) {
                    int i7 = Integer.parseInt(strExtractMetadata2);
                    if (i7 == 90) {
                        i5 = 6;
                    } else if (i7 != 180) {
                        i5 = i7 != 270 ? 1 : 8;
                    } else {
                        i5 = 3;
                    }
                    mapArr[0].put("Orientation", C2681c.m5141c(i5, this.f9136e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata4);
                    int i9 = Integer.parseInt(strExtractMetadata5);
                    if (i9 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c2684f.m5146b(i8);
                    byte[] bArr = new byte[6];
                    c2684f.readFully(bArr);
                    int i10 = i8 + 6;
                    int i11 = i9 - 6;
                    if (!Arrays.equals(bArr, f9115M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i11];
                    c2684f.readFully(bArr2);
                    this.f9138g = i10;
                    m5164r(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata8);
                    int i13 = Integer.parseInt(strExtractMetadata9);
                    long j4 = i12;
                    c2684f.m5146b(j4);
                    byte[] bArr3 = new byte[i13];
                    c2684f.readFully(bArr3);
                    this.f9142k = new C2681c(j4, bArr3, 1, i13);
                }
                if (f9117l) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e2) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e2);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158 A[LOOP:0: B:10:0x0034->B:55:0x0158, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x015f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: e */
    public final void m5152e(p182p1.C2680b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p182p1.C2685g.m5152e(p1.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0142  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0176 A[LOOP:2: B:122:0x0168->B:127:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0186  */
    /* JADX WARN: Code duplicated, block: B:138:0x018f A[LOOP:3: B:133:0x0181->B:138:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x0199  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a3 A[LOOP:4: B:140:0x0194->B:145:0x01a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:174:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x018c A[EDGE_INSN: B:183:0x018c->B:137:0x018c BREAK  A[LOOP:3: B:133:0x0181->B:138:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x01a6 A[EDGE_INSN: B:184:0x01a6->B:146:0x01a6 BREAK  A[LOOP:4: B:140:0x0194->B:145:0x01a3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x018c A[EDGE_INSN: B:185:0x018c->B:137:0x018c BREAK  A[LOOP:3: B:133:0x0181->B:138:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x012b A[RETURN] */
    /* JADX INFO: renamed from: f */
    public final int m5153f(BufferedInputStream bufferedInputStream) throws Throwable {
        C2680b c2680b;
        int i4;
        C2680b c2680b2;
        int i5;
        C2680b c2680b3;
        C2680b c2680b4;
        int i6;
        C2680b c2680b5;
        C2680b c2680b6;
        int i7;
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        byte[] bArr2;
        int i11;
        byte[] bArr3;
        C2680b c2680b7;
        short s4;
        long j4;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i12 = 0;
        while (true) {
            byte[] bArr5 = f9120o;
            if (i12 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i12] != bArr5[i12]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i13 = 0; i13 < bytes.length; i13++) {
                    if (bArr4[i13] != bytes[i13]) {
                        int i14 = 1;
                        try {
                            c2680b2 = new C2680b(bArr4);
                            try {
                                try {
                                    long j5 = c2680b2.readInt();
                                    byte[] bArr6 = new byte[4];
                                    c2680b2.readFully(bArr6);
                                    if (Arrays.equals(bArr6, f9121p)) {
                                        if (j5 == 1) {
                                            j5 = c2680b2.readLong();
                                            j4 = 16;
                                            if (j5 < 16) {
                                                c2680b2.close();
                                                i4 = 0;
                                                i5 = 0;
                                            }
                                        } else {
                                            j4 = 8;
                                        }
                                        i4 = 0;
                                        long j6 = 5000;
                                        if (j5 > j6) {
                                            j5 = j6;
                                        }
                                        long j7 = j5 - j4;
                                        if (j7 >= 8) {
                                            try {
                                                byte[] bArr7 = new byte[4];
                                                long j8 = 0;
                                                boolean z4 = false;
                                                boolean z5 = false;
                                                boolean z6 = false;
                                                while (true) {
                                                    if (j8 < j7 / 4) {
                                                        try {
                                                            c2680b2.readFully(bArr7);
                                                            if (j8 != 1) {
                                                                if (Arrays.equals(bArr7, f9122q)) {
                                                                    z4 = true;
                                                                } else if (Arrays.equals(bArr7, f9123r)) {
                                                                    z5 = true;
                                                                } else if (Arrays.equals(bArr7, f9124s) || Arrays.equals(bArr7, f9125t)) {
                                                                    z6 = true;
                                                                }
                                                                if (!z4) {
                                                                    continue;
                                                                } else if (z5) {
                                                                    c2680b2.close();
                                                                    i5 = 12;
                                                                } else if (z6) {
                                                                    c2680b2.close();
                                                                    i5 = 15;
                                                                }
                                                            }
                                                            j8++;
                                                        } catch (EOFException unused) {
                                                            c2680b2.close();
                                                            i5 = i4;
                                                        }
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                if (f9117l) {
                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                }
                                                if (c2680b2 != null) {
                                                }
                                                i5 = i4;
                                                if (i5 != 0) {
                                                    return i5;
                                                }
                                                try {
                                                    c2680b4 = new C2680b(bArr4);
                                                    try {
                                                        ByteOrder byteOrderM5147q = m5147q(c2680b4);
                                                        this.f9136e = byteOrderM5147q;
                                                        c2680b4.f9090k = byteOrderM5147q;
                                                        s4 = c2680b4.readShort();
                                                        if (s4 != 20306) {
                                                            i6 = 1;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        c2680b4.close();
                                                    } catch (Exception unused2) {
                                                        if (c2680b4 != null) {
                                                            c2680b4.close();
                                                        }
                                                        i6 = i4;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        c2680b3 = c2680b4;
                                                        if (c2680b3 != null) {
                                                            c2680b3.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception unused3) {
                                                    c2680b4 = null;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c2680b3 = null;
                                                }
                                                if (i6 != 0) {
                                                    return 7;
                                                }
                                                try {
                                                    c2680b7 = new C2680b(bArr4);
                                                    try {
                                                        ByteOrder byteOrderM5147q2 = m5147q(c2680b7);
                                                        this.f9136e = byteOrderM5147q2;
                                                        c2680b7.f9090k = byteOrderM5147q2;
                                                        if (c2680b7.readShort() == 85) {
                                                            i7 = 1;
                                                        } else {
                                                            i7 = i4;
                                                        }
                                                        c2680b7.close();
                                                    } catch (Exception unused4) {
                                                        c2680b6 = c2680b7;
                                                        if (c2680b6 != null) {
                                                            c2680b6.close();
                                                        }
                                                        i7 = i4;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        c2680b5 = c2680b7;
                                                        if (c2680b5 != null) {
                                                            c2680b5.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception unused5) {
                                                    c2680b6 = null;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    c2680b5 = null;
                                                }
                                                if (i7 != 0) {
                                                    return 10;
                                                }
                                                i8 = i4;
                                                while (true) {
                                                    bArr = f9128w;
                                                    if (i8 < bArr.length) {
                                                        i9 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i8] != bArr[i8]) {
                                                        i9 = i4;
                                                        break;
                                                    }
                                                    i8++;
                                                }
                                                if (i9 != 0) {
                                                    return 13;
                                                }
                                                i10 = i4;
                                                while (true) {
                                                    bArr2 = f9130y;
                                                    if (i10 < bArr2.length) {
                                                        i11 = i4;
                                                        while (true) {
                                                            bArr3 = f9131z;
                                                            if (i11 >= bArr3.length) {
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i11 + 4] != bArr3[i11]) {
                                                                break;
                                                            }
                                                            i11++;
                                                        }
                                                        if (i14 != 0) {
                                                            return 14;
                                                        }
                                                        return i4;
                                                    }
                                                    if (bArr4[i10] != bArr2[i10]) {
                                                        break;
                                                    }
                                                    i10++;
                                                }
                                                i14 = i4;
                                                if (i14 != 0) {
                                                    return 14;
                                                }
                                                return i4;
                                            }
                                        }
                                        c2680b2.close();
                                        i5 = i4;
                                    } else {
                                        c2680b2.close();
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    i4 = 0;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                c2680b = c2680b2;
                                if (c2680b != null) {
                                    c2680b.close();
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            i4 = 0;
                            c2680b2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            c2680b = null;
                        }
                        if (i5 != 0) {
                            return i5;
                        }
                        c2680b4 = new C2680b(bArr4);
                        ByteOrder byteOrderM5147q3 = m5147q(c2680b4);
                        this.f9136e = byteOrderM5147q3;
                        c2680b4.f9090k = byteOrderM5147q3;
                        s4 = c2680b4.readShort();
                        if (s4 != 20306 || s4 == 21330) {
                            i6 = 1;
                        } else {
                            i6 = i4;
                        }
                        c2680b4.close();
                        if (i6 != 0) {
                            return 7;
                        }
                        c2680b7 = new C2680b(bArr4);
                        ByteOrder byteOrderM5147q4 = m5147q(c2680b7);
                        this.f9136e = byteOrderM5147q4;
                        c2680b7.f9090k = byteOrderM5147q4;
                        if (c2680b7.readShort() == 85) {
                            i7 = 1;
                        } else {
                            i7 = i4;
                        }
                        c2680b7.close();
                        if (i7 != 0) {
                            return 10;
                        }
                        i8 = i4;
                        while (true) {
                            bArr = f9128w;
                            if (i8 < bArr.length) {
                                i9 = 1;
                                break;
                            }
                            if (bArr4[i8] != bArr[i8]) {
                                i9 = i4;
                                break;
                            }
                            i8++;
                        }
                        if (i9 != 0) {
                            return 13;
                        }
                        i10 = i4;
                        while (true) {
                            bArr2 = f9130y;
                            if (i10 < bArr2.length) {
                                i11 = i4;
                                while (true) {
                                    bArr3 = f9131z;
                                    if (i11 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i11 + 4] != bArr3[i11]) {
                                        break;
                                        break;
                                    }
                                    i11++;
                                }
                                if (i14 != 0) {
                                    return 14;
                                }
                                return i4;
                            }
                            if (bArr4[i10] != bArr2[i10]) {
                                break;
                                break;
                            }
                            i10++;
                        }
                        i14 = i4;
                        if (i14 != 0) {
                            return 14;
                        }
                        return i4;
                    }
                }
                return 9;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5154g(C2684f c2684f) throws Throwable {
        int i4;
        int i5;
        m5157j(c2684f);
        HashMap[] mapArr = this.f9134c;
        C2681c c2681c = (C2681c) mapArr[1].get("MakerNote");
        if (c2681c != null) {
            C2684f c2684f2 = new C2684f(c2681c.f9096d);
            c2684f2.f9090k = this.f9136e;
            byte[] bArr = f9126u;
            byte[] bArr2 = new byte[bArr.length];
            c2684f2.readFully(bArr2);
            c2684f2.m5146b(0L);
            byte[] bArr3 = f9127v;
            byte[] bArr4 = new byte[bArr3.length];
            c2684f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c2684f2.m5146b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c2684f2.m5146b(12L);
            }
            m5165s(c2684f2, 6);
            C2681c c2681c2 = (C2681c) mapArr[7].get("PreviewImageStart");
            C2681c c2681c3 = (C2681c) mapArr[7].get("PreviewImageLength");
            if (c2681c2 != null && c2681c3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", c2681c2);
                mapArr[5].put("JPEGInterchangeFormatLength", c2681c3);
            }
            C2681c c2681c4 = (C2681c) mapArr[8].get("AspectFrame");
            if (c2681c4 != null) {
                int[] iArr = (int[]) c2681c4.m5145g(this.f9136e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i6 = iArr[2];
                int i7 = iArr[0];
                if (i6 <= i7 || (i4 = iArr[3]) <= (i5 = iArr[1])) {
                    return;
                }
                int i8 = (i6 - i7) + 1;
                int i9 = (i4 - i5) + 1;
                if (i8 < i9) {
                    int i10 = i8 + i9;
                    i9 = i10 - i9;
                    i8 = i10 - i9;
                }
                C2681c c2681cM5141c = C2681c.m5141c(i8, this.f9136e);
                C2681c c2681cM5141c2 = C2681c.m5141c(i9, this.f9136e);
                mapArr[0].put("ImageWidth", c2681cM5141c);
                mapArr[0].put("ImageLength", c2681cM5141c2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5155h(C2680b c2680b) throws Throwable {
        if (f9117l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c2680b);
        }
        c2680b.f9090k = ByteOrder.BIG_ENDIAN;
        int i4 = c2680b.f9089j;
        c2680b.m5138a(f9128w.length);
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (z4 && z5) {
                return;
            }
            try {
                int i5 = c2680b.readInt();
                int i6 = c2680b.readInt();
                int i7 = c2680b.f9089j;
                int i8 = i7 + i5 + 4;
                int i9 = i7 - i4;
                if (i9 == 16 && i6 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i6 == 1229278788) {
                    return;
                }
                if (i6 == 1700284774 && !z4) {
                    this.f9138g = i9;
                    byte[] bArr = new byte[i5];
                    c2680b.readFully(bArr);
                    int i10 = c2680b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i6 >>> 24);
                    crc32.update(i6 >>> 16);
                    crc32.update(i6 >>> 8);
                    crc32.update(i6);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i10) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i10 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m5164r(bArr, 0);
                    m5170x();
                    m5167u(new C2680b(bArr));
                    z4 = true;
                } else if (i6 == 1767135348 && !z5) {
                    byte[] bArr2 = f9129x;
                    if (i5 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        c2680b.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i11 = c2680b.f9089j - i4;
                            int i12 = i5 - length;
                            byte[] bArr4 = new byte[i12];
                            c2680b.readFully(bArr4);
                            this.f9142k = new C2681c(i11, bArr4, 1, i12);
                            z5 = true;
                        }
                    }
                }
                c2680b.m5138a(i8 - c2680b.f9089j);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt PNG file.", e2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5156i(C2680b c2680b) throws Throwable {
        boolean z4 = f9117l;
        if (z4) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c2680b);
        }
        c2680b.m5138a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c2680b.readFully(bArr);
        c2680b.readFully(bArr2);
        c2680b.readFully(bArr3);
        int i4 = ByteBuffer.wrap(bArr).getInt();
        int i5 = ByteBuffer.wrap(bArr2).getInt();
        int i6 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i5];
        c2680b.m5138a(i4 - c2680b.f9089j);
        c2680b.readFully(bArr4);
        m5152e(new C2680b(bArr4), i4, 5);
        c2680b.m5138a(i6 - c2680b.f9089j);
        c2680b.f9090k = ByteOrder.BIG_ENDIAN;
        int i7 = c2680b.readInt();
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i7);
        }
        for (int i8 = 0; i8 < i7; i8++) {
            int unsignedShort = c2680b.readUnsignedShort();
            int unsignedShort2 = c2680b.readUnsignedShort();
            if (unsignedShort == f9107E.f9097a) {
                short s4 = c2680b.readShort();
                short s5 = c2680b.readShort();
                C2681c c2681cM5141c = C2681c.m5141c(s4, this.f9136e);
                C2681c c2681cM5141c2 = C2681c.m5141c(s5, this.f9136e);
                HashMap[] mapArr = this.f9134c;
                mapArr[0].put("ImageLength", c2681cM5141c);
                mapArr[0].put("ImageWidth", c2681cM5141c2);
                if (z4) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s4) + ", width: " + ((int) s5));
                    return;
                }
                return;
            }
            c2680b.m5138a(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5157j(C2684f c2684f) throws Throwable {
        m5162o(c2684f);
        m5165s(c2684f, 0);
        m5169w(c2684f, 0);
        m5169w(c2684f, 5);
        m5169w(c2684f, 4);
        m5170x();
        if (this.f9133b == 8) {
            HashMap[] mapArr = this.f9134c;
            C2681c c2681c = (C2681c) mapArr[1].get("MakerNote");
            if (c2681c != null) {
                C2684f c2684f2 = new C2684f(c2681c.f9096d);
                c2684f2.f9090k = this.f9136e;
                c2684f2.m5138a(6);
                m5165s(c2684f2, 9);
                C2681c c2681c2 = (C2681c) mapArr[9].get("ColorSpace");
                if (c2681c2 != null) {
                    mapArr[1].put("ColorSpace", c2681c2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5158k(C2684f c2684f) throws Throwable {
        if (f9117l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c2684f);
        }
        m5157j(c2684f);
        HashMap[] mapArr = this.f9134c;
        C2681c c2681c = (C2681c) mapArr[0].get("JpgFromRaw");
        if (c2681c != null) {
            m5152e(new C2680b(c2681c.f9096d), (int) c2681c.f9095c, 5);
        }
        C2681c c2681c2 = (C2681c) mapArr[0].get("ISO");
        C2681c c2681c3 = (C2681c) mapArr[1].get("PhotographicSensitivity");
        if (c2681c2 == null || c2681c3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", c2681c2);
    }

    /* JADX INFO: renamed from: l */
    public final void m5159l(C2680b c2680b) throws Throwable {
        if (f9117l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c2680b);
        }
        c2680b.f9090k = ByteOrder.LITTLE_ENDIAN;
        c2680b.m5138a(f9130y.length);
        int i4 = c2680b.readInt() + 8;
        byte[] bArr = f9131z;
        c2680b.m5138a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c2680b.readFully(bArr2);
                int i5 = c2680b.readInt();
                int i6 = length + 8;
                if (Arrays.equals(f9103A, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i5];
                    c2680b.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f9115M;
                    if (C2528a.m4952u(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i5);
                    }
                    this.f9138g = i6;
                    m5164r(bArrCopyOfRange, 0);
                    m5167u(new C2680b(bArrCopyOfRange));
                    return;
                }
                if (i5 % 2 == 1) {
                    i5++;
                }
                length = i6 + i5;
                if (length == i4) {
                    return;
                }
                if (length > i4) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c2680b.m5138a(i5);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt WebP file.", e2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5160m(C2680b c2680b, HashMap map) throws Throwable {
        C2681c c2681c = (C2681c) map.get("JPEGInterchangeFormat");
        C2681c c2681c2 = (C2681c) map.get("JPEGInterchangeFormatLength");
        if (c2681c == null || c2681c2 == null) {
            return;
        }
        int iM5143e = c2681c.m5143e(this.f9136e);
        int iM5143e2 = c2681c2.m5143e(this.f9136e);
        if (this.f9133b == 7) {
            iM5143e += this.f9139h;
        }
        if (iM5143e > 0 && iM5143e2 > 0 && this.f9132a == null) {
            c2680b.m5138a(iM5143e);
            c2680b.readFully(new byte[iM5143e2]);
        }
        if (f9117l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM5143e + ", length: " + iM5143e2);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5161n(HashMap map) {
        C2681c c2681c = (C2681c) map.get("ImageLength");
        C2681c c2681c2 = (C2681c) map.get("ImageWidth");
        if (c2681c == null || c2681c2 == null) {
            return false;
        }
        return c2681c.m5143e(this.f9136e) <= 512 && c2681c2.m5143e(this.f9136e) <= 512;
    }

    /* JADX INFO: renamed from: o */
    public final void m5162o(C2684f c2684f) throws IOException {
        ByteOrder byteOrderM5147q = m5147q(c2684f);
        this.f9136e = byteOrderM5147q;
        c2684f.f9090k = byteOrderM5147q;
        int unsignedShort = c2684f.readUnsignedShort();
        int i4 = this.f9133b;
        if (i4 != 7 && i4 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i5 = c2684f.readInt();
        if (i5 < 8) {
            throw new IOException(AbstractC1489d.m2665o(i5, "Invalid first Ifd offset: "));
        }
        int i6 = i5 - 8;
        if (i6 > 0) {
            c2684f.m5138a(i6);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5163p() {
        int i4 = 0;
        while (true) {
            HashMap[] mapArr = this.f9134c;
            if (i4 >= mapArr.length) {
                return;
            }
            StringBuilder sbM2668r = AbstractC1489d.m2668r(i4, "The size of tag group[", "]: ");
            sbM2668r.append(mapArr[i4].size());
            Log.d("ExifInterface", sbM2668r.toString());
            for (Map.Entry entry : mapArr[i4].entrySet()) {
                C2681c c2681c = (C2681c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c2681c.toString() + ", tagValue: '" + c2681c.m5144f(this.f9136e) + "'");
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m5164r(byte[] bArr, int i4) throws IOException {
        C2684f c2684f = new C2684f(bArr);
        m5162o(c2684f);
        m5165s(c2684f, i4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0301  */
    /* JADX WARN: Code duplicated, block: B:139:0x0309  */
    /* JADX WARN: Code duplicated, block: B:148:0x0333  */
    /* JADX WARN: Code duplicated, block: B:175:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0299, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    /* JADX INFO: renamed from: s */
    public final void m5165s(C2684f c2684f, int i4) throws IOException {
        HashMap[] mapArr;
        long j4;
        long j5;
        boolean z4;
        int i5;
        long j6;
        Integer num;
        HashSet hashSet;
        long j7;
        String str;
        int unsignedShort;
        long j8;
        String str2;
        int i6;
        int i7 = c2684f.f9089j;
        int i8 = c2684f.f9092m;
        Integer numValueOf = Integer.valueOf(i7);
        HashSet hashSet2 = this.f9135d;
        hashSet2.add(numValueOf);
        short s4 = c2684f.readShort();
        boolean z5 = f9117l;
        if (z5) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s4));
        }
        if (s4 <= 0) {
            return;
        }
        short s5 = 0;
        while (true) {
            mapArr = this.f9134c;
            if (s5 >= s4) {
                break;
            }
            int unsignedShort2 = c2684f.readUnsignedShort();
            int unsignedShort3 = c2684f.readUnsignedShort();
            int i9 = c2684f.readInt();
            long j9 = ((long) c2684f.f9089j) + 4;
            short s6 = s4;
            C2682d c2682d = (C2682d) f9110H[i4].get(Integer.valueOf(unsignedShort2));
            if (z5) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i4), Integer.valueOf(unsignedShort2), c2682d != null ? c2682d.f9098b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i9)));
            }
            if (c2682d != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f9105C;
                    if (unsignedShort3 < iArr.length) {
                        int i10 = c2682d.f9099c;
                        if (i10 == 7 || unsignedShort3 == 7 || i10 == unsignedShort3 || (i5 = c2682d.f9100d) == unsignedShort3 || (((i10 == 4 || i5 == 4) && unsignedShort3 == 3) || (((i10 == 9 || i5 == 9) && unsignedShort3 == 8) || ((i10 == 12 || i5 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i10;
                            }
                            j4 = j9;
                            j5 = ((long) i9) * ((long) iArr[unsignedShort3]);
                            if (j5 < 0 || j5 > 2147483647L) {
                                if (z5 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i9);
                                }
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                        } else if (z5 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f9104B[unsignedShort3] + ") is unexpected for tag: " + c2682d.f9098b);
                        }
                    }
                    if (z4) {
                        j6 = j4;
                        if (j5 > 4) {
                            i6 = c2684f.readInt();
                            if (z5 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i6);
                            }
                            if (this.f9133b == 7) {
                                if ("MakerNote".equals(c2682d.f9098b)) {
                                    this.f9139h = i6;
                                } else if (i4 != 6 && "ThumbnailImage".equals(c2682d.f9098b)) {
                                    this.f9140i = i6;
                                    this.f9141j = i9;
                                    C2681c c2681cM5141c = C2681c.m5141c(6, this.f9136e);
                                    C2681c c2681cM5139a = C2681c.m5139a(this.f9140i, this.f9136e);
                                    C2681c c2681cM5139a2 = C2681c.m5139a(this.f9141j, this.f9136e);
                                    mapArr[4].put("Compression", c2681cM5141c);
                                    mapArr[4].put("JPEGInterchangeFormat", c2681cM5139a);
                                    mapArr[4].put("JPEGInterchangeFormatLength", c2681cM5139a2);
                                }
                            }
                            c2684f.m5146b(i6);
                        } else {
                            j6 = j6;
                            unsignedShort2 = unsignedShort2;
                            c2682d = c2682d;
                        }
                        num = (Integer) f9113K.get(Integer.valueOf(unsignedShort2));
                        if (z5 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j8 = ((long) c2684f.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = c2684f.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = c2684f.readInt();
                                } else {
                                    j8 = -1;
                                }
                                if (z5 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                                }
                                if (j8 > 0 || (i8 != -1 && j8 >= i8)) {
                                    hashSet = hashSet2;
                                    if (z5 != 0) {
                                        str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                        if (i8 != -1) {
                                            str2 = str2 + " (total length: " + i8 + ")";
                                        }
                                        Log.d("ExifInterface", str2);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j8))) {
                                        c2684f.m5146b(j8);
                                        m5165s(c2684f, num.intValue());
                                    } else if (z5 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j8 + ")");
                                    }
                                }
                                c2684f.m5146b(j6);
                            } else {
                                unsignedShort = c2684f.readUnsignedShort();
                            }
                            j8 = unsignedShort;
                            if (z5 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                            }
                            if (j8 > 0) {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            c2684f.m5146b(j6);
                        } else {
                            hashSet = hashSet2;
                            j7 = j6;
                            int i11 = c2684f.f9089j + this.f9138g;
                            byte[] bArr = new byte[(int) j5];
                            c2684f.readFully(bArr);
                            C2681c c2681c = new C2681c(i11, bArr, unsignedShort3, i9);
                            HashMap map = mapArr[i4];
                            str = c2682d.f9098b;
                            map.put(str, c2681c);
                            if ("DNGVersion".equals(str)) {
                                this.f9133b = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && c2681c.m5144f(this.f9136e).contains("PENTAX")) || ("Compression".equals(str) && c2681c.m5143e(this.f9136e) == 65535)) {
                                this.f9133b = 8;
                            }
                            if (c2684f.f9089j != j7) {
                                c2684f.m5146b(j7);
                            }
                        }
                    } else {
                        c2684f.m5146b(j4);
                        hashSet = hashSet2;
                    }
                    s5 = (short) (s5 + 1);
                    hashSet2 = hashSet;
                    s4 = s6;
                    z5 = z5;
                }
                j4 = j9;
                if (z5 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j5 = 0;
                z4 = false;
                if (z4) {
                    c2684f.m5146b(j4);
                    hashSet = hashSet2;
                } else {
                    j6 = j4;
                    if (j5 > 4) {
                        i6 = c2684f.readInt();
                        if (z5 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i6);
                        }
                        if (this.f9133b == 7) {
                            if ("MakerNote".equals(c2682d.f9098b)) {
                                this.f9139h = i6;
                            } else if (i4 != 6) {
                            }
                        }
                        c2684f.m5146b(i6);
                    } else {
                        j6 = j6;
                        unsignedShort2 = unsignedShort2;
                        c2682d = c2682d;
                    }
                    num = (Integer) f9113K.get(Integer.valueOf(unsignedShort2));
                    if (z5 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j8 = ((long) c2684f.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = c2684f.readInt();
                            } else {
                                unsignedShort = c2684f.readShort();
                            }
                            if (z5 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                            }
                            if (j8 > 0) {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            c2684f.m5146b(j6);
                        } else {
                            unsignedShort = c2684f.readUnsignedShort();
                        }
                        j8 = unsignedShort;
                        if (z5 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                        }
                        if (j8 > 0) {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        c2684f.m5146b(j6);
                    } else {
                        hashSet = hashSet2;
                        j7 = j6;
                        int i12 = c2684f.f9089j + this.f9138g;
                        byte[] bArr2 = new byte[(int) j5];
                        c2684f.readFully(bArr2);
                        C2681c c2681c2 = new C2681c(i12, bArr2, unsignedShort3, i9);
                        HashMap map2 = mapArr[i4];
                        str = c2682d.f9098b;
                        map2.put(str, c2681c2);
                        if ("DNGVersion".equals(str)) {
                            this.f9133b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f9133b = 8;
                        if (c2684f.f9089j != j7) {
                            c2684f.m5146b(j7);
                        }
                    }
                }
                s5 = (short) (s5 + 1);
                hashSet2 = hashSet;
                s4 = s6;
                z5 = z5;
            } else if (z5) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j4 = j9;
            j5 = 0;
            z4 = false;
            if (z4) {
                c2684f.m5146b(j4);
                hashSet = hashSet2;
            } else {
                j6 = j4;
                if (j5 > 4) {
                    i6 = c2684f.readInt();
                    if (z5 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i6);
                    }
                    if (this.f9133b == 7) {
                        if ("MakerNote".equals(c2682d.f9098b)) {
                            this.f9139h = i6;
                        } else if (i4 != 6) {
                        }
                    }
                    c2684f.m5146b(i6);
                } else {
                    j6 = j6;
                    unsignedShort2 = unsignedShort2;
                    c2682d = c2682d;
                }
                num = (Integer) f9113K.get(Integer.valueOf(unsignedShort2));
                if (z5 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j8 = ((long) c2684f.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = c2684f.readInt();
                        } else {
                            unsignedShort = c2684f.readShort();
                        }
                        if (z5 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                        }
                        if (j8 > 0) {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        c2684f.m5146b(j6);
                    } else {
                        unsignedShort = c2684f.readUnsignedShort();
                    }
                    j8 = unsignedShort;
                    if (z5 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), c2682d.f9098b));
                    }
                    if (j8 > 0) {
                        hashSet = hashSet2;
                        if (z5 != 0) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                            if (i8 != -1) {
                                str2 = str2 + " (total length: " + i8 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z5 != 0) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                            if (i8 != -1) {
                                str2 = str2 + " (total length: " + i8 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    }
                    c2684f.m5146b(j6);
                } else {
                    hashSet = hashSet2;
                    j7 = j6;
                    int i13 = c2684f.f9089j + this.f9138g;
                    byte[] bArr3 = new byte[(int) j5];
                    c2684f.readFully(bArr3);
                    C2681c c2681c3 = new C2681c(i13, bArr3, unsignedShort3, i9);
                    HashMap map3 = mapArr[i4];
                    str = c2682d.f9098b;
                    map3.put(str, c2681c3);
                    if ("DNGVersion".equals(str)) {
                        this.f9133b = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f9133b = 8;
                    if (c2684f.f9089j != j7) {
                        c2684f.m5146b(j7);
                    }
                }
            }
            s5 = (short) (s5 + 1);
            hashSet2 = hashSet;
            s4 = s6;
            z5 = z5;
        }
        HashSet hashSet3 = hashSet2;
        boolean z6 = z5;
        int i14 = c2684f.readInt();
        if (z6) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j10 = i14;
        if (j10 <= 0) {
            if (z6) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i14))) {
            if (z6) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        c2684f.m5146b(j10);
        if (mapArr[4].isEmpty()) {
            m5165s(c2684f, 4);
        } else if (mapArr[5].isEmpty()) {
            m5165s(c2684f, 5);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5166t(int i4, String str, String str2) {
        HashMap[] mapArr = this.f9134c;
        if (mapArr[i4].isEmpty() || mapArr[i4].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i4];
        map.put(str2, (C2681c) map.get(str));
        mapArr[i4].remove(str);
    }

    /* JADX INFO: renamed from: u */
    public final void m5167u(C2680b c2680b) throws Throwable {
        C2681c c2681c;
        int iM5143e;
        HashMap map = this.f9134c[4];
        C2681c c2681c2 = (C2681c) map.get("Compression");
        if (c2681c2 == null) {
            m5160m(c2680b, map);
            return;
        }
        int iM5143e2 = c2681c2.m5143e(this.f9136e);
        if (iM5143e2 != 1) {
            if (iM5143e2 == 6) {
                m5160m(c2680b, map);
                return;
            } else if (iM5143e2 != 7) {
                return;
            }
        }
        C2681c c2681c3 = (C2681c) map.get("BitsPerSample");
        if (c2681c3 != null) {
            int[] iArr = (int[]) c2681c3.m5145g(this.f9136e);
            int[] iArr2 = f9118m;
            if (Arrays.equals(iArr2, iArr) || (this.f9133b == 3 && (c2681c = (C2681c) map.get("PhotometricInterpretation")) != null && (((iM5143e = c2681c.m5143e(this.f9136e)) == 1 && Arrays.equals(iArr, f9119n)) || (iM5143e == 6 && Arrays.equals(iArr, iArr2))))) {
                C2681c c2681c4 = (C2681c) map.get("StripOffsets");
                C2681c c2681c5 = (C2681c) map.get("StripByteCounts");
                if (c2681c4 == null || c2681c5 == null) {
                    return;
                }
                long[] jArrM4938g = C2528a.m4938g(c2681c4.m5145g(this.f9136e));
                long[] jArrM4938g2 = C2528a.m4938g(c2681c5.m5145g(this.f9136e));
                if (jArrM4938g == null || jArrM4938g.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrM4938g2 == null || jArrM4938g2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrM4938g.length != jArrM4938g2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j4 = 0;
                for (long j5 : jArrM4938g2) {
                    j4 += j5;
                }
                byte[] bArr = new byte[(int) j4];
                this.f9137f = true;
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < jArrM4938g.length; i6++) {
                    int i7 = (int) jArrM4938g[i6];
                    int i8 = (int) jArrM4938g2[i6];
                    if (i6 < jArrM4938g.length - 1 && i7 + i8 != jArrM4938g[i6 + 1]) {
                        this.f9137f = false;
                    }
                    int i9 = i7 - i4;
                    if (i9 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        c2680b.m5138a(i9);
                        int i10 = i4 + i9;
                        byte[] bArr2 = new byte[i8];
                        try {
                            c2680b.readFully(bArr2);
                            i4 = i10 + i8;
                            System.arraycopy(bArr2, 0, bArr, i5, i8);
                            i5 += i8;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i8 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i9 + " bytes.");
                        return;
                    }
                }
                if (this.f9137f) {
                    long j6 = jArrM4938g[0];
                    return;
                }
                return;
            }
        }
        if (f9117l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m5168v(int i4, int i5) throws Throwable {
        HashMap[] mapArr = this.f9134c;
        boolean zIsEmpty = mapArr[i4].isEmpty();
        boolean z4 = f9117l;
        if (zIsEmpty || mapArr[i5].isEmpty()) {
            if (z4) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        C2681c c2681c = (C2681c) mapArr[i4].get("ImageLength");
        C2681c c2681c2 = (C2681c) mapArr[i4].get("ImageWidth");
        C2681c c2681c3 = (C2681c) mapArr[i5].get("ImageLength");
        C2681c c2681c4 = (C2681c) mapArr[i5].get("ImageWidth");
        if (c2681c == null || c2681c2 == null) {
            if (z4) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (c2681c3 == null || c2681c4 == null) {
            if (z4) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM5143e = c2681c.m5143e(this.f9136e);
        int iM5143e2 = c2681c2.m5143e(this.f9136e);
        int iM5143e3 = c2681c3.m5143e(this.f9136e);
        int iM5143e4 = c2681c4.m5143e(this.f9136e);
        if (iM5143e >= iM5143e3 || iM5143e2 >= iM5143e4) {
            return;
        }
        HashMap map = mapArr[i4];
        mapArr[i4] = mapArr[i5];
        mapArr[i5] = map;
    }

    /* JADX INFO: renamed from: w */
    public final void m5169w(C2684f c2684f, int i4) throws Throwable {
        C2681c c2681cM5141c;
        C2681c c2681cM5141c2;
        HashMap[] mapArr = this.f9134c;
        C2681c c2681c = (C2681c) mapArr[i4].get("DefaultCropSize");
        C2681c c2681c2 = (C2681c) mapArr[i4].get("SensorTopBorder");
        C2681c c2681c3 = (C2681c) mapArr[i4].get("SensorLeftBorder");
        C2681c c2681c4 = (C2681c) mapArr[i4].get("SensorBottomBorder");
        C2681c c2681c5 = (C2681c) mapArr[i4].get("SensorRightBorder");
        if (c2681c != null) {
            if (c2681c.f9093a == 5) {
                C2683e[] c2683eArr = (C2683e[]) c2681c.m5145g(this.f9136e);
                if (c2683eArr == null || c2683eArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c2683eArr));
                    return;
                }
                c2681cM5141c = C2681c.m5140b(c2683eArr[0], this.f9136e);
                c2681cM5141c2 = C2681c.m5140b(c2683eArr[1], this.f9136e);
            } else {
                int[] iArr = (int[]) c2681c.m5145g(this.f9136e);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                c2681cM5141c = C2681c.m5141c(iArr[0], this.f9136e);
                c2681cM5141c2 = C2681c.m5141c(iArr[1], this.f9136e);
            }
            mapArr[i4].put("ImageWidth", c2681cM5141c);
            mapArr[i4].put("ImageLength", c2681cM5141c2);
            return;
        }
        if (c2681c2 != null && c2681c3 != null && c2681c4 != null && c2681c5 != null) {
            int iM5143e = c2681c2.m5143e(this.f9136e);
            int iM5143e2 = c2681c4.m5143e(this.f9136e);
            int iM5143e3 = c2681c5.m5143e(this.f9136e);
            int iM5143e4 = c2681c3.m5143e(this.f9136e);
            if (iM5143e2 <= iM5143e || iM5143e3 <= iM5143e4) {
                return;
            }
            C2681c c2681cM5141c3 = C2681c.m5141c(iM5143e2 - iM5143e, this.f9136e);
            C2681c c2681cM5141c4 = C2681c.m5141c(iM5143e3 - iM5143e4, this.f9136e);
            mapArr[i4].put("ImageLength", c2681cM5141c3);
            mapArr[i4].put("ImageWidth", c2681cM5141c4);
            return;
        }
        C2681c c2681c6 = (C2681c) mapArr[i4].get("ImageLength");
        C2681c c2681c7 = (C2681c) mapArr[i4].get("ImageWidth");
        if (c2681c6 == null || c2681c7 == null) {
            C2681c c2681c8 = (C2681c) mapArr[i4].get("JPEGInterchangeFormat");
            C2681c c2681c9 = (C2681c) mapArr[i4].get("JPEGInterchangeFormatLength");
            if (c2681c8 == null || c2681c9 == null) {
                return;
            }
            int iM5143e5 = c2681c8.m5143e(this.f9136e);
            int iM5143e6 = c2681c8.m5143e(this.f9136e);
            c2684f.m5146b(iM5143e5);
            byte[] bArr = new byte[iM5143e6];
            c2684f.readFully(bArr);
            m5152e(new C2680b(bArr), iM5143e5, i4);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m5170x() throws Throwable {
        m5168v(0, 5);
        m5168v(0, 4);
        m5168v(5, 4);
        HashMap[] mapArr = this.f9134c;
        C2681c c2681c = (C2681c) mapArr[1].get("PixelXDimension");
        C2681c c2681c2 = (C2681c) mapArr[1].get("PixelYDimension");
        if (c2681c != null && c2681c2 != null) {
            mapArr[0].put("ImageWidth", c2681c);
            mapArr[0].put("ImageLength", c2681c2);
        }
        if (mapArr[4].isEmpty() && m5161n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m5161n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m5166t(0, "ThumbnailOrientation", "Orientation");
        m5166t(0, "ThumbnailImageLength", "ImageLength");
        m5166t(0, "ThumbnailImageWidth", "ImageWidth");
        m5166t(5, "ThumbnailOrientation", "Orientation");
        m5166t(5, "ThumbnailImageLength", "ImageLength");
        m5166t(5, "ThumbnailImageWidth", "ImageWidth");
        m5166t(4, "Orientation", "ThumbnailOrientation");
        m5166t(4, "ImageLength", "ThumbnailImageLength");
        m5166t(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
