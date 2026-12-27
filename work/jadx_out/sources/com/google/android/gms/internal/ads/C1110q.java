package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import q3.C2030b;
import z1.InterfaceC2266a;

/* renamed from: com.google.android.gms.internal.ads.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1110q implements Z, InterfaceC0466bB, InterfaceC1417x, C, H, P1, W1, OA, InterfaceC2266a, InterfaceC0271Dd {

    /* renamed from: m, reason: collision with root package name */
    public static final C1110q f13726m;

    /* renamed from: n, reason: collision with root package name */
    public static final C1110q f13727n;

    /* renamed from: p, reason: collision with root package name */
    public static Cipher f13729p;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13738k;

    /* renamed from: l, reason: collision with root package name */
    public static final C1110q f13725l = new C1110q(0);

    /* renamed from: o, reason: collision with root package name */
    public static final C1110q f13728o = new C1110q(2);

    /* renamed from: q, reason: collision with root package name */
    public static final Object f13730q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public static final Object f13731r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f13732s = {61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, 63, 50, 108, -113, -103, 74};

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f13733t = {-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, 55, -29, -108, 95, 83};

    /* renamed from: u, reason: collision with root package name */
    public static final C1110q f13734u = new C1110q(5);

    /* renamed from: v, reason: collision with root package name */
    public static final C1110q f13735v = new C1110q(6);

    /* renamed from: w, reason: collision with root package name */
    public static final C1110q f13736w = new C1110q(8);

    /* renamed from: x, reason: collision with root package name */
    public static final C1110q f13737x = new C1110q(9);

    static {
        int i6 = 1;
        f13726m = new C1110q(i6);
        f13727n = new C1110q(i6);
    }

    public /* synthetic */ C1110q(int i6) {
        this.f13738k = i6;
    }

    public static final C0897l6 k(Context context, C0809j6 c0809j6) {
        com.bumptech.glide.manager.w wVar = new com.bumptech.glide.manager.w(context, 3);
        C0897l6 c0897l6 = new C0897l6(wVar);
        Qq qq = new Qq(wVar, c0809j6, c0897l6, 5);
        C0339Ob c0339Ob = new C0339Ob(wVar, c0897l6, 6, false);
        synchronized (wVar.f6886l) {
            C0767i6 c0767i6 = new C0767i6(context, A1.r.f67A.f83r.e(), qq, c0339Ob);
            wVar.f6888n = c0767i6;
            c0767i6.n();
        }
        return c0897l6;
    }

    public static /* bridge */ C1253tB l(Object obj) {
        JA ja = (JA) obj;
        C1253tB c1253tB = ja.zzt;
        if (c1253tB == C1253tB.f14231f) {
            C1253tB b2 = C1253tB.b();
            ja.zzt = b2;
            return b2;
        }
        return c1253tB;
    }

    public static String m(byte[] bArr, byte[] bArr2) {
        byte[] doFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f13730q) {
                v().init(1, secretKeySpec, (SecureRandom) null);
                doFinal = v().doFinal(bArr2);
                iv = v().getIV();
            }
            int length2 = doFinal.length + iv.length;
            ByteBuffer allocate = ByteBuffer.allocate(length2);
            allocate.put(iv).put(doFinal);
            allocate.flip();
            byte[] bArr3 = new byte[length2];
            allocate.get(bArr3);
            return Base64.encodeToString(bArr3, 2);
        } catch (InvalidKeyException e) {
            throw new Exception(e);
        } catch (NoSuchAlgorithmException e4) {
            throw new Exception(e4);
        } catch (BadPaddingException e6) {
            throw new Exception(e6);
        } catch (IllegalBlockSizeException e7) {
            throw new Exception(e7);
        } catch (NoSuchPaddingException e8) {
            throw new Exception(e8);
        }
    }

    public static final void n(Q0.j jVar, C0431ad c0431ad) {
        File externalStorageDirectory;
        Context context = (Context) c0431ad.f11334n;
        if (context != null) {
            String str = (String) c0431ad.f11335o;
            if (!TextUtils.isEmpty(str)) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) c0431ad.f11333m;
                jVar.e = context;
                jVar.f2696f = str;
                jVar.f2695d = (String) c0431ad.f11332l;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                jVar.f2697h = atomicBoolean;
                atomicBoolean.set(((Boolean) Q7.f9828c.t()).booleanValue());
                if (((AtomicBoolean) jVar.f2697h).get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
                    int i6 = Us.f10477a;
                    jVar.f2698i = new File(new File(externalStorageDirectory, "sdk_csi_data.txt").getPath());
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ((LinkedHashMap) jVar.f2693b).put((String) entry.getKey(), (String) entry.getValue());
                }
                AbstractC0257Bd.f7309a.execute(new G4(8, jVar));
                HashMap hashMap = (HashMap) jVar.f2694c;
                C1381w7 c1381w7 = C1381w7.f15113c;
                hashMap.put("action", c1381w7);
                hashMap.put("ad_format", c1381w7);
                hashMap.put("e", C1381w7.f15114d);
                return;
            }
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
    }

    public static boolean o(File file) {
        try {
            X509Certificate[][] v5 = L.v(file.getAbsolutePath());
            if (v5.length == 1) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(v5[0][0].getEncoded());
                if (Arrays.equals(f13732s, digest) || (!"user".equals(Build.TYPE) && Arrays.equals(f13733t, digest))) {
                    return true;
                }
                return false;
            }
            throw new GeneralSecurityException("APK has more than one signature.");
        } catch (C1289u3 e) {
            throw new GeneralSecurityException("Package is not signed", e);
        } catch (IOException | RuntimeException e4) {
            throw new GeneralSecurityException("Failed to verify signatures", e4);
        }
    }

    public static byte[] p(String str, byte[] bArr) {
        byte[] doFinal;
        int length = bArr.length;
        try {
            byte[] decode = Base64.decode(str, 2);
            if (decode.length == 0 && str.length() > 0) {
                throw new IllegalArgumentException("Unable to decode ".concat(str));
            }
            int length2 = decode.length;
            if (length2 > 16) {
                ByteBuffer allocate = ByteBuffer.allocate(length2);
                allocate.put(decode);
                allocate.flip();
                byte[] bArr2 = new byte[16];
                byte[] bArr3 = new byte[length2 - 16];
                allocate.get(bArr2);
                allocate.get(bArr3);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                synchronized (f13730q) {
                    v().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                    doFinal = v().doFinal(bArr3);
                }
                return doFinal;
            }
            throw new Exception();
        } catch (IllegalArgumentException e) {
            throw new Exception(e);
        } catch (InvalidAlgorithmParameterException e4) {
            throw new Exception(e4);
        } catch (InvalidKeyException e6) {
            throw new Exception(e6);
        } catch (NoSuchAlgorithmException e7) {
            throw new Exception(e7);
        } catch (BadPaddingException e8) {
            throw new Exception(e8);
        } catch (IllegalBlockSizeException e9) {
            throw new Exception(e9);
        } catch (NoSuchPaddingException e10) {
            throw new Exception(e10);
        }
    }

    public static final Cipher v() {
        Cipher cipher;
        synchronized (f13731r) {
            try {
                if (f13729p == null) {
                    f13729p = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f13729p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    public static boolean w(Object obj, Im im) {
        int i6 = im.f8762a;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) im.f8765d;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4) {
                            return false;
                        }
                        if (i8 == 5) {
                            im.s(5);
                            ((C1253tB) obj).c((i7 << 3) | 5, Integer.valueOf(abstractC1370vx.n()));
                            return true;
                        }
                        throw TA.a();
                    }
                    C1253tB b2 = C1253tB.b();
                    int i9 = i7 << 3;
                    while (im.w() != Integer.MAX_VALUE && w(b2, im)) {
                    }
                    if ((i9 | 4) == im.f8762a) {
                        if (b2.e) {
                            b2.e = false;
                        }
                        ((C1253tB) obj).c(i9 | 3, b2);
                        return true;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                ((C1253tB) obj).c((i7 << 3) | 2, im.z());
                return true;
            }
            im.s(1);
            ((C1253tB) obj).c((i7 << 3) | 1, Long.valueOf(abstractC1370vx.t()));
            return true;
        }
        im.s(0);
        ((C1253tB) obj).c(i7 << 3, Long.valueOf(abstractC1370vx.u()));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.P1
    public V a() {
        return new M(-9223372036854775807L, 0L);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
    }

    @Override // com.google.android.gms.internal.ads.W1
    public boolean c(A0 a02) {
        switch (this.f13738k) {
            case 19:
                String str = a02.f7130m;
                if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.W1
    public Y1 e(A0 a02) {
        char c6;
        Y1 c0937m2;
        switch (this.f13738k) {
            case 19:
                String str = a02.f7130m;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1351681404:
                            if (str.equals("application/dvbsubs")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1248334819:
                            if (str.equals("application/pgs")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1026075066:
                            if (str.equals("application/x-mp4-vtt")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1004728940:
                            if (str.equals("text/vtt")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 691401887:
                            if (str.equals("application/x-quicktime-tx3g")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 822864842:
                            if (str.equals("text/x-ssa")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1668750253:
                            if (str.equals("application/x-subrip")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1693976202:
                            if (str.equals("application/ttml+xml")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    List list = a02.f7132o;
                    switch (c6) {
                        case 0:
                            c0937m2 = new C0937m2(list);
                            break;
                        case 1:
                            return new C1049oj(3);
                        case 2:
                            return new C0922lo(3);
                        case 3:
                            return new C1113q2();
                        case 4:
                            c0937m2 = new C1420x2(list);
                            break;
                        case 5:
                            return new C2030b(3);
                        case 6:
                            c0937m2 = new C0805j2(list);
                            break;
                        case 7:
                            return new C1288u2();
                    }
                    return c0937m2;
                }
                throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(str)));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    @Override // com.google.android.gms.internal.ads.P1
    public long g(B b2) {
        return -1L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.W1
    public int h(A0 a02) {
        char c6;
        switch (this.f13738k) {
            case 19:
                String str = a02.f7130m;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1351681404:
                            if (str.equals("application/dvbsubs")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1248334819:
                            if (str.equals("application/pgs")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1026075066:
                            if (str.equals("application/x-mp4-vtt")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1004728940:
                            if (str.equals("text/vtt")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 691401887:
                            if (str.equals("application/x-quicktime-tx3g")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 822864842:
                            if (str.equals("text/x-ssa")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1668750253:
                            if (str.equals("application/x-subrip")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1693976202:
                            if (str.equals("application/ttml+xml")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                        case 1:
                        case 3:
                        case 7:
                            return 1;
                        case 2:
                        case 4:
                        case 5:
                        case 6:
                            return 2;
                    }
                }
                throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(str)));
            default:
                return 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.H
    public void q() {
        switch (this.f13738k) {
            case 13:
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.internal.ads.H
    public InterfaceC0455b0 r(int i6, int i7) {
        switch (this.f13738k) {
            case 13:
                return new E();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public C0858kB s(Class cls) {
        if (JA.class.isAssignableFrom(cls)) {
            try {
                return (C0858kB) JA.m(cls.asSubclass(JA.class)).u(3, null);
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.ads.H
    public void t(V v5) {
        switch (this.f13738k) {
            case 13:
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public boolean u(Class cls) {
        return JA.class.isAssignableFrom(cls);
    }

    public C1110q(C1110q c1110q) {
        this.f13738k = 21;
    }

    @Override // com.google.android.gms.internal.ads.C
    public Constructor b() {
        switch (this.f13738k) {
            case 11:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(F.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(F.class).getConstructor(null);
        }
    }

    private final void i() {
    }

    private final void j(V v5) {
    }

    @Override // com.google.android.gms.internal.ads.P1
    public void d(long j6) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1417x
    public long f(long j6) {
        return j6;
    }
}
