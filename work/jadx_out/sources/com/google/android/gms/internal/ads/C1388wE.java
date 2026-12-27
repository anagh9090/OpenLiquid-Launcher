package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.wE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1388wE extends VE implements InterfaceC0816jD {

    /* renamed from: G0, reason: collision with root package name */
    public final Context f15131G0;

    /* renamed from: H0, reason: collision with root package name */
    public final C1066p f15132H0;

    /* renamed from: I0, reason: collision with root package name */
    public final C1300uE f15133I0;

    /* renamed from: J0, reason: collision with root package name */
    public int f15134J0;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f15135K0;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f15136L0;

    /* renamed from: M0, reason: collision with root package name */
    public A0 f15137M0;

    /* renamed from: N0, reason: collision with root package name */
    public A0 f15138N0;

    /* renamed from: O0, reason: collision with root package name */
    public long f15139O0;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f15140P0;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f15141Q0;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f15142R0;

    /* renamed from: S0, reason: collision with root package name */
    public int f15143S0;

    public C1388wE(Context context, C0441an c0441an, Handler handler, WC wc, C1300uE c1300uE) {
        super(1, c0441an, 44100.0f);
        this.f15131G0 = context.getApplicationContext();
        this.f15133I0 = c1300uE;
        this.f15143S0 = -1000;
        this.f15132H0 = new C1066p(handler, wc);
        c1300uE.f14762m = new C1103pt(16, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r5 != null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0130  */
    @Override // com.google.android.gms.internal.ads.VE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int J(C1110q c1110q, A0 a02) {
        boolean z5;
        int i6;
        S s4;
        Iu d6;
        OE oe;
        boolean z6;
        int i7;
        int i8;
        ZD zd;
        boolean booleanValue;
        boolean z7;
        OE oe2;
        int i9 = 1;
        int i10 = 128;
        if (!"audio".equals(AbstractC0734ha.h(a02.f7130m))) {
            return 128;
        }
        int i11 = AbstractC1230sp.f14158a;
        int i12 = a02.f7118G;
        if (i12 != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        String str = a02.f7130m;
        C1300uE c1300uE = this.f15133I0;
        int i13 = a02.f7143z;
        int i14 = a02.f7112A;
        if (z5) {
            if (i12 != 0) {
                List c6 = AbstractC0470bF.c("audio/raw", false, false);
                if (c6.isEmpty()) {
                    oe2 = null;
                } else {
                    oe2 = (OE) c6.get(0);
                }
            }
            if (c1300uE.f14745T) {
                zd = ZD.f11186d;
            } else {
                C0946mB c0946mB = c1300uE.f14770u;
                C1064oy c1064oy = c1300uE.f14751Z;
                c1064oy.getClass();
                c0946mB.getClass();
                int i15 = AbstractC1230sp.f14158a;
                if (i15 >= 29 && i14 != -1) {
                    Boolean bool = (Boolean) c1064oy.f13484l;
                    if (bool != null) {
                        booleanValue = bool.booleanValue();
                    } else {
                        Context context = (Context) c1064oy.f13483k;
                        if (context != null) {
                            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                            if (audioManager != null) {
                                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                                if (parameters != null && parameters.equals("offloadVariableRateSupported=1")) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                c1064oy.f13484l = Boolean.valueOf(z7);
                            } else {
                                c1064oy.f13484l = Boolean.FALSE;
                            }
                        } else {
                            c1064oy.f13484l = Boolean.FALSE;
                        }
                        booleanValue = ((Boolean) c1064oy.f13484l).booleanValue();
                    }
                    str.getClass();
                    int a6 = AbstractC0734ha.a(str, a02.f7127j);
                    if (a6 != 0 && i15 >= AbstractC1230sp.n(a6)) {
                        int o5 = AbstractC1230sp.o(i13);
                        if (o5 == 0) {
                            zd = ZD.f11186d;
                        } else {
                            try {
                                AudioFormat y5 = AbstractC1230sp.y(i14, o5, a6);
                                if (i15 >= 31) {
                                    zd = AbstractC0905lE.a(y5, (AudioAttributes) c0946mB.a().f7545l, booleanValue);
                                } else {
                                    zd = AbstractC0861kE.a(y5, (AudioAttributes) c0946mB.a().f7545l, booleanValue);
                                }
                            } catch (IllegalArgumentException unused) {
                                zd = ZD.f11186d;
                            }
                        }
                    } else {
                        zd = ZD.f11186d;
                    }
                } else {
                    zd = ZD.f11186d;
                }
            }
            if (!zd.f11187a) {
                i6 = 0;
            } else {
                if (true != zd.f11188b) {
                    i6 = 512;
                } else {
                    i6 = 1536;
                }
                if (zd.f11189c) {
                    i6 |= 2048;
                }
            }
            if (c1300uE.k(a02) != 0) {
                return i6 | 172;
            }
            if ("audio/raw".equals(str) || c1300uE.k(a02) != 0) {
                s4 = new S();
                s4.b("audio/raw");
                s4.f10065y = i13;
                s4.f10066z = i14;
                s4.f10037A = 2;
                if (c1300uE.k(new A0(s4)) != 0) {
                    if (str == null) {
                        d6 = Iu.f8795o;
                    } else {
                        if (c1300uE.k(a02) != 0) {
                            List c7 = AbstractC0470bF.c("audio/raw", false, false);
                            if (c7.isEmpty()) {
                                oe = null;
                            } else {
                                oe = (OE) c7.get(0);
                            }
                            if (oe != null) {
                                d6 = AbstractC1191ru.o(oe);
                            }
                        }
                        d6 = AbstractC0470bF.d(a02, false, false);
                    }
                    if (!d6.isEmpty()) {
                        if (!z5) {
                            i9 = 2;
                        } else {
                            OE oe3 = (OE) d6.get(0);
                            boolean c8 = oe3.c(a02);
                            if (!c8) {
                                for (int i16 = 1; i16 < d6.f8797n; i16++) {
                                    OE oe4 = (OE) d6.get(i16);
                                    if (oe4.c(a02)) {
                                        oe3 = oe4;
                                        z6 = false;
                                        c8 = true;
                                        break;
                                    }
                                }
                            }
                            z6 = true;
                            if (true != c8) {
                                i7 = 3;
                            } else {
                                i7 = 4;
                            }
                            int i17 = 8;
                            if (c8 && oe3.d(a02)) {
                                i17 = 16;
                            }
                            if (true != oe3.g) {
                                i8 = 0;
                            } else {
                                i8 = 64;
                            }
                            if (true != z6) {
                                i10 = 0;
                            }
                            return i8 | i7 | i17 | 32 | i10 | i6;
                        }
                    }
                }
            }
            return i9 | 128;
        }
        i6 = 0;
        if ("audio/raw".equals(str)) {
        }
        s4 = new S();
        s4.b("audio/raw");
        s4.f10065y = i13;
        s4.f10066z = i14;
        s4.f10037A = 2;
        if (c1300uE.k(new A0(s4)) != 0) {
        }
        return i9 | 128;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final LC K(OE oe, A0 a02, A0 a03) {
        boolean z5;
        int i6;
        int i7;
        LC a6 = oe.a(a02, a03);
        if (this.f10548E0 == null && b0(a03)) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i8 = a6.e;
        if (z5) {
            i8 |= 32768;
        }
        if (q0(oe, a03) > this.f15134J0) {
            i8 |= 64;
        }
        if (i8 != 0) {
            i7 = i8;
            i6 = 0;
        } else {
            i6 = a6.f9155d;
            i7 = 0;
        }
        return new LC(oe.f9577a, a02, a03, i6, i7);
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final LC L(C0620es c0620es) {
        A0 a02 = (A0) c0620es.f12061k;
        a02.getClass();
        this.f15137M0 = a02;
        LC L5 = super.L(c0620es);
        C1066p c1066p = this.f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC1022o(c1066p, a02, L5, 12));
        }
        return L5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
    
        if ("AXON 7 mini".equals(r2) == false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f  */
    @Override // com.google.android.gms.internal.ads.VE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final KE O(OE oe, A0 a02, float f6) {
        boolean z5;
        boolean z6;
        MediaFormat mediaFormat;
        A0 a03;
        A0[] a0Arr = this.f10597t;
        a0Arr.getClass();
        int length = a0Arr.length;
        int q02 = q0(oe, a02);
        if (length != 1) {
            for (A0 a04 : a0Arr) {
                if (oe.a(a02, a04).f9155d != 0) {
                    q02 = Math.max(q02, q0(oe, a04));
                }
            }
        }
        this.f15134J0 = q02;
        int i6 = AbstractC1230sp.f14158a;
        String str = oe.f9577a;
        if (i6 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(AbstractC1230sp.f14160c)) {
            String str2 = AbstractC1230sp.f14159b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z5 = true;
                this.f15135K0 = z5;
                if (!str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder")) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f15136L0 = z6;
                int i7 = this.f15134J0;
                mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", oe.f9579c);
                mediaFormat.setInteger("channel-count", a02.f7143z);
                int i8 = a02.f7112A;
                mediaFormat.setInteger("sample-rate", i8);
                L.I(mediaFormat, a02.f7132o);
                L.p(mediaFormat, "max-input-size", i7);
                if (i6 >= 23) {
                    mediaFormat.setInteger("priority", 0);
                    if (f6 != -1.0f) {
                        if (i6 == 23) {
                            String str3 = AbstractC1230sp.f14161d;
                            if (!"ZTE B2017G".equals(str3)) {
                            }
                        }
                        mediaFormat.setFloat("operating-rate", f6);
                    }
                }
                String str4 = a02.f7130m;
                if (i6 <= 28 && "audio/ac4".equals(str4)) {
                    mediaFormat.setInteger("ac4-is-sync", 1);
                }
                if (i6 >= 24) {
                    S s4 = new S();
                    s4.b("audio/raw");
                    s4.f10065y = a02.f7143z;
                    s4.f10066z = i8;
                    s4.f10037A = 4;
                    if (this.f15133I0.k(new A0(s4)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i6 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i6 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.f15143S0));
                }
                if (!"audio/raw".equals(oe.f9578b) && !"audio/raw".equals(str4)) {
                    a03 = a02;
                } else {
                    a03 = null;
                }
                this.f15138N0 = a03;
                return new KE(oe, mediaFormat, a02, null);
            }
        }
        z5 = false;
        this.f15135K0 = z5;
        if (!str.equals("OMX.google.opus.decoder")) {
        }
        z6 = true;
        this.f15136L0 = z6;
        int i72 = this.f15134J0;
        mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", oe.f9579c);
        mediaFormat.setInteger("channel-count", a02.f7143z);
        int i82 = a02.f7112A;
        mediaFormat.setInteger("sample-rate", i82);
        L.I(mediaFormat, a02.f7132o);
        L.p(mediaFormat, "max-input-size", i72);
        if (i6 >= 23) {
        }
        String str42 = a02.f7130m;
        if (i6 <= 28) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i6 >= 24) {
        }
        if (i6 >= 32) {
        }
        if (i6 >= 35) {
        }
        if (!"audio/raw".equals(oe.f9578b)) {
        }
        a03 = null;
        this.f15138N0 = a03;
        return new KE(oe, mediaFormat, a02, null);
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final ArrayList P(C1110q c1110q, A0 a02) {
        Iu d6;
        OE oe;
        if (a02.f7130m == null) {
            d6 = Iu.f8795o;
        } else {
            if (this.f15133I0.k(a02) != 0) {
                List c6 = AbstractC0470bF.c("audio/raw", false, false);
                if (c6.isEmpty()) {
                    oe = null;
                } else {
                    oe = (OE) c6.get(0);
                }
                if (oe != null) {
                    d6 = AbstractC1191ru.o(oe);
                }
            }
            d6 = AbstractC0470bF.d(a02, false, false);
        }
        Pattern pattern = AbstractC0470bF.f11464a;
        ArrayList arrayList = new ArrayList(d6);
        Collections.sort(arrayList, new WE(new GD(a02)));
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void S(YB yb) {
        A0 a02;
        if (AbstractC1230sp.f14158a >= 29 && (a02 = yb.f11030c) != null && Objects.equals(a02.f7130m, "audio/opus") && this.f10580k0) {
            ByteBuffer byteBuffer = yb.f11033h;
            byteBuffer.getClass();
            yb.f11030c.getClass();
            if (byteBuffer.remaining() == 8) {
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong();
                AudioTrack audioTrack = this.f15133I0.f14766q;
                if (audioTrack != null) {
                    C1300uE.j(audioTrack);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void T(Exception exc) {
        AbstractC0821jb.s("Audio codec error", exc);
        C1066p c1066p = this.f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0425aE(c1066p, exc, 5));
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void U(long j6, long j7, String str) {
        C1066p c1066p = this.f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0425aE(c1066p, str, j6, j7));
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void V(String str) {
        C1066p c1066p = this.f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0425aE(c1066p, str, 8));
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void W(A0 a02, MediaFormat mediaFormat) {
        int i6;
        int i7;
        A0 a03 = this.f15138N0;
        int[] iArr = null;
        boolean z5 = true;
        if (a03 != null) {
            a02 = a03;
        } else if (this.f10559P != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(a02.f7130m)) {
                i6 = a02.f7113B;
            } else if (AbstractC1230sp.f14158a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i6 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i6 = AbstractC1230sp.r(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i6 = 2;
            }
            S s4 = new S();
            s4.b("audio/raw");
            s4.f10037A = i6;
            s4.f10038B = a02.f7114C;
            s4.f10039C = a02.f7115D;
            s4.f10050j = a02.f7128k;
            s4.f10043a = a02.f7120a;
            s4.f10044b = a02.f7121b;
            s4.f10045c = AbstractC1191ru.m(a02.f7122c);
            s4.f10046d = a02.f7123d;
            s4.e = a02.e;
            s4.f10047f = a02.f7124f;
            s4.f10065y = mediaFormat.getInteger("channel-count");
            s4.f10066z = mediaFormat.getInteger("sample-rate");
            A0 a04 = new A0(s4);
            boolean z6 = this.f15135K0;
            int i8 = a04.f7143z;
            if (z6 && i8 == 6 && (i7 = a02.f7143z) < 6) {
                iArr = new int[i7];
                for (int i9 = 0; i9 < i7; i9++) {
                    iArr[i9] = i9;
                }
            } else if (this.f15136L0) {
                if (i8 != 3) {
                    if (i8 != 5) {
                        if (i8 != 6) {
                            if (i8 != 7) {
                                if (i8 == 8) {
                                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                                }
                            } else {
                                iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                            }
                        } else {
                            iArr = new int[]{0, 2, 1, 5, 3, 4};
                        }
                    } else {
                        iArr = new int[]{0, 2, 1, 3, 4};
                    }
                } else {
                    iArr = new int[]{0, 2, 1};
                }
            }
            a02 = a04;
        }
        try {
            int i10 = AbstractC1230sp.f14158a;
            if (i10 >= 29) {
                if (this.f10580k0) {
                    i0();
                }
                if (i10 < 29) {
                    z5 = false;
                }
                K.W(z5);
            }
            this.f15133I0.l(a02, iArr);
        } catch (C0556dE e) {
            throw g0(e, e.f11822k, false, 5001);
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void Y() {
        this.f15133I0.f14730E = true;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void Z() {
        int i6;
        try {
            C1300uE c1300uE = this.f15133I0;
            if (!c1300uE.f14737L && c1300uE.i() && c1300uE.h()) {
                c1300uE.e();
                c1300uE.f14737L = true;
            }
        } catch (C0643fE e) {
            if (true != this.f10580k0) {
                i6 = 5002;
            } else {
                i6 = 5003;
            }
            throw g0(e, e.f12111m, e.f12110l, i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1343vD
    public final void a(int i6, Object obj) {
        C1300uE c1300uE = this.f15133I0;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 6) {
                    if (i6 != 12) {
                        if (i6 != 16) {
                            if (i6 != 9) {
                                if (i6 != 10) {
                                    if (i6 == 11) {
                                        this.f10557N = (C0424aD) obj;
                                        return;
                                    }
                                    return;
                                } else {
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    if (c1300uE.f14741P != intValue) {
                                        c1300uE.f14741P = intValue;
                                        c1300uE.m();
                                        return;
                                    }
                                    return;
                                }
                            }
                            obj.getClass();
                            c1300uE.f14774y = ((Boolean) obj).booleanValue();
                            C1081pE c1081pE = new C1081pE(c1300uE.f14773x, -9223372036854775807L, -9223372036854775807L);
                            if (c1300uE.i()) {
                                c1300uE.f14771v = c1081pE;
                                return;
                            } else {
                                c1300uE.f14772w = c1081pE;
                                return;
                            }
                        }
                        obj.getClass();
                        this.f15143S0 = ((Integer) obj).intValue();
                        LE le = this.f10559P;
                        if (le != null && AbstractC1230sp.f14158a >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.f15143S0));
                            le.i(bundle);
                            return;
                        }
                        return;
                    }
                    if (AbstractC1230sp.f14158a >= 23) {
                        AbstractC1344vE.a(c1300uE, obj);
                        return;
                    }
                    return;
                }
                QC qc = (QC) obj;
                qc.getClass();
                if (!c1300uE.f14742Q.equals(qc)) {
                    if (c1300uE.f14766q != null) {
                        c1300uE.f14742Q.getClass();
                    }
                    c1300uE.f14742Q = qc;
                    return;
                }
                return;
            }
            C0946mB c0946mB = (C0946mB) obj;
            c0946mB.getClass();
            if (!c1300uE.f14770u.equals(c0946mB)) {
                c1300uE.f14770u = c0946mB;
                C0363Sb c0363Sb = c1300uE.f14768s;
                if (c0363Sb != null) {
                    c0363Sb.f10136s = c0946mB;
                    c0363Sb.j(UD.b(c0363Sb.f10128k, c0946mB, (YD) c0363Sb.f10135r));
                }
                c1300uE.m();
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        if (c1300uE.f14733H != floatValue) {
            c1300uE.f14733H = floatValue;
            if (c1300uE.i()) {
                int i7 = AbstractC1230sp.f14158a;
                c1300uE.f14766q.setVolume(c1300uE.f14733H);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean a0(long j6, long j7, LE le, ByteBuffer byteBuffer, int i6, int i7, int i8, long j8, boolean z5, boolean z6, A0 a02) {
        byteBuffer.getClass();
        if (this.f15138N0 != null && (i7 & 2) != 0) {
            le.getClass();
            le.c(i6);
            return true;
        }
        C1300uE c1300uE = this.f15133I0;
        if (z5) {
            if (le != null) {
                le.c(i6);
            }
            this.f10610z0.f9051f += i8;
            c1300uE.f14730E = true;
            return true;
        }
        try {
            if (c1300uE.p(byteBuffer, j8, i8)) {
                if (le != null) {
                    le.c(i6);
                }
                this.f10610z0.e += i8;
                return true;
            }
            return false;
        } catch (C0599eE e) {
            A0 a03 = this.f15137M0;
            if (this.f10580k0) {
                i0();
            }
            throw g0(e, a03, e.f12001l, 5001);
        } catch (C0643fE e4) {
            if (this.f10580k0) {
                i0();
            }
            throw g0(e4, a02, e4.f12110l, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final long b() {
        if (this.f10593r == 2) {
            r0();
        }
        return this.f15139O0;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean b0(A0 a02) {
        i0();
        if (this.f15133I0.k(a02) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final void c(C0398Ya c0398Ya) {
        C1300uE c1300uE = this.f15133I0;
        c1300uE.getClass();
        c1300uE.f14773x = new C0398Ya(Math.max(0.1f, Math.min(c0398Ya.f11040a, 8.0f)), Math.max(0.1f, Math.min(c0398Ya.f11041b, 8.0f)));
        C1081pE c1081pE = new C1081pE(c0398Ya, -9223372036854775807L, -9223372036854775807L);
        if (c1300uE.i()) {
            c1300uE.f14771v = c1081pE;
        } else {
            c1300uE.f14772w = c1081pE;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void d() {
        WD wd;
        C0363Sb c0363Sb = this.f15133I0.f14768s;
        if (c0363Sb != null && c0363Sb.f10129l) {
            c0363Sb.f10134q = null;
            int i6 = AbstractC1230sp.f14158a;
            Context context = c0363Sb.f10128k;
            if (i6 >= 23 && (wd = (WD) c0363Sb.f10131n) != null) {
                VD.b(context, wd);
            }
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) c0363Sb.f10132o;
            if (broadcastReceiver != null) {
                context.unregisterReceiver(broadcastReceiver);
            }
            XD xd = (XD) c0363Sb.f10133p;
            if (xd != null) {
                xd.f10922a.unregisterContentObserver(xd);
            }
            c0363Sb.f10129l = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void e() {
        C1300uE c1300uE = this.f15133I0;
        this.f15142R0 = false;
        try {
            try {
                M();
                y();
                if (this.f15141Q0) {
                    this.f15141Q0 = false;
                    c1300uE.o();
                }
            } finally {
                this.f10548E0 = null;
            }
        } catch (Throwable th) {
            if (this.f15141Q0) {
                this.f15141Q0 = false;
                c1300uE.o();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final C0398Ya f() {
        return this.f15133I0.f14773x;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void g() {
        this.f15133I0.n();
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void h() {
        r0();
        C1300uE c1300uE = this.f15133I0;
        c1300uE.f14740O = false;
        if (c1300uE.i()) {
            C0775iE c0775iE = c1300uE.g;
            c0775iE.f12483k = 0L;
            c0775iE.f12495w = 0;
            c0775iE.f12494v = 0;
            c0775iE.f12484l = 0L;
            c0775iE.f12471C = 0L;
            c0775iE.f12474F = 0L;
            c0775iE.f12482j = false;
            if (c0775iE.f12496x == -9223372036854775807L) {
                C0731hE c0731hE = c0775iE.e;
                c0731hE.getClass();
                c0731hE.a(0);
            } else {
                c0775iE.f12498z = c0775iE.d();
                if (!C1300uE.j(c1300uE.f14766q)) {
                    return;
                }
            }
            c1300uE.f14766q.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final InterfaceC0816jD h0() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public final boolean i() {
        boolean z5 = this.f15142R0;
        this.f15142R0 = false;
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void m0() {
        C1066p c1066p = this.f15132H0;
        this.f15141Q0 = true;
        this.f15137M0 = null;
        try {
            try {
                this.f15133I0.m();
                super.m0();
                KC kc = this.f10610z0;
                c1066p.getClass();
                synchronized (kc) {
                }
                Handler handler = c1066p.f13485a;
                if (handler != null) {
                    handler.post(new Ym(15, c1066p, kc));
                }
            } catch (Throwable th) {
                super.m0();
                c1066p.b(this.f10610z0);
                throw th;
            }
        } catch (Throwable th2) {
            c1066p.b(this.f10610z0);
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.KC, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.VE
    public final void n0(boolean z5, boolean z6) {
        ?? obj = new Object();
        this.f10610z0 = obj;
        C1066p c1066p = this.f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0425aE(c1066p, obj, 0));
        }
        i0();
        OD od = this.f10589p;
        od.getClass();
        this.f15133I0.f14761l = od;
        f0();
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final String o() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void p0(long j6, boolean z5) {
        super.p0(j6, z5);
        this.f15133I0.m();
        this.f15139O0 = j6;
        this.f15142R0 = false;
        this.f15140P0 = true;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean q() {
        if (this.f10606x0) {
            C1300uE c1300uE = this.f15133I0;
            if (c1300uE.i()) {
                if (c1300uE.f14737L && !c1300uE.q()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int q0(OE oe, A0 a02) {
        int i6;
        if ("OMX.google.raw.decoder".equals(oe.f9577a) && (i6 = AbstractC1230sp.f14158a) < 24 && (i6 != 23 || !AbstractC1230sp.f(this.f15131G0))) {
            return -1;
        }
        return a02.f7131n;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean r() {
        if (!this.f15133I0.q() && !super.r()) {
            return false;
        }
        return true;
    }

    public final void r0() {
        long j6;
        ArrayDeque arrayDeque;
        long t5;
        boolean q5 = q();
        C1300uE c1300uE = this.f15133I0;
        if (c1300uE.i() && !c1300uE.f14731F) {
            long min = Math.min(c1300uE.g.a(q5), AbstractC1230sp.v(c1300uE.f14764o.e, c1300uE.b()));
            while (true) {
                arrayDeque = c1300uE.f14757h;
                if (arrayDeque.isEmpty() || min < ((C1081pE) arrayDeque.getFirst()).f13535c) {
                    break;
                } else {
                    c1300uE.f14772w = (C1081pE) arrayDeque.remove();
                }
            }
            long j7 = min - c1300uE.f14772w.f13535c;
            boolean isEmpty = arrayDeque.isEmpty();
            Bt bt = c1300uE.f14750Y;
            if (isEmpty) {
                C1486yh c1486yh = (C1486yh) bt.f7416d;
                if (c1486yh.h()) {
                    long j8 = c1486yh.f15616o;
                    if (j8 >= 1024) {
                        long j9 = c1486yh.f15615n;
                        C1135qh c1135qh = c1486yh.f15611j;
                        c1135qh.getClass();
                        int i6 = c1135qh.f13856k * c1135qh.f13849b;
                        long j10 = j9 - (i6 + i6);
                        int i7 = c1486yh.f15609h.f8738a;
                        int i8 = c1486yh.g.f8738a;
                        if (i7 == i8) {
                            j7 = AbstractC1230sp.w(j7, j10, j8, RoundingMode.FLOOR);
                        } else {
                            j7 = AbstractC1230sp.w(j7, j10 * i7, j8 * i8, RoundingMode.FLOOR);
                        }
                    } else {
                        j7 = (long) (c1486yh.f15606c * j7);
                    }
                }
                t5 = c1300uE.f14772w.f13534b + j7;
            } else {
                C1081pE c1081pE = (C1081pE) arrayDeque.getFirst();
                t5 = c1081pE.f13534b - AbstractC1230sp.t(c1081pE.f13535c - min, c1300uE.f14772w.f13533a.f11040a);
            }
            long j11 = ((C1432xE) bt.f7415c).f15291l;
            j6 = AbstractC1230sp.v(c1300uE.f14764o.e, j11) + t5;
            long j12 = c1300uE.f14747V;
            if (j11 > j12) {
                long v5 = AbstractC1230sp.v(c1300uE.f14764o.e, j11 - j12);
                c1300uE.f14747V = j11;
                c1300uE.f14748W += v5;
                if (c1300uE.f14749X == null) {
                    c1300uE.f14749X = new Handler(Looper.myLooper());
                }
                c1300uE.f14749X.removeCallbacksAndMessages(null);
                c1300uE.f14749X.postDelayed(new RunnableC0746hm(19, c1300uE), 100L);
            }
        } else {
            j6 = Long.MIN_VALUE;
        }
        if (j6 != Long.MIN_VALUE) {
            if (!this.f15140P0) {
                j6 = Math.max(this.f15139O0, j6);
            }
            this.f15139O0 = j6;
            this.f15140P0 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final float t(float f6, A0[] a0Arr) {
        int i6 = -1;
        for (A0 a02 : a0Arr) {
            int i7 = a02.f7112A;
            if (i7 != -1) {
                i6 = Math.max(i6, i7);
            }
        }
        if (i6 == -1) {
            return -1.0f;
        }
        return i6 * f6;
    }
}
