package J4;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.internal.ads.C0639fA;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C1107px;
import com.google.android.gms.internal.ads.C1546zx;
import com.luutinhit.weather.m;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1797a;

    public /* synthetic */ b(int i6) {
        this.f1797a = i6;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SecureRandom secureRandom;
        switch (this.f1797a) {
            case 0:
                return new Random();
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(U4.b.f3591h);
                return simpleDateFormat;
            case 2:
                return ByteBuffer.allocate(32);
            case 3:
                try {
                    Cipher cipher = (Cipher) C0639fA.f12101b.f12103a.e("ChaCha20-Poly1305");
                    if (!C1107px.b(cipher)) {
                        return null;
                    }
                    return cipher;
                } catch (GeneralSecurityException unused) {
                    return null;
                }
            case 4:
                try {
                    return (Cipher) C0639fA.f12101b.f12103a.e("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 5:
                try {
                    Cipher cipher2 = (Cipher) C0639fA.f12101b.f12103a.e("AES/GCM-SIV/NoPadding");
                    if (!C1546zx.b(cipher2)) {
                        return null;
                    }
                    return cipher2;
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 6:
                try {
                } catch (GeneralSecurityException unused2) {
                    secureRandom = new SecureRandom();
                }
                try {
                    try {
                        try {
                            try {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", "GmsCore_OpenSSL");
                            } catch (GeneralSecurityException unused3) {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", "AndroidOpenSSL");
                            }
                        } catch (GeneralSecurityException unused4) {
                            secureRandom = SecureRandom.getInstance("SHA1PRNG", (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null));
                        }
                    } catch (GeneralSecurityException unused5) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", "Conscrypt");
                    }
                    secureRandom.nextLong();
                    return secureRandom;
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
                } catch (IllegalAccessException e7) {
                    e = e7;
                    throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
                } catch (IllegalArgumentException e8) {
                    e = e8;
                    throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
                } catch (NoSuchMethodException e9) {
                    e = e9;
                    throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
                } catch (InvocationTargetException e10) {
                    e = e10;
                    throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
                }
            case 7:
                try {
                    return (Cipher) C0639fA.f12101b.f12103a.e("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e11) {
                    throw new IllegalStateException(e11);
                }
            case 8:
                try {
                    return (Cipher) C0639fA.f12101b.f12103a.e("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e12) {
                    throw new IllegalStateException(e12);
                }
            case 9:
                try {
                    return (Cipher) C0639fA.f12101b.f12103a.e("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e13) {
                    throw new IllegalStateException(e13);
                }
            case 10:
                try {
                    return (Cipher) C0639fA.f12101b.f12103a.e("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e14) {
                    throw new IllegalStateException(e14);
                }
            case 11:
                return new m("HH:mm");
            case 12:
                return new m("HH");
            case 13:
                return new SimpleDateFormat("HH", Locale.getDefault());
            case 14:
                return 0L;
            case 15:
                return new f5.c();
            case 16:
                return new double[20];
            case 17:
                return new Paint(3);
            case 18:
                return new RectF();
            case 19:
                return new float[3];
            case 20:
                return new int[2];
            case C0898l7.zzm /* 21 */:
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.FILL);
                return paint;
            case 22:
                return new Paint(3);
            case 23:
                return new Rect();
            case 24:
                return new Paint(3);
            default:
                return new Paint(3);
        }
    }
}
