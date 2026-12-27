package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class OE {

    /* renamed from: a, reason: collision with root package name */
    public final String f9577a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9578b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9579c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f9580d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9581f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f9582h;

    public OE(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.f9577a = str;
        this.f9578b = str2;
        this.f9579c = str3;
        this.f9580d = codecCapabilities;
        this.g = z5;
        this.e = z6;
        this.f9581f = z7;
        this.f9582h = AbstractC0734ha.g(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ("Nexus 10".equals(r3) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r8) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r11.isFeatureSupported("secure-playback") != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OE b(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6) {
        boolean z7;
        String str4;
        String str5;
        String str6;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z8;
        boolean z9;
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (AbstractC1230sp.f14158a <= 22) {
                String str7 = AbstractC1230sp.f14161d;
                if (!"ODROID-XU3".equals(str7)) {
                }
                if (!"OMX.Exynos.AVC.Decoder".equals(str)) {
                }
            }
            z7 = true;
            if (codecCapabilities != null) {
                int i6 = AbstractC1230sp.f14158a;
                codecCapabilities.isFeatureSupported("tunneled-playback");
            }
            if (!z6) {
                if (codecCapabilities != null) {
                    int i7 = AbstractC1230sp.f14158a;
                }
                str4 = str;
                str5 = str2;
                str6 = str3;
                codecCapabilities2 = codecCapabilities;
                z8 = z5;
                z9 = false;
                return new OE(str4, str5, str6, codecCapabilities2, z8, z7, z9);
            }
            str4 = str;
            str5 = str2;
            str6 = str3;
            codecCapabilities2 = codecCapabilities;
            z8 = z5;
            z9 = true;
            return new OE(str4, str5, str6, codecCapabilities2, z8, z7, z9);
        }
        z7 = false;
        if (codecCapabilities != null) {
        }
        if (!z6) {
        }
        str4 = str;
        str5 = str2;
        str6 = str3;
        codecCapabilities2 = codecCapabilities;
        z8 = z5;
        z9 = true;
        return new OE(str4, str5, str6, codecCapabilities2, z8, z7, z9);
    }

    public static Point f(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i8 = AbstractC1230sp.f14158a;
        return new Point((((i6 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i7 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public static boolean h(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7, double d6) {
        Point f6 = f(videoCapabilities, i6, i7);
        int i8 = f6.x;
        int i9 = f6.y;
        if (d6 != -1.0d && d6 >= 1.0d) {
            return videoCapabilities.areSizeAndRateSupported(i8, i9, Math.floor(d6));
        }
        return videoCapabilities.isSizeSupported(i8, i9);
    }

    public final LC a(A0 a02, A0 a03) {
        int i6;
        A0 a04;
        A0 a05;
        int i7;
        if (true != AbstractC1230sp.c(a02.f7130m, a03.f7130m)) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        if (this.f9582h) {
            if (a02.f7138u != a03.f7138u) {
                i6 |= 1024;
            }
            if (!this.e && (a02.f7135r != a03.f7135r || a02.f7136s != a03.f7136s)) {
                i6 |= 512;
            }
            PD pd = a02.f7142y;
            boolean d6 = PD.d(pd);
            PD pd2 = a03.f7142y;
            if ((!d6 || !PD.d(pd2)) && !AbstractC1230sp.c(pd, pd2)) {
                i6 |= 2048;
            }
            if (AbstractC1230sp.f14161d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f9577a) && !a02.a(a03)) {
                i6 |= 2;
            }
            if (i6 == 0) {
                if (true != a02.a(a03)) {
                    i7 = 2;
                } else {
                    i7 = 3;
                }
                return new LC(this.f9577a, a02, a03, i7, 0);
            }
            a04 = a02;
            a05 = a03;
        } else {
            a04 = a02;
            a05 = a03;
            if (a04.f7143z != a05.f7143z) {
                i6 |= 4096;
            }
            if (a04.f7112A != a05.f7112A) {
                i6 |= 8192;
            }
            if (a04.f7113B != a05.f7113B) {
                i6 |= 16384;
            }
            String str = this.f9578b;
            if (i6 == 0 && "audio/mp4a-latm".equals(str)) {
                Pair a6 = AbstractC0470bF.a(a04);
                Pair a7 = AbstractC0470bF.a(a05);
                if (a6 != null && a7 != null) {
                    int intValue = ((Integer) a6.first).intValue();
                    int intValue2 = ((Integer) a7.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new LC(this.f9577a, a04, a05, 3, 0);
                    }
                }
            }
            if (!a04.a(a05)) {
                i6 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i6 |= 2;
            }
            if (i6 == 0) {
                return new LC(this.f9577a, a04, a05, 1, 0);
            }
        }
        return new LC(this.f9577a, a04, a05, 0, i6);
    }

    public final boolean c(A0 a02) {
        boolean z5;
        int i6;
        int i7;
        String str = a02.f7130m;
        String str2 = this.f9578b;
        if (!str2.equals(str) && !str2.equals(AbstractC0470bF.b(a02))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 || !i(a02, true)) {
            return false;
        }
        if (this.f9582h) {
            int i8 = a02.f7135r;
            if (i8 > 0 && (i7 = a02.f7136s) > 0) {
                int i9 = AbstractC1230sp.f14158a;
                return e(i8, i7, a02.f7137t);
            }
        } else {
            int i10 = AbstractC1230sp.f14158a;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9580d;
            int i11 = a02.f7112A;
            if (i11 != -1) {
                if (codecCapabilities == null) {
                    g("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    g("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i11)) {
                    g("sampleRate.support, " + i11);
                    return false;
                }
            }
            int i12 = a02.f7143z;
            if (i12 != -1) {
                if (codecCapabilities == null) {
                    g("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    g("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((AbstractC1230sp.f14158a < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i6 = 6;
                    } else if ("audio/eac3".equals(str2)) {
                        i6 = 16;
                    } else {
                        i6 = 30;
                    }
                    AbstractC0821jb.x("AssumedMaxChannelAdjustment: " + this.f9577a + ", [" + maxInputChannelCount + " to " + i6 + "]");
                    maxInputChannelCount = i6;
                }
                if (maxInputChannelCount < i12) {
                    g("channelCount.support, " + i12);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean d(A0 a02) {
        if (this.f9582h) {
            return this.e;
        }
        Pair a6 = AbstractC0470bF.a(a02);
        if (a6 != null && ((Integer) a6.first).intValue() == 42) {
            return true;
        }
        return false;
    }

    public final boolean e(int i6, int i7, double d6) {
        int i8;
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9580d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        int i9 = AbstractC1230sp.f14158a;
        if (i9 >= 29) {
            if (i9 >= 29 && ((bool = At.f7245b) == null || !bool.booleanValue())) {
                i8 = PE.a(videoCapabilities, i6, i7, d6);
            } else {
                i8 = 0;
            }
            if (i8 != 2) {
                if (i8 == 1) {
                    StringBuilder r5 = Up.r("sizeAndRate.cover, ", i6, "x", i7, "@");
                    r5.append(d6);
                    g(r5.toString());
                    return false;
                }
            }
            return true;
        }
        if (!h(videoCapabilities, i6, i7, d6)) {
            if (i6 < i7) {
                String str = this.f9577a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(AbstractC1230sp.f14159b)) && h(videoCapabilities, i7, i6, d6)) {
                    StringBuilder r6 = Up.r("sizeAndRate.rotated, ", i6, "x", i7, "@");
                    r6.append(d6);
                    AbstractC0821jb.l("AssumedSupport [" + r6.toString() + "] [" + str + ", " + this.f9578b + "] [" + AbstractC1230sp.e + "]");
                    return true;
                }
            }
            StringBuilder r7 = Up.r("sizeAndRate.support, ", i6, "x", i7, "@");
            r7.append(d6);
            g(r7.toString());
            return false;
        }
        return true;
    }

    public final void g(String str) {
        String str2 = AbstractC1230sp.e;
        StringBuilder p5 = AbstractC1854a.p("NoSupport [", str, "] [");
        p5.append(this.f9577a);
        p5.append(", ");
        p5.append(this.f9578b);
        p5.append("] [");
        p5.append(str2);
        p5.append("]");
        AbstractC0821jb.l(p5.toString());
    }

    public final boolean i(A0 a02, boolean z5) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i6;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair a6 = AbstractC0470bF.a(a02);
        if (a6 != null) {
            int intValue = ((Integer) a6.first).intValue();
            int intValue2 = ((Integer) a6.second).intValue();
            boolean equals = "video/dolby-vision".equals(a02.f7130m);
            int i7 = 8;
            String str = this.f9578b;
            if (equals) {
                if ("video/avc".equals(str)) {
                    intValue2 = 0;
                    intValue = 8;
                } else if ("video/hevc".equals(str)) {
                    intValue2 = 0;
                    intValue = 2;
                }
            }
            if (!this.f9582h) {
                if (intValue == 42) {
                    intValue = 42;
                }
            }
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f9580d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            if (AbstractC1230sp.f14158a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
                if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
                    i6 = videoCapabilities.getBitrateRange().getUpper().intValue();
                } else {
                    i6 = 0;
                }
                if (i6 >= 180000000) {
                    i7 = 1024;
                } else if (i6 >= 120000000) {
                    i7 = 512;
                } else if (i6 >= 60000000) {
                    i7 = 256;
                } else if (i6 >= 30000000) {
                    i7 = 128;
                } else if (i6 >= 18000000) {
                    i7 = 64;
                } else if (i6 >= 12000000) {
                    i7 = 32;
                } else if (i6 >= 7200000) {
                    i7 = 16;
                } else if (i6 < 3600000) {
                    if (i6 >= 1800000) {
                        i7 = 4;
                    } else if (i6 >= 800000) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                codecProfileLevel.profile = 1;
                codecProfileLevel.level = i7;
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z5)) {
                    if ("video/hevc".equals(str) && intValue == 2) {
                        String str2 = AbstractC1230sp.f14159b;
                        if (!"sailfish".equals(str2) && !"marlin".equals(str2)) {
                        }
                    }
                }
            }
            g("codec.profileLevel, " + a02.f7127j + ", " + this.f9579c);
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.f9577a;
    }
}
