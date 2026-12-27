package B1;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* renamed from: B1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0035p {

    /* renamed from: f, reason: collision with root package name */
    public static final C0035p f435f = new C0035p();

    /* renamed from: a, reason: collision with root package name */
    public final E1.f f436a;

    /* renamed from: b, reason: collision with root package name */
    public final C0031n f437b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438c;

    /* renamed from: d, reason: collision with root package name */
    public final E1.a f439d;
    public final Random e;

    /* JADX WARN: Type inference failed for: r0v0, types: [E1.f, java.lang.Object] */
    public C0035p() {
        ?? obj = new Object();
        obj.f1066a = -1.0f;
        C0031n c0031n = new C0031n(new I0("com.google.android.gms.ads.AdManagerCreatorImpl", 2), new I0("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", 1), new I0("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl", 0), new I0("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl", 3), new I0("com.google.android.gms.ads.AdOverlayCreatorImpl", 4), 0);
        UUID randomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(randomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(randomUUID.getMostSignificantBits()).toByteArray();
        String bigInteger = new BigInteger(1, byteArray).toString();
        for (int i6 = 0; i6 < 2; i6++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                bigInteger = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        E1.a aVar = new E1.a(0, 242402000, true, false);
        Random random = new Random();
        this.f436a = obj;
        this.f437b = c0031n;
        this.f438c = bigInteger;
        this.f439d = aVar;
        this.e = random;
    }
}
