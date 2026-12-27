package a0;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import com.google.android.gms.internal.ads.Up;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f4536A;

    /* renamed from: B, reason: collision with root package name */
    public static final String[] f4537B;

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f4538C;

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f4539D;

    /* renamed from: E, reason: collision with root package name */
    public static final d f4540E;

    /* renamed from: F, reason: collision with root package name */
    public static final d[][] f4541F;

    /* renamed from: G, reason: collision with root package name */
    public static final d[] f4542G;

    /* renamed from: H, reason: collision with root package name */
    public static final HashMap[] f4543H;

    /* renamed from: I, reason: collision with root package name */
    public static final HashMap[] f4544I;

    /* renamed from: J, reason: collision with root package name */
    public static final HashSet f4545J;

    /* renamed from: K, reason: collision with root package name */
    public static final HashMap f4546K;

    /* renamed from: L, reason: collision with root package name */
    public static final Charset f4547L;

    /* renamed from: M, reason: collision with root package name */
    public static final byte[] f4548M;

    /* renamed from: N, reason: collision with root package name */
    public static final byte[] f4549N;

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f4550l = Log.isLoggable("ExifInterface", 3);

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f4551m;

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f4552n;

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f4553o;

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f4554p;

    /* renamed from: q, reason: collision with root package name */
    public static final byte[] f4555q;

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f4556r;

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f4557s;

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f4558t;

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f4559u;

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f4560v;

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f4561w;

    /* renamed from: x, reason: collision with root package name */
    public static final byte[] f4562x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f4563y;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f4564z;

    /* renamed from: a, reason: collision with root package name */
    public final FileDescriptor f4565a;

    /* renamed from: b, reason: collision with root package name */
    public final AssetManager.AssetInputStream f4566b;

    /* renamed from: c, reason: collision with root package name */
    public int f4567c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap[] f4568d;
    public final HashSet e;

    /* renamed from: f, reason: collision with root package name */
    public ByteOrder f4569f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public int f4570h;

    /* renamed from: i, reason: collision with root package name */
    public int f4571i;

    /* renamed from: j, reason: collision with root package name */
    public int f4572j;

    /* renamed from: k, reason: collision with root package name */
    public int f4573k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f4551m = new int[]{8, 8, 8};
        f4552n = new int[]{8};
        f4553o = new byte[]{-1, -40, -1};
        f4554p = new byte[]{102, 116, 121, 112};
        f4555q = new byte[]{109, 105, 102, 49};
        f4556r = new byte[]{104, 101, 105, 99};
        f4557s = new byte[]{79, 76, 89, 77, 80, 0};
        f4558t = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f4559u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f4560v = new byte[]{101, 88, 73, 102};
        f4561w = new byte[]{73, 72, 68, 82};
        f4562x = new byte[]{73, 69, 78, 68};
        f4563y = new byte[]{82, 73, 70, 70};
        f4564z = new byte[]{87, 69, 66, 80};
        f4536A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f4537B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f4538C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f4539D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ImageWidth"), new d(257, 3, 4, "ImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, 4, "PixelXDimension"), new d(40963, 3, 4, "PixelYDimension"), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, 10, "GPSLatitude"), new d("GPSLongitudeRef", 3, 2), new d(4, 5, 10, "GPSLongitude"), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ThumbnailImageWidth"), new d(257, 3, 4, "ThumbnailImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        f4540E = new d("StripOffsets", 273, 3);
        f4541F = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        f4542G = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f4543H = new HashMap[10];
        f4544I = new HashMap[10];
        f4545J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f4546K = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f4547L = forName;
        f4548M = "Exif\u0000\u0000".getBytes(forName);
        f4549N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            d[][] dVarArr6 = f4541F;
            if (i6 < dVarArr6.length) {
                f4543H[i6] = new HashMap();
                f4544I[i6] = new HashMap();
                for (d dVar : dVarArr6[i6]) {
                    f4543H[i6].put(Integer.valueOf(dVar.f4530a), dVar);
                    f4544I[i6].put(dVar.f4531b, dVar);
                }
                i6++;
            } else {
                HashMap hashMap = f4546K;
                d[] dVarArr7 = f4542G;
                hashMap.put(Integer.valueOf(dVarArr7[0].f4530a), 5);
                hashMap.put(Integer.valueOf(dVarArr7[1].f4530a), 1);
                hashMap.put(Integer.valueOf(dVarArr7[2].f4530a), 2);
                hashMap.put(Integer.valueOf(dVarArr7[3].f4530a), 3);
                hashMap.put(Integer.valueOf(dVarArr7[4].f4530a), 7);
                hashMap.put(Integer.valueOf(dVarArr7[5].f4530a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(InputStream inputStream) {
        d[][] dVarArr = f4541F;
        this.f4568d = new HashMap[dVarArr.length];
        this.e = new HashSet(dVarArr.length);
        this.f4569f = ByteOrder.BIG_ENDIAN;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f4566b = (AssetManager.AssetInputStream) inputStream;
            this.f4565a = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    h.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.f4566b = null;
                    this.f4565a = fileInputStream.getFD();
                } catch (Exception unused) {
                }
            }
            this.f4566b = null;
            this.f4565a = null;
        }
        boolean z5 = f4550l;
        for (int i6 = 0; i6 < dVarArr.length; i6++) {
            try {
                this.f4568d[i6] = new HashMap();
            } catch (IOException | UnsupportedOperationException unused2) {
                a();
                if (!z5) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z5) {
                    q();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int g = g(bufferedInputStream);
        this.f4567c = g;
        if (g != 4 && g != 9 && g != 13 && g != 14) {
            f fVar = new f(bufferedInputStream);
            int i7 = this.f4567c;
            if (i7 == 12) {
                e(fVar);
            } else if (i7 == 7) {
                h(fVar);
            } else if (i7 == 10) {
                l(fVar);
            } else {
                k(fVar);
            }
            fVar.c(this.f4570h);
            v(fVar);
            a();
            if (!z5) {
                return;
            }
            q();
        }
        b bVar = new b(bufferedInputStream);
        int i8 = this.f4567c;
        if (i8 == 4) {
            f(bVar, 0, 0);
        } else if (i8 == 13) {
            i(bVar);
        } else if (i8 == 9) {
            j(bVar);
        } else if (i8 == 14) {
            m(bVar);
        }
        a();
        if (!z5) {
        }
        q();
    }

    public static ByteOrder r(b bVar) {
        short readShort = bVar.readShort();
        if (readShort != 18761) {
            if (readShort == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void a() {
        String b2 = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f4568d;
        if (b2 != null && b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = b2.concat("\u0000").getBytes(f4547L);
            hashMap.put("DateTime", new c(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", c.a(0L, this.f4569f));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", c.a(0L, this.f4569f));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", c.a(0L, this.f4569f));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", c.a(0L, this.f4569f));
        }
    }

    public final String b(String str) {
        c d6 = d(str);
        if (d6 != null) {
            if (!f4545J.contains(str)) {
                return d6.f(this.f4569f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i6 = d6.f4526a;
                if (i6 == 5 || i6 == 10) {
                    e[] eVarArr = (e[]) d6.g(this.f4569f);
                    if (eVarArr != null && eVarArr.length == 3) {
                        e eVar = eVarArr[0];
                        Integer valueOf = Integer.valueOf((int) (((float) eVar.f4534a) / ((float) eVar.f4535b)));
                        e eVar2 = eVarArr[1];
                        Integer valueOf2 = Integer.valueOf((int) (((float) eVar2.f4534a) / ((float) eVar2.f4535b)));
                        e eVar3 = eVarArr[2];
                        return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) eVar3.f4534a) / ((float) eVar3.f4535b))));
                    }
                    Arrays.toString(eVarArr);
                    return null;
                }
            } else {
                try {
                    return Double.toString(d6.d(this.f4569f));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public final int c() {
        c d6 = d("Orientation");
        if (d6 != null) {
            try {
                return d6.e(this.f4569f);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
        return 1;
    }

    public final c d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i6 = 0; i6 < f4541F.length; i6++) {
            c cVar = (c) this.f4568d[i6].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(f fVar) {
        String str;
        String str2;
        String str3;
        int i6;
        if (Build.VERSION.SDK_INT >= 28) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    i.a(mediaMetadataRetriever, new C0150a(fVar));
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                    if ("yes".equals(extractMetadata3)) {
                        str = mediaMetadataRetriever.extractMetadata(29);
                        str2 = mediaMetadataRetriever.extractMetadata(30);
                        str3 = mediaMetadataRetriever.extractMetadata(31);
                    } else if ("yes".equals(extractMetadata4)) {
                        str = mediaMetadataRetriever.extractMetadata(18);
                        str2 = mediaMetadataRetriever.extractMetadata(19);
                        str3 = mediaMetadataRetriever.extractMetadata(24);
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    HashMap[] hashMapArr = this.f4568d;
                    if (str != null) {
                        hashMapArr[0].put("ImageWidth", c.c(Integer.parseInt(str), this.f4569f));
                    }
                    if (str2 != null) {
                        hashMapArr[0].put("ImageLength", c.c(Integer.parseInt(str2), this.f4569f));
                    }
                    if (str3 != null) {
                        int parseInt = Integer.parseInt(str3);
                        if (parseInt != 90) {
                            if (parseInt != 180) {
                                if (parseInt != 270) {
                                    i6 = 1;
                                } else {
                                    i6 = 8;
                                }
                            } else {
                                i6 = 3;
                            }
                        } else {
                            i6 = 6;
                        }
                        hashMapArr[0].put("Orientation", c.c(i6, this.f4569f));
                    }
                    if (extractMetadata != null && extractMetadata2 != null) {
                        int parseInt2 = Integer.parseInt(extractMetadata);
                        int parseInt3 = Integer.parseInt(extractMetadata2);
                        if (parseInt3 > 6) {
                            fVar.c(parseInt2);
                            byte[] bArr = new byte[6];
                            fVar.readFully(bArr);
                            int i7 = parseInt2 + 6;
                            int i8 = parseInt3 - 6;
                            if (Arrays.equals(bArr, f4548M)) {
                                byte[] bArr2 = new byte[i8];
                                fVar.readFully(bArr2);
                                this.f4570h = i7;
                                s(0, bArr2);
                            } else {
                                throw new IOException("Invalid identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    mediaMetadataRetriever.release();
                    return;
                } catch (RuntimeException unused) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
                }
            } catch (Throwable th) {
                mediaMetadataRetriever.release();
                throw th;
            }
        }
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0154, code lost:
    
        r23.f4523m = r22.f4569f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0158, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x005d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0060. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0063. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0141 A[LOOP:0: B:9:0x0024->B:32:0x0141, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(b bVar, int i6, int i7) {
        String str;
        String str2;
        boolean z5 = f4550l;
        if (z5) {
            Objects.toString(bVar);
        }
        bVar.f4523m = ByteOrder.BIG_ENDIAN;
        byte readByte = bVar.readByte();
        if (readByte == -1) {
            if (bVar.readByte() == -40) {
                int i8 = 2;
                int i9 = 2;
                while (true) {
                    byte readByte2 = bVar.readByte();
                    if (readByte2 == -1) {
                        byte readByte3 = bVar.readByte();
                        if (z5) {
                            Integer.toHexString(readByte3 & 255);
                        }
                        if (readByte3 != -39 && readByte3 != -38) {
                            int readUnsignedShort = bVar.readUnsignedShort();
                            int i10 = readUnsignedShort - 2;
                            int i11 = i9 + 4;
                            if (z5) {
                                Integer.toHexString(readByte3 & 255);
                            }
                            if (i10 >= 0) {
                                HashMap[] hashMapArr = this.f4568d;
                                if (readByte3 != -31) {
                                    if (readByte3 != -2) {
                                        switch (readByte3) {
                                            default:
                                                switch (readByte3) {
                                                    default:
                                                        switch (readByte3) {
                                                            default:
                                                                switch (readByte3) {
                                                                }
                                                            case -55:
                                                            case -54:
                                                            case -53:
                                                                bVar.a(1);
                                                                HashMap hashMap = hashMapArr[i7];
                                                                if (i7 != 4) {
                                                                    str = "ImageLength";
                                                                } else {
                                                                    str = "ThumbnailImageLength";
                                                                }
                                                                hashMap.put(str, c.a(bVar.readUnsignedShort(), this.f4569f));
                                                                HashMap hashMap2 = hashMapArr[i7];
                                                                if (i7 != 4) {
                                                                    str2 = "ImageWidth";
                                                                } else {
                                                                    str2 = "ThumbnailImageWidth";
                                                                }
                                                                hashMap2.put(str2, c.a(bVar.readUnsignedShort(), this.f4569f));
                                                                i10 = readUnsignedShort - 7;
                                                                break;
                                                        }
                                                    case -59:
                                                    case -58:
                                                    case -57:
                                                        break;
                                                }
                                            case -64:
                                            case -63:
                                            case -62:
                                            case -61:
                                                break;
                                        }
                                        if (i10 < 0) {
                                            bVar.a(i10);
                                            i9 = i11 + i10;
                                            i8 = 2;
                                        } else {
                                            throw new IOException("Invalid length");
                                        }
                                    } else {
                                        byte[] bArr = new byte[i10];
                                        bVar.readFully(bArr);
                                        if (b("UserComment") == null) {
                                            HashMap hashMap3 = hashMapArr[1];
                                            Charset charset = f4547L;
                                            byte[] bytes = new String(bArr, charset).concat("\u0000").getBytes(charset);
                                            hashMap3.put("UserComment", new c(bytes, i8, bytes.length));
                                        }
                                    }
                                } else {
                                    byte[] bArr2 = new byte[i10];
                                    bVar.readFully(bArr2);
                                    int i12 = i11 + i10;
                                    byte[] bArr3 = f4548M;
                                    if (bArr3 != null && i10 >= bArr3.length) {
                                        for (int i13 = 0; i13 < bArr3.length; i13++) {
                                            if (bArr2[i13] == bArr3[i13]) {
                                            }
                                        }
                                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i10);
                                        this.f4570h = i6 + i11 + bArr3.length;
                                        s(i7, copyOfRange);
                                        v(new b(copyOfRange));
                                        i11 = i12;
                                    }
                                    byte[] bArr4 = f4549N;
                                    if (bArr4 != null && i10 >= bArr4.length) {
                                        int i14 = 0;
                                        while (true) {
                                            if (i14 < bArr4.length) {
                                                if (bArr2[i14] == bArr4[i14]) {
                                                    i14++;
                                                }
                                            } else {
                                                int length = i11 + bArr4.length;
                                                byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i10);
                                                if (b("Xmp") == null) {
                                                    hashMapArr[0].put("Xmp", new c(length, copyOfRange2, 1, copyOfRange2.length));
                                                }
                                            }
                                        }
                                    }
                                    i11 = i12;
                                }
                                i10 = 0;
                                if (i10 < 0) {
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
                    }
                }
            } else {
                throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
            }
        } else {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x00b5, code lost:
    
        if (r6 == null) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(BufferedInputStream bufferedInputStream) {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        boolean z5;
        b bVar5;
        b bVar6;
        boolean z6;
        boolean z7;
        boolean z8;
        long j6;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f4553o;
            if (i6 >= bArr2.length) {
                return 4;
            }
            if (bArr[i6] != bArr2[i6]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i7 = 0; i7 < bytes.length; i7++) {
                    if (bArr[i7] != bytes[i7]) {
                        try {
                            bVar2 = new b(bArr);
                            try {
                                long readInt = bVar2.readInt();
                                byte[] bArr3 = new byte[4];
                                bVar2.readFully(bArr3);
                                if (Arrays.equals(bArr3, f4554p)) {
                                    if (readInt == 1) {
                                        readInt = bVar2.readLong();
                                        j6 = 16;
                                        if (readInt < 16) {
                                        }
                                    } else {
                                        j6 = 8;
                                    }
                                    long j7 = 5000;
                                    if (readInt > j7) {
                                        readInt = j7;
                                    }
                                    long j8 = readInt - j6;
                                    if (j8 >= 8) {
                                        byte[] bArr4 = new byte[4];
                                        boolean z9 = false;
                                        boolean z10 = false;
                                        for (long j9 = 0; j9 < j8 / 4; j9++) {
                                            try {
                                                bVar2.readFully(bArr4);
                                                if (j9 != 1) {
                                                    if (Arrays.equals(bArr4, f4555q)) {
                                                        z9 = true;
                                                    } else if (Arrays.equals(bArr4, f4556r)) {
                                                        z10 = true;
                                                    }
                                                    if (z9 && z10) {
                                                        bVar2.close();
                                                        return 12;
                                                    }
                                                }
                                            } catch (EOFException unused) {
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                            } catch (Throwable th) {
                                th = th;
                                bVar = bVar2;
                                if (bVar != null) {
                                    bVar.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            bVar2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = null;
                        }
                        bVar2.close();
                        try {
                            bVar4 = new b(bArr);
                            try {
                                ByteOrder r5 = r(bVar4);
                                this.f4569f = r5;
                                bVar4.f4523m = r5;
                                short readShort = bVar4.readShort();
                                if (readShort != 20306 && readShort != 21330) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                bVar4.close();
                            } catch (Exception unused4) {
                                if (bVar4 != null) {
                                    bVar4.close();
                                }
                                z5 = false;
                                if (!z5) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bVar3 = bVar4;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                            bVar4 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bVar3 = null;
                        }
                        if (!z5) {
                            return 7;
                        }
                        try {
                            b bVar7 = new b(bArr);
                            try {
                                ByteOrder r6 = r(bVar7);
                                this.f4569f = r6;
                                bVar7.f4523m = r6;
                                if (bVar7.readShort() == 85) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                bVar7.close();
                            } catch (Exception unused6) {
                                bVar6 = bVar7;
                                if (bVar6 != null) {
                                    bVar6.close();
                                }
                                z6 = false;
                                if (!z6) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bVar5 = bVar7;
                                if (bVar5 != null) {
                                    bVar5.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused7) {
                            bVar6 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            bVar5 = null;
                        }
                        if (!z6) {
                            return 10;
                        }
                        int i8 = 0;
                        while (true) {
                            byte[] bArr5 = f4559u;
                            if (i8 < bArr5.length) {
                                if (bArr[i8] != bArr5[i8]) {
                                    z7 = false;
                                    break;
                                }
                                i8++;
                            } else {
                                z7 = true;
                                break;
                            }
                        }
                        if (z7) {
                            return 13;
                        }
                        int i9 = 0;
                        while (true) {
                            byte[] bArr6 = f4563y;
                            if (i9 < bArr6.length) {
                                if (bArr[i9] != bArr6[i9]) {
                                    break;
                                }
                                i9++;
                            } else {
                                int i10 = 0;
                                while (true) {
                                    byte[] bArr7 = f4564z;
                                    if (i10 < bArr7.length) {
                                        if (bArr[bArr6.length + i10 + 4] != bArr7[i10]) {
                                            break;
                                        }
                                        i10++;
                                    } else {
                                        z8 = true;
                                        break;
                                    }
                                }
                            }
                        }
                        z8 = false;
                        if (!z8) {
                            return 0;
                        }
                        return 14;
                    }
                }
                return 9;
            }
            i6++;
        }
    }

    public final void h(f fVar) {
        int i6;
        int i7;
        k(fVar);
        HashMap[] hashMapArr = this.f4568d;
        c cVar = (c) hashMapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f4529d);
            fVar2.f4523m = this.f4569f;
            byte[] bArr = f4557s;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.c(0L);
            byte[] bArr3 = f4558t;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.c(12L);
            }
            t(fVar2, 6);
            c cVar2 = (c) hashMapArr[7].get("PreviewImageStart");
            c cVar3 = (c) hashMapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", cVar2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) hashMapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f4569f);
                if (iArr != null && iArr.length == 4) {
                    int i8 = iArr[2];
                    int i9 = iArr[0];
                    if (i8 > i9 && (i6 = iArr[3]) > (i7 = iArr[1])) {
                        int i10 = (i8 - i9) + 1;
                        int i11 = (i6 - i7) + 1;
                        if (i10 < i11) {
                            int i12 = i10 + i11;
                            i11 = i12 - i11;
                            i10 = i12 - i11;
                        }
                        c c6 = c.c(i10, this.f4569f);
                        c c7 = c.c(i11, this.f4569f);
                        hashMapArr[0].put("ImageWidth", c6);
                        hashMapArr[0].put("ImageLength", c7);
                        return;
                    }
                    return;
                }
                Arrays.toString(iArr);
            }
        }
    }

    public final void i(b bVar) {
        if (f4550l) {
            Objects.toString(bVar);
        }
        bVar.f4523m = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f4559u;
        bVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i6 = length + 8;
                if (i6 == 16 && !Arrays.equals(bArr2, f4561w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f4562x)) {
                    return;
                }
                if (Arrays.equals(bArr2, f4560v)) {
                    byte[] bArr3 = new byte[readInt];
                    bVar.readFully(bArr3);
                    int readInt2 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f4570h = i6;
                        s(0, bArr3);
                        y();
                        v(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i7 = readInt + 4;
                bVar.a(i7);
                length = i6 + i7;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void j(b bVar) {
        if (f4550l) {
            Objects.toString(bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i7 = ByteBuffer.wrap(bArr2).getInt();
        int i8 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i7];
        bVar.a(i6 - bVar.f4522l);
        bVar.readFully(bArr4);
        f(new b(bArr4), i6, 5);
        bVar.a(i8 - bVar.f4522l);
        bVar.f4523m = ByteOrder.BIG_ENDIAN;
        int readInt = bVar.readInt();
        for (int i9 = 0; i9 < readInt; i9++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f4540E.f4530a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c c6 = c.c(readShort, this.f4569f);
                c c7 = c.c(readShort2, this.f4569f);
                HashMap[] hashMapArr = this.f4568d;
                hashMapArr[0].put("ImageLength", c6);
                hashMapArr[0].put("ImageWidth", c7);
                return;
            }
            bVar.a(readUnsignedShort2);
        }
    }

    public final void k(f fVar) {
        p(fVar);
        t(fVar, 0);
        x(fVar, 0);
        x(fVar, 5);
        x(fVar, 4);
        y();
        if (this.f4567c == 8) {
            HashMap[] hashMapArr = this.f4568d;
            c cVar = (c) hashMapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f4529d);
                fVar2.f4523m = this.f4569f;
                fVar2.a(6);
                t(fVar2, 9);
                c cVar2 = (c) hashMapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    hashMapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void l(f fVar) {
        if (f4550l) {
            Objects.toString(fVar);
        }
        k(fVar);
        HashMap[] hashMapArr = this.f4568d;
        c cVar = (c) hashMapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            f(new b(cVar.f4529d), (int) cVar.f4528c, 5);
        }
        c cVar2 = (c) hashMapArr[0].get("ISO");
        c cVar3 = (c) hashMapArr[1].get("PhotographicSensitivity");
        if (cVar2 != null && cVar3 == null) {
            hashMapArr[1].put("PhotographicSensitivity", cVar2);
        }
    }

    public final void m(b bVar) {
        if (f4550l) {
            Objects.toString(bVar);
        }
        bVar.f4523m = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f4563y.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = f4564z;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int readInt2 = bVar.readInt();
                int i6 = length + 8;
                if (Arrays.equals(f4536A, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    bVar.readFully(bArr3);
                    this.f4570h = i6;
                    s(0, bArr3);
                    v(new b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i6 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length <= readInt) {
                    bVar.a(readInt2);
                } else {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void n(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar != null && cVar2 != null) {
            int e = cVar.e(this.f4569f);
            int e4 = cVar2.e(this.f4569f);
            if (this.f4567c == 7) {
                e += this.f4571i;
            }
            if (e > 0 && e4 > 0 && this.f4566b == null && this.f4565a == null) {
                bVar.a(e);
                bVar.readFully(new byte[e4]);
            }
        }
    }

    public final boolean o(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar != null && cVar2 != null) {
            int e = cVar.e(this.f4569f);
            int e4 = cVar2.e(this.f4569f);
            if (e <= 512 && e4 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(f fVar) {
        ByteOrder r5 = r(fVar);
        this.f4569f = r5;
        fVar.f4523m = r5;
        int readUnsignedShort = fVar.readUnsignedShort();
        int i6 = this.f4567c;
        if (i6 != 7 && i6 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = fVar.readInt();
        if (readInt >= 8) {
            int i7 = readInt - 8;
            if (i7 > 0) {
                fVar.a(i7);
                return;
            }
            return;
        }
        throw new IOException(Up.j(readInt, "Invalid first Ifd offset: "));
    }

    public final void q() {
        int i6 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f4568d;
            if (i6 < hashMapArr.length) {
                hashMapArr[i6].size();
                for (Map.Entry entry : hashMapArr[i6].entrySet()) {
                    c cVar = (c) entry.getValue();
                    cVar.toString();
                    cVar.f(this.f4569f);
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void s(int i6, byte[] bArr) {
        f fVar = new f(bArr);
        p(fVar);
        t(fVar, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(f fVar, int i6) {
        HashMap[] hashMapArr;
        boolean z5;
        long j6;
        boolean z6;
        int i7;
        short s4;
        HashMap[] hashMapArr2;
        boolean z7;
        int i8;
        int readUnsignedShort;
        long j7;
        int i9;
        String str;
        int i10 = i6;
        int i11 = 5;
        Integer valueOf = Integer.valueOf(fVar.f4522l);
        HashSet hashSet = this.e;
        hashSet.add(valueOf);
        short readShort = fVar.readShort();
        if (readShort > 0) {
            short s5 = 0;
            while (true) {
                hashMapArr = this.f4568d;
                z5 = f4550l;
                if (s5 >= readShort) {
                    break;
                }
                int readUnsignedShort2 = fVar.readUnsignedShort();
                int readUnsignedShort3 = fVar.readUnsignedShort();
                int readInt = fVar.readInt();
                short s6 = readShort;
                long j8 = fVar.f4522l + 4;
                d dVar = (d) f4543H[i10].get(Integer.valueOf(readUnsignedShort2));
                if (z5) {
                    Integer valueOf2 = Integer.valueOf(i10);
                    Integer valueOf3 = Integer.valueOf(readUnsignedShort2);
                    if (dVar != null) {
                        str = dVar.f4531b;
                    } else {
                        str = null;
                    }
                    Integer valueOf4 = Integer.valueOf(readUnsignedShort3);
                    Integer valueOf5 = Integer.valueOf(readInt);
                    Object[] objArr = new Object[i11];
                    objArr[0] = valueOf2;
                    objArr[1] = valueOf3;
                    objArr[2] = str;
                    objArr[3] = valueOf4;
                    objArr[4] = valueOf5;
                    String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr);
                }
                if (dVar != null && readUnsignedShort3 > 0) {
                    if (readUnsignedShort3 < f4538C.length) {
                        int i12 = dVar.f4532c;
                        if (i12 != 7 && readUnsignedShort3 != 7 && i12 != readUnsignedShort3 && (i7 = dVar.f4533d) != readUnsignedShort3 && (((i12 != 4 && i7 != 4) || readUnsignedShort3 != 3) && (((i12 != 9 && i7 != 9) || readUnsignedShort3 != 8) && ((i12 != 12 && i7 != 12) || readUnsignedShort3 != 11)))) {
                            if (z5) {
                                String str2 = f4537B[readUnsignedShort3];
                            }
                        } else {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = i12;
                            }
                            j6 = r5[readUnsignedShort3] * readInt;
                            if (j6 >= 0 && j6 <= 2147483647L) {
                                z6 = true;
                                if (!z6) {
                                    fVar.c(j8);
                                    s4 = s5;
                                } else {
                                    if (j6 > 4) {
                                        int readInt2 = fVar.readInt();
                                        s4 = s5;
                                        hashMapArr2 = hashMapArr;
                                        if (this.f4567c == 7) {
                                            if ("MakerNote".equals(dVar.f4531b)) {
                                                this.f4571i = readInt2;
                                            } else if (i10 == 6 && "ThumbnailImage".equals(dVar.f4531b)) {
                                                this.f4572j = readInt2;
                                                this.f4573k = readInt;
                                                c c6 = c.c(6, this.f4569f);
                                                z7 = z5;
                                                c a6 = c.a(this.f4572j, this.f4569f);
                                                i8 = readInt;
                                                c a7 = c.a(this.f4573k, this.f4569f);
                                                hashMapArr2[4].put("Compression", c6);
                                                hashMapArr2[4].put("JPEGInterchangeFormat", a6);
                                                hashMapArr2[4].put("JPEGInterchangeFormatLength", a7);
                                                fVar.c(readInt2);
                                            }
                                        }
                                        z7 = z5;
                                        i8 = readInt;
                                        fVar.c(readInt2);
                                    } else {
                                        s4 = s5;
                                        hashMapArr2 = hashMapArr;
                                        z7 = z5;
                                        i8 = readInt;
                                    }
                                    Integer num = (Integer) f4546K.get(Integer.valueOf(readUnsignedShort2));
                                    if (num != null) {
                                        if (readUnsignedShort3 != 3) {
                                            if (readUnsignedShort3 != 4) {
                                                if (readUnsignedShort3 != 8) {
                                                    if (readUnsignedShort3 != 9 && readUnsignedShort3 != 13) {
                                                        j7 = -1;
                                                    } else {
                                                        readUnsignedShort = fVar.readInt();
                                                    }
                                                } else {
                                                    readUnsignedShort = fVar.readShort();
                                                }
                                            } else {
                                                j7 = fVar.readInt() & 4294967295L;
                                            }
                                            if (!z7) {
                                                String.format("Offset: %d, tagName: %s", Long.valueOf(j7), dVar.f4531b);
                                            }
                                            if (j7 > 0 && (((i9 = fVar.f4525o) == -1 || j7 < i9) && !hashSet.contains(Integer.valueOf((int) j7)))) {
                                                fVar.c(j7);
                                                t(fVar, num.intValue());
                                            }
                                            fVar.c(j8);
                                        } else {
                                            readUnsignedShort = fVar.readUnsignedShort();
                                        }
                                        j7 = readUnsignedShort;
                                        if (!z7) {
                                        }
                                        if (j7 > 0) {
                                            fVar.c(j7);
                                            t(fVar, num.intValue());
                                        }
                                        fVar.c(j8);
                                    } else {
                                        int i13 = fVar.f4522l + this.f4570h;
                                        byte[] bArr = new byte[(int) j6];
                                        fVar.readFully(bArr);
                                        c cVar = new c(i13, bArr, readUnsignedShort3, i8);
                                        hashMapArr2[i6].put(dVar.f4531b, cVar);
                                        String str3 = dVar.f4531b;
                                        if ("DNGVersion".equals(str3)) {
                                            this.f4567c = 3;
                                        }
                                        if ((("Make".equals(str3) || "Model".equals(str3)) && cVar.f(this.f4569f).contains("PENTAX")) || ("Compression".equals(str3) && cVar.e(this.f4569f) == 65535)) {
                                            this.f4567c = 8;
                                        }
                                        if (fVar.f4522l != j8) {
                                            fVar.c(j8);
                                        }
                                    }
                                }
                                s5 = (short) (s4 + 1);
                                readShort = s6;
                                i11 = 5;
                                i10 = i6;
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            s5 = (short) (s4 + 1);
                            readShort = s6;
                            i11 = 5;
                            i10 = i6;
                        }
                    }
                }
                j6 = 0;
                z6 = false;
                if (!z6) {
                }
                s5 = (short) (s4 + 1);
                readShort = s6;
                i11 = 5;
                i10 = i6;
            }
            int readInt3 = fVar.readInt();
            if (z5) {
                String.format("nextIfdOffset: %d", Integer.valueOf(readInt3));
            }
            long j9 = readInt3;
            if (j9 > 0 && !hashSet.contains(Integer.valueOf(readInt3))) {
                fVar.c(j9);
                if (hashMapArr[4].isEmpty()) {
                    t(fVar, 4);
                } else if (hashMapArr[5].isEmpty()) {
                    t(fVar, 5);
                }
            }
        }
    }

    public final void u(int i6, String str, String str2) {
        HashMap[] hashMapArr = this.f4568d;
        if (!hashMapArr[i6].isEmpty() && hashMapArr[i6].get(str) != null) {
            HashMap hashMap = hashMapArr[i6];
            hashMap.put(str2, hashMap.get(str));
            hashMapArr[i6].remove(str);
        }
    }

    public final void v(b bVar) {
        c cVar;
        HashMap hashMap = this.f4568d[4];
        c cVar2 = (c) hashMap.get("Compression");
        if (cVar2 != null) {
            int e = cVar2.e(this.f4569f);
            if (e != 1) {
                if (e != 6) {
                    if (e != 7) {
                        return;
                    }
                } else {
                    n(bVar, hashMap);
                    return;
                }
            }
            c cVar3 = (c) hashMap.get("BitsPerSample");
            if (cVar3 != null) {
                int[] iArr = (int[]) cVar3.g(this.f4569f);
                int[] iArr2 = f4551m;
                if (!Arrays.equals(iArr2, iArr)) {
                    if (this.f4567c == 3 && (cVar = (c) hashMap.get("PhotometricInterpretation")) != null) {
                        int e4 = cVar.e(this.f4569f);
                        if ((e4 != 1 || !Arrays.equals(iArr, f4552n)) && (e4 != 6 || !Arrays.equals(iArr, iArr2))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                c cVar4 = (c) hashMap.get("StripOffsets");
                c cVar5 = (c) hashMap.get("StripByteCounts");
                if (cVar4 != null && cVar5 != null) {
                    long[] h6 = e2.e.h(cVar4.g(this.f4569f));
                    long[] h7 = e2.e.h(cVar5.g(this.f4569f));
                    if (h6 != null && h6.length != 0 && h7 != null && h7.length != 0 && h6.length == h7.length) {
                        long j6 = 0;
                        for (long j7 : h7) {
                            j6 += j7;
                        }
                        byte[] bArr = new byte[(int) j6];
                        this.g = true;
                        int i6 = 0;
                        int i7 = 0;
                        for (int i8 = 0; i8 < h6.length; i8++) {
                            int i9 = (int) h6[i8];
                            int i10 = (int) h7[i8];
                            if (i8 < h6.length - 1 && i9 + i10 != h6[i8 + 1]) {
                                this.g = false;
                            }
                            int i11 = i9 - i6;
                            if (i11 >= 0) {
                                try {
                                    bVar.a(i11);
                                    int i12 = i6 + i11;
                                    byte[] bArr2 = new byte[i10];
                                    bVar.readFully(bArr2);
                                    i6 = i12 + i10;
                                    System.arraycopy(bArr2, 0, bArr, i7, i10);
                                    i7 += i10;
                                } catch (EOFException unused) {
                                    return;
                                }
                            }
                            return;
                        }
                        if (this.g) {
                            long j8 = h6[0];
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        n(bVar, hashMap);
    }

    public final void w(int i6, int i7) {
        HashMap[] hashMapArr = this.f4568d;
        if (!hashMapArr[i6].isEmpty() && !hashMapArr[i7].isEmpty()) {
            c cVar = (c) hashMapArr[i6].get("ImageLength");
            c cVar2 = (c) hashMapArr[i6].get("ImageWidth");
            c cVar3 = (c) hashMapArr[i7].get("ImageLength");
            c cVar4 = (c) hashMapArr[i7].get("ImageWidth");
            if (cVar != null && cVar2 != null && cVar3 != null && cVar4 != null) {
                int e = cVar.e(this.f4569f);
                int e4 = cVar2.e(this.f4569f);
                int e6 = cVar3.e(this.f4569f);
                int e7 = cVar4.e(this.f4569f);
                if (e < e6 && e4 < e7) {
                    HashMap hashMap = hashMapArr[i6];
                    hashMapArr[i6] = hashMapArr[i7];
                    hashMapArr[i7] = hashMap;
                }
            }
        }
    }

    public final void x(f fVar, int i6) {
        c c6;
        c c7;
        HashMap[] hashMapArr = this.f4568d;
        c cVar = (c) hashMapArr[i6].get("DefaultCropSize");
        c cVar2 = (c) hashMapArr[i6].get("SensorTopBorder");
        c cVar3 = (c) hashMapArr[i6].get("SensorLeftBorder");
        c cVar4 = (c) hashMapArr[i6].get("SensorBottomBorder");
        c cVar5 = (c) hashMapArr[i6].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f4526a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f4569f);
                if (eVarArr != null && eVarArr.length == 2) {
                    c6 = c.b(eVarArr[0], this.f4569f);
                    c7 = c.b(eVarArr[1], this.f4569f);
                } else {
                    Arrays.toString(eVarArr);
                    return;
                }
            } else {
                int[] iArr = (int[]) cVar.g(this.f4569f);
                if (iArr != null && iArr.length == 2) {
                    c6 = c.c(iArr[0], this.f4569f);
                    c7 = c.c(iArr[1], this.f4569f);
                } else {
                    Arrays.toString(iArr);
                    return;
                }
            }
            hashMapArr[i6].put("ImageWidth", c6);
            hashMapArr[i6].put("ImageLength", c7);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int e = cVar2.e(this.f4569f);
            int e4 = cVar4.e(this.f4569f);
            int e6 = cVar5.e(this.f4569f);
            int e7 = cVar3.e(this.f4569f);
            if (e4 > e && e6 > e7) {
                c c8 = c.c(e4 - e, this.f4569f);
                c c9 = c.c(e6 - e7, this.f4569f);
                hashMapArr[i6].put("ImageLength", c8);
                hashMapArr[i6].put("ImageWidth", c9);
                return;
            }
            return;
        }
        c cVar6 = (c) hashMapArr[i6].get("ImageLength");
        c cVar7 = (c) hashMapArr[i6].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) hashMapArr[i6].get("JPEGInterchangeFormat");
            c cVar9 = (c) hashMapArr[i6].get("JPEGInterchangeFormatLength");
            if (cVar8 != null && cVar9 != null) {
                int e8 = cVar8.e(this.f4569f);
                int e9 = cVar8.e(this.f4569f);
                fVar.c(e8);
                byte[] bArr = new byte[e9];
                fVar.readFully(bArr);
                f(new b(bArr), e8, i6);
            }
        }
    }

    public final void y() {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] hashMapArr = this.f4568d;
        c cVar = (c) hashMapArr[1].get("PixelXDimension");
        c cVar2 = (c) hashMapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            hashMapArr[0].put("ImageWidth", cVar);
            hashMapArr[0].put("ImageLength", cVar2);
        }
        if (hashMapArr[4].isEmpty() && o(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        o(hashMapArr[4]);
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
