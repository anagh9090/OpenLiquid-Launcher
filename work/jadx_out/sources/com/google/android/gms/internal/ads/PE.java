package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PE {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        r6 = ((com.google.android.gms.internal.ads.OE) r4.get(r5)).f9580d.getVideoCapabilities().getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        a5.a.h();
        r4 = a5.a.d();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (r5 >= r6.size()) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        r2 = a5.a.f(r6.get(r5)).covers(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        if (r7 != 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        r7 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7, double d6) {
        List supportedPerformancePoints;
        boolean z5;
        int i8;
        List supportedPerformancePoints2;
        boolean covers;
        supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint e = a5.a.e(i6, i7, (int) d6);
            int i9 = 0;
            while (true) {
                char c6 = 2;
                z5 = true;
                if (i9 < supportedPerformancePoints.size()) {
                    covers = a5.a.f(supportedPerformancePoints.get(i9)).covers(e);
                    if (covers) {
                        i8 = 2;
                        break;
                    }
                    i9++;
                } else {
                    i8 = 1;
                    break;
                }
            }
            if (i8 == 1 && At.f7245b == null) {
                if (AbstractC1230sp.f14158a < 35) {
                    try {
                        S s4 = new S();
                        s4.b("video/avc");
                        A0 a02 = new A0(s4);
                        if (a02.f7130m != null) {
                            Iu d7 = AbstractC0470bF.d(a02, false, false);
                            int i10 = 0;
                            while (true) {
                                if (i10 < d7.f8797n) {
                                    if (((OE) d7.get(i10)).f9580d != null && ((OE) d7.get(i10)).f9580d.getVideoCapabilities() != null && supportedPerformancePoints2 != null && !supportedPerformancePoints2.isEmpty()) {
                                        break;
                                    }
                                    i10++;
                                } else {
                                    break;
                                }
                            }
                        }
                    } catch (YE unused) {
                    }
                    At.f7245b = Boolean.valueOf(z5);
                    if (!z5) {
                    }
                }
                z5 = false;
                At.f7245b = Boolean.valueOf(z5);
                if (!z5) {
                }
            }
            return i8;
        }
        return 0;
    }
}
