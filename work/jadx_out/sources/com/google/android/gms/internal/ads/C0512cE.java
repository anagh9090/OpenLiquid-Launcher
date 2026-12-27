package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.cE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0512cE implements InterfaceC0426aF, ZE, Lt {
    @Override // com.google.android.gms.internal.ads.ZE
    public boolean a() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public int b() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public boolean d(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public void e(Object obj) {
        ((NF) obj).getClass();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0426aF
    public int k(Object obj) {
        Pattern pattern = AbstractC0470bF.f11464a;
        String str = ((OE) obj).f9577a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        if (AbstractC1230sp.f14158a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
            return 0;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public MediaCodecInfo v(int i6) {
        return MediaCodecList.getCodecInfoAt(i6);
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        int i6 = C1522zG.f15771a;
        try {
            Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            Object invoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
            if (invoke != null) {
                return (InterfaceC0349Pf) invoke;
            }
            throw null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
